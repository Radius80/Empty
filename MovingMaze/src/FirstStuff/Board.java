package FirstStuff;
/**
 * @implNote (Aug 6 12:10:) I still need to figure out how I'm going to work this. For now the goal is just to take the GBF strings and make just a grid around them
 * @author 22006710
 *
 */
public class Board {
	private Tile Btiles[][];
	private String[][] GBFcodes;
	private String[] Blines;
	private int Theight;
	private final int Bwidth;
	private final int Bheight;
	
	public Board(String[][] GBFcs, int Tw, int Th)
	{
	GBFcodes = GBFcs;
	Bwidth = Tw;
	Bheight = Th;
	Theight = (Th*3) + (Th -1) + 4;
	Btiles = new Tile[Th][Tw];
	Blines = new String[Theight];
	}
	
	public String toString()
	{
		String output = "";
		
			/*String gbl[] = MakegridLines();
			String gtl[] = GetTilelines();
			output = PrintOneTOWidth(Bwidth) + "\n";
			output = output  + " "+ gbl[0] + "\n";
			int y = 0;
			int gridcount = 1;
			
			for (int i = 0 ; i < gtl.length; i ++)
			{
				y = i / 3;
				String Y = " ";
				if (i == 1 || (i-1) % 3 == 0)
				{
					Y= "" +(y +1);
				}
				output = output + Y+ gtl[i] + Y +"\n";
				if ((i +1) % 3 == 0 && i < gtl.length -1)
				{
					output = output + " " + gbl[gridcount] + "\n";
					gridcount++;
				}
			}
			output = output  + " "+ gbl[Bheight];
			output = output + "\n" + PrintOneTOWidth(Bwidth);*/
		for(int i = 0 ; i < Blines.length; i ++)
		{
			output = output + Blines[i] + "\n";
		}
		return output;
	}
	
	public void CreateBoardMap()
	{
		//System.out.println(GBFcodes[0][0]);
			for(int y = 0 ; y < Bheight; y++)
			{
				for (int x = 0 ; x < Bwidth; x ++ )
				{
					//Tile currentTile = new Tile(GBFcodes[y][x],false);
					Btiles[y][x] = new Tile(GBFcodes[y][x],false);
					//System.out.println(currentTile);
				}
			}
			String gbl[] = MakegridLines();
			String gtl[] = GetTilelines();
			Blines[0] = PrintOneTOWidth(Bwidth) ;
			Blines[1]= " "+ gbl[0] ;
			int y = 0;
			int gridcount = 1;
			int bcount = 2;
			for (int i = 0 ; i < gtl.length; i ++)
			{
				y = i / 3;
				String Y = " ";
				if (i == 1 || (i-1) % 3 == 0)
				{
					Y= "" +(y +1);
				}
				Blines[bcount] =  Y+ gtl[i] + Y ;
				bcount++;
				if ((i +1) % 3 == 0 && i < gtl.length -1)
				{
					Blines[bcount] = " " + gbl[gridcount];
					bcount++;
					gridcount++;
				}
			}
			Blines[bcount] = " "+ gbl[Bheight];
			Blines[bcount + 1] =  PrintOneTOWidth(Bwidth);
	}
	public String[] GetTilelines()
	{
		String TilePrint[] = new String[Bheight*3];
			
			int y = 0;
			for(int i = 0 ; i < TilePrint.length; i=i+3)
			{
				y = i /3;
				TilePrint[i] = "";
				TilePrint[i+1] = "";
				TilePrint[i +2] = "";
				for (int j = 0; j < Bwidth; j++)
				{
					String PP = Btiles[y][j].toString();
					if(j < Bwidth -1)
					{
						TilePrint[i] = TilePrint[i] + Btiles[y][j].GetFIRSTLine().substring(0,8);
						TilePrint[i+1] = TilePrint[i +1] + Btiles[y][j].GetSECONDline().substring(0,8); 
						TilePrint[i + 2] =  TilePrint[i +2] + Btiles[y][j].GetLline().substring(0,8); 
					}
					else
					{
						TilePrint[i] = TilePrint[i] + Btiles[y][j].GetFIRSTLine();
						TilePrint[i+1] = TilePrint[i +1] + Btiles[y][j].GetSECONDline(); 
						TilePrint[i + 2] =  TilePrint[i +2] + Btiles[y][j].GetLline(); 
					}
				
				}
				TilePrint[i] = TilePrint[i];
				TilePrint[i + 1] = TilePrint[i + 1];
				TilePrint[i + 2] = TilePrint[i + 2];
			}
			
		return TilePrint;

	}
	
	/**
	 * Outputs out the numbers to the width of the board
	 * @param width max value that should be printed
	 * @return
	 */
	public String PrintOneTOWidth(int width)
	{
		String Output = "     ";
			for (int i  = 1 ; i <= width; i ++)
			{
				Output = Output + i + "       ";
			}
		Output = Output + "     ";
		
		return Output;
	}
	/**
	 * Effectively this function makes the box within which the tiles will be displayed
	 * @return A string array containing what the box lines should look like.
	 */
	public String[] MakegridLines()
	{
		int Gheight = Bheight + 1;
		int GWidth = Bwidth + 1;	
		String gridboxlines[] = new String[Gheight];
		
		int i = 0;
		for(int y = 0 ; y < Gheight; y++)
		{
			i = 0;
			while(i < Bwidth)
			{
				if(y == 0 )
				{
					if(i == 0)
					{
					gridboxlines[y] = 	"┌───────┬";
					}
					else if (i == Bwidth-1)
						{
						gridboxlines[y] = gridboxlines[y] +	"───────┐";
						}
						else
							{
							gridboxlines[y] = gridboxlines[y] +	"───────┬";
							}
				}
				else
					if(y == Gheight-1)
					{
						if(i == 0)
						{
						gridboxlines[y] = 	"└───────┴";
						}
						else if (i == Bwidth-1)
							{
							gridboxlines[y] = gridboxlines[y] +	"───────┘";
							}
							else
								{
								gridboxlines[y] = gridboxlines[y] +	"───────┴";
								}
					}
					else
					{	
						if(i == 0)
						{
						gridboxlines[y] = 	"├───────┼";
						}
						else if (i == Bwidth-1)
							{
							gridboxlines[y] = gridboxlines[y] +	"───────┤";
							}
							else
								{
								gridboxlines[y] = gridboxlines[y] +	"───────┼";
								}
					}
				i++;		
			}
			//output = output + gridboxlines[y] + "\n";
			
		}
		return gridboxlines;
	}
}
