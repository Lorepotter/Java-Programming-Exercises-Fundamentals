package it.unibs.fp.Libretto;


import it.unibs.fp.mylib.InputDati;
import it.unibs.fp.mylib.MyMenu;
public class Main {
	private static final double EPSILON = 0.00001;
	private static final double ZERO = 0.00;
	private static final String msgOperazioneNonRiuscita = "Attenzione: impossibile eseguire l'operazione richiesta perchè il libretto è vuoto. Aggiungere almeno un esame al libretto e poi riprovare.";
	private static final String msgFormatoMediaLibrettoNonVuoto = "La media ponderata è: %.2f";
	private static final String msgMediaLibrettoVuoto = "Attenzione: il libretto è vuoto e non contiene esami per cui la media ponderata vale 0,00.";
	private static final String msgVotoEsamiRimossi = "Inserisci il voto utilizzato per eliminare tutti gli esami con voto minore ad esso: ";
	private static final String msgVotoEsamiSuperati = "Inserire voto per visualizzare esami superiore al voto scelto: ";
	private static final String msgEliminareEsame = "Inserisci la materia dell'esame da eliminare: ";
	private static final String msgEsameNonSuperato = "Esame non presente nel Libretto ed non è stato superato";
	private static final String msgEsameSuperato = "Esame presente nel Libretto ed è stato superato";
	private static final String msgEsameCercare = "Inserisci la materia dell'esame da cercare: ";
	private static final int valMinVoto = 18;
	private static final int valMaxVoto = 30;
	private static final String msgVoto = "Inserisci il voto dell'esame: ";
	private static final String msgCfu = "Inserisci il valore dei cfu dell'esame: ";
	private static final String msgMateria = "Inserisci la materia dell'esame: ";
	public static final String TITOLO_MENU = "Gestione Libretto Esami:";
	public static final String[] OPZIONI_MENU = {
			"Visualizzare tutti gli esami presenti nel Libretto",
			"Aggiungi un esame al Libretto",
			"Calcola media ponderata degli esami nel Libretto",
			"Cercare un esame presente nel Libretto",
			"Eliminare un esame dal Libretto",
			"Visualizzare tutti gli esami superati nel libretto con voto superiore a quello scelto",
			"Eliminare dal Libretto tutti gli esami con voto inferiore a un voto scelto"
	};
	public static void main(String[] args) {
		Libretto libretto = new Libretto();
		MyMenu menu = new MyMenu(TITOLO_MENU, OPZIONI_MENU);
		int scelta = menu.scegli();
		while(scelta != 0) {
			switch(scelta) {
					case 1: {
						//visualizzare esami nel libretto
						libretto.visualizzaEsami();
						break;
					}
					case 2: {
						///aggiungi esame
						Esame daInserire = creaEsame();
						libretto.aggiungiEsame(daInserire);;
						break;
					}
					case 3: {
						//visualizza media
						stampaMedia(libretto);
						break;
					}
					case 4: {
						//cerca esame nel libretto
						cercaEsame(libretto);
						break;
					}
					case 5: {
						//eliminare esame dal livretto
						eliminareEsame(libretto);
						break;
					}
					case 6: {
						//visualizzare esami con voto superiore a voto passato
						elencoEsamiSuperatiPerVoto(libretto);
						break;
					}
					case 7: {
						//eliminare esami con voto inferiore a voto passato
						elencoEsamiRimuoverePerVoto(libretto);
						break;
					}
					default: {
						break;
					}
				}
			scelta = menu.scegli();
			}
	}
	private static void elencoEsamiRimuoverePerVoto(Libretto libretto) {
		if(libretto.isVuoto() == true) {
			System.out.println(msgOperazioneNonRiuscita);
		}
		else {
			int voto = InputDati.leggiIntero(msgVotoEsamiRimossi, valMinVoto, valMaxVoto);
			libretto.elencoEsamiRimuoverePerVoto(voto);
			libretto.visualizzaEsami();
		}
	}
	private static void elencoEsamiSuperatiPerVoto(Libretto libretto) {
	if(libretto.isVuoto() == true) {
		System.out.println(msgOperazioneNonRiuscita);
	}
	else {
			int voto = InputDati.leggiIntero(msgVotoEsamiSuperati, valMinVoto, valMaxVoto);
			libretto.elencoEsamiSuperatiPerVoto(voto);
	}
	}
	private static void eliminareEsame(Libretto libretto) {
		if(libretto.isVuoto() == true) {
			System.out.println(msgOperazioneNonRiuscita);
		}
		else {
			String daEliminare = InputDati.leggiStringaNonVuota(msgEliminareEsame);
			libretto.eliminaEsame(daEliminare);
			libretto.visualizzaEsami();
		}
	}
	private static void cercaEsame(Libretto libretto) {
		if(libretto.isVuoto() == true) {
			System.out.println(msgOperazioneNonRiuscita);
		}
		else {
			String esameDaCercare = InputDati.leggiStringaNonVuota(msgEsameCercare);
			if(libretto.eStatoSuperato(esameDaCercare) ) {
				System.out.println(msgEsameSuperato);
			}
			else {
				System.out.println(msgEsameNonSuperato);
			}
		}
	}
	private static void stampaMedia(Libretto libretto) {
		double media = libretto.calcolAMediaPonderataa();
		if(Math.abs(media - ZERO) < EPSILON) {
			System.out.println(msgMediaLibrettoVuoto);
		}
		else {
			System.out.println(String.format(msgFormatoMediaLibrettoNonVuoto, media));
		}
	}
	private static Esame creaEsame() {
		String materia = InputDati.leggiStringaNonVuota(msgMateria);
		int cfu = InputDati.leggiInteroConMinimo(msgCfu, 0);
		int voto = InputDati.leggiIntero(msgVoto, valMinVoto, valMaxVoto);
		Esame daInserire = new Esame(materia, cfu, voto);
		return daInserire;
	}
}
