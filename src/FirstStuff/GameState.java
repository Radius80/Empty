package FirstStuff;

public class GameState {
private Board Gboard;
private Tile FltTile;
private Adventurer Adventurers[];
private int BoardHeight;
private int BoardWidth;
private String AdventurePOs[][];

public GameState(Board Gboard, Tile FltTile, int BoardHeight, int BoardWidth)
	{
	this.Gboard = Gboard;
	this.FltTile= FltTile;
	this.BoardHeight = BoardHeight;
	this.BoardWidth = BoardWidth;
	AdventurePOs = new String[BoardHeight][BoardWidth];
	}

public void EnterTheAdventurers()
{
	Adventurers = new Adventurer[4];
	Adventurers[0] = new Adventurer("G",0,0);
	Adventurers[1] = new Adventurer("Y", 0, BoardWidth-1);
	Adventurers[2] = new Adventurer("R", BoardHeight-1, 0);
	Adventurers[3] = new Adventurer("B", BoardHeight-1, BoardWidth-1);
	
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
					gridPos =   Adventurers[k].GetColor();	
					Acount ++;
					break;
					}
					else
					{
						gridPos=  "0";
					}
				}
				//output = output + gridPos;
				AdventurePOs[i][j] = gridPos;
			}
			//output = output + "\n";

		}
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
			   		for (int i = 0; i <BoardHeight-1; i ++)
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
			   		for (int j = 0; j < 4; j ++ )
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
		   					}
		   				}
		   			}
   		 break;
   	 	case "s":
   	 				for(int j = 0; j <4; j++)
   	 				{
   	 					
   	 				}
			   	 	for(int i = BoardHeight-1; i > 0; i --)
					 {
			   	 		
					 }
   		 break;
   	 }
    }
	 else if (Cardinol.equals("w")|| Cardinol.equals("e"))
	 {
		   	 switch(Cardinol)
		   	 {
		   	 case "w":
		   		
		   		 break;
		   	 case "e":
		   		 
		   		 break;
		   	 }
	 }
}

public void MoveAdventurers(Adventurer[] nAdventurers)
{
	
	AdventurePOs = new String[BoardHeight][BoardWidth];
	
	Adventurers[0].setY(nAdventurers[0].GetY());
	Adventurers[0].setX(nAdventurers[0].GetX());
	
	Adventurers[1].setY(nAdventurers[1].GetY());
	Adventurers[1].setX(nAdventurers[1].GetX());
	
	Adventurers[2].setY(nAdventurers[2].GetY());
	Adventurers[2].setX(nAdventurers[2].GetX());
	
	Adventurers[3].setY(nAdventurers[3].GetY());
	Adventurers[3].setX(nAdventurers[3].GetX());
	
	

	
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
					gridPos =   Adventurers[k].GetColor();	
					Acount ++;
					break;
					}
					else
					{
						gridPos=  "0";
					}
				}
				//output = output + gridPos;
				AdventurePOs[i][j] = gridPos;
			}
			//output = output + "\n";

		}
		Gboard.initiateAdventurers(AdventurePOs);
}
public Adventurer[] GetAdventurers()
{
	return Adventurers;
}
public String toString()
{
String output = "";
/*for(int i = 0 ; i < BoardHeight; i++)
{
	for(int j = 0 ; j < BoardWidth; j ++)
	{
	output = output + AdventurePOs[i][j];
	}
	output = output + "\n";
}*/
output = output + "\n" + Gboard.toString() +"\n" +"┌───────┐\n" + FltTile + "\n└───────┘\n" ; 
return output;
}

}