package it.unibs.fp.Libretto;

import java.util.ArrayList;
import java.util.Iterator;

public class Libretto {
	private static final String msgLibrettoVuoto = "Attenzione: il Libretto non contiene alcun esame, aggiungere almeno un esame al Libretto.";
	private ArrayList<Esame> esamiSuperati;
	public Libretto() {
		this.esamiSuperati = new ArrayList<Esame>();
	}
	
	public void aggiungiEsame(Esame esame) {
		esamiSuperati.add(esame);
	}
	public void visualizzaEsami() {
		if(esamiSuperati.isEmpty()) {
			System.out.println(msgLibrettoVuoto);
		}
		else {
			for(int i = 0; i < esamiSuperati.size(); i++) {
				System.out.println(esamiSuperati.get(i).toString());
			}
		}
	}
	public boolean isVuoto() {
		if(esamiSuperati.isEmpty()) {
			return true;
		}
		else {
			return false;
		}
	}
	public double calcolAMediaPonderataa() {
		double media = 0;
		if(esamiSuperati.isEmpty()) {
			return media;
		}
		else {
			int cfuTotali=0;
			double mediaPesata=0;
			for(Esame esame: esamiSuperati) {
				cfuTotali = cfuTotali+esame.getCfu();
				mediaPesata = mediaPesata+(esame.getVoto()*esame.getCfu());
			}
			media =  mediaPesata/cfuTotali;	
		}
		return media;
	}
	public boolean eStatoSuperato(String nome) {
		for(Esame e: esamiSuperati) {
			if(e.getMateria().equalsIgnoreCase(nome) ) {
				return true;
			}
		}
		return false;
	}
	public void eliminaEsame(String nome) {
		Iterator<Esame> iterator = esamiSuperati.iterator();
		while(iterator.hasNext()) {
			Esame e = iterator.next();
			if(e.getMateria().equalsIgnoreCase(nome)) {
				iterator.remove();
			}
		}
	}
	public void elencoEsamiSuperatiPerVoto(int voto){
		ArrayList<Esame> risultato = new ArrayList<Esame>();
		Iterator<Esame> iteratore = esamiSuperati.iterator();
		while(iteratore.hasNext()) {
			Esame e = iteratore.next();
			if(e.getVoto() >= voto) {
				risultato.add(e);
			}
		}
		for(int i = 0; i < risultato.size(); i++) {
			System.out.println(risultato.get(i).toString());
		}
	}
	public void elencoEsamiRimuoverePerVoto(int voto) {
		Iterator<Esame> iteratore = esamiSuperati.iterator();
		while(iteratore.hasNext()) {
			Esame e = iteratore.next();
			if(e.getVoto() < voto) {
				iteratore.remove();
			}
		}
	}
}
