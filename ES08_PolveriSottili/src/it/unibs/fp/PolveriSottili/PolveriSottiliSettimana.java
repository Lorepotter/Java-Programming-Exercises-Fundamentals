package it.unibs.fp.PolveriSottili;

import it.unibs.fp.mylib.InputDati;

public class PolveriSottiliSettimana {
	private static final int valLimitePolveriMassimo = 75;
	private static final int valLimitePolveriMedio = 50;
	private static final String richiestaPolveriSottili = "Scrivi il valore delle polveri sottili: ";
	private static final String msgGiornoLunedì = "Inserisci il valore delle polveri sottili registrato il giorno Lunedì della ";
	private static final String msgGiornoMartedì = "Inserisci il valore delle polveri sottili registrato il giorno Martedì della ";
	private static final String msgGiornoMercoledì = "Inserisci il valore delle polveri sottili registrato il giorno Mercoledì della ";
	private static final String msgGiornoGiovedì = "Inserisci il valore delle polveri sottili registrato il giorno Giovedì della ";
	private static final String msgGiornoVenerdì = "Inserisci il valore delle polveri sottili registrato il giorno Venerdì della ";
	private static final String msgGiornoSabato = "Inserisci il valore delle polveri sottili registrato il giorno Sabato della ";
	private static final String msgGiornoDomenica = "Inserisci il valore delle polveri sottili registrato il giorno Domenica  della ";
	private static final String msgSettimanaMese = "° settimana dell'anno ";
	private static final String msgGiornoLunedìStampa = "Il valore delle polveri sottili registrato il giorno Lunedì della ";
	private static final String msgGiornoMartedìStampa = "Il valore delle polveri sottili registrato il giorno Martedì della ";
	private static final String msgGiornoMercoledìStampa = "Il valore delle polveri sottili registrato il giorno Mercoledì della ";
	private static final String msgGiornoGiovedìStampa = "Il valore delle polveri sottili registrato il giorno Giovedì della ";
	private static final String msgGiornoVenerdìStampa = "Il valore delle polveri sottili registrato il giorno Venerdì della ";
	private static final String msgGiornoSabatoStampa = "Il valore delle polveri sottili registrato il giorno Sabato della ";
	private static final String msgGiornoDomenicaStampa = "Il valore delle polveri sottili registrato il giorno Domenica  della ";
	private static final String duePunti = ": ";
	private static final String duePuntii = " è : ";
	private static final String punto = "."; 
	private int annoSettimana;
	private int numeroSettimana;
	private int valoreMax;
	private int valoreMedio;
	private int[] settimana = {
			1,
			2,
			3,
			4,
			5,
			6,
			7
	};
	public PolveriSottiliSettimana(int annoSettimana, int numeroSettimana) {
		super();
		this.annoSettimana = annoSettimana;
		this.numeroSettimana = numeroSettimana;
	}
	public int getAnnoSettimana() {
		return annoSettimana;
	}
	public void setAnnoSettimana(int annoSettimana) {
		this.annoSettimana = annoSettimana;
	}
	public int getNumeroSettimana() {
		return numeroSettimana;
	}
	public void setNumeroSettimana(int numeroSettimana) {
		this.numeroSettimana = numeroSettimana;
	}
	public int getValoreMax() {
		return valoreMax;
	}
	public int getValoreMedio() {
		return valoreMedio;
	}
	public void  inserisciPolveriSottili() {
		for(int i = 0; i < settimana.length; i++) {
			if(i == 0) {
				System.out.println(msgGiornoLunedì+this.numeroSettimana+msgSettimanaMese+this.annoSettimana+duePunti);
			}
			if(i == 1) {
				System.out.println(msgGiornoMartedì+this.numeroSettimana+msgSettimanaMese+this.annoSettimana+duePunti);
			}
			if(i == 2) {
				System.out.println(msgGiornoMercoledì+this.numeroSettimana+msgSettimanaMese+this.annoSettimana+duePunti);
			}
			if(i == 3) {
				System.out.println(msgGiornoGiovedì+this.numeroSettimana+msgSettimanaMese+this.annoSettimana+duePunti);
			}
			if(i == 4) {
				System.out.println(msgGiornoVenerdì+this.numeroSettimana+msgSettimanaMese+this.annoSettimana+duePunti);
			}
			if(i == 5) {
				System.out.println(msgGiornoSabato+this.numeroSettimana+msgSettimanaMese+this.annoSettimana+duePunti);
			}
			if(i == 6) {
				System.out.println(msgGiornoDomenica+this.numeroSettimana+msgSettimanaMese+this.annoSettimana+duePunti);
			}
			int valore = InputDati.leggiInteroConMinimo(richiestaPolveriSottili, 0);
			settimana[i] = valore;
		}
	}
	public boolean valoreMassimoSuperioreLimite() {
		int max = settimana[0];
		for(int i = 0; i < settimana.length; i++) {
			if(settimana[i] > max) {
				max = settimana[i];
			}
		}
		this.valoreMax = max;;
		if(max > valLimitePolveriMassimo) {
			return true;
		}
		else {
			return false;
		}
	} 
	public boolean valoreMedioSuperioreLimite() {
		int valMedio = 0, somma = 0, valTot=  0;
		for(int i = 0; i < settimana.length; i++) {
			somma = somma + settimana[i];
			valTot++;
		}
		valMedio = somma / valTot;
		this.valoreMedio = valMedio;
		if(valMedio > valLimitePolveriMedio) {
			return true;
		}
		else {
			return false;
		}
	}
	public void stampaValori() {
		
		for(int i = 0; i < settimana.length; i++) {
			if(i == 0) {
				System.out.println(msgGiornoLunedìStampa+this.numeroSettimana+msgSettimanaMese+this.annoSettimana+duePuntii+settimana[i]+punto);
			}
			if(i == 1) {
				System.out.println(msgGiornoMartedìStampa+this.numeroSettimana+msgSettimanaMese+this.annoSettimana+duePuntii+settimana[i]+punto);
			}
			if(i == 2) {
				System.out.println(msgGiornoMercoledìStampa+this.numeroSettimana+msgSettimanaMese+this.annoSettimana+duePuntii+settimana[i]+punto);
			}
			if(i == 3) {
				System.out.println(msgGiornoGiovedìStampa+this.numeroSettimana+msgSettimanaMese+this.annoSettimana+duePuntii+settimana[i]+punto);
			}
			if(i == 4) {
				System.out.println(msgGiornoVenerdìStampa+this.numeroSettimana+msgSettimanaMese+this.annoSettimana+duePuntii+settimana[i]+punto);
			}
			if(i == 5) {
				System.out.println(msgGiornoSabatoStampa+this.numeroSettimana+msgSettimanaMese+this.annoSettimana+duePuntii+settimana[i]+punto);
			}
			if(i == 6) {
				System.out.println(msgGiornoDomenicaStampa+this.numeroSettimana+msgSettimanaMese+this.annoSettimana+duePuntii+settimana[i]+punto);
			}
		}
		}
}
