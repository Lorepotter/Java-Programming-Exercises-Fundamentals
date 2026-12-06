package it.unibs.fp.ArchivioCD;

import java.util.ArrayList;


import it.unibs.fp.mylib.EstrazioniCasuali;
import it.unibs.fp.mylib.InputDati;

public class CD {
	private static final String msgCD = "Il CD intitolato: %s, dell'autore %s contiene i seguenti brani: ";
	private static final int maxValSecondiDurata = 59;
	private static final int minValSecondiDurata = 0;
	private static final int maxValMinutiDurata = 10;
	private static final int minValMinutiDurata = 0;
	private static final String msgSecondiDurata = "Inserisci il valore dei secondi della durata del brano: ";
	private static final String msgMinutiDurata = "Inserisci il valore dei minuti della durata del brano: ";
	private static final String msgTitoloBrano = "Inserisci il titolo del brano: ";
	private String titoloCD;
	private String autoreCD;
	private ArrayList<Brano> listaBrani;
	public CD(String titoloCD, String autoreCD, ArrayList<Brano> listaBrani) {
		super();
		this.titoloCD = titoloCD;
		this.autoreCD = autoreCD;
		this.listaBrani = listaBrani;
	}
	public String getTitoloCD() {
		return titoloCD;
	}
	public void setTitoloCD(String titoloCD) {
		this.titoloCD = titoloCD;
	}
	public String getAutoreCD() {
		return autoreCD;
	}
	public void setAutoreCD(String autoreCD) {
		this.autoreCD = autoreCD;
	}
	public void agggiungiBrano() {
		listaBrani.add(creazioneBrano());
	}
	public Brano creazioneBrano() {
		String titolo = InputDati.leggiStringaNonVuota(msgTitoloBrano);
		int minutiDurata = InputDati.leggiIntero(msgMinutiDurata, minValMinutiDurata, maxValMinutiDurata);
		int secondiDurata = InputDati.leggiIntero(msgSecondiDurata, minValSecondiDurata, maxValSecondiDurata);
		Brano brano = new Brano(titolo, minutiDurata, secondiDurata);
		return brano;
	}
	public Brano estrazioneCasualeBrano() {
		int i = EstrazioniCasuali.estraiIntero(0, listaBrani.size() - 1);
		return listaBrani.get(i);
	}
	public void stampaCD() {
		System.out.println(String.format(msgCD, this.titoloCD, this.autoreCD));
		for(Brano b: listaBrani) {
			System.out.println(b.toString());
		}
	}
}
