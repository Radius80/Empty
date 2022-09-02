package FirstStuff;

public class Sides {
private	int 	NORTH, EAST, SOUTH, WEST;
/**
 *initializes The Sides object using integer values 1 is open 0 is closed.
 * 
 * @param n - North
 * @param e - East
 * @param s - South
 * @param w - West
 */
	 public Sides(int n , int e , int s , int w)
	 {
		 NORTH = n;
		 EAST = e;
		 SOUTH = s;
		 WEST = w;
	 }
	 /**
	  * initializes The Sides object using the Tile object string code.
	  * @param Tcode - The tile object string code.
	  */
	 public Sides(String Tcode)
	 {
		 NORTH = Integer.parseInt(Tcode.substring(0, 1));
		 EAST =  Integer.parseInt(Tcode.substring(1, 2));
		 SOUTH =  Integer.parseInt(Tcode.substring(2, 3));
		 WEST =  Integer.parseInt(Tcode.substring(3, 4));
	 }
	 /**
	  * Initializes an empty Sides object
	  */
	 public Sides()
	 {
		 
	 }
	 /**
	  * 
	  * @return 1 if North is Open 0 if North is closed.
	  */
	public int getN() 
	 {
		 return NORTH;
	 }
	/**
	 * 
	 * @return 1 if East is Open 0 if East is closed.
	 */
	 public int getE() 
	 {
		 return EAST;
	 }
	 /**
	  * 
	  * @return 1 if South is Open 0 if South is closed.
	  */
	 public int getS() 
	 {
		 return SOUTH;
	 }
	 /**
	  * 
	  * @return 1 if West is Open 0 if West is closed.
	  */
	 public int getW() 
	 {
		 return WEST;
	 }
	 
	 /**
	  *Sets the North to 1 if open or 0 if closed. 
	  * @param n - Cardinal indicator integer. 
	  */
	 public void SetN(int n)
	 {
		 NORTH = n;
	 }
	 /**
	  * Sets East to 1 if open or 0 if closed. 
	  * @param e - Cardinal indicator integer.
	  */
	 public void SetE(int e)
	 {
		 EAST = e;
	 }
	 /**
	  * Sets South to 1 if open or 0 if closed.
	  * @param s - Cardinal indicator integer.
	  */
	 public void SetS(int s)
	 {
		 SOUTH = s;
	 }
	 /**
	  * Sets West to 1 if open or 0 if closed.
	  * @param w - Cardinal indicator integer.
	  */
	 public void SetW(int w)
	 {
		 WEST = w;
	 }
	
}