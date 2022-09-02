//Darius Becker 22006710



import java.io.ObjectInputStream.GetField;
import java.security.AllPermission;

/**
 * In the game of Moving Maze, players must traverse an ever-changing maze and race other
players to collect ancient valuable relics. The aim of Moving Maze is to be the first player
to collect all their relics and make it back out.
The maze is a complete grid of tiles, and each has multiple entry points. These hall-
ways, bends, and junctions on the tiles chain them together to form the pathways of the
maze. One additional tile (called the floating tile) sits outside the maze. As part of a
player’s turn, they slide the floating tile into a row or column of the maze. This offsets the
entire line of tiles, connecting/disconnecting tiles’ entry points and destroying/creating
pathways in the process. The tile that gets pushed out becomes the new floating tile, and
the cycle continues.




 * @author 22006710
 *
 */
public class MovingMaze {
/**
 * 	 The main method handles the user interface: The board will be printed out. The rotating and sliding phase will begin. Enter 'r' to rotate the floating tile counter clockwise and 'l' to rotate the floating tile anti clockwise. It's also possible to slide the floating tile into the board by entering the first letter of the cardinal direction view towards the board and the second letter an even number representing the row or column the tile will be inserted.(example n2- north entry in the second column) The next phase will commence. Enter the first letter of cardinol direction you want your player to move if it is your turn and press enter.(example to move east enter 'e'). The turn will end if you find a relic or if you input 'done'. Enter 'quit' to quit the game.
 *
 *  @apiNote (2022/08/04 15:36): just getting a method working were it accepts a String of the input and prints the first map.
 * @implNote variables  Twidth - Tile board width | Theight - Tile board height | QuRelics - Quantity of relics
 * @implNote MSin - Maze String in()
 * @implNote The first string argument in the form of the name of the board is saved a variable
@implNote The second argument  in the form of the mode of the game is saved to a variable
@implNote Using the In standard library the board text file is loaded 
@implNote The first line of the text file is read into a String
@implNote By use of substring this line is separated and parsed into 2 integer values representing the tile board width and height respectively
@implNote The maximum amount of relics is read from the next line.
 

 * @param args - The board name and "text" for text mode and "gui" for gui mode
 * 
 */
	public static void main(String[] args) {
	int Twidth = 0,Theight=0,QuRelics = 0, TotalRcollected = 0, plr =0;
	String prompt = "",RnSphazeI = "",movePhaze = "",Score = "",exitPoint= "",NewfloatingTcode = "";
	boolean nextPhaze = false;
	boolean repeat = true;
	boolean bR[] = {false, false, false, false};
	boolean NewSlideTile[] = {false, false, false, false};
	boolean CanMID = false, AdventuresPresent = false;
	  char relicC= ' ', testCar = '1';
	  //char path []= {'s','s','e','e','n','n','w','w'};
	  
				String BoardString = args[0];
				String mode = args[1];
				
			In MSin = new In(BoardString);
			
			
			
			String sizez = MSin.readLine();
			Twidth = Integer.parseInt(sizez.substring(0, 1));
			Theight = Integer.parseInt(sizez.substring(2));
			QuRelics = Integer.parseInt(MSin.readLine());
			//System.out.println(Twidth + " " + Theight + " " + QuRelics);
			Tile flTile = new Tile(MSin.readLine(),-1,-1);
			//System.out.println(isTileOpenToSide( flTile.GetTcode(), 'n'));
			//System.out.println(flTile);
			String GBFs[][] = new String [Theight][Twidth];
			
			String RelicPOs[][] =new String [Theight][Twidth]; 
		//Tile[][] mmTiles = new Tile[Theight][Twidth];
		
		for(int y = 0; y <Theight; y ++)
		{
			String GBline = MSin.readLine();
			for(int x = 0; x < Twidth; x ++)
			{
				GBFs[y][x] = GBline.substring(0, 6);
				
				if(x< Twidth -1 )
				{
				GBline = GBline.substring( 7);
				}
				//System.out.print(GBFs[y][x]);
			}
			//System.out.println();
			//System.out.println("\n");
		}
		//System.out.println(canMoveAlongPath(GBFs, path));
		//System.out.println(GBFs[1].length + " " +  GBFs.length);
		
		/////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
		Board gameBoard = new Board(GBFs, Twidth, Theight);
		Adventurer Adv[] = new Adventurer[4];
		GameState Sgs = new GameState();
		Sgs.StartAllAdventurers(Adv);
		
		gameBoard.CreateBoardMap();
		gameBoard.setStages(Adv[0].GetScore(), Adv[1].GetScore(), Adv[2].GetScore(), Adv[3].GetScore());
		if(tileHasRelic(flTile.GetTcode()))
		{
			flTile.SetFloatStage(Adv[0].GetScore(), Adv[1].GetScore(), Adv[2].GetScore(), Adv[3].GetScore());
		}
		gameBoard.TextModeBoard();
		
		int i = 7;
		int y = 3;
		int div = i/y;
		
		System.out.println("--------------------------------------------------\n"
				+ "Moving Maze\n"
				+ "Relic goal: 0\n"
				+ "--------------------------------------------------\n"
				+ "");
		GameState gs = new GameState(gameBoard,flTile, Theight, Twidth);
		gs.EnterTheAdventurers();
		
		
		//System.out.print("┌───────┐\n" + flTile + "\n└───────┘\n\n");
		 Adv = gs.GetAdventurers();
		 
		gs.StartAllAdventurers(Adv);
		Adv = gs.SetMaxRelics(Adv);
		
		//gameBoard.setStages(Adv[0].GetScore(), Adv[1].GetScore(), Adv[2].GetScore(), Adv[3].GetScore());
		while (plr <4 && repeat)
		{
		System.out.println(gs);
		prompt = "Rotate and slide the floating tile:";///////////////////////////////////////////////////////////////////////////////////////////////////SLiding Phaze
		
			System.out.println("[" + Adv[plr].GetFullColorname() +"] " + prompt);
		RnSphazeI = StdIn.readString();
		
					if(RnSphazeI.length() == 1)
					{
						nextPhaze = false;
						switch(RnSphazeI)
						{
						case "r": 
						prompt = "Rotating right";
						 bR = rotateTileClockwise(flTile.GetTcode());
						flTile.SetBSides(bR);
						gs = new GameState(gameBoard,flTile,Theight,Twidth);
						break;
						case "l": 
						prompt = "Rotating left";
						bR = rotateTileCounterclockwise(flTile.GetTcode());
						//System.out.println(bR[0] + " " + bR[1] + " " +bR[2] + " "+bR[3]);
						flTile.SetBSides(bR);
						gs = new GameState(gameBoard, flTile, Theight, Twidth);
						break;
						}
					}
					else if (RnSphazeI.length() == 2)
					{
						RnSphazeI = IsNotOddLoop(RnSphazeI, Adv[plr].GetFullColorname());
						RnSphazeI = IsNotExitPoint(RnSphazeI, exitPoint,Adv[plr].GetFullColorname() );
						exitPoint = setExitPoint(RnSphazeI);
						
						nextPhaze = false;
						
					}
					else if (RnSphazeI.equals("done"))
					{
						nextPhaze = true;
						
					}
					else 
					{
						repeat = false;
						break;
					}
					while(!nextPhaze && repeat)
					{
						
						if (RnSphazeI.length() == 2 )
						{
							
							
								break;
							
							
						}
						if(RnSphazeI.length() == 1)
						{
						System.out.println("> " + prompt   );
						System.out.println(gs);
						}
						prompt = "Rotate and slide the floating tile:";
						
						System.out.println("[" +Adv[plr].GetFullColorname() +"] " + prompt);
						RnSphazeI = StdIn.readString();
						
						if(RnSphazeI.length() == 1)
						{
							switch(RnSphazeI)
							{
							case "r":
							prompt = "Rotating right";
							bR = rotateTileClockwise(flTile.GetTcode());
							flTile.SetBSides(bR);
							gs = new GameState(gameBoard,flTile,Theight,Twidth);
							break;
							case "l": 
							prompt = "Rotating left";
							bR = rotateTileCounterclockwise(flTile.GetTcode());
							flTile.SetBSides(bR);
							gs = new GameState(gameBoard, flTile, Theight, Twidth);
							break;
							}
						}
						else if (RnSphazeI.length() == 2)
						{
							RnSphazeI = IsNotOddLoop(RnSphazeI, Adv[plr].GetFullColorname());
							RnSphazeI = IsNotExitPoint(RnSphazeI, exitPoint, Adv[plr].GetFullColorname());
							exitPoint = setExitPoint(RnSphazeI);
							break;
							
							
						}
						else
						{
							repeat = false;
							break;
						}
						nextPhaze = false;
					}
					
					if(repeat && !nextPhaze)
					{
						prompt = "> Inserting at " + RnSphazeI + ".";////////////////////////////////////////////////Moving phaze
						
						System.out.println(prompt);
						String placeholder = flTile.GetTcode();
						//System.out.println(flTile.GetTcode());
						//relicC = slideTileIntoMaze2(GBFs, flTile.GetTcode(), RnSphazeI);
						
						flTile.setTcode(GetNewFloatingCode(GBFs,flTile.GetTcode(),RnSphazeI));
						NewSlideTile = slideTileIntoMaze1(GBFs, placeholder, RnSphazeI);
						
							gameBoard = new Board(GBFs, Twidth, Theight);
							gameBoard.CreateBoardMap();
							gameBoard.setStages(Adv[0].GetScore(), Adv[1].GetScore(), Adv[2].GetScore(), Adv[3].GetScore());
							if(tileHasRelic(flTile.GetTcode()))
							{
								flTile.SetFloatStage(Adv[0].GetScore(), Adv[1].GetScore(), Adv[2].GetScore(), Adv[3].GetScore());
							}
							gameBoard.TextModeBoard();
							gs = new GameState(gameBoard, flTile, Theight, Twidth);
							
								gs.EnterTheAdventurers();
								gs.MoveAdventurers(Adv);
								gs.WarpMoveAdventurersOnSlidingTile(RnSphazeI, Adv);
								gs.MoveAdventurers(Adv);
								
							
								
							
						
						System.out.println(gs);
						nextPhaze= false;
					}
					
					while(!nextPhaze && repeat)
					{
						int currentScore = Adv[plr].GetScore();
						
						boolean Nocardi =false;
						while(!Nocardi)
						{
						
						prompt = "[" + Adv[plr].GetFullColorname() + "] Move your adventurer:";
						System.out.println(prompt);
						movePhaze = StdIn.readString();
						movePhaze = IsTryingToleaveBoard(movePhaze,Adv[plr].GetFullColorname() , Theight, Twidth, Adv[plr].GetY(), Adv[plr].GetX());
						
							if(movePhaze.length() == 1)
							{
							char  cardi = movePhaze.charAt(0);
							//System.out.println(cardi);
							
								switch (cardi)
								{
								case 'n':
									if (canMoveInDirection(GBFs[Adv[plr].GetY()][Adv[plr].GetX()], GBFs[Adv[plr].GetY() -1][Adv[plr].GetX()], 'n'))
									{
										
										System.out.println("> Moving north");
										Adv[plr].MoveNorth();
										Adv = gs.RewardPoints(Adv);
										gameBoard.setStages(Adv[0].GetScore(), Adv[1].GetScore(), Adv[2].GetScore(), Adv[3].GetScore());
										if(tileHasRelic(flTile.GetTcode()))
										{
											flTile.SetFloatStage(Adv[0].GetScore(), Adv[1].GetScore(), Adv[2].GetScore(), Adv[3].GetScore());
										}
										gameBoard.TextModeBoard();
										gs.MoveAdventurers(Adv);
									}
									else
									{
										Nocardi = true;
									}
									break;
								case 'e':
									if (canMoveInDirection(GBFs[Adv[plr].GetY()][Adv[plr].GetX()], GBFs[Adv[plr].GetY() ][Adv[plr].GetX()+1], 'e'))
									{
										System.out.println("> Moving east");
										Adv[plr].MoveEast();
										Adv = gs.RewardPoints(Adv);
										gameBoard.setStages(Adv[0].GetScore(), Adv[1].GetScore(), Adv[2].GetScore(), Adv[3].GetScore());
										if(tileHasRelic(flTile.GetTcode()))
										{
											flTile.SetFloatStage(Adv[0].GetScore(), Adv[1].GetScore(), Adv[2].GetScore(), Adv[3].GetScore());
										}
										gameBoard.TextModeBoard();
										gs.MoveAdventurers(Adv);
										
									}
									else
									{
									Nocardi = true;
									}
									break;	
								case 's'://GBFs[Adv[0].GetY()][Adv[0].GetX()]
									if (canMoveInDirection(GBFs[Adv[plr].GetY()][Adv[plr].GetX()], GBFs[Adv[plr].GetY() + 1][Adv[plr].GetX()], 's'))
									{
										System.out.println("> Moving south");
										Adv[plr].MoveSouth();
										Adv = gs.RewardPoints(Adv);
										gameBoard.setStages(Adv[0].GetScore(), Adv[1].GetScore(), Adv[2].GetScore(), Adv[3].GetScore());
										if(tileHasRelic(flTile.GetTcode()))
										{
											flTile.SetFloatStage(Adv[0].GetScore(), Adv[1].GetScore(), Adv[2].GetScore(), Adv[3].GetScore());
										}
										gameBoard.TextModeBoard();
										gs.MoveAdventurers(Adv);
									}
									else
									{
										Nocardi = true;
									}
									break;
								case 'w':
									if (canMoveInDirection(GBFs[Adv[plr].GetY()][Adv[plr].GetX()], GBFs[Adv[plr].GetY() ][Adv[plr].GetX()-1], 'w'))
									{
										System.out.println("> Moving west");
										Adv[plr].MoveWest();
										Adv = gs.RewardPoints(Adv);
										gameBoard.setStages(Adv[0].GetScore(), Adv[1].GetScore(), Adv[2].GetScore(), Adv[3].GetScore());
										if(tileHasRelic(flTile.GetTcode()))
										{
											flTile.SetFloatStage(Adv[0].GetScore(), Adv[1].GetScore(), Adv[2].GetScore(), Adv[3].GetScore());
										}
										gameBoard.TextModeBoard();
										gs.MoveAdventurers(Adv);
									}
									else
									{
										Nocardi = true;
									}
									break;
								}
							}
								else if(movePhaze.equals("done"))
								{
									nextPhaze = true;
									prompt = "";
									break;
								}
									else if (movePhaze.equals("quit"))
									{
										repeat = false;
										
										break;
									}
							
							if(!Nocardi)
							{
								//System.out.println(Adv[0].GetScore());
								
								System.out.println( "\n" + gs);
								break;
							}
							else
							{
							System.out.println("Cannot move "+ Adv[plr].GetFullColorname() +": no path.");	
							}
							
						}
						
						if(movePhaze.equals("done"))
						{
							nextPhaze = true;
							prompt = "";
							break;
						}
							else if (movePhaze.equals("quit"))
							{
								repeat = false;
								
								break;
							}
						if(Adv[plr].GetScore() != currentScore)
						{
							nextPhaze = true;
							System.out.println(Adv[plr].GetFullColorname() + " has collected a relic.");
							
							break;
						}
						if(Adv[plr].GetScore() == Adv[plr].getMaxRelics() && Adv[plr].GetY() == Adv[plr].getYstart() && Adv[plr].GetX() == Adv[plr].getXstart() )
						{
							repeat = false;
							break;
						}
						
					}
					if (repeat && nextPhaze)
					{
					System.out.println("> End of " + Adv[plr].getMaxRelics() + "'s turn");	
					Score = "Relics collected /" + QuRelics+ ":\n"
							+ "- Green  "+Adv[0].GetScore() +"\n"
							+ "- Yellow "+Adv[1].GetScore() + "\n"
							+ "- Red    " +Adv[2].GetScore() +"\n"
							+ "- Blue   " +Adv[3].GetScore();
					prompt = "Rotate and slide the floating tile:";
					System.out.println(Score);
					plr++;
						if(plr > 3)
						{
							plr = 0;
						}
					}
					else
					{
						repeat = false;
								break;
					}
			
			}
			if(RnSphazeI.equals("quit")|| movePhaze.equals("quit"))
			{
				System.out.println("> Game has been quit.");
			}
			else
			{
				System.out.println(Adv[plr].GetFullColorname() + " has won.");
			}
			Score = "Relics collected /" +QuRelics+ ":\n"
					+ "- Green  "+Adv[0].GetScore() +"\n"
					+ "- Yellow "+Adv[1].GetScore() + "\n"
					+ "- Red    " +Adv[2].GetScore() +"\n"
					+ "- Blue   " +Adv[3].GetScore();
			prompt = "Rotate and slide the floating tile:";
			System.out.println(Score);
		
	}//End Main//////////////////////////////////////////////////////////////////////////////////////////////
	/**
	 * Checks the if a the tile object encoded to a string is open towards a specified direction.
	 * @param tileEncoding - The the tile objects string code counterpart
	 * @param dir - First letter of a cardinal direction the tile could be open to.  
	 * @return True if later on, when the tile object is initialized, it is open towards the direction specified. False if the object should not be open towards the direction spesified.
	 */
	public static boolean isTileOpenToSide(String tileEncoding, char dir) {
        String zrones = "";
        boolean open = false;
		switch(dir)
        {
        case 'n':
        	zrones = tileEncoding.substring(0,1);
        		
        	break;
        case 'e':
        	zrones = tileEncoding.substring(1,2);
        	break;
        case 's':
        	zrones = tileEncoding.substring(2,3);
        	break;
        case 'w':
        	zrones  = tileEncoding.substring(3,4);
        break;
        }
		
		if(zrones.equals("1"))
		{
			open = true;
		}
		return open; // TODO
    }

