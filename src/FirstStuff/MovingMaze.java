//Darius Becker 22006710

package FirstStuff;

import java.io.ObjectInputStream.GetField;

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
 * 	 
 * @apiNote (2022/08/04 15:36): just getting a method working were it accepts a String of the input and prints the first map.
 * @implNote variables  Twidth - Tile width | Theight - Tile height | QuRelics - Quantity of relics
 * @implNote MSin - Maze String in()
 * @param args - The board name and "text" for text mode and "gui" for gui mode
 * 
 */
	public static void main(String[] args) {
	int Twidth = 0,Theight=0,QuRelics = 0, TotalRcollected = 0, plr =0;
	
	boolean nextPhaze = false;
	boolean repeat = true;
	String prompt = "";
	String RnSphazeI = "";
	String movePhaze = "";
	String Score = "";
	String exitPoint= "";
	String NewfloatingTcode = "";
	  boolean bR[] = {false, false, false, false};
	  boolean NewSlideTile[] = {false, false, false, false};
	  boolean CanMID = false, AdventuresPresent = false;
	  char relicC= ' ';
				String BoardString = args[0];
				String mode = args[1];
				
			In MSin = new In(BoardString);
		
			
			
			String sizez = MSin.readLine();
			Twidth = Integer.parseInt(sizez.substring(0, 1));
			Theight = Integer.parseInt(sizez.substring(2));
			QuRelics = Integer.parseInt(MSin.readLine());
			//System.out.println(Twidth + " " + Theight + " " + QuRelics);
			Tile flTile = new Tile(MSin.readLine(),-1,-1);
			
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
			System.out.println();
			//System.out.println("\n");
		}
		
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
		//gameBoard.PrintRelicGrid();
		int i = 7;
		int y = 3;
		int div = i/y;
		//System.out.println(gameBoard);
		System.out.println("--------------------------------------------------\n"
				+ "Moving Maze\n"
				+ "Relic goal: 0\n"
				+ "--------------------------------------------------\n"
				+ "");
		GameState gs = new GameState(gameBoard,flTile, Theight, Twidth);
		gs.EnterTheAdventurersAndRelics();
	
		
		//System.out.print("┌───────┐\n" + flTile + "\n└───────┘\n\n");
		 Adv = gs.GetAdventurers();
		
		gs.StartAllAdventurers(Adv);
		//gameBoard.setStages(Adv[0].GetScore(), Adv[1].GetScore(), Adv[2].GetScore(), Adv[3].GetScore());
		while (plr <4 && repeat)
		{
		System.out.println(gs);
		prompt = "Rotate and slide the floating tile:";///////////////////////////////////////////////////////////////////////////////////////////////////SLiding Phaze
		
			System.out.println("[" + Adv[plr].GetFullColorname() +"] " + prompt);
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
						System.out.println(flTile.GetTcode());
				//		relicC = slideTileIntoMaze2(GBFs, flTile.GetTcode(), RnSphazeI);
						
						flTile.setTcode(GetNewFloatingCode(GBFs,flTile.GetTcode(),RnSphazeI));
						NewSlideTile = slideTileIntoMaze1(GBFs, placeholder, RnSphazeI);
						System.out.println(flTile.GetTcode());
						//System.out.println(relicC); 
						
						 	
						 	//flTile.SetBSides(NewSlideTile);
							
							
							//System.out.println("");
							//printCodes(GBFs, Theight, Twidth);
							gameBoard = new Board(GBFs, Twidth, Theight);
							gameBoard.CreateBoardMap();
							gameBoard.setStages(Adv[0].GetScore(), Adv[1].GetScore(), Adv[2].GetScore(), Adv[3].GetScore());
							if(tileHasRelic(flTile.GetTcode()))
							{
								flTile.SetFloatStage(Adv[0].GetScore(), Adv[1].GetScore(), Adv[2].GetScore(), Adv[3].GetScore());
							}
							gameBoard.TextModeBoard();
							gs = new GameState(gameBoard, flTile, Theight, Twidth);
							if(!AdventuresPresent)
							{
							gs.EnterTheAdventurersAndRelics();
							gs.MoveAdventurers(Adv);
							gs.WarpMoveAdventurersOnSlidingTile(RnSphazeI, Adv);
							AdventuresPresent = true;
							}
							else
							{
								gs.EnterTheAdventurersAndRelics();
								gs.MoveAdventurers(Adv);
								gs.WarpMoveAdventurersOnSlidingTile(RnSphazeI, Adv);
								gs.MoveAdventurers(Adv);
								
							}
							
						//flTile.SetBSides(NewSlideTile);
						//System.out.println("");
						//printCodes(GBFs, Theight, Twidth);
						
						
						System.out.println(gs);
						nextPhaze= false;
					}
					
					while(!nextPhaze && repeat)
					{
						//gameBoard.setStages(Adv[0].GetScore(), Adv[1].GetScore(), Adv[2].GetScore(), Adv[3].GetScore());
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
						
						
						
					}
					if (repeat && nextPhaze)
					{
					System.out.println("> End of " + Adv[plr].GetFullColorname() + "'s turn");	
					Score = "Relics collected /" +TotalRcollected+ ":\n"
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
			System.out.println("> Game has been quit.");	
			Score = "Relics collected /" +TotalRcollected+ ":\n"
					+ "- Green  "+Adv[0].GetScore() +"\n"
					+ "- Yellow "+Adv[1].GetScore() + "\n"
					+ "- Red    " +Adv[2].GetScore() +"\n"
					+ "- Blue   " +Adv[3].GetScore();
			prompt = "Rotate and slide the floating tile:";
			System.out.println(Score);
		
	}//End Main//////////////////////////////////////////////////////////////////////////////////////////////
	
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
		
		if(zrones == "1")
		{
			open = true;
		}
		return open; // TODO
    }

	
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

    public static boolean canMoveAlongPath(String[][] mazeTileEncodings, char[] steps) {
        return false; // TODO
    }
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
    public static boolean tileHasRelic(String tileEncoding) {
        boolean THR = false;
        String relicIndicator = tileEncoding.substring(4, 6);
        if(!relicIndicator.equals("xx"))
        {
        THR = true;	
        }
        return THR;
    }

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