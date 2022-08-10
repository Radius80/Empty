//Darius Becker 22006710

package FirstStuff;
/**
 * In the game of Moving Maze, players must traverse an ever-changing maze and race other
players to collect ancient valuable relics. The aim of Moving Maze is to be the first player
to collect all their relics and make it back out.
The maze is a complete grid of tiles, and each has multiple entry points. These hall-
ways, bends, and junctions on the tiles chain them together to form the pathways of the
maze. One additional tile (called the floating tile) sits outside the maze. As part of a
player’s turn, they slide the floating tile into a row or column of the maze. This offsets the
entire line of tiles, connecting/disconnecting tiles’ entry points and destroying/creating
pathways in the process. The tile that gets pushed out becomes the new floating tile, and
the cycle continues.
 * @author 22006710
 *
 */
public class MovingMaze {
/**
 * 	 
 * @apiNote (2022/08/04 15:36): just getting a method working were it accepts a String of the input and prints the first map.
 * @implNote variables  Twidth - Tile width | Theight - Tile height | QuRelics - Quantity of relics
 * @implNote MSin - Maze String in()
 * @param args - Noting for now
 * 
 */
	public static void main(String[] args) {
	int Twidth = 0,Theight=0,QuRelics = 0;  
	
	
		String MazeString = "board1.txt";
			In MSin = new In(MazeString);
			String sizez = MSin.readLine();
			Twidth = Integer.parseInt(sizez.substring(0, 1));
			Theight = Integer.parseInt(sizez.substring(2));
			QuRelics = Integer.parseInt(MSin.readLine());
			System.out.print(Twidth + " " + Theight + " " + QuRelics);
			//Tile flTile = new Tile(MSin.readLine(),true);
			
		Tile[][] mmTiles = new Tile[Theight][Twidth];
		
		for(int y = 0; y <Theight; y ++)
		{
			for(int x = 0; x < Twidth; x ++)
			{
				
			}
		}
		//Tile flTile
	}

}
