package FirstStuff;

public class Adventurer {
	private String color;
	private String colorFullname;
	private int Ygrid;
	private int Score;
	
	private int Xgrid;
	
	public Adventurer(String c, int Y, int X)
	{
		color = c;
		 Ygrid = Y;
		 Xgrid = X;
		 switch (c)
		 {
		 case "G":
			 colorFullname = "[Green]";
			 break;
		 case "Y":
		 	colorFullname = "[Yellow]";
		 	break;
		 case "R":
			 	colorFullname = "[Red]";
			 	break;
		 case "B":
			 	colorFullname = "[Blue]";
			 	break;
		 }
		 Score = 0;
	}
	
	public int GetY()
	{
		return Ygrid;
	}
	
	public int GetX()
	{
		return Xgrid;
	}
	
	public String GetColor()
	{
		return color;
	}
	public String GetFullColorname()
	{
		return colorFullname;
	}
	
	public void RewardPoints()
	{
		
	}
	public int GetScore()
	{
		return Score;
	}
}
