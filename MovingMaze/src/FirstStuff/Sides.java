package FirstStuff;

public class Sides {
private	int 	NORTH, EAST, SOUTH, WEST;
/**
 * 1 is open 0 is closed
 * @param n
 * @param e
 * @param s
 * @param w
 */
	 public Sides(int n , int e , int s , int w)
	 {
		 NORTH = n;
		 EAST = e;
		 SOUTH = s;
		 WEST = w;
	 }
	 public Sides()
	 {
		 
	 }
	 
	public int getN() 
	 {
		 return NORTH;
	 }
	 public int getE() 
	 {
		 return EAST;
	 }
	 public int getS() 
	 {
		 return SOUTH;
	 }
	 public int getW() 
	 {
		 return WEST;
	 }
	 
	 public void SetN(int n)
	 {
		 NORTH = n;
	 }
	 public void SetE(int e)
	 {
		 EAST = e;
	 }
	 public void SetS(int s)
	 {
		 SOUTH = s;
	 }
	 public void SetW(int w)
	 {
		 WEST = w;
	 }
}
