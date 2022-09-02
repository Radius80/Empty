package FirstStuff;
/**
 * This data type optimizes the coding of the 'Tile' concept
 * @author Darius
 *
 */
public class Tile 
{
	
	private Sides NESW;
	private Relic relic;
	private boolean HasRelic;
	private String Fline;
	private String Sline;
	private String Lline;
	private int Ygrid;
	private int Xgrid;
	private int hasAdventurer;
	private String Tcode;
	/**
	 * Initializes a empty tile  
	 */
	public Tile()
	{
		
	}
	/**
	 * Initializes a Tile object when the Tile Encoding and grid position of Tile is known
	 * @param Bcode - The Tile object code
	 * @param Yg - The Y position. Not Downward is positive
	 * @param Xg - The X position.
	 */
	public Tile(String Bcode, int Yg, int Xg)
	{
		Tcode = Bcode;
		NESW = new Sides(Integer.parseInt(Bcode.substring(0, 1)),Integer.parseInt(Bcode.substring(1, 2)),Integer.parseInt(Bcode.substring(2, 3)),Integer.parseInt(Bcode.substring(3, 4)));
		if(!Bcode.substring(4,6).equals("xx"))
		{
			HasRelic = true;
		}
		Ygrid = Yg;
		Xgrid = Xg;
		Fline = "";
		Sline = "";
		Lline = "";
	}
	/**
	 * Using the Tile code the Relic object of the tile is initialized.
	 * @param rYgrid - The Y position of the relic.
	 * @param rXgrid - The X position of the relic.
	 * @param BGFcode - The Tile object string code.
	 */
	public void SetRelic(int rYgrid, int rXgrid , String BGFcode)
	{
		relic = new Relic(BGFcode,rYgrid,rXgrid);
	}
	/**
	 * Using the Tile code the Relic object of the floating tile is initialized.
	 * @param FTcode - The Tile string code of the floating tile.
	 */
	public void setFloatingRelic(String FTcode)
	{
		relic = new Relic(FTcode);
	}
	/**
	 * The stage of relics that should be displayed is dependent to the score of the respective adventurer. This sets the relic stage of the floating tile if it has a relic
	 * @param sone - The first adventurers score
	 * @param stwo - The second adventurers score
	 * @param sthree - The third adventurers score
	 * @param sfour - The forth adventurers score
	 */
	public void SetFloatStage(int sone, int stwo, int sthree, int sfour)
	{
		
					switch(relic.getColor())
					{
					case "g":
						if(relic.getNumber() == sone +1)
						{
							relic.SetActive(true);
						}
					break;
					case "y":
						if(relic.getNumber() == stwo +1)
						{
							relic.SetActive(true);
						}
					break;
					case "r":
						if(relic.getNumber() == sthree +1)
						{
							relic.SetActive(true);
						}
					break;
					case "b":
						if(relic.getNumber() == sfour +1)
						{
							relic.SetActive(true);
						}
					break;
					}
				
	}
	/**
	 * Indicates weather a Tile contains a relic or not.
	 * @return True if it contains a relic, False if it does not contain a relic.
	 */
	public boolean HASRELIC()
	{
		return HasRelic;
	}
	/**
	 * Provides the relic object of the tile in regard.
	 * @return The Relic object of the tile in regard.
	 */
	public Relic getRelic()
	{
		return relic;
	}
	/**
	 * Returns the text lines of the tile in text mode
	 */
	public String toString()
	{
		
		String TxtMode= "";
		String firstLine = "";
		String SecondLine = "";
		String WestPart = "";
		String EastPart = "";
		String ThirdLine = "";
		String middle = "";
		String outerBox = "";
		if(NESW.getN() == 1)
		{
		firstLine = 	"|   ║   |";
		
		//SecondLine
		}
		else
			{
			firstLine = "|       |";
			}
		if(NESW.getE() == 1)
		{
		EastPart = 		"═══|";
		}
		else
			{
			EastPart = 	"   |";
			}
		
		if(NESW.getS() == 1)
		{
		ThirdLine = 	"|   ║   |";
		//SecondLine
		}
		else
			{
			ThirdLine = "|       |";
			}
		if(NESW.getW() == 1)
		{
			WestPart = 	"|═══";
		}
		else
			{
			WestPart = 	"|   ";
			}
		outerBox = firstLine + "\n"
					+ WestPart+ " "   + EastPart +"\n"
					+ThirdLine;
		String NorelicM = "";
		switch(outerBox)
		{
		case 	"|       |\n"
			+ 	"|═══ ═══|\n"
			+ 	"|       |": middle = "═";
							NorelicM = "═";
		break;
		case 	"|   ║   |\n"
			+ 	"|═══ ═══|\n"
			+ 	"|       |": middle = "╩";
						NorelicM = "╩";
			break;
		case 		"|   ║   |\n"
				+ 	"|═══ ═══|\n"
				+ 	"|   ║   |": middle = "╬";
						NorelicM =  "╬";
		break;
		case 	"|       |\n"
		+ 		"|═══ ═══|\n"
		+ 		"|   ║   |": middle = "╦";
						NorelicM = "╦";
		break;
		case 	"|   ║   |\n"
		+ 		"|    ═══|\n"
		+ 		"|   ║   |": middle = "╠";
					NorelicM = "╠";
		break;
		case 	"|   ║   |\n"
		+ 		"|═══    |\n"
		+ 		"|   ║   |": middle = "╣";
					NorelicM =  "╣";
		break;
		case 	"|   ║   |\n"
		+ 		"|       |\n"
		+ 		"|   ║   |": middle = "║";
					NorelicM = "║";
		break;
		case 		"|   ║   |\n"
				+ 	"|    ═══|\n"
				+ 	"|       |": middle = "╚";
					NorelicM =  "╚";
		break;
		case 	"|       |\n"
		+ 		"|    ═══|\n"
		+ 		"|   ║   |": middle = "╔";
					NorelicM =  "╔";
		break;
		case 		"|       |\n"
				+ 	"|═══    |\n"
				+ 	"|   ║   |": middle = "╗";
					NorelicM = "╗";
		break;
		case 	"|   ║   |\n"
		+ 		"|═══    |\n"
		+ 		"|       |": middle = "╝";
					NorelicM = "╝";
		break;
		}
		if(HasRelic )
		{
			if(relic.IsActive())
			{
				middle = relic.getColor();
			}
			else
			{
				middle = NorelicM;
			}
			
		}
				if(!Fline.contains("G") &&! Fline.contains("Y") &&! Lline.contains("R") &&! Lline.contains("B"))
				{
					Fline = firstLine;
					Sline= WestPart+ middle   + EastPart;
					Lline = ThirdLine;
				}
				else
				{
					Fline = Fline;
				}
				
				TxtMode = Fline + "\n"
						+ WestPart+ middle   + EastPart +"\n"
						+Lline;
	return TxtMode ;	
	}
	
