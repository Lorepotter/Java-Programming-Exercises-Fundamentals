package it.unibs.fp.ArchivioCD;
import java.util.ArrayList;
import java.util.Iterator;

import it.unibs.fp.mylib.EstrazioniCasuali;
import it.unibs.fp.mylib.InputDati;
public class ArchivioCD {
	private static final String msgCDTrovatoNonRimosso = "Il CD intitolato: %s è stato trovato per essere rimosso ma l'utente ha deciso di non rimuoverlo.";
	private static final String msgNonValido = "Attenzione: input non valido, riprovare inserendo 1 o 0.";
	private static final String msgSceltaEliminareCD = "Se si desidera eliminare il CD selezionato scrivere 1 altrimenti scrivere 0: ";
	private static final String msgOperazioneNonRiuscita = "Attenzione: impossibile eseguire l'operazione richiesta perchè nell'archivio non è presente alcun CD. Aggiungere almeno un CD all'archivio e poi  riprovare.";
	private static final String msgBranoEstratto = "Questo è un brano estratto a caso dall'archivio CD:";
	private static final String msgCDTrovato = "Questo è il CD cercato: ";
	private static final String msgCDRimosso = "Il CD intitolato: %s è stato rimosso con successo.";
	private static final int minValNumeroBraniCD = 1;
	private static final String msgNumeroBraniCD = "Inserisci il numero di brani da inserire nel CD: ";
	private static final String msgAutoreCD = "Inserisci l'autore del CD: ";
	private static final String msgTitoloCD = "Inserisci il titolo del CD: ";
	private  ArrayList<CD> archivioCD;
	public ArchivioCD() {
		this.archivioCD = new ArrayList<CD>();
	}
	public void aggiungiCD() {
		archivioCD.add(creazioneCD());
	}
	public CD creazioneCD() {
		String titoloCD = InputDati.leggiStringaNonVuota(msgTitoloCD);;
		String autoreCD = InputDati.leggiStringaNonVuota(msgAutoreCD);
		ArrayList<Brano> listaBrani = new  ArrayList<Brano>();
		CD  cd =  new CD(titoloCD, autoreCD, listaBrani);
		int numeroBrani = InputDati.leggiInteroConMinimo(msgNumeroBraniCD, minValNumeroBraniCD);
		for(int i = 1; i <= numeroBrani; i++) {
			cd.agggiungiBrano();
		}
		return cd;
	}
	public boolean isVuoto() {
		if(archivioCD.isEmpty()) {
			System.out.println(msgOperazioneNonRiuscita);
			return true;
		}
		else {
			return false;
		}
	}
	public boolean cercareCD(String titoloCD) {
		for(CD cd: archivioCD) {
			if(cd.getTitoloCD().equals(titoloCD)) {
				System.out.println(msgCDTrovato);
				cd.stampaCD();;
				return true;
			}			
		}
		return false;
	}
	public boolean eliminareCD(String titoloCD) {
		Iterator<CD> iteratore = archivioCD.iterator();
		while(iteratore.hasNext()) {
			CD cd = iteratore.next();
			if(cd.getTitoloCD().equals(titoloCD)) {
				if(sceltaEliminareCD() == 1) {
					iteratore.remove();
					System.out.println(String.format(msgCDRimosso, titoloCD));
				}
				else {
					System.out.println(String.format(msgCDTrovatoNonRimosso, titoloCD));
				}
				return true;
			}
			
		}
		return false;
		
	}
	public int sceltaEliminareCD() {
		int valido = 0, scelta = 0;
		while(valido == 0) {
			scelta = InputDati.leggiIntero(msgSceltaEliminareCD);
			if(scelta == 0 || scelta == 1) {
				valido = 1;
			}
			else {
				System.out.println(msgNonValido);
			}
		}
		return scelta;
	}
	public void estraiCasoBrani() {
		int i = EstrazioniCasuali.estraiIntero(0, archivioCD.size() - 1);
		CD cd = archivioCD.get(i);
		Brano brano = cd.estrazioneCasualeBrano();
		System.out.println(msgBranoEstratto);
		System.out.println(brano.toString());
	}
	public void stampaArchivioCD() {
		Iterator<CD> iteratore = archivioCD.iterator();
		while(iteratore.hasNext()) {
			CD cd = iteratore.next();
			cd.stampaCD();;
		}
	}
	
}
