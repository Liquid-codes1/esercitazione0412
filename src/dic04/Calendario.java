package dic04;

public class Calendario 
{
	public String mese;
	public int giorno;
	public String materia;
		
	public void stampaGiorno()
	{
			
		if (giorno < 0 || giorno > 31)
		{
			System.out.println("Valore inserito incorretto");
		}
		else if (mese.equals("novembre") && giorno == 4)
		{
			System.out.println(giorno + " " + mese + ": Questo giorno gli studenti hanno seguito il modulo DASA");
		} else if (mese.equals("ottobre"))
		{
			System.out.println(giorno + " " + mese + ": Corso non ancora avviato");
			
		}
		else if (mese.equals("novembre") && giorno >= 5 && giorno <= 24)
		{
			System.out.println(giorno + " " + mese + ": Questo giorno gli studenti hanno seguito il modulo Web");
			
		} else if (mese.equals("novembre") && giorno >= 1 && giorno <=3)
		{
			System.out.println(giorno + " " + mese + ": Corso non ancora avviato");
			
		} else if (mese.equals("novembre") && giorno == 25)
		{
			System.out.println(giorno + " " + mese + ": Questo giorno gli studenti hanno seguito il modulo GitHub");
			
		} else if (mese.equals("novembre") && giorno >= 26 && giorno <= 30)
		{
			System.out.println(giorno + " " + mese + ": Questo giorno gli studenti hanno seguito il modulo Java");
			
		} else if (mese.equals("dicembre") && giorno >= 1 && giorno <= 23)
		{ if (giorno == 8) 
		{
			System.out.println(giorno + " " + mese + ": Giorno festivo");
		}	else
		{
			System.out.println(giorno + " " + mese + ": Questo giorno gli studenti hanno seguito il modulo Java");
		}	
			
		} else if (mese.equals("gennaio") && giorno == 7 || mese.equals("gennaio") && giorno == 8)
		{
			System.out.println(giorno + " " + mese + ": Questo giorno gli studenti hanno seguito il modulo Java");
			
		} else if (mese.equals("gennaio") && giorno >= 11 && giorno <= 25)
		{
			System.out.println(giorno + " " + mese + ": Questo giorno gli studenti hanno seguito il modulo Database");
			
		} else if (mese.equals("gennaio") && giorno >= 26 && giorno <= 27)
		{
			System.out.println(giorno + " " + mese + ": Questo giorno gli studenti hanno seguito il modulo JDBC");
			
		} else if (mese.equals("gennaio") && giorno >= 28 && giorno <= 31)
		{
			System.out.println(giorno + " " + mese + ": Questo giorno gli studenti hanno seguito il modulo AI");
			
		} else if (mese.equals("febbraio") && giorno == 1 ||mese.equals("febbraio") && giorno == 2)
		{
			System.out.println(giorno + " " + mese + ": Questo giorno gli studenti hanno seguito il modulo AI");
			
		} else if (mese.equals("febbraio") && giorno >= 3 && giorno <= 16)
		{
			System.out.println(giorno + " " + mese + ": Questo giorno gli studenti hanno seguito il modulo Spring");
			
		} else if (mese.equals("febbraio") && giorno >= 17 && giorno <= 26)
		{
			System.out.println(giorno + " " + mese + ": Questo giorno gli studenti hanno seguito il modulo Project Work");
		} else if (mese.equals("dicembre") && giorno >= 24 && giorno <= 31)
		{
			System.out.println(giorno + " " + mese + ": Giorno festivo");
		} else if (mese.equals("gennaio") && giorno >= 1 && giorno <= 6)
		{
			System.out.println(giorno + " " + mese + ": Giorno festivo");
		} else if (mese.equals("febbraio") && giorno == 27 || mese.equals("febbraio") && giorno == 28)
		{
			System.out.println(giorno + " " + mese + ": Corso Terminato");
		} else if (mese.equals("marzo") && giorno >= 1 && giorno <= 31)
		{
			System.out.println(giorno + " " + mese + ": Corso Terminato");
			
		} else if (mese.equals("novembre") && giorno > 30)
		{
			System.out.println("Valore inserito incorretto");
			
		} else if (mese.equals("febbraio") && giorno > 28)
		{
			System.out.println("Valore inserito incorretto");
			
			
			} else if (mese.equals("aprile") && giorno > 30)
			{
				System.out.println("Valore inserito incorretto");
				
			} else if (mese.equals("giugno") && giorno > 30)
			{
				System.out.println("Valore inserito incorretto");
			} else if (mese.equals("settembre") && giorno > 30)
			{
				System.out.println("Valore inserito incorretto");
				
				
		} else if (mese.equals("aprile") || mese.equals("maggio") || mese.equals("giugno") || mese.equals("luglio") || mese.equals("agosto") || mese.equals("settembre"))
		{
			System.out.println("Corso non presente");
	
		} else 
		{
			System.out.println("Valore inserito incorretto");
			return;
		}
	}
}
