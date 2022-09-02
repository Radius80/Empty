package FirstStuff;
/**
 * This object brings all the different objects together and creates an interface for it.
 * @author Darius
 *
 */
public class GameState {
private Board Gboard;
private Tile FltTile;
private Adventurer Adventurers[];
private int BoardHeight;
private int BoardWidth;
private int [] Stages;
private String AdventurePOs[][];
private String RelicPOs[][];

/**
 * Initializes the Gamestate object with the provided parameters. 
 * @param Gboard - A Board object where the adventurers will be inserted.
 * @param FltTile - The Tile object of the floating tile as separate operations.
 * @param BoardHeight - The height of the board measured in tiles.
 * @param BoardWidth - The width of the board measured in tiles.
 */
public GameState(Board Gboard, Tile FltTile, int BoardHeight, int BoardWidth)
	{
	this.Gboard = Gboard;
	this.FltTile= FltTile;
	this.BoardHeight = BoardHeight;
	this.BoardWidth = BoardWidth;
	AdventurePOs = new String[BoardHeight][BoardWidth];
	}
/**
 * Initializes the empty constructor. 
 */
public GameState() {
	// TODO Auto-generated constructor stub
}
/**
 * Sets all the adventurers on the corner of the board and saves their starting positions. 
 * @param Adfour -An Adventurer array of size 4.
 */
public void StartAllAdventurers(Adventurer[] Adfour)
{
	
	Adfour[0] = new Adventurer("G",0,0);
	Adfour[0].SetAdventurerStart(Adfour[0].GetY(), Adfour[0].GetX());
	Adfour[1] = new Adventurer("Y", 0, BoardWidth-1);
	Adfour[1].SetAdventurerStart(Adfour[1].GetY(), Adfour[1].GetX());
	Adfour[2] = new Adventurer("R", BoardHeight-1, 0);
	Adfour[2].SetAdventurerStart(Adfour[2].GetY(), Adfour[2].GetX());
	Adfour[3] = new Adventurer("B", BoardHeight-1, BoardWidth-1);
	Adfour[3].SetAdventurerStart(Adfour[3].GetY(), Adfour[3].GetX());
	
}
/**
 * This makes a small 2 dimensional string array to represent the cartesian positions of the adventurers on the board.
 */
public void MakeGrid()
{
	String output = "";
	int Acount = 0;
		for(int i = 0 ; i < BoardHeight; i ++)
		{
			for(int j = 0 ; j < BoardWidth; j ++)
			{
				String gridPos = "";
				for (int k = 0; k < 4;k ++)
				{
					if (Adventurers[k].GetY() == i && Adventurers[k].GetX() == j)
					{
					gridPos =  gridPos + Adventurers[k].GetColor();	
					Acount ++;
					}
					else
					{
						gridPos= gridPos + "0";
					}
				}
				//output = output + gridPos;	
					AdventurePOs[i][j] = gridPos;
			}
			//output = output + "\n"
		}
}
/**
 * Sets all the adventurers on the corner of the board.
 */
public void EnterTheAdventurers()
{
	Adventurers = new Adventurer[4];
	Adventurers[0] = new Adventurer("G",0,0);
	Adventurers[1] = new Adventurer("Y", 0, BoardWidth-1);
	Adventurers[2] = new Adventurer("R", BoardHeight-1, 0);
	Adventurers[3] = new Adventurer("B", BoardHeight-1, BoardWidth-1);
	
	
		/*String doub = "";
		for (int k = 0; k < 4;k ++)
		{
			for (int c = 0; c < 4;c++)
			{
				if((Adventurers[k].GetY() == Adventurers[c].GetY())  &&(Adventurers[k].GetX() == Adventurers[c].GetX())&& c != k)//&& !doub.contains(Adventurers[k].GetColor())&& doub.contains(Adventurers[c].GetColor()))
				{
					
					//doub = doub +  Adventurers[k].GetColor() + " " +Adventurers[c].GetColor();
					//System.out.println("friend");
				}
			}
		}*/
	MakeGrid();	
	//setStages(0, 0, 0, 0, Gboard.getTileObects());
	Gboard.initiateAdventurers(AdventurePOs);
}

/**
 * This functions handles the movement of the adventurers when sliding a tile.
 * SubStrings the indicator code into their respective first letter of a cardinal direction and coordinates along that direction
 * Moves the adventurers positions values along the direction in regard, and wraps the adventurers on the edges of the board map around the board
 * 
 * @param SlIndicator - A 2 digit string consisting of the first letter of a cardinal direction and a coordinate along that direction, similarly to a vector
 * @param sAdventurers - An array of 4 Adventurer objects, argued from the main API
 * 
 */
public void WarpMoveAdventurersOnSlidingTile(String SlIndicator, Adventurer[] sAdventurers)
{
	
	String Cardinol = SlIndicator.substring(0,1);
	int xORy = Integer.parseInt(SlIndicator.substring(1,2));
	if (Cardinol.equals("n") || Cardinol.equals("s"))
    {
   	 switch(Cardinol)
   	 {
   	 case "n":
			   		for (int i = 0; i <BoardHeight-1; i ++)//Slides the player in colomn
			   		{
			   			for (int j = 0; j < 4; j ++ )
			   			{
			   				if(AdventurePOs[i][xORy-1].equals("0000"))
			   				{
			   					break;
			   				}
			   				else
			   				{
			   					if(AdventurePOs[i][xORy-1].contains(sAdventurers[j].GetColor()))
			   					{
			   						sAdventurers[j].MoveSouth();
			   						
			   					}
			   				}
			   			}
			   		}
			   		for (int j = 0; j < 4; j ++ ) // Warpes the player on Top remember top is where y = 0
		   			{
		   				if(AdventurePOs[BoardHeight-1][xORy-1].equals("0000"))
		   				{
		   					break;
		   				}
		   				else
		   				{
		   					if(AdventurePOs[BoardHeight-1][xORy-1].contains(sAdventurers[j].GetColor()))
		   					{
		   						sAdventurers[j].setY(0);
		   						break;
		   					}
		   				}
		   			}
   		 break;
   	 	case "s":
   	 				
			   	 		for(int i = BoardHeight-1; i > 0; i --)
			   	 		{
			   	 			for(int j = 0; j <4; j++)
			   	 			{
			   	 				if(AdventurePOs[i][xORy-1].equals("0000"))
			   	 				{
			   	 				break;
			   	 				}
			   	 				else 
			   	 				{
				   	 				if(AdventurePOs[i][xORy-1].contains(sAdventurers[j].GetColor()))
				   	 				{
			   						sAdventurers[j].MoveNorth();
				   	 				}
			   	 				}
			   	 				
			   	 			}
			   	 		}
			   	 		
			   	 	for(int j = 0; j <4; j++)
   	 				{
	   	 				if(AdventurePOs[0][xORy-1].equals("0000"))//Warpes the player at the bottom i.e y = max
		   				{
		   					break;
		   				}
		   				else
		   				{
		   					if(AdventurePOs[0][xORy-1].contains(sAdventurers[j].GetColor()))
		   					{
		   						sAdventurers[j].setY(BoardHeight-1);
		   						break;
		   					}
		   				}
   	 				}
   		 break;
   	 }
    }
	 else if (Cardinol.equals("w")|| Cardinol.equals("e"))
	 {
		   	 switch(Cardinol)
		   	 {
		   	 case "w":
				   		for (int x = 0; x < BoardWidth-1; x++)//slides
				   		{
				   			for (int j = 0; j < 4; j ++ )
				   			{
					   			if(AdventurePOs[xORy-1][x].equals("0000"))
					   			{
					   				break;
					   			}
					   			else
					   			{
					   				if(AdventurePOs[xORy-1][x].contains(sAdventurers[j].GetColor()))
				   					{
				   						sAdventurers[j].MoveEast();
				   						
				   					}
					   			}
				   			}
				   		}
				   		for (int j = 0; j <4; j++)
				   		{
				   			if(AdventurePOs[xORy-1][BoardWidth-1].equals("0000"))
			   				{
			   					break;
			   				}
			   				else
			   				{
			   					if(AdventurePOs[xORy-1][BoardWidth-1].contains(sAdventurers[j].GetColor()))
			   					{
			   						sAdventurers[j].setX(0);
			   						break;
			   					}
			   				}
				   		}
		   		 break;
		   	 case "e":
					   		for(int x = BoardWidth-1; x > 0; x --)
				   	 		{
						   	 			for(int j = 0; j <4; j++)
						   	 			{
						   	 				if(AdventurePOs[xORy-1][x].equals("0000"))
						   	 				{
						   	 				break;
						   	 				}
						   	 				else 
						   	 				{
							   	 				if(AdventurePOs[xORy-1][x].contains(sAdventurers[j].GetColor()))
							   	 				{
						   						sAdventurers[j].MoveWest();
							   	 				}
						   	 				}
						   	 				
						   	 			}
						   	 		}
						   	 		
						   	 	for(int j = 0; j <4; j++)
									{
							 			if(AdventurePOs[xORy-1][0].equals("0000"))//Warpes the player at the bottom i.e y = max
						   				{
						   					break;
						   				}
						   				else
						   				{
						   					if(AdventurePOs[xORy-1][0].contains(sAdventurers[j].GetColor()))
						   					{
						   						sAdventurers[j].setX(BoardWidth-1);
						   						break;
						   					}
						   				}
									}
		   		 break;
		   	 }
	 }
}
/**
 * When the adventure position of an adventurer changes this method updates the board string. 
 * @param nAdventurers - An Adventurer array of size 4.
 */
public void MoveAdventurers(Adventurer[] nAdventurers)
{
	
	AdventurePOs = new String[BoardHeight][BoardWidth];
	Tile [][] relicTiles = Gboard.getTileObects();
	
	Adventurers[0] = nAdventurers[0];

	Adventurers[1] =nAdventurers[1];
	
	Adventurers[2] =nAdventurers[2];
	
	Adventurers[3] = nAdventurers[3];
	
	//This will be in a function called check if adventurer moved on relic
	
	//end of function
	MakeGrid();

		Gboard.initiateAdventurers(AdventurePOs);
}

/**
 * If a point is rewarded the score of the adventurer is updated and the next relic if there is one should be set active. This is what this methods does.
 * @param nAdventurers
 * @return
 */
public Adventurer[] RewardPoints(Adventurer[] nAdventurers)
{
	
	AdventurePOs = new String[BoardHeight][BoardWidth];
	Tile [][] relicTiles = Gboard.getTileObects();
	
	Adventurers[0] = nAdventurers[0];

	Adventurers[1] =nAdventurers[1];
	
	Adventurers[2] =nAdventurers[2];
	
	Adventurers[3] = nAdventurers[3];
	
	//This will be in a function called check if adventurer moved on relic
	for(int y = 0; y < BoardHeight; y ++)
	{
		for (int x = 0; x < BoardWidth; x ++)
		{
			if(relicTiles[y][x].HASRELIC() )
			{
				if(relicTiles[y][x].getRelic().IsActive())
				{
					for(int i = 0; i < 4; i ++)
					{
						if(Adventurers[i].GetX() == relicTiles[y][x].getRelic().getX() && Adventurers[i].GetY() == relicTiles[y][x].getRelic().getY() && Adventurers[i].GetColor().toLowerCase().equals(relicTiles[y][x].getRelic().getColor()))
						{
							 relicTiles[y][x].getRelic().SetActive(false);
						Adventurers[i].RewardPoint();	
						}
					}
				}
			}
		}
	}
	Gboard.setTilesForRelics(relicTiles);
	//end of function

		return Adventurers;
}
//ignore this
public Adventurer[] SetMaxRelics(Adventurer[] nAdventurers)
{
	
	AdventurePOs = new String[BoardHeight][BoardWidth];
	Tile [][] relicTiles = Gboard.getTileObects();
	
	Adventurers[0] = nAdventurers[0];
	Adventurers[0].SetMaxRelics(0);
	Adventurers[1] =nAdventurers[1];
	Adventurers[1].SetMaxRelics(0);
	Adventurers[2] =nAdventurers[2];
	Adventurers[2].SetMaxRelics(0);
	Adventurers[3] = nAdventurers[3];
	Adventurers[3].SetMaxRelics(0);
	//This will be in a function called check if adventurer moved on relic
	for(int y = 0; y < BoardHeight; y ++)
	{
		for (int x = 0; x < BoardWidth; x ++)
		{
			if(relicTiles[y][x].HASRELIC() )
			{
						switch(relicTiles[y][x].getRelic().getColor())
						{
						case "g": 
							Adventurers[0].SetMaxRelics(Adventurers[0].getMaxRelics() +1);
						break;
						case "y": 
							Adventurers[1].SetMaxRelics(Adventurers[1].getMaxRelics() +1);
						break;
						case "r": 
							Adventurers[2].SetMaxRelics(Adventurers[2].getMaxRelics() +1);
						break;
						case "b": 
							Adventurers[3].SetMaxRelics(Adventurers[3].getMaxRelics() +1);
						break;
						}
			}
		}
	}
	
		return Adventurers;
}

/**
 * 
 * @return The current Adventure array of size 4.
 */
public Adventurer[] GetAdventurers()
{
	return Adventurers;
}

/**
 * Puts all the different elements of the board and adventurers together and prints the required output that will be printed on the console.
 */
public String toString()
{
String output = "";
//for(int i = 0 ; i < BoardHeight; i++)
//{
//	for(int j = 0 ; j < BoardWidth; j ++)
//	{
	//output = output + AdventurePOs[i][j] + " ";
//	}
//	output = output + "\n";
//}
output = output + "\n" + Gboard.toString() +"\n" +"┌───────┐\n" + FltTile + "\n└───────┘\n" ; 
return output;
}

}