package it.unibs.fp.PolveriSottili;
import it.unibs.fp.mylib.InputDati;
import it.unibs.fp.mylib.MyMenu;
public class Main {
	private static final String msgValMaxMedioLimitiRispettati = "I valori delle polveri sottili rispettano i limiti imposti.";
	private static final String msgValMedioLimiteNonSuperato = "Il valore medio rispetta il limite imposto.";
	private static final String msgValMassimoLimiteNonSuperato = "Il valore massimo rispeta il limite imposto.";
	private static final String msgBenvenuto = "Benvenuto in Polveri Sottili pensato per gestire i valori di polveri sottili registrati in una settimana di un determinato anno in una determinata zona geografica.";
	private static final String msgLimitiImposti = "I limiti impongono che il valore massimo delle polveri sottili sia inferiore a 75 e che il valore medio delle polveri sottili sia inferiroe a 50.";
	private static final String msgFormatoValMedio = "Valore medio: %d";
	private static final String msgFormatoValMassimo = "Valore massimo: %d";
	private static final String msgValMedioLimiteSuperato = "Attenzione: il valore medio ha superato il limite previsto.";
	private static final String msgValMassimoLimiteSuperato = "Attenzione: il valore massimo ha superato il limite previsto.";
	private static final int maxValNumeroSettimana = 53;
	private static final int minValNumeroSettimana = 1;
	private static final String msgNumeroSettimana = "Inserisci il numero della settimana in cui sono stati registrati i dati da inserire: ";
	private static final int maxValAnno = 2100;
	private static final int minValAnno = 2000;
	private static final String msgAnno = "Inserisci l'anno in cui sono stati registrati i dati da inserire: ";
	private static final String TITOLO = "Azioni dispomibili per la gestione dei valori delle polveri sottili registrate in una settimana di un determinato anno: ";
	private static final String[] OPZIONI = {
			"Inserimento valori polveri sottili analizzate nella settimana, per verificare se il valore massimo o il valore medio registrati superino o meno i limiti imposti."
	};
	public static void main(String[] args) {
		PolveriSottiliSettimana settimana = new PolveriSottiliSettimana(0, 0);
		MyMenu menu = new MyMenu(TITOLO, OPZIONI);
		int scelta = 0;
		System.out.println(msgBenvenuto);
		System.out.println(msgLimitiImposti);
		do {
			scelta = menu.scegli();
			switch(scelta) {
				case 1: {
					//INSERIMENTO VALORI DI POLVERI SOTTILI NELL'ARRAY SETTIMANA CHE RAPPRESENTA LA SETTIMANA IN CUI SONO STATI ANALIZZATI I VALORI
					inserimentoValoriPolveriSottili(settimana);
					//VISUALIZZAZIONE VALORI INSERITI
					settimana.stampaValori();
					//ANALISI DEI VALORI INSERITI VERIFICANDO CHE IL VALORE MASSIMO E IL VALORE MEDIO DEI VALORI RISPETTINO I LIMITI IMPOSTI
					verificaValoriMassimoMedio(settimana);
					break;
				}				
			}
		}while(scelta != 0);
	}
	private static void verificaValoriMassimoMedio(PolveriSottiliSettimana settimana) {
		if(settimana.valoreMassimoSuperioreLimite() == true) {
			System.out.println(msgValMassimoLimiteSuperato);
		}
		else {
			System.out.println(msgValMassimoLimiteNonSuperato);
		}
		if(settimana.valoreMedioSuperioreLimite() == true) {
			System.out.println(msgValMedioLimiteSuperato);
		}
		else {
			System.out.println(msgValMedioLimiteNonSuperato);
		}
		if(settimana.valoreMassimoSuperioreLimite() == false && settimana.valoreMedioSuperioreLimite() == false) {
			System.out.println(msgValMaxMedioLimitiRispettati);
		}
		System.out.println(String.format(msgFormatoValMassimo, settimana.getValoreMax()));
		System.out.println(String.format(msgFormatoValMedio, settimana.getValoreMedio()));
	}
	private static void inserimentoValoriPolveriSottili(PolveriSottiliSettimana settimana) {
		int anno = InputDati.leggiIntero(msgAnno, minValAnno, maxValAnno);
		int numeroSettimana = InputDati.leggiIntero(msgNumeroSettimana, minValNumeroSettimana, maxValNumeroSettimana);
		settimana.setAnnoSettimana(anno);
		settimana.setNumeroSettimana(numeroSettimana);;
		settimana.inserisciPolveriSottili();
	}

}
