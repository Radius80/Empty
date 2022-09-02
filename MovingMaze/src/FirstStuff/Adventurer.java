package FirstStuff;

public class Adventurer {
	private String color;
	private String colorFullname;
	private int Ygrid;
	private int Score;
	
	private int Xgrid;
	private int Xstart;
	private int Ystart;
	private int MaxRelics;
	
	public Adventurer(String c, int Y, int X)
	{
		color = c;
		 Ygrid = Y;
		 Xgrid = X;
		 switch (c)
		 {
		 case "G":
			 colorFullname = "Green";
			 break;
		 case "Y":
		 	colorFullname = "Yellow";
		 	break;
		 case "R":
			 	colorFullname = "Red";
			 	break;
		 case "B":
			 	colorFullname = "Blue";
			 	break;
		 }
		 Score = 0;
	}
	public void SetAdventurerStart(int sY, int sX )
	{
		Ystart = sY;
		Xstart = sX;
	}
	public int GetY()
	{
		return Ygrid;
	}
	
	public int GetX()
	{
		return Xgrid;
	}
	
	public void setX(int Xgrid)
	{
		this.Xgrid = Xgrid;
	}
	public void setY(int Ygrid)
	{
		this.Ygrid = Ygrid;
	}
	public String GetColor()
	{
		return color;
	}
	public String GetFullColorname()
	{
		return colorFullname;
	}
	public void MoveSouth()
	{
		Ygrid++;
	}
	
	public void MoveNorth()
	{
		Ygrid--;
	}
	
	public void MoveEast()
	{
		Xgrid++;
	}
	
	public void MoveWest()
	{
		Xgrid--;
	}
	public void RewardPoint()
	{
		Score++;
	}
	public int GetScore()
	{
		return Score;
	}
	
	public void SetMaxRelics(int smr)
	{
	MaxRelics = smr;	
	}
	public int getMaxRelics()
	{
		return MaxRelics;
	}
	public int getYstart()
	{
		return Ystart;
	}
	public int getXstart()
	{
		return Xstart;
	}
	public void initializeScore() 
	{
	Score = 0;	
		
	}
}