	/**
	 * 
	 * @return The first line of the text mode output.
	 */
	public String GetFIRSTLine()
	{
		return Fline;
	}
	/**
	 * 
	 * @return The second line of the text mode output.
	 */
	public String GetSECONDline()
	{
		return Sline;
	}
	/**
	 * 
	 * @return The last line of the text mode output.
	 */
	public String GetLline()
	{
		return Lline;
	}
	/**
	 * Sets the first line of the text mode output.
	 * @param fl - The value the first line should be set to.
	 */
	public void SetFirstLine(String fl)
	{
		Fline = fl;
	}
	/**
	 * Sets the second line of the text mode output.
	 * @param Sl -The value the second line should be set to.
	 */
	public void SetSecondLine(String Sl)
	{
		Sline = Sl;
	}
	/**
	 * Sets the last line of the text mode output.
	 * @param ll- The value of the last line should be set to.
	 */
	public void SetThirdLine(String ll)
	{
		Lline = ll;
	}
	/**
	 * 
	 * @return The tile Object string code.
	 */
	public String GetTcode()
	{
	return Tcode;	
	}
	/**
	 * 
	 * @return The sides object of the tile object in regard.
	 */
	public Sides getSides()
	{
		return NESW;
	}
	/**
	 * Sets the tile Sides of object in regard. 
	 * @param SNESW - The Sides object the objects Sides object should be equal to.
	 */
	public void SetSides(Sides SNESW)
	{
		NESW = SNESW;
	}
	/**
	 * Uses a boolean array to set the Sides object of the Tile object in regard.
	 * @param b - A boolean array of size 4 where each index corresponds to a side instance variable North, East, South and West respectively.
	 */
	public void SetBSides(boolean[] b)
	{
		NESW.SetE(0);
		NESW.SetN(0);
		NESW.SetS(0);
		NESW.SetW(0);
		
		if(b[0])
		{
			NESW.SetN(1);
		}
		if(b[1])
		{
			NESW.SetE(1);
		}
		if(b[2])
		{
			NESW.SetS(1);
		}
		if(b[3])
		{
			NESW.SetW(1);
		}
		Tcode = NESW.getN() + "" + NESW.getE() + "" + NESW.getS() + "" + NESW.getW() + "" +Tcode.substring(4,6);
	}
	/**
	 * Sets the Tile object string code of the Tile object in regard
	 * @param Tcode - The tile Object string code.
	 */
	public void setTcode(String Tcode)
	{
		this.Tcode = Tcode;
		NESW = new Sides(Integer.parseInt(Tcode.substring(0, 1)),Integer.parseInt(Tcode.substring(1, 2)),Integer.parseInt(Tcode.substring(2, 3)),Integer.parseInt(Tcode.substring(3, 4)));
		if(!Tcode.substring(4,6).equals("xx"))
		{
			HasRelic = true;
		setFloatingRelic(Tcode);
		}
		else
		{
			HasRelic = false;
			setFloatingRelic(Tcode);
		}
	}
}