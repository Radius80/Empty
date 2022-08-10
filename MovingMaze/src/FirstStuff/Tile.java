package FirstStuff;

public class Tile 
{
	private Sides NESW;
	private Relic relic;
	private boolean CanRotate;
	private String Fline;
	private String Sline;
	private String Lline;
	private int Ygrid;
	private int Xgrid;
	
	public Tile()
	{
		
	}
	public Tile(String Bcode, Boolean cn, int Yg, int Xg)
	{
		
		NESW = new Sides(Integer.parseInt(Bcode.substring(0, 1)),Integer.parseInt(Bcode.substring(1, 2)),Integer.parseInt(Bcode.substring(2, 3)),Integer.parseInt(Bcode.substring(3, 4)));
		relic = null;
		CanRotate = cn;
		Ygrid = Yg;
		Xgrid = Xg;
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
				TxtMode = firstLine + "\n"
						+ WestPart+ middle   + EastPart +"\n"
						+ThirdLine;
				Fline = firstLine;
				Sline= WestPart+ middle   + EastPart;
				Lline = ThirdLine;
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
	
}