	/**
	 * Gives an indication what sides of the tile should be open after the tile is rotated clockwise
	 * @param tileEncoding - The the tile objects string code counterpart
	 * @return - A boolean array of size 4 containing weather the North (true if open false if closed), East, South and West is open or closed after rotation. 
	 */
    public static boolean[] rotateTileClockwise(String tileEncoding) {
    	boolean rotate[] = new boolean[4];
    	rotate[0] = false;
    	rotate[1] = false;
    	rotate[2] = false;
    	rotate[3] = false;
    	String North  = tileEncoding.substring(0,1);
    	String East  = tileEncoding.substring(1,2);
    	String South = tileEncoding.substring(2,3);
    	String West = tileEncoding.substring(3,4);
    	if (North.equals("1"))
    	{
    		rotate [1] = true;
    	}
    	if (East.equals("1"))
    	{
    		rotate [2] = true;
    	}
    	if (South.equals("1"))
    	{
    		rotate [3] = true;
    	}
    	if (West.equals( "1"))
    	{
    		rotate [0] = true;
    	}
    	
    	return rotate; // TODO
        
    }
/**
 * Gives an indication what sides of the tile should be open after the tile is rotated counterclockwise
 * @param tileEncoding - The the tile objects string code counterpart
 * @return - A boolean array of size 4 containing weather the North (true if open false if closed), East, South and West is open or closed after rotation. 
 */
    public static boolean[] rotateTileCounterclockwise(String tileEncoding) {
    	boolean rotate[] = new boolean[4];
    	rotate[0] = false;
    	rotate[1] = false;
    	rotate[2] = false;
    	rotate[3] = false;
    	String North  = tileEncoding.substring(0,1);
    	String East  = tileEncoding.substring(1,2);
    	String South = tileEncoding.substring(2,3);
    	String West = tileEncoding.substring(3,4);
    	if (North.equals("1"))
    	{
    		rotate [3] = true;
    	}
    	if (East.equals("1"))
    	{
    		rotate [0] = true;
    	}
    	if (South.equals("1"))
    	{
    		rotate [1] = true;
    	}
    	if (West.equals("1"))
    	{
    		rotate [2] = true;
    	}
    	return rotate; // TODO
    }
/**
 * Modifies a 2D String array of tile codes moving the codes along the path the row or column should be slid and inserts the floating code in the gap opened and declaring a new floating tile code.
 * @param mazeTileEncodings - All the tile objects string codes counterparts.
 * @param floatingTileEncoding - The the floating tile object string code counterpart.
 * @param slidingIndicator - A string consisting of 2 characters. The first the letter of the cardinal directional view to witch the floating tile should enter. Second the row index or column index which the floating tile should be entered.
 * @return A boolean array of size 4 containing weather the new floating object North (true if open false if closed), East, South and West is open or closed. 
 */
    public static boolean[] slideTileIntoMaze1(String[][] mazeTileEncodings, String floatingTileEncoding, String slidingIndicator) {
         boolean slideIntoM[] = {false, false, false, false};
         
         String Cardinol = slidingIndicator.substring(0,1);
         int xORy =Integer.parseInt( slidingIndicator.substring(1,2));
         String placeHolderCode = "";
         int Slwidth = mazeTileEncodings[1].length;
         int Slheight = mazeTileEncodings.length;
         //System.out.println(Slwidth + " " + Slheight);
	         if (Cardinol.equals("n") || Cardinol.equals("s"))
	         {
	        	 switch(Cardinol)
	        	 {
	        	 case "n":
	        		 placeHolderCode = mazeTileEncodings[Slheight-1][xORy-1];
	        		 for(int y = Slheight -1 ; y >0;y-- )
	        		 {
	        			 mazeTileEncodings[y][xORy-1] = mazeTileEncodings[y-1][xORy -1];
	        		 }
	        		 mazeTileEncodings[0][xORy-1] = floatingTileEncoding;
	        		 break;
	        	 case "s":
	        		 placeHolderCode = mazeTileEncodings[0][xORy-1];
	        		 for(int y = 0 ; y < Slheight -1 ;y++ )
	        		 {
	        			 mazeTileEncodings[y][xORy-1] = mazeTileEncodings[y+1][xORy -1];
	        		 }
	        		 mazeTileEncodings[Slheight-1][xORy-1] = floatingTileEncoding;
	        		 break;
	        	 }
	         }
	         else if (Cardinol.equals("w")|| Cardinol.equals("e"))
	         {
	        	 switch(Cardinol)
	        	 {
	        	 case "w":
	        		 placeHolderCode = mazeTileEncodings[xORy-1][Slwidth-1];
	        		 
	        		 for(int x = Slwidth -1 ; x >0; x-- )
	        		 {
	        			 mazeTileEncodings[xORy-1][x] = mazeTileEncodings[xORy -1][x-1];
	        		 }
	        		 mazeTileEncodings[xORy-1][0] = floatingTileEncoding;
	        		 
	        		 break;
	        	 case "e":
	        		 placeHolderCode = mazeTileEncodings[xORy-1][0];
	        		 
	        		 for(int x = 0 ; x <Slwidth -1 ; x++ )
	        		 {
	        			 mazeTileEncodings[xORy-1][x] = mazeTileEncodings[xORy -1][x+1];
	        		 }
	        		 mazeTileEncodings[xORy-1][Slwidth-1] = floatingTileEncoding;
	        		 
	        		 break;
	        	 }
	         }
	         String North  = placeHolderCode.substring(0,1);
	      	String East  = placeHolderCode.substring(1,2);
	      	String South = placeHolderCode.substring(2,3);
	      	String West = placeHolderCode.substring(3,4);
	      	
	      	slideIntoM [0] = false;
	      	slideIntoM [1] = false;
	      	slideIntoM [2] = false;
	      	slideIntoM [3] = false;
	      	
	      	if (North.equals("1"))
	    	{
	      		slideIntoM [0] = true;
	    	}
	    	if (East.equals("1"))
	    	{
	    		slideIntoM [1] = true;
	    	}
	    	if (South.equals("1"))
	    	{
	    		slideIntoM [2] = true;
	    	}
	    	if (West.equals("1"))
	    	{
	    		slideIntoM [3] = true;
	    	}
        return slideIntoM ; // TODO
    }
    /**
     * indicates weather a player can move to specified tile
     * @param curTileEncoding - The current tile object code where the player is.
     * @param newTileEncoding - The tile object code of the tile where the player is trying to move to.
     * @param dir - First letter of a cardinal direction the player wants to move.
     * @return true if the player can move in 
     */
    public static boolean canMoveInDirection(String curTileEncoding, String newTileEncoding, char dir) {
        boolean canmove = false;
        Sides CodeCurSides = new Sides(curTileEncoding);
        Sides CodeNewSides = new Sides(newTileEncoding);
        switch(dir)
        {
        case 'n': 
	        if(CodeCurSides.getN()==1 && CodeNewSides.getS() == 1)
	        {
	        canmove = true;	
	        }
	    
        break;
        case 'e': 
	        if(CodeCurSides.getE()==1 && CodeNewSides.getW() == 1)
	        {
	        canmove = true;	
	        }
	    
        break;
        case 's': 
	        if(CodeCurSides.getS()==1 && CodeNewSides.getN() == 1)
	        {
	        canmove = true;	
	        }
	    
        break;
        case 'w': 
	        if(CodeCurSides.getW()==1 && CodeNewSides.getE() == 1)
	        {
	        canmove = true;	
	        }
	    
        break;
        }
    	return canmove; // TODO
        
    }
/**
 * Returns true if an adventurer starting in the top-left corner can successfully complete
the steps in the directions contained in steps. The char array steps is populated from
among the options n/e/s/w, which indicate the four compass directions. The maze’s tiles
are encoded in the 2D array mazeTileEncodings. The function must return false if any
step in the path cannot be taken for any reason. No other adventurers are present in the
maze.
 * @param mazeTileEncodings - All the tile objects string codes counterparts.
 * @param steps - A char type array that is populated from among the options n/e/s/w, which indicate the four compass directions.
 * @return
 */
    public static boolean canMoveAlongPath(String[][] mazeTileEncodings, char[] steps) {
        boolean Canmove = true;
        int Slwidth = mazeTileEncodings[1].length;
        int Slheight = mazeTileEncodings.length;
        int AdventureY = 0;
        int AdventureX = 0;
        char North = '0',North2 = '0', East = '0',East2 = '0', South = '0',South2 = '0', West = '0',West2 = '0';
        for(int i = 0; i < steps.length; i ++)
        {
        	if(!Canmove)
        	{
        		break;
        	}
        	North = mazeTileEncodings[AdventureY][AdventureX].charAt(0);
        	East= mazeTileEncodings[AdventureY][AdventureX].charAt(1);
        	South= mazeTileEncodings[AdventureY][AdventureX].charAt(2);
        	West = mazeTileEncodings[AdventureY][AdventureX].charAt(3);
        	switch(steps[i])
        	{
        	case 'n':
		        	if( AdventureY -1 >= 0 && North == '1')
		        	{
		        		
		        		AdventureY --;
		        		North2 = mazeTileEncodings[AdventureY][AdventureX].charAt(0);
		            	East2= mazeTileEncodings[AdventureY][AdventureX].charAt(1);
		            	South2= mazeTileEncodings[AdventureY][AdventureX].charAt(2);
		            	West2 = mazeTileEncodings[AdventureY][AdventureX].charAt(3);
		        		if (South2 == '1')
		        		{
		        			Canmove = true;
		        		}
		        		else
		        		{
		        			Canmove = false;
		        		}
		        	}
		        	else
		        	{
		        		Canmove = false;
		        	}
        	break;	
        	case 'e':
        		
        		if( AdventureX +1 <= Slwidth && East == '1')
	        	{
	        		
	        		AdventureX ++;
	        		North2 = mazeTileEncodings[AdventureY][AdventureX].charAt(0);
	            	East2= mazeTileEncodings[AdventureY][AdventureX].charAt(1);
	            	South2= mazeTileEncodings[AdventureY][AdventureX].charAt(2);
	            	West2 = mazeTileEncodings[AdventureY][AdventureX].charAt(3);
	        		if ((West2 == '1'))
	        		{
	        			Canmove = true;
	        		}
	        		else
	        		{
	        			Canmove = false;
	        		}
	        	}
	        	else
	        	{
	        		Canmove = false;
	        	}
        		break;
        	case 's':
        		if( AdventureY + 1 <= Slheight && South == '1')
	        	{
	        		
	        		AdventureY ++;
	        		North2 = mazeTileEncodings[AdventureY][AdventureX].charAt(0);
	            	East2= mazeTileEncodings[AdventureY][AdventureX].charAt(1);
	            	South2= mazeTileEncodings[AdventureY][AdventureX].charAt(2);
	            	West2 = mazeTileEncodings[AdventureY][AdventureX].charAt(3);
	        		if (North2 == '1')
	        		{
	        			Canmove = true;
	        		}
	        		else
	        		{
	        			Canmove = false;
	        		}
	        	}
	        	else
	        	{
	        		Canmove = false;
	        	}
        		break;
        	case 'w':
        		if( AdventureX -1 >= 0 && West == '1')
	        	{
	        		
	        		AdventureX --;
	        		North2 = mazeTileEncodings[AdventureY][AdventureX].charAt(0);
	            	East2= mazeTileEncodings[AdventureY][AdventureX].charAt(1);
	            	South2= mazeTileEncodings[AdventureY][AdventureX].charAt(2);
	            	West2 = mazeTileEncodings[AdventureY][AdventureX].charAt(3);
	        		if ((East2 == '1'))
	        		{
	        			Canmove = true;
	        		}
	        		else
	        		{
	        			Canmove = false;
	        		}
	        	}
	        	else
	        	{
	        		Canmove = false;
	        	}
        		break;
        		
        	}
        }
    	return Canmove	; // TODO
    }
    //ignore this
    public static void printCodes(String[][] Print, int H, int W)
    {
    	for(int i = 0; i < H; i ++)
    	{
    		for (int j = 0; j < W; j ++)
    		{
    			System.out.print(Print[i][j] + " ");
    		}
    		System.out.println("");
    	}
    }
    /**
     * Halts the interface until a non odd value for the sliding indicator is given.
     * @param slCode - The sliding indicator -A string consisting of 2 characters. The first the letter of the cardinal directional view to witch the floating tile should enter. Second the row index or column index which the floating tile should be entered.
     * @param AdName - Full name of color representing the current adventurer player.
     * @return - The same as slCode only if the row the user wants to insert the floating tile is not odd otherwise a loop will iterate, unless 'done' or 'quit' is entered.
     */
    public static String IsNotOddLoop(String slCode, String AdName)
    {
    	
    	boolean valid = false;
    			while(!valid)
    			{
    				int odd = Integer.parseInt(slCode.substring(1, 2));
    				if (odd % 2 == 0)
    				{
    				break;
    				}
    				if(slCode.equals("done"))
    			    {
    			    	break;
    			    }
    			    if(slCode.equals("quit"))
    			    {
    			    	break;
    			    }
    				else
    				{
    				System.out.println("Cannot slide into odd positions.");
    				System.out.println("[" + AdName + "] Rotate and slide the floating tile:");
    				slCode = StdIn.readString();
    				}
    			}
    			return slCode;
    }
    /**
     * Stores where indication where the tile is pushed out of the board.
     * @param sI - The sliding indicator - A string consisting of 2 characters. The first the letter of the cardinal directional view to witch the floating tile should enter. Second the row index or column index which the floating tile should be entered.
     * @return - The exit indicator in the form of the sliding indicator.
     */
    public static String setExitPoint(String sI)
    {
    	String output= sI;
    	String Cardinol = sI.substring(0, 1);
    	String xORy = sI.substring(1,2);
    	String CardinolO = "";
    	if (Cardinol.equals("n") || Cardinol.equals("s"))
        {
       	 switch(Cardinol)
       	 {
       	 case "n":
       		CardinolO = "s";
       		 
       		 break;
       	 case "s":
       		CardinolO = "n";
       		 break;
       	 }
        }
	        else if (Cardinol.equals("w")|| Cardinol.equals("e"))
	        {
	       	 switch(Cardinol)
	       	 {
	       	 case "w":
	       	CardinolO = "e";
	       		 
	       		 break;
	       	 case "e":
	       	CardinolO = "w";	
	       		 
	       		 break;
	       	 }
        }
    	output = CardinolO + xORy;
    	return output;
      }
    	
