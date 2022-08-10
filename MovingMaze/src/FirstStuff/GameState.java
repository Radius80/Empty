package FirstStuff;

public class GameState {
private Board Gboard;
private Tile FltTile;
private Adventurer Adventurers[];
private int BoardHeight;
private int BoardWidth;

public GameState(Board Gboard, Tile FltTile, int BoardHeight, int BoardWidth)
	{
	this.Gboard = Gboard;
	this.FltTile= FltTile;
	this.BoardHeight = BoardHeight;
	this.BoardWidth = BoardWidth;
	}

public void EnterTheAdventurers()
{
	Adventurers = new Adventurer[4];
	Adventurers[0] = new Adventurer("G",0,0);
	Adventurers[1] = new Adventurer("Y", 0, BoardWidth);
	Adventurers[2] = new Adventurer("R", BoardHeight, 0);
	Adventurers[3] = new Adventurer("B", BoardHeight, BoardWidth);
}

}
