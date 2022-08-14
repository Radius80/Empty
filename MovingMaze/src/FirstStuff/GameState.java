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
