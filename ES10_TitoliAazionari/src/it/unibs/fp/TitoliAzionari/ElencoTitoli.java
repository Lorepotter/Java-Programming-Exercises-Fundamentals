package it.unibs.fp.TitoliAzionari;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import it.unibs.fp.mylib.InputDati;
import it.unibs.fp.mylib.ServizioFile;

public class ElencoTitoli implements Serializable{
	private static final String msgCastClassException = "Errore: il file non contiene un ArrayList di Titolo Azionario.";
	private static final long serialVersionUID = 2L;
	private static final String msgVisualizzazioneTitoliAzionari = "Questi sono i titoli contenuti nell'elenco titoli: ";
	private static final double maxValTitolo = 100.00;
	private static final double minValTitolo = 0.00;
	private static final String msgValoreTitoloAzionario = "Inserisci il valore in euro del titolo azionario da inserire nell'elenco titoli azionari: ";
	private static final String msgNomeTitoloAzionario = "Inserisci il nome del titolo azionario da inserire nell'elenco titoli azionari: ";
	private ArrayList<TitoloAzionario> elencoTitoliAzionari;
	public ElencoTitoli() {
		this.elencoTitoliAzionari = new ArrayList<TitoloAzionario>();
	}
	public ArrayList<TitoloAzionario> getElencoTitoliAzionari() {
		return elencoTitoliAzionari;
	}
	public void setElencoTitoliAzionari(ArrayList<TitoloAzionario> elencoTitoliAzionari) {
		this.elencoTitoliAzionari = elencoTitoliAzionari;
	}
	public void aggiungiTitoloAzionario() {
		elencoTitoliAzionari.add(creazioneTitoloAzionario());
	}
	public TitoloAzionario creazioneTitoloAzionario() {
		String titolo = "0";
		double valore = 0.00;
		int valido = 0, uguale = 0, vero = 0;
		do {
			titolo = InputDati.leggiStringaNonVuota(msgNomeTitoloAzionario);
			if(elencoTitoliAzionari.isEmpty()) {
				
			}
			else {
				for(TitoloAzionario azione: elencoTitoliAzionari) {
					if(titolo.equalsIgnoreCase(azione.getTitolo()) == true) {
						uguale = 1;
					}
					else if(titolo.equalsIgnoreCase(azione.getTitolo()) == false) {
						uguale = 0;
					}
					else {
						
					}
				}
			}
			if(uguale == 1) {
				vero = 0;
			}
			else {
				vero = 1;
			}
		}while(vero == 0);
		while(valido == 0) {
			valore = InputDati.leggiDouble(msgValoreTitoloAzionario);
			if(valore >= minValTitolo && valore <= maxValTitolo) {
				valido = 1;
			}
			else {
				valido = 0;
			}
		}
		return new TitoloAzionario(titolo, valore);
	}
	public void stampaTitoliAzionari() {
		System.out.println(msgVisualizzazioneTitoliAzionari);
		for(TitoloAzionario titolo: elencoTitoliAzionari) {
			System.out.println(titolo.toString());;
		}
	}
	public void  VariaizoneGiornalieraTitoliAzionari() {
		for(TitoloAzionario titolo: elencoTitoliAzionari) {
			titolo.variaizoneQuotidianaTitolo();
		}
	}
	public boolean isVuoto() {
		if(elencoTitoliAzionari.isEmpty()) {
			return true;
		}
		else {
			return false;
		}
	}
	public boolean isVuotooo1() {
		if(elencoTitoliAzionari.isEmpty()) {
			return true;
		}
		else {
			return false;
		}
	}
	public void salvareElencoTitoliFile(File fileElenco) {
		ServizioFile.salvaSingoloOggetto(fileElenco, this.elencoTitoliAzionari);
	}
	@SuppressWarnings("unchecked")
	public void caricareElencoTitoliFile(File fileElenco) {
		Object obj = ServizioFile.caricaSingoloOggetto(fileElenco);
        if(obj instanceof ArrayList) {
        	try {
        		this.setElencoTitoliAzionari((ArrayList<TitoloAzionario>) obj);    		
        	} catch (ClassCastException e) {
                System.out.println(msgCastClassException);
            }

        	
        }

	}
}
