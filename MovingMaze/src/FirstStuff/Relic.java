package FirstStuff;
/**
 * Optimizes the concept of a relic when coding.
 * @author Darius
 *
 */
public class Relic {
	private int number;
	private int Ygrid;
	private int Xgrid;
	private String color;
	private boolean Active;
	/**
	 * Initializes the Relic object using the part of the tile encoding representing the relic and its position.
	 * @param Rcode - A two letter string the first the color of the relic and the second the order the relic should appear once the previous one was collected
	 * @param Ygrid - The vertical position of the relic.
	 * @param Xgrid - The horisontal position of the relic.
	 */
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
	/**
	 * Initializes the Relic object using only the tile encoding representing the relic.
	 * @param Rcode
	 */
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
	/**
	 * 
	 * @return Returns the two letter string the first the color of the relic and the second the order the relic should appear once the previous one was collected
	 */
	public String getGridcode()
	{
	return "" + color  + number;	
	}
	/**
	 * Uses a boolean value to set the relic active(true) or inactive(false).
	 * @param Active - True if the relic should be set active false if the relic should be set inactive.
	 */
	public void SetActive(boolean Active)
	{
		this.Active = Active;
	}
	/**
	 * Sets the vertical position of the relic.
	 * @param Ygrid - Y Cartesian position (note downwards is the positive direction).
	 */
	public void SetY(int Ygrid)
	{
		this.Ygrid = Ygrid;
	}
	/**
	 * Sets the horizontal position of the relic.
	 * @param Xgrid- X Cartesian position (note downwards is the positive direction).
	 */
	public void SetX(int Xgrid)
	{
		this.Xgrid = Xgrid;
	}
	/**
	 * 
	 * @return The vertical position of the relic.
	 */
	public int getY()
	{
		int EmutableY = 0;
		EmutableY = Ygrid;
		return EmutableY;
	}
	/**
	 * 
	 * @return  The horizontal position of the relic.
	 */
	public int getX()
	{
		int EmutableX = 0;
		EmutableX = Xgrid;
		return EmutableX;
	}
	/**
	 * 
	 * @return The first letter of the color of the relic.
	 */
	public String getColor()
	{
		return color;
	}
	/**
	 * 
	 * @return The state weather the relic is active or inactive. 
	 */
	public boolean IsActive()
	{
		return Active;
	}
	/**
	 * 
	 * @return The order number at which the relic should appear. 
	 */
	public int getNumber()
	{
		return number;
	}
	
}
