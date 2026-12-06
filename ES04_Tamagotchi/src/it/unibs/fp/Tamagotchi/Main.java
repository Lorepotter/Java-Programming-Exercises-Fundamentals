package it.unibs.fp.Tamagotchi;
import it.unibs.fp.mylib.InputDati;
import it.unibs.fp.mylib.EstrazioniCasuali;
import it.unibs.fp.mylib.MyMenu;

public class Main {

	private static final String RICHIESTA_NOME = "Inserisci il nome del tamagotchi che vuoi creare: ";

	private static final String msgCondizioniMorte = "Condizioni morte: affetto pari a 0 o sazietà pari a 0 o pari a 100";

	private static final String msgCondizioniTristezza = "Condizioni tristezza: affetto minore di 30 o sazietà minore di 30 o sazietà maggiore di 90";

	private static final String msgCondizioniFelicita = "Condizioni felicità: affetto maggiore di 80 e sazietà compresa tra 70 e 90.";

	private static final String msgStatoTamagotchi = "Cercare di avere un tamagotchi felice e non triste cercando di non farlo morire.";

	private static final String msgFelice = "Il tamagotchi è felice.";

	private static final String msgInfelice = "Il tamagotchi è triste.";

	private static final String msgMorto = "Il tamagotchi é morto, ci dispiace.";

	private static final int MAX_SODDISFAZIONE = 100;

	private static final int MAX_SAZIETA = 100;

	private final static String SALUTO = "Benvenuti nel mondo dei Tamagotchi";

	private final static String RICHIESTA_SAZIETA = "Inserisci il valore iniziale della sazieta' del tuo Tamagotchi:";
	private final static String RICHIESTA_AFFETTO = "Inserisci il valore iniziale della soddisfazione affettiva del tuo Tamagotchi:";

	private final static String SCEGLI_BISCOTTI = "Dai biscotti al Tamagotchi";
	private final static String SCEGLI_CAREZZE = "Dai carezze al Tamagotchi";
	
	private final static String TITOLO = "Scegli un'opzione";
	private final static String [] SCELTA_AZIONE = {
			SCEGLI_BISCOTTI,
			SCEGLI_CAREZZE
	};
	private final static int MAX_BISCOTTI = 20;
	private final static int MAX_CAREZZE = 20;

	public static void main(String[] args) {

		System.out.println(SALUTO);
		
		int scelta = 0;
		Tamagotchi tamagotchi = creaTamagotchi();
		System.out.println(msgStatoTamagotchi);
		System.out.println(msgCondizioniFelicita);
		System.out.println(msgCondizioniTristezza);
		System.out.println(msgCondizioniMorte);
		MyMenu menu = new MyMenu(TITOLO, SCELTA_AZIONE);
		System.out.println();
		do {
			scelta = menu.scegli();
			switch (scelta) {
			case 1:
				// aggiungi biscotti
				int numBiscotti = EstrazioniCasuali.estraiIntero(1, MAX_BISCOTTI);
				tamagotchi.daiBiscottii(numBiscotti);;
				break;
			case 2:
				// aggiungi carezze
				int numCarezze = EstrazioniCasuali.estraiIntero(1, MAX_CAREZZE);
				tamagotchi.aggiungiCarezze(numCarezze);
				break;
			default:
				break;
			}
			System.out.println(tamagotchi.toString());
			if(tamagotchi.isMorto()) {
				System.out.println(msgMorto);
				break;
			}
			if(tamagotchi.isFelice()) {
				System.out.println(msgFelice);
			}
			if(tamagotchi.isInfelice()) {
				System.out.println(msgInfelice);
			}
		} while (scelta != 0);

	}

	private static Tamagotchi creaTamagotchi() {
		String nome = InputDati.leggiStringaNonVuota(RICHIESTA_NOME);
		int soddisfazione = InputDati.leggiIntero(RICHIESTA_AFFETTO, 0, MAX_SODDISFAZIONE);
		int sazieta = InputDati.leggiIntero(RICHIESTA_SAZIETA, 0, MAX_SAZIETA);
		return new Tamagotchi(soddisfazione, sazieta, nome);
	}

}