    /**
     * Validation loop to validate weather a sliding indicator is equal to a exit indicator(see setExitPoint)
     * @param slCode - Sliding indicator - A string consisting of 2 characters. The first the letter of the cardinal directional view to witch the floating tile should enter. Second the row index or column index which the floating tile should be entered.
     * @param Xtpoint - The Exit indicator
     * @param AvName - Full name of color representing the current adventurer player
     * @return The same sliding indicator when the user finally enters a valid sliding indicator or exits the turn or game via commands 'quit' or 'done'
     */
    public static String IsNotExitPoint(String slCode, String Xtpoint, String AvName)
    {
    	boolean EqualX = true;
    		while(EqualX)
    		{
    		EqualX = !slCode.equals(Xtpoint);
    			if(EqualX)
    			{
    				break;
    			}
    			if(slCode.equals("done"))
    		    {
    		    	break;
    		    }
    		    if(slCode.equals("quit"))
    		    {
    		    	break;
    		    }
    			else {
    				System.out.println("Cannot slide into last exit point.");
    				System.out.println("[" + AvName + "] Rotate and slide the floating tile:");
    				slCode = StdIn.readString();
    			}
    		}
    	return slCode;
    }
    /**
     * Prevents the adventurer from leaving the board by check weather a move indicator code moves the player of the board.
     * @param mCode - Moving indicator code - First letter of a cardinal direction the player wants to move.
     * @param AvName -  Full name of color representing the current adventurer player.
     * @param BH - The Board height
     * @param BW - The Board width
     * @param gY - The y position of the player
     * @param gX - The x position of the player
     * @return The same move indicator code when the use finally enters a valid input or decides to end the turn or quit the game by entering 'done' or 'quit' respectively.
     */
    public static String IsTryingToleaveBoard(String mCode, String AvName, int BH, int BW, int gY, int gX)
    {
    	boolean biggerThan = true;
    	while(biggerThan)
    	{
		    	if (mCode.equals("n") || mCode.equals("s"))
		        {
		       	 switch(mCode)
		       	 {
		       	 case "n":
		       		 	biggerThan = gY - 1 < 0;
		       		 
		       		 break;
		       	 case "s":
		       		 biggerThan = gY +1 >= BH;
		       		 break;
		       	 }
		        }
			        else if (mCode.equals("w")|| mCode.equals("e"))
			        {
			       	 switch(mCode)
			       	 {
			       	 case "w":
			       	biggerThan =	gX - 1 <0; 
			       		 
			       		 break;
			       	 case "e":
			       		biggerThan = gX +1 >= BW;
			       		 
			       		 break;
			       	 }
		        }
		    if(!biggerThan)
		    {
		    	break;
		    }
		    if(mCode.equals("done"))
		    {
		    	break;
		    }
		    if(mCode.equals("quit"))
		    {
		    	break;
		    }
		    else
		    {
		    	System.out.println("Cannot move "+AvName +": off the board.");
		    	System.out.println("[" + AvName + "] Move your adventurer:" );
		    	mCode = StdIn.readString();
		    }
    	}
    	return mCode;
    }
    // ----------------------------------------------------------
    // Second hand-in
    /**
     * Reads Tile code and checks if the object should contain a relic. 
     * @param tileEncoding
     * @return true if the tile object should contain a relic, false if the tile should not contain a relic.
     */
    public static boolean tileHasRelic(String tileEncoding) {
        boolean THR = false;
        String relicIndicator = tileEncoding.substring(4, 6);
        if(!relicIndicator.equals("xx"))
        {
        THR = true;	
        }
        return THR;
    }
    /**
     * Indicates weather the floating tile should have a relic and if so what its color is.
     * @param mazeTileEncodings -  Full name of color representing the current adventurer player
     * @param floatingTileEncoding - The the floating tile object string code counterpart
     * @param slidingIndicator - A string consisting of 2 characters. The first the letter of the cardinal directional view to witch the floating tile should enter. Second the row index or column index which the floating tile should be entered.
     * @return A character of type char indicating if the new floating tile should contain a relic. Returns 'x' if it shouldn't
     */
    public static char slideTileIntoMaze2(String[][] mazeTileEncodings, String floatingTileEncoding, String slidingIndicator) {
       char output = ' ';
       boolean slideIntoM[] = {false, false, false, false};
       
       String Cardinol = slidingIndicator.substring(0,1);
       int xORy =Integer.parseInt( slidingIndicator.substring(1,2));
       String placeHolderCode = "";
       int Slwidth = mazeTileEncodings[1].length;
       int Slheight = mazeTileEncodings.length;
       
       //System.out.println(Slwidth + " " + Slheight);
	         if (Cardinol.equals("n") || Cardinol.equals("s"))
	         {
	        	 switch(Cardinol)
	        	 {
	        	 case "n":
	        		 output = mazeTileEncodings[Slheight-1][xORy-1].substring(4).charAt(0);
	        		 floatingTileEncoding = mazeTileEncodings[Slheight-1][xORy-1];
	        		 break;
	        	 case "s":
	        		 output = mazeTileEncodings[0][xORy-1].substring(4).charAt(0);
	        		 floatingTileEncoding = mazeTileEncodings[0][xORy-1];
	        		 break;
	        	 }
	         }
	         else if (Cardinol.equals("w")|| Cardinol.equals("e"))
	         {
	        	 switch(Cardinol)
	        	 {
	        	 case "w":
	        		 output = mazeTileEncodings[xORy-1][Slwidth-1].substring(4).charAt(0);
	        		 floatingTileEncoding = mazeTileEncodings[xORy-1][Slwidth-1];
	        		 break;
	        	 case "e":
	        		output = mazeTileEncodings[xORy-1][0].substring(4).charAt(0);
	        		floatingTileEncoding =  mazeTileEncodings[Slheight][xORy];
	        		break;
	        	 }
	         }
	       
    	return output; // TODO
    }
    /**
     * Replaces the old floating tile code with the new floating tile code after sliding.
     * @param mazeTileEncodings- All the tile objects string codes counterparts
     * @param floatingTileEncoding- The the floating tile object string code counterpart
     * @param slidingIndicator - A string consisting of 2 characters. The first the letter of the cardinal directional view to witch the floating tile should enter. Second the row index or column index which the floating tile should be entered.
     * @return The new floating tile code 
     */
		    public static String GetNewFloatingCode(String[][] mazeTileEncodings, String floatingTileEncoding, String slidingIndicator) {
		        String output = " ";
		        
		        String Cardinol = slidingIndicator.substring(0,1);
		        int xORy =Integer.parseInt( slidingIndicator.substring(1,2));
		        String placeHolderCode = "";
		        int Slwidth = mazeTileEncodings[1].length;
		        int Slheight = mazeTileEncodings.length;
		        
		        //System.out.println(Slwidth + " " + Slheight);
		 	         if (Cardinol.equals("n") || Cardinol.equals("s"))
		 	         {
		 	        	 switch(Cardinol)
		 	        	 {
		 	        	 case "n":
		 	        		 output = mazeTileEncodings[Slheight-1][xORy-1];
		 	        		
		 	        		 break;
		 	        	 case "s":
		 	        		 output = mazeTileEncodings[0][xORy-1];
		 	        		 
		 	        		 break;
		 	        	 }
		 	         }
		 	         else if (Cardinol.equals("w")|| Cardinol.equals("e"))
		 	         {
		 	        	 switch(Cardinol)
		 	        	 {
		 	        	 case "w":
		 	        		 output = mazeTileEncodings[xORy-1][Slwidth-1];
		 	        		 
		 	        		 break;
		 	        	 case "e":
		 	        		output = mazeTileEncodings[xORy-1][0];
		 	        		
		 	        		break;
		 	        	 }
		 	         }
		 	       
		     	return output; // TODO
		     }
		    
		   
}