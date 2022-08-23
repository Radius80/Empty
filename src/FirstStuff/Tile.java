package FirstStuff;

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
	public Tile()
	{
		
	}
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
	
	public void SetRelic(int rYgrid, int rXgrid , String BGFcode)
	{
		relic = new Relic(BGFcode,rYgrid,rXgrid);
	}
	public void setFloatingRelic(String FTcode)
	{
		relic = new Relic(FTcode);
	}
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
	public boolean HASRELIC()
	{
		return HasRelic;
	}
	public Relic getRelic()
	{
		return relic;
	}
	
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
		switch(outerBox)
		{
		case 	"|       |\n"
			+ 	"|═══ ═══|\n"
			+ 	"|       |": middle = "═";
		break;
		case 	"|   ║   |\n"
			+ 	"|═══ ═══|\n"
			+ 	"|       |": middle = "╩";
			break;
		case 		"|   ║   |\n"
				+ 	"|═══ ═══|\n"
				+ 	"|   ║   |": middle = "╬";
		break;
		case 	"|       |\n"
		+ 		"|═══ ═══|\n"
		+ 		"|   ║   |": middle = "╦";
		break;
		case 	"|   ║   |\n"
		+ 		"|    ═══|\n"
		+ 		"|   ║   |": middle = "╠";
		break;
		case 	"|   ║   |\n"
		+ 		"|═══    |\n"
		+ 		"|   ║   |": middle = "╣";
		break;
		case 	"|   ║   |\n"
		+ 		"|       |\n"
		+ 		"|   ║   |": middle = "║";
		break;
		case 		"|   ║   |\n"
				+ 	"|    ═══|\n"
				+ 	"|       |": middle = "╚";
		break;
		case 	"|       |\n"
		+ 		"|    ═══|\n"
		+ 		"|   ║   |": middle = "╔";
		break;
		case 		"|       |\n"
				+ 	"|═══    |\n"
				+ 	"|   ║   |": middle = "╗";
		break;
		case 	"|   ║   |\n"
		+ 		"|═══    |\n"
		+ 		"|       |": middle = "╝";
		break;
		}
		if(HasRelic )
		{
			if(relic.IsActive())
			{
				middle = relic.getColor();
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
	
	
	public String GetFIRSTLine()
	{
		return Fline;
	}
	
	public String GetSECONDline()
	{
		return Sline;
	}
	
	public String GetLline()
	{
		return Lline;
	}
	
	public void SetFirstLine(String fl)
	{
		Fline = fl;
	}
	
	public void SetSecondLine(String Sl)
	{
		Sline = Sl;
	}
	
	public void SetThirdLine(String ll)
	{
		Lline = ll;
	}
	public String GetTcode()
	{
	return Tcode;	
	}
	public Sides getSides()
	{
		return NESW;
	}
	public void SetSides(Sides SNESW)
	{
		NESW = SNESW;
	}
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
	public void setTcode(String Tcode)
	{
		this.Tcode = Tcode;
		NESW = new Sides(Integer.parseInt(Tcode.substring(0, 1)),Integer.parseInt(Tcode.substring(1, 2)),Integer.parseInt(Tcode.substring(2, 3)),Integer.parseInt(Tcode.substring(3, 4)));
		if(!Tcode.substring(4,6).equals("xx"))
		{
			HasRelic = true;
		setFloatingRelic(Tcode);
		}
	}
}