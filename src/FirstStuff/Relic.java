package FirstStuff;

public class Relic {
	private int number;
	private int Ygrid;
	private int Xgrid;
	private String color;
	private boolean Active;
	public Relic (String Rcode , int Ygrid, int Xgrid)
	{
	
		if(!Rcode.substring(5,6).equals("x"))
		{
			number = Integer.parseInt(Rcode.substring(5,6));
		}
		else
		{
			number = 0;
		}
		color = Rcode.substring(4, 5);
		this.Ygrid = Ygrid;
		this.Xgrid = Xgrid;
		Active = false;
	}
	public Relic(String Rcode)
	{
		if(!Rcode.substring(5,6).equals("x"))
		{
			number = Integer.parseInt(Rcode.substring(5,6));
		}
		else
		{
			number = 0;
		}
		color = Rcode.substring(4, 5);
		
	}
	public String getGridcode()
	{
	return "" + color  + number;	
	}
	
	public void SetActive(boolean Active)
	{
		this.Active = Active;
	}
	public void SetY(int Ygrid)
	{
		this.Ygrid = Ygrid;
	}
	
	public void SetX(int Xgrid)
	{
		this.Xgrid = Xgrid;
	}
	
	public int getY()
	{
		int EmutableY = 0;
		EmutableY = Ygrid;
		return EmutableY;
	}
	public int getX()
	{
		int EmutableX = 0;
		EmutableX = Xgrid;
		return EmutableX;
	}
	public String getColor()
	{
		return color;
	}
	public boolean IsActive()
	{
		return Active;
	}
	public int getNumber()
	{
		return number;
	}
	
}
