package it.unibs.fp.TitoliAzionari;
import java.io.Serializable;
import it.unibs.fp.mylib.EstrazioniCasuali;


public class TitoloAzionario implements Serializable {	
	private static final long serialVersionUID = 5L;
	private static final double ValTassoDecimale = 0.01;
	private static final int maxValVariazioneDecimaleTitolo = 99;
	private static final int minValVariazioneDecimaleTitolo = 0;
	private static final double minValTitolo = 0.00;
	private static final double maxValTitolo = 100.00;
	private static final int maxValVariazioneInteraTitolo = 20;
	private static final int minValVariazioneInteraTitolo = -20;
	private static final String msgTitoloAzionario = "Il titolo azionario denominato: %s, ha un valore pari a: %.2f €.";
	private String titolo;
	private double valore;
	public TitoloAzionario(String titolo, double valore) {
		super();
		this.titolo = titolo;
		this.valore = valore;
	}
	public String getTitolo() {
		return titolo;
	}
	public void setTitolo(String titolo) {
		this.titolo = titolo;
	}
	public double getValore() {
		return valore;
	}
	public void setValore(double valore) {
		this.valore = valore;
	}
	public String toString( ) {
		String d = String.format(msgTitoloAzionario, this.titolo,this.valore);
		return d;
	}
	public void variaizoneQuotidianaTitolo() {
		double valoreNuovo = 0.00;
		double variazioneIntera = (double) EstrazioniCasuali.estraiIntero(minValVariazioneInteraTitolo, maxValVariazioneInteraTitolo);
		double variazioneDecimale = (EstrazioniCasuali.estraiIntero(minValVariazioneDecimaleTitolo, maxValVariazioneDecimaleTitolo) * ValTassoDecimale);
		double variazione = variazioneIntera  + variazioneDecimale;
		valoreNuovo = this.valore + variazione;
		if(this.valore >= maxValTitolo) {
			this.setValore(maxValTitolo); 
		}
		else if(this.valore <= minValTitolo) {
			this.setValore(minValTitolo);;
		}
		else {
			this.setValore(valoreNuovo);
		}
		
	}
	
	
}
