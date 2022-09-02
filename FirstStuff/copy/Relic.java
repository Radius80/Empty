package FirstStuff.copy;

public class Relic {
	private int number;
	private int Ygrid;
	private int Xgrid;
	private String color;
	
	public Relic (String Rcode , int Ygrid, int Xgrid)
	{
		
		if(!Rcode.substring(5,6).equals("x"))
		{
			number = Integer.parseInt(Rcode.substring(5,6));
		}
		
		color = Rcode.substring(4, 5);
		this.Ygrid = Ygrid;
		this.Xgrid = Xgrid;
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
}
