package FirstStuff;

public class GameState {
private Board Gboard;
private Tile FltTile;
private Adventurer Adventurers[];
private int BoardHeight;
private int BoardWidth;
private int [] Stages;
private String AdventurePOs[][];
private String RelicPOs[][];


public GameState(Board Gboard, Tile FltTile, int BoardHeight, int BoardWidth)
	{
	this.Gboard = Gboard;
	this.FltTile= FltTile;
	this.BoardHeight = BoardHeight;
	this.BoardWidth = BoardWidth;
	AdventurePOs = new String[BoardHeight][BoardWidth];
	}
public GameState() {
	// TODO Auto-generated constructor stub
}
public void StartAllAdventurers(Adventurer[] Adfour)
{
	
	Adfour[0] = new Adventurer("G",0,0);
	Adfour[1] = new Adventurer("Y", 0, BoardWidth-1);
	Adfour[2] = new Adventurer("R", BoardHeight-1, 0);
	Adfour[3] = new Adventurer("B", BoardHeight-1, BoardWidth-1);
	
}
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

public void EnterTheAdventurersAndRelics()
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
			   				if(AdventurePOs[i][xORy-1].contains("0"))
			   				{
			   					break;
			   				}
			   				else
			   				{
			   					if(sAdventurers[j].GetColor().equals(AdventurePOs[i][xORy-1]))
			   					{
			   						sAdventurers[j].MoveSouth();
			   						
			   					}
			   				}
			   			}
			   		}
			   		for (int j = 0; j < 4; j ++ ) // Warpes the player on Top remember top is where y = 0
		   			{
		   				if(AdventurePOs[BoardHeight-1][xORy-1].contains("0"))
		   				{
		   					break;
		   				}
		   				else
		   				{
		   					if(sAdventurers[j].GetColor().equals(AdventurePOs[BoardHeight-1][xORy-1]))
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
			   	 				if(AdventurePOs[i][xORy-1].contains("0"))
			   	 				{
			   	 				break;
			   	 				}
			   	 				else 
			   	 				{
				   	 				if(sAdventurers[j].GetColor().equals(AdventurePOs[i][xORy-1]))
				   	 				{
			   						sAdventurers[j].MoveNorth();
				   	 				}
			   	 				}
			   	 				
			   	 			}
			   	 		}
			   	 		
			   	 	for(int j = 0; j <4; j++)
   	 				{
	   	 				if(AdventurePOs[0][xORy-1].contains("0"))//Warpes the player at the bottom i.e y = max
		   				{
		   					break;
		   				}
		   				else
		   				{
		   					if(sAdventurers[j].GetColor().equals(AdventurePOs[0][xORy-1]))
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
					   			if(AdventurePOs[xORy-1][x].contains("0"))
					   			{
					   				break;
					   			}
					   			else
					   			{
					   				if(sAdventurers[j].GetColor().equals(AdventurePOs[xORy-1][x]))
				   					{
				   						sAdventurers[j].MoveEast();
				   						
				   					}
					   			}
				   			}
				   		}
				   		for (int j = 0; j <4; j++)
				   		{
				   			if(AdventurePOs[xORy-1][BoardWidth-1].contains("0"))
			   				{
			   					break;
			   				}
			   				else
			   				{
			   					if(sAdventurers[j].GetColor().equals(AdventurePOs[xORy-1][BoardWidth-1]))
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
						   	 				if(AdventurePOs[xORy-1][x].contains("0"))
						   	 				{
						   	 				break;
						   	 				}
						   	 				else 
						   	 				{
							   	 				if(sAdventurers[j].GetColor().equals(AdventurePOs[xORy-1][x]))
							   	 				{
						   						sAdventurers[j].MoveWest();
							   	 				}
						   	 				}
						   	 				
						   	 			}
						   	 		}
						   	 		
						   	 	for(int j = 0; j <4; j++)
									{
							 			if(AdventurePOs[xORy-1][0].contains("0"))//Warpes the player at the bottom i.e y = max
						   				{
						   					break;
						   				}
						   				else
						   				{
						   					if(sAdventurers[j].GetColor().equals(AdventurePOs[xORy-1][0]))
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

public void MoveAdventurers(Adventurer[] nAdventurers)
{
	
	AdventurePOs = new String[BoardHeight][BoardWidth];
	
	//Adventurers[0].setY(nAdventurers[0].GetY());
	//Adventurers[0].setX(nAdventurers[0].GetX());
	Adventurers[0] = nAdventurers[0];
	//Adventurers[1].setY(nAdventurers[1].GetY());
	//Adventurers[1].setX(nAdventurers[1].GetX());
	Adventurers[1] =nAdventurers[1];
	//Adventurers[2].setY(nAdventurers[2].GetY());
	//Adventurers[2].setX(nAdventurers[2].GetX());
	Adventurers[2] =nAdventurers[2];
	//Adventurers[3].setY(nAdventurers[3].GetY());
	//Adventurers[3].setX(nAdventurers[3].GetX());
	Adventurers[3] = nAdventurers[3];
	

	MakeGrid();
	/*String output = "";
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
							
						gridPos =gridPos +   Adventurers[k].GetColor();	
						Acount ++;
						
						}
						else
						{
							gridPos= gridPos+  "0";
						}
					}
					//output = output + gridPos;
					
							AdventurePOs[i][j] =  gridPos;		
				}
			}
			
				//String doub = "";
					/*for (int k = 0; k < 4;k ++)
					{
						for (int c = 0; c < 4;c++)
						{
							if((Adventurers[k].GetY() == Adventurers[c].GetY()) &&(Adventurers[k].GetX() == Adventurers[c].GetX())&& c != k && !doub.contains(Adventurers[k].GetColor())&& !doub.contains(Adventurers[c].GetColor()))
							{
								doub = doub + Adventurers[k].GetColor() + "" + Adventurers[c].GetColor();
								System.out.println(doub);
								AdventurePOs[Adventurers[k].GetY()][Adventurers[k].GetX()] = AdventurePOs[Adventurers[k].GetY()][Adventurers[k].GetX()] + Adventurers[c].GetColor();
								
							}
						}
					}*/
					//output = output + gridPos;
					
					
				
				//output = output + "\n";
				
			
		Gboard.initiateAdventurers(AdventurePOs);
}

public Adventurer[] GetAdventurers()
{
	return Adventurers;
}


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