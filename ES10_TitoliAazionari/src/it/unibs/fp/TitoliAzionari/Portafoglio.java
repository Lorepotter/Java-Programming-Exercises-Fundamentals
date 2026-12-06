package it.unibs.fp.TitoliAzionari;
import java.io.Serializable;
import java.io.File;
import java.util.ArrayList;
import java.util.Set;
import java.util.HashSet;


import it.unibs.fp.mylib.InputDati;
import it.unibs.fp.mylib.ServizioFile;


public class Portafoglio implements Serializable {
	private static final long serialVersionUID = 1L;
	private static final String msgCastClassExceptionLottoPosseduto = "Errore: il file non contiene un Array List di tipo Lotto Posseduto.";
	private static final String msgCastClassExceptionElencoTitoli = "Errore: il file non contiene un oggetto di tipo Elenco Titoli.";
	private static final String msgCastClassExceptionString = "Errore: il file non contiene un oggetto di tipo Stringa.";
	private static final String msgErroriFile = "Errore nel caricamento del file o file vuoto.";
	private static final String msgCreareLottoTitoloAzionario = "Creazione del lotto per il titolo azionario denominato: %s che vale %.2f €. ";
	private static final String msgNumeroAzioniTitoloAzionario = "Inserisci il numero di azioni comprate per questo titolo da inserire nel lotto:";
	private static final String msgNomePortafoglio = "Il portafoglio denominato: %s, contiene i seguenti lotti: ";
	private String nome;
	private ElencoTitoli elencoTitoliAzionari;
	private ArrayList<LottoPosseduto> lotti;
	public Portafoglio(String nome, ElencoTitoli elencoTitoliAzionari, ArrayList<LottoPosseduto> lotti) {
		super();
		this.nome = nome;
		this.elencoTitoliAzionari = elencoTitoliAzionari;
		this.lotti = lotti;
	}
	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}
	public ElencoTitoli getElencoTitoliAzionari() {
		return elencoTitoliAzionari;
	}
	public void setElencoTitoliAzionari(ElencoTitoli elencoTitoliAzionari) {
		this.elencoTitoliAzionari = elencoTitoliAzionari;
	}
	public ArrayList<LottoPosseduto> getLotti() {
		return lotti;
	}
	public void setLotti(ArrayList<LottoPosseduto> lotti) {
		this.lotti = lotti;
	}
	public void aggiungiLottoSenzaCaricareFile(ArrayList<LottoPosseduto> lotti) {
		this.lotti = creazioneLottiSenzaCaricareFile(lotti);
	}
	public void aggiungiLottoCaricandoFile(ArrayList<LottoPosseduto> lotti) {
		this.lotti = creazioneLottiCaricandoFile(lotti);
	}
	public void stampaPortafoglio() {
		System.out.println(String.format(msgNomePortafoglio, this.nome));
		for(int i = 0; i < lotti.size(); i++) {
			LottoPosseduto lotto = lotti.get(i);
			System.out.println(lotto.toString());
		}
	}
	public double calcolaValorePortafoglio() {
		double totale = 0.00;
		for(LottoPosseduto lotto: lotti) {
			totale = totale + (lotto.getNumeroAzioni() * lotto.getTitoloAzionario().getValore());
		}
		return totale;
	}
	public boolean isVuoto() {
		if(lotti.isEmpty()) {
			return true;
		}
		else {
			return false;
		}
	}
	public void variazioneQuotidianaTitoliAzionari() {
		elencoTitoliAzionari.VariaizoneGiornalieraTitoliAzionari();
	}
	public ArrayList<LottoPosseduto> creazioneLottiSenzaCaricareFile(ArrayList<LottoPosseduto> lotti) {
		for(TitoloAzionario titolo: this.elencoTitoliAzionari.getElencoTitoliAzionari()) {
			System.out.println(String.format(msgCreareLottoTitoloAzionario, titolo.getTitolo(), titolo.getValore()));
			int 	numeroAzioni = InputDati.leggiInteroConMinimo(msgNumeroAzioniTitoloAzionario, 0);
						LottoPosseduto lotto = new LottoPosseduto(titolo, numeroAzioni);
			lotti.add(lotto);
		}
		return lotti;
	}
	public ArrayList<LottoPosseduto> creazioneLottiCaricandoFile(ArrayList<LottoPosseduto> lotti) {
	    Set<String> titoliPresentiNeiLotti = new HashSet<>();
	    for (LottoPosseduto lotto : lotti) {
	        titoliPresentiNeiLotti.add(lotto.getTitoloAzionario().getTitolo());
	    }
	    for (TitoloAzionario titolo : this.elencoTitoliAzionari.getElencoTitoliAzionari()) {
	        if (!titoliPresentiNeiLotti.contains(titolo.getTitolo())) {
	        	System.out.println(String.format(msgCreareLottoTitoloAzionario, titolo.getTitolo(), titolo.getValore()));
	            int numeroAzioni = InputDati.leggiInteroConMinimo(msgNumeroAzioniTitoloAzionario, 0);
	            LottoPosseduto nuovoLotto = new LottoPosseduto(titolo, numeroAzioni);
	            lotti.add(nuovoLotto);
	        }
	   }
	 return lotti;
	}
	public void salvarePortafoglioFIle(File filePortafoglio) {
		ServizioFile.salvaSingoloOggetto(filePortafoglio, this.nome);
		ServizioFile.salvaSingoloOggetto(filePortafoglio, this.elencoTitoliAzionari);
		ServizioFile.salvaSingoloOggetto(filePortafoglio, this.lotti);
	}
	public void caricarePortafoglioFile(File filePortafoglio) {
		for(int i = 1; i <= 3; i++) {
			Object obj = ServizioFile.caricaSingoloOggetto(filePortafoglio);
	        if(obj instanceof String) {
	        	caricareNomePortafoglio(obj);
	        }
	        else if(obj instanceof  ElencoTitoli) {
	        	caricareElencoTitoli(obj);
	        }
	        else if(obj instanceof   ArrayList) {
	        	caricareElencoLotti(obj);
	        }
	        else {
	        	System.out.println(msgErroriFile);
	        }
		}
	}
	private void caricareNomePortafoglio(Object obj) {
		try {
			this.setNome((String) obj);
		} catch (ClassCastException e) {
		    System.out.println(msgCastClassExceptionString);
		}
	}
	private void caricareElencoTitoli(Object obj) {
		try {
			this.setElencoTitoliAzionari((ElencoTitoli) obj);			
		} catch (ClassCastException e) {
		    System.out.println(msgCastClassExceptionElencoTitoli);
		}
	}
	@SuppressWarnings({ "unchecked"})
	private void caricareElencoLotti(Object obj) {
		try {
			this.setLotti((ArrayList<LottoPosseduto>) obj);
		} catch (ClassCastException e) {
		    System.out.println(msgCastClassExceptionLottoPosseduto);
		}
	}
}
