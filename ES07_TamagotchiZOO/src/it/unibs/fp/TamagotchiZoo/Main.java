package it.unibs.fp.TamagotchiZoo;
import it.unibs.fp.mylib.InputDati;



import it.unibs.fp.mylib.EstrazioniCasuali;
import it.unibs.fp.mylib.MyMenu;

public class Main {
	private static final String msgTuttiTamagotchiMorti = "Tutti i tamagotchi creati sono morti, ci dispiace.";
	private static final int maxNumeroTamagotchiCreabili = 50;
	private static final int minNumeroTamagotchiCreabili = 1;
	private static final String msgNumeroTamagotchiCreare = "Inserisci il numero di tamagotchi da creare: ";
	private static final String msgCondizioniFelicitaTriste = "condizioni felicità tamagotchi triste:questo tamagotchi non è mai felice.";
	private static final String msgCondizioniTristezzaTriste = "condizioni tristezza tamagotchi triste: questo tamagotchi è sempre triste.";
	private static final String msgCondizioniMorteTriste = "Condizioni morte tamagotchi triste: sazietà pari a 0 o pari a 100.";
	private static final String msgCondizioniFelicitaGordo = "Condizioni felicità tamagotchi gordo: sazietà maggiore o uguale a 30.";
	private static final String msgCondizioniTristezzaGordo = "Condizioni tristezza tamagotchi gordo: sazietà minore di 30.";
	private static final String msgCondizioniMorteGordo = "Condizioni morte tamagotchi gordo: sazietà pari a 0.";
	static final String msgCondizioniMorteClassico = "Condizioni morte tamagotchi classico: affetto pari a 0 o sazietà pari a 0 o pari a 100.";
	private static final String msgCondizioniTristezzaClassico = "Condizioni tristezza tamagotchi classico: affetto minore di 30 o sazietà minore di 30 o sazietà maggiore di 90.";
	private static final String msgCondizioniFelicitaClassico = "Condizioni felicità tamagotchi classico: affetto maggiore o uguale di 80 e sazietà maggiore o uguale di 70 e minore o uguale di  90.";
	private static final String msgSpecie = "Esistono tre specie di tamagotchi: classico; triste, gordo. Ognuno ha diverse condizioni di felicità, tristezza E morte.";
	private static final String msgStatoTamagotchi = "Cercare di avere un tamagotchi felice e non triste cercando di non farlo morire.";
	private final static String SALUTO = "Benvenuti nel mondo dei Tamagotchi";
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
		TamagotchiZoo listaTama = new TamagotchiZoo(0, 0, "0");
		int scelta = 0;
		creazioneTamagotchiZoo (listaTama);;
		System.out.println(msgStatoTamagotchi);
		System.out.println(msgSpecie);
		System.out.println(msgCondizioniFelicitaClassico);
		System.out.println(msgCondizioniTristezzaClassico);
		System.out.println(msgCondizioniMorteClassico);
		System.out.println(msgCondizioniFelicitaTriste);
		System.out.println(msgCondizioniTristezzaTriste);
		System.out.println(msgCondizioniMorteTriste);
		System.out.println(msgCondizioniFelicitaGordo);
		System.out.println(msgCondizioniTristezzaGordo);
		System.out.println(msgCondizioniMorteGordo);
		MyMenu menu = new MyMenu(TITOLO, SCELTA_AZIONE);
		System.out.println();
		do {
			scelta = menu.scegli();
			switch (scelta) {
			case 1:
				// aggiungi biscotti
				int numBiscotti = EstrazioniCasuali.estraiIntero(1, MAX_BISCOTTI);
				listaTama.daiBiscottiSingoliTamagotchi(numBiscotti);;
				break;
			case 2:
				// aggiungi carezze
				int numCarezze = EstrazioniCasuali.estraiIntero(1, MAX_CAREZZE);
				listaTama.aggiungiCarezzeSingoliTamagotchi(numCarezze);
				break;
			default:
				break;
			}
			listaTama.visualizzaValoriInterniTamagotchi();
			listaTama.visualizzaStatoSingoloTamagotchi();
			listaTama.eliminazioneSingoliTamagotchiMorti();
			if(listaTama.tuttiTamagotchiMorti() == true) {
				System.out.println(msgTuttiTamagotchiMorti);
				break;
			}				
		} while (scelta != 0);

	}

	private static void creazioneTamagotchiZoo (TamagotchiZoo lista) {
		int numeroTamagotchiCreare = InputDati.leggiIntero(msgNumeroTamagotchiCreare, minNumeroTamagotchiCreabili, maxNumeroTamagotchiCreabili);
		for(int i = 1; i <= numeroTamagotchiCreare; i++) {
			int sceltaSpecie = EstrazioniCasuali.estraiIntero(1, 3);
			lista.creazioneTamagotchiZoo(sceltaSpecie);;
		}
	}
}

	


