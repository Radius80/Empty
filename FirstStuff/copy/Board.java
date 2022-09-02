package FirstStuff.copy;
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
	private String [][] Gridpos;
	
	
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
		
			
		for(int i = 0 ; i < Blines.length; i ++)
		{
			output = output + Blines[i] + "\n";
		}
		return output;
	}
	/**
	 * Creates a 2D array of Tile objects
	 */
	public void CreateBoardMap()
	{
		//System.out.println(GBFcodes[0][0]);
			for(int y = 0 ; y < Bheight; y++)
			{
				for (int x = 0 ; x < Bwidth; x ++ )
				{
					//Tile currentTile = new Tile(GBFcodes[y][x],false);
					boolean hasrelic = false;
					Btiles[y][x] = new Tile(GBFcodes[y][x],hasrelic,y,x);
					Btiles[y][x].SetRelic(y, x, GBFcodes[y][x] );
					//System.out.println(currentTile);
				}
			}
			
			TextModeBoard();
			//Grid for relics will be make here
	}
	/**
	 * Creates a square grid array representing the positions of the relics.
	 * @param BoardTiles - The Tile array representing the tile objects
	 * @param RelicGrid - Input 2D array 
	 * @return A 2D array representing the position of the relics
	 */
	public String[][] CreateRelicGrid(Tile [][] BoardTiles, String[][] RelicGrid )
	{
		for(int y = 0 ; y < Bheight; y++)
		{
			for (int x = 0 ; x < Bwidth; x ++ )
			{
				
			}
		}
		
		return RelicGrid;
	}
	public void TextModeBoard()
	{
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
						gridboxlines[y] = gridboxlines[y] +	"───────�?";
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
	
	public void initiateAdventurers(String [][] gp)
	{
		
		Gridpos = gp;
		for(int i = 0 ; i < Bheight; i++)//Whipe board
		{
			for (int j = 0 ; j < Bwidth; j ++ )
			{
				String firstline = "";
				String LastLine = "";
				String FirstPart = "";
				String Lastpart = "";
				firstline = Btiles[i][j].GetFIRSTLine();
				FirstPart = firstline.substring(0,2);
				Lastpart = firstline.substring(3);
				firstline = FirstPart + " " + Lastpart;
			Btiles[i][j].SetFirstLine(firstline);
				firstline = Btiles[i][j].GetFIRSTLine();
				FirstPart = firstline.substring(0,6);
				Lastpart = firstline.substring(7);
				firstline = FirstPart + " " + Lastpart;
			Btiles[i][j].SetFirstLine(firstline);
				LastLine = Btiles[i][j].GetLline();
				FirstPart = LastLine.substring(0,2);
				Lastpart = LastLine.substring(3);
				LastLine = FirstPart + " " + Lastpart;
			Btiles[i][j].SetThirdLine(LastLine);
				LastLine = Btiles[i][j].GetLline();
				FirstPart = LastLine.substring(0,6);
				Lastpart = LastLine.substring(7);
				LastLine = FirstPart + " " + Lastpart;
				Btiles[i][j].SetThirdLine(LastLine);
			}
		}
		for(int y = 0 ; y < Bheight; y++)
		{
			for (int x = 0 ; x < Bwidth; x ++ )
			{
				String firstline = "";
				String LastLine = "";
				String FirstPart = "";
				String Lastpart = "";
				
				if(gp[y][x].contains("G"))
				{
					firstline = Btiles[y][x].GetFIRSTLine();
					FirstPart = firstline.substring(0,2);
					Lastpart = firstline.substring(3);
					firstline = FirstPart + "G" + Lastpart;
					Btiles[y][x].SetFirstLine(firstline);
				}
				if(gp[y][x].contains("Y"))
				{
					firstline = Btiles[y][x].GetFIRSTLine();
					 FirstPart = firstline.substring(0,6);
					 Lastpart = firstline.substring(7);
					firstline = FirstPart + "Y" + Lastpart;
					Btiles[y][x].SetFirstLine(firstline);	
				}
				if(gp[y][x].contains("R"))
				{
					LastLine = Btiles[y][x].GetLline();
					 FirstPart = LastLine.substring(0,2);
					 Lastpart = LastLine.substring(3);
					 LastLine = FirstPart + "R" + Lastpart;
					 Btiles[y][x].SetThirdLine(LastLine);	
				}
				if(gp[y][x].contains("B"))
				{
					LastLine = Btiles[y][x].GetLline();
					 FirstPart = LastLine.substring(0,6);
					 Lastpart = LastLine.substring(7);
					 LastLine = FirstPart + "B" + Lastpart;
					Btiles[y][x].SetThirdLine(LastLine);
				}
				
			}
		}
		TextModeBoard();
		
	}
	
}