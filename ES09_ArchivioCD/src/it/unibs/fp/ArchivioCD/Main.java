package it.unibs.fp.ArchivioCD;
import it.unibs.fp.mylib.InputDati;
import it.unibs.fp.mylib.MyMenu;


public class Main {
	private static final String msgCDNonTrovato = "Attenzione: il CD intitolato: %s non è presente nell'archivio per cui non è possibile visualizzarlo.";
	private static final String msgCDNonRimosso = "Attenzione: il CD intitolato: %s non è presente nell'archivio per cui non è stato possibile eliminarlo.";
	private static final String msgCDRimuovere = "Inserisci il titolo del CD da rimuovere dall'archivio CD: ";
	private static final String msgCDVisualizzare = "Inserire il titolo del CD da visualizzare dall'archivio CD: ";
	private static final String TITOLO = "Gestione dell'archivio CD:";
	private static final String[] OPZIONI = {
			"Aggiungere un nuovo CD all'archivio CD.",
			"Visualizzare un CD presente nell'archivio CD.",
			"Eliminare un CD presente nell'archivio CD.",
			"Estrarre a caso un brano dall'archivio CD.",
			"Visualizzare l'intero archivio CD."
	};
	public static void main(String[] args) {
		ArchivioCD archivio = new ArchivioCD();
		MyMenu menu = new MyMenu(TITOLO, OPZIONI);
		int scegli = 0;
		do {
			scegli = menu.scegli();
			switch(scegli) {
				case 1: {
					//AGGIUNGERE UN CD ALL'ARCHIVIO
					archivio.aggiungiCD();
					break;
				}
				case 2: {
					//CERCARE UN CD NELL'ARCHIVIO
					cercareCD(archivio);
					break;
				}
				case 3: {
					//ELIMINARE UN CD DALL'ARCHIVIO
					eliminareCD(archivio);
					break;
				}
				case 4: {
					//ESTRARRE UN BRANO A CASO DALL'ARCHIVIO
					estrazioneCasualeBrano(archivio);
					break;
				}
				case 5: {
					//VISUALIZZARE L'INTERO ARCHIVIO
					visualizzaArchivioCD(archivio);
					break;
				}
			}
		}while(scegli != 0);

	}
	private static void visualizzaArchivioCD(ArchivioCD archivio) {
		if(archivio.isVuoto() == false) {
			archivio.stampaArchivioCD();
		}
		else {
			
		}
	}
	private static void estrazioneCasualeBrano(ArchivioCD archivio) {
		if(archivio.isVuoto() == false) {
			archivio.estraiCasoBrani();
		}
		else {
			
		}
	}
	private static void eliminareCD(ArchivioCD archivio) {
		if(archivio.isVuoto() == false) {
			String titoloCD = InputDati.leggiStringaNonVuota(msgCDRimuovere);
			if(archivio.eliminareCD(titoloCD) == false) {
				System.out.println(String.format(msgCDNonRimosso, titoloCD));
			}
			else {
				
			}
		}
		else {
			
		}
	}
	private static void cercareCD(ArchivioCD archivio) {
		if(archivio.isVuoto() == false) {
			String titoloCD = InputDati.leggiStringaNonVuota(msgCDVisualizzare);
			if(archivio.cercareCD(titoloCD) == false) {
				System.out.println(String.format(msgCDNonTrovato, titoloCD));
			}
			else {
				
			}
		}
		else {
			
		}
	}

}
