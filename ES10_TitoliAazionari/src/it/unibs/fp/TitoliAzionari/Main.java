package it.unibs.fp.TitoliAzionari;
import it.unibs.fp.mylib.MyMenu;
import it.unibs.fp.mylib.InputDati;

import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;

public class Main implements Serializable{
	private static final long serialVersionUID = 4L;
	private static final String msgFilePortafoglioNonDeleted = "Attenzione: Il file portafoglio su cui si salva e carica il portafoglio azionario non é stato eliminato.";
	private static final String msgFileElencoNonDeleted = "Attenzione: Il file elenco su cui si salva e carica l'elenco di titoli azionari non é stato eliminato .";
	private static final String msgFilePortafoglioDeleted = "Il file portafoglio su cui si salva e carica il portafoglio azionario é stato eliminato con successo.";
	private static final String msgFileElencoDeleted = "Il file elenco su cui si salva e carica l'elenco di titoli azionari é stato eliminato con successo.";
	private static final String msgFilePortafoglioNonExist = "Attenzione: il file elenco su cui si vorrebbe salvare e caricare il portafoglio azionario  NON esiste.";
	private static final String msgFileElencoNonExist = "Attenzione: il file elenco su cui si vorrebbe salvare e caricare l'elenco di titoli azionari NON esiste.";
	private static final String msgFilePortafoglioExist = "Il file su cui si salva e carica il portafoglio azionario esiste e può essere utilizzato.";
	private static final String msgFileElencoExist = "Il file su cui si salva e carica l'elenco di titoli azionari esiste e può essere utilizzato.";
	private static final String msgCaricarePortafoglioFile = "Se si desidera caricare il i valori di portafoglio salvati su file scrivere 1 altrimenti scrivere 0: ";
	private static final String msgNonValido = "Attenzione: input non valido, riprovare inserendo 1 o 0.";
	private static final String msgTerminareSimulazione = "Se si desidera terminare la simulazione scrivere 1 altrimenti scrivere 0: ";
	private static final String msgValorePortafoglioFinale = "Questo é il valore totale del proprio portafoglio azionario alla fine della %d° giornata: %.2f €.";
	private static final String msgValorePortafoglioIniziale = "Questo é il valore totale del proprio portafoglio azionario all'inizio della %d° giornata: %.2f €.";
	private static final String msgNomePortafoglioAzionario = "Inserisci il nome del tuo portafoglio: ";
	private static final String msgPortafoglioLottiVuoto = "Attenzione: prima di procedere il portafoglio azionario deve contenere almeno un lotto.";
	private static final String msgElencoTitoliVuoto = "Attenzione: prima di poter procedere l'elenco dei titoli azionari deve contenere almeno un titolo azionario.";
	private static final String msgPortafoglioAzionarioVuoto = "Attenzione: impossibile visualizzare il portafoglio perchè non contiene nessun lotto. Comporre il portafoglio inserendo almeno un lotto prima di riprovare.";
	private static final String msgElencoTitoliAzionariVuoto = "Attenzione: impossibile visualizzare l'elenco di titoli azionari perchè l'elenco è vuoto. Aggiungere almeno un titolo azionario prima di riprovare.";
	private static final String msgNumeroTitoliInserire = "Inserire il numero di titoli azionari da inserire nell'elenco: ";
	private static final String TITOLO = "Gestione titoli azionari e azioni tramite portafoglio azionario";
	private static final String[] OPZIONI = {
			"Verificare se esistono i file su cui salvare e caricare il Portafoglio azionario e l'elenco di titoli azionari.",
			"Eliminare i file su cui salvare e caricare il Portafoglio azionario e l'elenco di titoli azionari.",
			"Gestire l'elenco di titoli azionari.",
		"Comporre il portafoglio azionario.",
		"Simulare la simulazione di variazione dei titoli azionari e del proprio portafoglio."
	};
	private static final String TITOLO_GESTIONE_ELENCO = "Gestione dell'elenco dei titol azionari";
	private static final String[] OPZIONI_GESTIONE_ELENCO = {
			"Inserire un titolo azionario all'interno dell'elenco di titoli.",
			"Visualizzare l'intero elenco di titoli azionari."
	}; 
	private static final String TITOLO_COMPORRE_PORTAFOGLIO = "Gestione del Portafoglio azionario";
	private static final String[] OPZIONI_COMPORRE_PORTAFOGLIO = {
			"Creare e Comporrere il proprio portafoglio azionario aggiungendo lotti azionari per ciascun titolo azionario.",
			"Visualizzare il proprio portafoglio azionario."
	};
	private static final String TITOLO_SIMULAZIONE = "Simulazione giornaliera dei titoli azionari";
	private static final String[] OPZIONI_SIMULAZIONE = {
			"Effettuare la simulazione giornaliera della variazione dei titoli azionari variando il proprio portafoglio"
	};
	static ElencoTitoli elencoTitoli= new ElencoTitoli();
	static ArrayList<LottoPosseduto> lotti = new ArrayList<LottoPosseduto>();
	static Portafoglio portafoglioAzionario = new Portafoglio("a", elencoTitoli, lotti);
	public static void main(String[] args) {
		File fileElenco = new File("Elenco Titoli.txt");
		File filePortafoglio = new File("Portafoglio Azionario.txt");
		MyMenu menu = new MyMenu(TITOLO, OPZIONI);
		int scegli = 0, carica = 0;
		carica = sceltaEffettuataUtente(msgCaricarePortafoglioFile);
		if(carica == 1 && (fileElenco.exists() == false || filePortafoglio.exists() == false)) {
			carica = 0;
		}
		do {
			if(carica == 1) {
				portafoglioAzionario.caricarePortafoglioFile(filePortafoglio);;
				elencoTitoli.caricareElencoTitoliFile(fileElenco);
			}
			scegli = menu.scegli();
			switch(scegli) {
				case 1: {
					//VERIFICARE SE IL FILE ELENCO E IL FILE PORTAFOGLIO ESISTONO
					verificareEsistenzaFile(fileElenco, filePortafoglio);
					break;
				}
				case 2: {
					//ELIMINARE FILE ELENCO E FILE PORTAFOGLIO
					eliminareFile(fileElenco, filePortafoglio);
					break;
				}
				case 3: {
					//GESTIONE ELENCO TITOLI AZIONARI
					elencoTitoli = gestioneElencoTitoliAzionari(elencoTitoli);
					elencoTitoli.salvareElencoTitoliFile(fileElenco);
					break;
				}
				case 4: {
					//COMPOSIZIONE PORTAFOGLIO AZIONARIO
					if(elencoTitoli.isVuoto() == true) {
						System.out.println(msgElencoTitoliVuoto);
					}
					else {
						portafoglioAzionario = comporrePortafoglioAzionario(elencoTitoli, portafoglioAzionario, carica);
						portafoglioAzionario .salvarePortafoglioFIle(filePortafoglio);
					}
					break;
				}
				case 5: {
					//SIMULAZIONE VARIAIZONE TITOLI AZIONARI E PROTAFOGLIO AZIONARIO
					if(portafoglioAzionario.isVuoto() == true) {
						System.out.println(msgPortafoglioLottiVuoto);
					}
					else {
						portafoglioAzionario = simulazioneGiornalieraPortafoglio(portafoglioAzionario);
						portafoglioAzionario .salvarePortafoglioFIle(filePortafoglio);
						portafoglioAzionario.getElencoTitoliAzionari().salvareElencoTitoliFile(fileElenco);
					}
					break;
				}
			}
		}while(scegli != 0);
	}
	private static void verificareEsistenzaFile(File fileElenco, File filePortafoglio) {
		if(fileElenco.exists() == true) {
			System.out.println(msgFileElencoExist);
		}
		else {
			System.out.println(msgFileElencoNonExist);
		}
		if(filePortafoglio.exists() == true) {
			System.out.println(msgFilePortafoglioExist);
		}
		else {
			System.out.println(msgFilePortafoglioNonExist);
		}
	}
	private static void eliminareFile(File fileElenco, File filePortafoglio) {
		if(fileElenco.delete()) {
			System.out.println(msgFileElencoDeleted);
		}
		else {
			System.out.println(msgFileElencoNonDeleted);
		}
		if(filePortafoglio.delete()) {
			System.out.println(msgFilePortafoglioDeleted);
		}
		else {
			System.out.println(msgFilePortafoglioNonDeleted);
		}
	}
	private static ElencoTitoli gestioneElencoTitoliAzionari(ElencoTitoli elenco){
		MyMenu menuGestioneElenco = new MyMenu(TITOLO_GESTIONE_ELENCO, OPZIONI_GESTIONE_ELENCO);
		int scelta = 0;
		do {
			scelta = menuGestioneElenco.scegli();
			switch(scelta) {
				case 1: {
					//INSERIMENTO TITOLI AZIONARI NELL'ELENCO
					int numeroTitoliInserire = InputDati.leggiIntero(msgNumeroTitoliInserire);
					for(int i = 1; i <= numeroTitoliInserire; i++) {
						elenco.aggiungiTitoloAzionario();
					}
					break;
				}
				case 2: {
					//VISUALIZZAZIONE ELENCO AZIONARIO COMPLETO
					if(elenco.isVuoto() == true) {
						System.out.println(msgElencoTitoliAzionariVuoto);
					}
					else {
						elenco.stampaTitoliAzionari();
					}
					break;
				}
			}
		}while(scelta != 0);
		return elenco;
	}
	private static Portafoglio comporrePortafoglioAzionario(ElencoTitoli elencoTitoliAzionari, Portafoglio portafoglio, int carica) {
		MyMenu menuComporrePortafoglio = new MyMenu(TITOLO_COMPORRE_PORTAFOGLIO, OPZIONI_COMPORRE_PORTAFOGLIO);
		int scelta = 0;
		do {
			scelta = menuComporrePortafoglio.scegli();
			switch(scelta) {
			case 1: {
				//COMPOSIZIONE DEL PROTAFOGLIO AZIONARIO
				if(carica == 0) {
					String nome = InputDati.leggiStringaNonVuota(msgNomePortafoglioAzionario);
					portafoglio.setNome(nome);
					portafoglio.aggiungiLottoSenzaCaricareFile(portafoglio.getLotti());
				}
				else if (carica == 1){
					portafoglio.aggiungiLottoCaricandoFile(portafoglio.getLotti());
				}
				else {
					
				}
				break;
			}
			case 2: {
				//VISUALIZZAZIONE DEL PORTAFOGLIO AZIONARIO
				if(portafoglio.isVuoto() == true) {
					System.out.println(msgPortafoglioAzionarioVuoto);
				}
				else {
					portafoglio.stampaPortafoglio();
				}
					break;
			}
			}
		}while(scelta != 0);
		return portafoglio;
	}
	private static Portafoglio simulazioneGiornalieraPortafoglio(Portafoglio portafoglio) {
		MyMenu menuSimulazione = new MyMenu(TITOLO_SIMULAZIONE, OPZIONI_SIMULAZIONE);
		int scelta = 0, fine = 0;
		double contoTotaleIniziale = 0.00, contoTotaleFinale = 0.00;
		do {
			scelta = menuSimulazione.scegli();
			switch(scelta) {
				case 1: {
					//SIMULAIZONE GIORNALIERA DEI TITOLI AZIONARI
					int i = 1;
					do {
						contoTotaleIniziale = portafoglio.calcolaValorePortafoglio();
						System.out.println(String.format(msgValorePortafoglioIniziale, i, contoTotaleIniziale));
						portafoglio.variazioneQuotidianaTitoliAzionari();
						contoTotaleFinale = portafoglio.calcolaValorePortafoglio();
						System.out.println(String.format(msgValorePortafoglioFinale, i, contoTotaleFinale));
						i++;
						fine = sceltaEffettuataUtente(msgTerminareSimulazione);
					}while(fine == 0);
					break;
				}
			}
			
		}while(scelta != 0);
		return portafoglio;
	}
	private static int sceltaEffettuataUtente(String message) {
		int vero = 0, scelta = 0;
		while(vero == 0) {
			scelta = InputDati.leggiIntero(message);
			if(scelta == 0 || scelta  == 1) {
				vero = 1;
			}
			else {
				System.out.println(msgNonValido);
			}
		}
		return scelta;
	}
}
