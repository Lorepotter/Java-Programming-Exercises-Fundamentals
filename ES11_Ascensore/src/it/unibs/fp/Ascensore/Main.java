package it.unibs.fp.Ascensore;
import java.io.File;
import java.io.Serializable;
import it.unibs.fp.mylib.InputDati;
import it.unibs.fp.mylib.MyMenu;

/**
 * La classe {@code Main} viene utilizzata per eseguire l'applicazione contenendo tutti i metodi 
 * principali che servono per avviare e far funzionare l'applicazione.
 *
 * <p>La classe {@code Main} implementa l'interfaccia {@link Serializable} che viene utilizzata 
 * per serializzare le informazioni che verranno salvate su file e deserializzare le informazioni caricate da file.</p> 
 *
 * @author Lorenzo
 */
public class Main implements Serializable {
/**
 * La costante serialVersionUID viene usata durante la serializzazione e la deserializzazione della classe. 	
 *
 * <p>Il valore corrente della costante è: 2L.</p>
 */
		private static final long serialVersionUID = 2L;
/**
 * La costante msgMenuSceltoEsci viene usata per stampare a video un messaggio per avvisare l’utente che ha deciso di non impostare 
 * le variabili dell’ascensore con nessuno dei tre modi possibili uscendo dal menù per cui la simulazione dell’ascensore non verrà effettuata. 	
 *
 * <p>Il valore corrente della costante è: "L'Utente ha deciso di non effettuare nessuna operazione per impostare le variabili dell'ascensore 
 * per cui è inutile effettuare la simulazione dell'ascensore.".</p>
 */
	private static final String msgMenuSceltoEsci = "L'Utente ha deciso di non effettuare nessuna operazione per impostare le variabili dell'ascensore per cui è inutile effettuare la simulazione dell'ascensore.";
/**
 * La costante msgPianoPartenzaDestinazioneUguali viene usata per avvisare l’utente che il piano di partenza e il piano di destinazione  
 * del passeggero che ha inserito hanno lo stesso valore quando dovrebbero avere due valori diversi.
 *
 * <p>Il valore corrente della costante è: "Attenzione: il piano di partenza del passeggero deve essere diverso dal piano di destinazione 
 * del passeggero.\nRiprovare inserendo due valori diversi.".</p>>
 */
	private static final String msgPianoPartenzaDestinazioneUguali = "Attenzione: il piano di partenza del passeggero deve essere diverso dal piano di destinazione del passeggero.\nRiprovare inserendo due valori diversi.";
/**
 * La costante msgFileEsiste viene usata per avvisare l’utente che il file utilizzato per salvare su file e caricare da file 
 * lo stato attuale dell’ascensore esiste e può essere utilizzato.
 *
 * <p>Il valore corrente della costante è: "Il file su cui si salvano le variabili dell'ascensore esiste\nE può essere utilizzato 
 * per salvare e caricare su file le variabili dell'ascensore tramite la simulazione dell'ascensore.".</p>
 */
	private static final String msgFileEsiste = "Il file su cui si salvano le variabili dell'ascensore esiste\nE può essere utilizzato per salvare e caricare su file le variabili dell'ascensore tramite la simulazione dell'ascensore.";
/**
 * La costante msgFileNonEsiste viene usata per avvisare l’utente che il file, utilizzato  per salvare su file e caricare da file 
 * lo stato attuale dell’ascensore, non esiste e per essere utilizzato deve essere prima creato con metodi appositi.
 *	 *
 * <p>Il valore corrente della costante è: "Attenzione: Il file su cui si salvano le variabili dell'ascensore non esiste
 * \nE non può essere utilizzato per cui prima il file deve essere creato con  metodi appositi salvando lo stato attuale dell'ascensore.".</p>
 */
	private static final String msgFileNonEsiste = "Attenzione: Il file su cui si salvano le variabili dell'ascensore non esiste\nE non può essere utilizzato per cui prima il file deve essere creato con  metodi appositi salvando lo stato attuale dell'ascensore.";
/**
 * La costante minValNumeroChiamateRandom  viene usata  nel metodo  dove si chiede all’utente di inserire un valore  che sia maggiore o
 * uguale alla costante, che poi verrà usato  nel metodo che inizializza il set delle variabili dell’ascensore estraendo   un valore a caso tra una costante e il valore scelto dall’utente  per quanto riguarda il numero di chiamate effettuate dai passeggeri all’ascensore.
 *
 * <p>Il valore corrente della costante è: 5.</p>
 */
	private static final int minValNumeroChiamateRandom = 5;
/**
 * La costante minValNumeroPasseggeriRandom  viene usata  nel metodo  dove si chiede all’utente di inserire un valore  che sia maggiore o 
 * uguale alla costante, che poi verrà usato  nel metodo che inizializza il set delle variabili dell’ascensore estraendo   un valore a caso tra una costante e il valore scelto dall’utente  per quanto riguarda il numero di passeggeri presenti sull’ascensore.
 *
 * <p>Il valore corrente della costante è: 3.</p>
 */
	private static final int minValNumeroPasseggeriRandom = 3;
/**
 * La costante minValNumeroPianiRandom  viene usata  nel metodo  dove si chiede all’utente di inserire un valore  che sia maggiore o 
 * uguale alla costante, che poi verrà usato  nel metodo che inizializza il set delle variabili dell’ascensore estraendo   un valore a caso tra una costante e il valore scelto dall’utente  per quanto riguarda il numero di piani percorribili dall’ascensore.
 *
 * <p>Il valore corrente della costante è: 10.</p>
 */
	private static final int minValNumeroPianiRandom = 10;
/**
 * La costante minValPortataMassimaRandom  viene usata  nel metodo  dove si chiede all’utente di inserire un valore  che sia maggiore o 
 * uguale alla costante, che poi verrà usato  nel metodo che inizializza il set delle variabili dell’ascensore estraendo   un valore a caso tra una costante e il valore scelto dall’utente  per quanto riguarda la portata massima dell’ascensore.
 *
 * <p>Il valore corrente della costante è: 7.</p>
 */
	private static final int minValPortataMassimaRandom = 7;
/**
 * La costante msgTrattini viene usata per stampare a video una stringa di trattini utilizzata come separatore 
 * tra i diversi messaggi stampati a video. 	
 *
 * <p>Il valore corrente della costante è: "--------------------------------".</p>
 */
	private static final String msgTrattini = "--------------------------------";
/**
 * La costante msgFileNonEliminato viene usata per stampare a video un messaggio per avvisare l’utente che l’eliminazione  
 * del file su cui si salvano e da cui si caricano le variabili dell’ascensore non è stato eliminato con successo. 	
 *
 * <p>Il valore corrente della costante è: "Attenzione: Il file su cui si salvano le variabili dell'ascensore 
 * non è stato eliminato con successo.".</p>
 */
	private static final String msgFileNonEliminato = "Attenzione: Il file su cui si salvano le variabili dell'ascensore non è stato eliminato con successo.";
/**
 * La costante msgFileEliminato viene usata per stampare a video un messaggio per avvisare l’utente che l’eliminazione  
 * del file su cui si salvano e da cui si caricano le variabili dell’ascensore è stato eliminato con successo. 	
 *
 * <p>Il valore corrente della costante è: "Il file su cui si salvano le variabili dell'ascensore è stato eliminato con successo.".</p>
 */
	private static final String msgFileEliminato = "Il file su cui si salvano le variabili dell'ascensore è stato eliminato con successo.";
/**
 * La costante msgCaricareAttributiAscensoreSetRandom  viene usata per stampare a video un messaggio per avvisare 
 * l’utente che le variabili dell’ascensore verranno impostate con un set  di variabili generate randomicamente. 	
 *
 * <p>Il valore corrente della costante è: "Impostazione delle variabili dell'ascensore tramite un set di variabili generate randomicamente.".</p>
 */
	private static final String msgCaricareAttributiAscensoreSetRandom = "Impostazione delle variabili dell'ascensore tramite un set di variabili generate randomicamente.";
/**
 * La costante msgCaricareAscensoreFile  viene usata per stampare a video un messaggio per avvisare l’utente che le variabili del
 * l’ascensore verranno impostate con le variabili caricate da un file. 	
 *
 * <p>Il valore corrente della costante è: "Impostazione delle variabili dell'ascensore caricandole da file.".</p>
 */
	private static final String msgCaricareAscensoreFile = "Impostazione delle variabili dell'ascensore caricandole da file.";
/**
 * La costante msgImpostareAttributiAscensoreSenzaCaricareFile  viene usata per stampare a video un messaggio per avvisare 
 * l’utente che sta per impostare le variabili senza impostarle con quelle caricate da un file. 
 *
 * <p>Il valore corrente della costante è: "Impostazione delle variabili dell'ascensore tramite l'utente senza caricarle dal file: ".</p>
 */
	private static final String msgImpostareAttributiAscensoreSenzaCaricareFile = "Impostazione delle variabili dell'ascensore tramite l'utente senza caricarle dal file: ";
/**
 * La costante msgPortataMassimaRandom vien usata per stampare a video un messaggio per avvisare l’utente che deve inserire un valore 
 * che poi verrà usato per settare la portata massima dell’ascensore estraendo un valore a caso tra 7 e il valore apppena inserito. 	
 *
 * <p>Il valore corrente della costante è: "Inserire un valore  che sia maggiore o uguale a 7, che verrà utilizzato per settare 
 * la portata massima dell'ascensore\n Estraendo un valore a caso dall'intervallo composto dal valore minimo della portata massima 
 * e il valore massimo che si sta settando: ".</p>
 */
	private static final String msgPortataMassimaRandom = "Inserire un valore  che sia maggiore o uguale a 7, che verrà utilizzato per settare la portata massima dell'ascensore\n Estraendo un valore a caso dall'intervallo composto dal valore minimo della portata massima e il valore massimo che si sta settando: ";
/**
 * La costante msgNumeroPianiRandom vien usata per stampare a video un messaggio per avvisare l’utente che deve inserire un valore 
 * che poi verrà usato per settare il numero di piani percorribili dall’ascensore estraendo un valore a caso tra 10 e il valore appena inserito. 	
 *
 * <p>Il valore corrente della costante è: "Inserire un valore  che sia maggiore o uguale a 10, che verrà utilizzato per settare 
 * il numero di piani percorribili dall'ascensore\n Estraendo un valore a caso dall'intervallo composto dal valore minimo del numero di piani
 * e il valore massimo che si sta settando: ".</p>
 */
	private static final String msgNumeroPianiRandom ="Inserire un valore  che sia maggiore o uguale a 10, che verrà utilizzato per settare il numero di piani percorribili dall'ascensore\n Estraendo un valore a caso dall'intervallo composto dal valore minimo del numero di piani e il valore massimo che si sta settando: ";
/**
 * La costante msgNumeroChiamateRandom vien usata per stampare a video un messaggio per avvisare l’utente che deve inserire un valore 
 * che poi verrà usato per settare il numero di chiamate effettuate dai passeggeri all’ascensore 
 * estraendo un valore a caso tra 5 e il valore appena inserito. 	
 *
 * <p>Il valore corrente della costante è: "Inserire un valore  che sia maggiore o uguale a 5, che verrà utilizzato per settare 
 * il numero di chiamate effettuate dai passeggeri all'ascensore\n Estraendo un valore a caso dall'intervallo composto dal valore minimo 
 * del numero di chiamate e il valore massimo che si sta settando: ".</p>
 */
	private static final String msgNumeroChiamateRandom = "Inserire un valore  che sia maggiore o uguale a 5, che verrà utilizzato per settare il numero di chiamate effettuate dai passeggeri all'ascensore\n Estraendo un valore a caso dall'intervallo composto dal valore minimo del numero di chiamate e il valore massimo che si sta settando: ";
/**
 * La costante msgNumeroPasseggeriRandom vien usata per stampare a video un messaggio per avvisare l’utente che deve inserire un valore 
 * che poi verrà usato per settare il numero di passeggeri presenti sull’ascensore estraendo un valore a caso tra 3 e il valore apppena inserito. 	
 *
 * <p>Il valore corrente della costante è: "Inserire un valore  che sia maggiore o uguale a 3, che verrà utilizzato per settare 
 * il numero di passeggeri presenti sull'ascensore\n Estraendo un valore a caso dall'intervallo composto 
 * dal valore minimo del numero di passeggeri e il valore massimo che si sta settando: ".</p>
 */
	private static final String msgNumeroPasseggeriRandom = "Inserire un valore  che sia maggiore o uguale a 3, che verrà utilizzato per settare il numero di passeggeri presenti sull'ascensore\n Estraendo un valore a caso dall'intervallo composto dal valore minimo del numero di passeggeri e il valore massimo che si sta settando: ";
/**
 * La costante TITOLO viene usata come titolo del menù stampato  a video per far scegliere all’utente quale operazione vuole effettuare. 	
 *
 * <p>Il valore corrente della costante è: "Opzioni effettuabili per impostare le variabili dell'ascensore da utilizzare durante 
 * la simulazione dell'ascensore: ".</p>
 */
	private static final String TITOLO = "Opzioni effettuabili per impostare le variabili dell'ascensore da utilizzare durante la simulazione dell'ascensore: ";
/**
 * La costante OPZIONI  à un array di costanti utilizzate come opzioni del menù stampato  a video per far scegliere 
 * all’utente quale operazione vuole effettuare. 	
 *
 * <p>Il valore corrente dell’array che forma la costante è:  Impostazione delle variabili dell'ascensore  tramite utente.";  
 * "Caricamento da file delle variabili dell'ascensore.";  
 * "Caricamento del set delle variabili dell'ascensore creato estraendo valori a caso dall'intervallo
 * \n	compreso tra il valore minimo e quello massimo impostato dall'utente.".</p>
 */
	private static final String[] OPZIONI = {
		"Impostazione delle variabili dell'ascensore  tramite utente.",
		"Caricamento da file delle variabili dell'ascensore.",
		"Caricamento del set delle variabili dell'ascensore creato estraendo valori a caso dall'intervallo\n	compreso tra il valore minimo e quello massimo impostato dall'utente."
	};
/**
 * La costante msgEliminareFile viene usata  per stampare a video un messaggio per chiedere all’utente se desidera o meno eliminare 
 * il file su cui si salvano e da cui si caricano le variabili dell’ascensore. 	
 *
 * <p>Il valore corrente della costante è: "Se si desidera eliminare il file su cui si salvano le variabili del
 * l'ascensore scrivere 1 altrimenti scrivere 0: ".</p>
 */
	private static final String msgEliminareFile = "Se si desidera eliminare il file su cui si salvano le variabili dell'ascensore scrivere 1 altrimenti scrivere 0: ";
/**
 * La costante msgNonValido viene usata per stampare a video un messaggio per avvisare l’utente che l’input inserito da tastiera 
 * non è valido e deve riprovare inserendo 1 o 0. 	
 *
 * <p>Il valore corrente della costante è: "Attenzione: input non valido, riprovare inserendo 1 o 0.".</p>
 */
	private static final String msgNonValido = "Attenzione: input non valido, riprovare inserendo 1 o 0.";
/**
 * La costante msgPianoDestinazione viene usata  per stampare a video un messaggio per chiedere all’utente 
 * di inserire tramite tastiera il valore del piano di destinazione di quel passeggero. 	
 *
 * <p>Il valore corrente della costante è: = "Inserire il valore del piano di destinazione 
 * per il passeggero che vuole prendere l'ascensore: ".</p>
 */
	private static final String  msgPianoDestinazione = "Inserire il valore del piano di destinazione per il passeggero che vuole prendere l'ascensore: ";
/**
 * La costante msgPianoPartenza viene usata  per stampare a video un messaggio per chiedere all’utente 
 * di inserire tramite tastiera il valore del piano di partenza di quel passeggero. 	
 *
 * <p>Il valore corrente della costante è: = "Inserire il valore del piano di partenza per il passeggero che vuole prendere l'ascensore: ".</p>
 */
	private static final String msgPianoPartenza = "Inserire il valore del piano di partenza per il passeggero che vuole prendere l'ascensore: ";
/**
 * La costante msgNumeroChiamate usata  per stampare a video un messaggio per chiedere all’utente di inserire 
 * tramite tastiera il valore del numero di chiamate da effettuare all’ascensore. 	
 *
 * <p>Il valore corrente della costante è: "Inserire il valore del numero di chiamate da effettuare all'ascensore: ".</p>
 */
	private static final String msgNumeroChiamate = "Inserire il valore del numero di chiamate da effettuare all'ascensore: ";
/**
 * La costante minValPianoIniziale viene utilizzata come valore minimo che l’utente può inserire da tastiera quando scrive 
 * il valore del piano iniziale da cui inizia a muoversi l’ascensore. 	
 *
 * <p>Il valore corrente della costante è: 0.</p>
 */
	private static final int minValPianoIniziale = 0;
/**
 * La costante msgPianoIniziale  viene usata  per stampare a video un messaggio per chiedere all’utente 
 * di inserire tramite tastiera il valore del piano iniziale da cui inizia a muoversi l’ascensore. 	
 *
 * <p>Il valore corrente della costante è: "Inserire il valore del piano iniziale da cui parte l'ascensore, 
 * inserendo un valore compreso tra 0 e il numero di piani inserito: ".</p>
 */
	private static final String msgPianoIniziale = "Inserire il valore del piano iniziale da cui parte l'ascensore, inserendo un valore compreso tra 0 e il numero di piani inserito: ";
/**
 * La costante minValNumeroPiani  viene utilizzata come valore minimo che l’utente può inserire da tastiera 
 * quando scrive il valore del numero di piani percorribili dall’ascensore. 	
 *
 * <p>Il valore corrente della costante è: 10.</p>
 */
	private static final int minValNumeroPiani = 10;
/**
 * La costante msgNumeroPiani  viene usata  per stampare a video un messaggio per chiedere all’utente di inserire 
 * tramite tastiera il valore del numero di piani percorribili dall’ascensore. 	
 *
 * <p>Il valore corrente della costante è: "Inserire il valore del numero di piani che l'ascensore può percorrere, 
 * inserendo almeno un valore di 10 piani: ".</p>
 */
	private static final String msgNumeroPiani = "Inserire il valore del numero di piani che l'ascensore può percorrere, inserendo almeno un valore di 10 piani: ";
/**
 * La costante minValPortataMassima viene utilizzata come valore minimo che l’utente può inserire da tastiera 
 * quando scrive il valore della portata massima dell’ascensore. 	
 *
 * <p>Il valore corrente della costante è: 1.</p>
 */
	private static final int minValPortataMassima = 1;
/**
 * La costante msgPortataMassima  viene usata  per stampare a video un messaggio per chiedere all’utente di inserire 
 * tramite tastiera il valore della portata massima dell’ascensore. 	
 *
 * <p>Il valore corrente della costante è: "Inserire il valore della portata massima di persone dell'ascensore, 
 * inserendo almeno un valore di 1 persona: ".</p>
 */
	private static final String msgPortataMassima = "Inserire il valore della portata massima di persone dell'ascensore, inserendo almeno un valore di 1 persona: ";
/**
 * La costante msgBenvenuto viene usata per stampare a video un messaggio di benvenuto per avvisare l’utente che viene stampato 
 * una volta che il programma viene eseguito dando il benvenuto all’utente nella simulazione dell’ascensore. 	
 *
 * <p>Il valore corrente della costante è: "Benvenuti nella simulazione dell'ascensore.".</p>
 */
	private static final String msgBenvenuto = "Benvenuti nella simulazione dell'ascensore.";
/**
 * L'ascensore utilizzato per effettuare la simulazione dell'ascensore durante l'uso dell'applicazione, 
 * costruito passando al costruttore parametri con valori nulli che saranno impostati durante l'esecuzione dell'applicazione.
 */
	private static Ascensore ascensore = new Ascensore(0, 0, 0);
	
/**
 *  Il metodo {@code main} è il punto di ingresso principale dell'applicazione, chiamandolo all'avvio del programma che fa iniziare 
 * il programma eseguendo tutte le operazioni principali dell’applicazione.
 *
 * <p>Il metodo prima di effettuare delle operazioni, effettua uno stato di preparazione costruendo diversi oggetti di diverso tipo 
 * che verranno utilizzati duranti l’esecuzione del metodo e effettua la dichiarazione delle variabili di diverso tipo 
 * che verranno usate anch’esse durante l’esecuzione del metodo.</p>
 *
 * <p>Inizialmente viene creato un oggetto {@code MyMenu} chiamato Menu passando i parametri TITOLO e OPZIONI; 
 * successivamente, vengono dichiarate due variabili intere: scegli e numeroChiamate; 
 * Infine viene creato un oggetto {@code File} chiamato fileAscensore utilizzando il parametro "fileAscensore.txt" per gestire 
 * il salvataggio e il caricamento dello stato dell'oggetto Ascensore chiamato ascensore. </p>
 *
 * <p>Poi il metodo inizia ad effettuare diverse operazioni per impostare le variabili dell’ascensore per poi far partire la simulazione  
 * dell’ascensore solo dopo aver eseguito il metodo {@code stampareBenvenutoConVerificaEsistenzaFile} passando il fileAscensore che stampa a video 
 * un messaggio di  benvenuto per l’utente e poi stampa a video un messaggio che avvisa l’utente se esiste o meno il file.</p>
 *
 * <p>Successivamente tramite il metodo {@code scegli} della classe {@code MyMenu} si chiede all’utente con quale dei tre possibili modi vuole 
 * impostare le variabili dell’ascensore impostando il valore della variabile scegli con il valore inserito tramite tastiera dall’utente.</p>
 *
 * <p> tramite i diversi casi di uno switch-cases  basato sul valore della variabile scegli che contien la scelta dell’utente, si esegue 
 * il  metodo associato al modo con cui l’utente  vuole impostare le variabili dell’ascensore per cui si potrebbe eseguire 
 * il metodo {@code impostareAttributiAscensoreSenzaCaricareFile } o il metodo  {@code impostareAttributiAscensoreConVariabiliCaricateDaFile} o il metodo {@code impostareAttributiAscensoreSetRandom} 
 * impostando il valore della variabile numeroChiamate con il valore restituito da uno dei tre metodi.</p>
 *
 * <p>Infine, se il valore della variabile  sceglii è diversa da 0 si esegue il metodo stampareStatoAscensore della classe Ascensore 
 * per stampare a video lo stato attuale dell’ascensore per poi eseguire il metodo simulazioneAscensore della classe Ascensore per far partire 
 * la simulazione dell’ascensore per poi chiedere all’utente se vuole eliminare il file tramite il metodo {@code eliminazioneFileAscensoreSceltaUtente} 
 * altrimenti se il valore della variabile scegli è pari a 0 significa che l’utente ha deciso di uscire dal menù senza scegliere un modo 
 * per impostare le variabili dell’ascensore per cui si stampa un messaggio per avvisare l’utente.</p>
 * 
 * @param args Un array di stringhe che rappresenta i parametri della riga di comandoCHE possono essere utilizzati 
 * per configurare il comportamento del programma all'avvio.
 */
	public static void main(String[] args) {
		MyMenu menu = new MyMenu(TITOLO, OPZIONI);
		int scegli = 0, numeroChiamate = 0;
		File fileAscensore = new File("Ascensore.txt");
		stampareBenvenutoConVerificaEsistenzaFile(fileAscensore);
		scegli = menu.scegli();
		switch(scegli) {
			case 1: {
				//IMPOSTARE VARIABILI ASCENSORE SENZA CARICARE DA FILE
				numeroChiamate = impostareAttributiAscensoreSenzaCaricareFile(ascensore, numeroChiamate);
				break;
			}
			case 2: {
				//CARICARE ASCENSORE DA FILE
				numeroChiamate = impostareAttributiAscensoreConVariabiliCaricateDaFile(ascensore, numeroChiamate, fileAscensore);
				break;
			}
			case 3: {
				//IMPOSTARE LE VARIABILI DELL'ASCENSORE CON IL SET DI VARIABILI
				numeroChiamate = impostareAttributiAscensoreSetRandom(ascensore, numeroChiamate);
				break;
			}
		}
		if(scegli != 0) {
			ascensore.stampareStatoAscensore(numeroChiamate);
			ascensore.simulareAscensore(fileAscensore);
			eliminazioneFileAscensoreSceltaUtente(fileAscensore);
		}
		else {
			System.out.println(msgMenuSceltoEsci);
		}
	}

/** 
 * Il metodo {@code impostareAttributiAscensoreSenzaCaricareFile} permette di impostare manualmente le variabili dell'ascensore 
 * senza caricarle da un file. 
 * 
 * <p>Prima di effettuare l’input tramite l’utente il metodo stampa a video un messaggio avvisando l’utente che sta 
 * per impostare manualmente le variabili dell’ascensore tramite input senza caricarle da un file.</p> 
 * 
 * <p>L'utente è guidato attraverso una serie di input per configurare la portata massima dell’ascensore il numero di piani percorribili 
 * dall’ascensore il piano iniziale da cui inizia a muoversi l’ascensore e il numero di chiamate effettuate dai passeggeri all’ascensore,
 *  utilizzando i diversi metodi della classe {@code InputDati} per leggere l'input da tastiera di valori interi.</p> 
 * 
 * <p>Le chiamate effettuate all’ascensore dai passeggeri vengono aggiunte all'ascensore in base ai piani di partenza e destinazione 
 * specificati dall'utente che deve stare attento a inserire un valore del piano di partenza del passeggero 
 * diverso dal piano di destinazione del passeggero.</p> 
 *
 * @param ascensore L'oggetto ascensore di tipo Ascensore le cui variabili devono essere impostate dall’utente. 
 *
 * @param numeroChiamate Il numero di chiamate effettuate dai passeggeri all’ascensore da impostare. 
 *
 * @return Il valore aggiornato del numero di chiamate effettuate dai passeggeri all’ascensore. 
 */
	private static int impostareAttributiAscensoreSenzaCaricareFile(Ascensore ascensore, int numeroChiamate) {
		System.out.println(msgImpostareAttributiAscensoreSenzaCaricareFile);
		int portataMassima, numeroPiani, pianoIniziale, valido;
		int pianoPartenza = 0, pianoDestinazione = 0 ;
		portataMassima = InputDati.leggiInteroConMinimo(msgPortataMassima, minValPortataMassima);
		numeroPiani = InputDati.leggiInteroConMinimo(msgNumeroPiani, minValNumeroPiani);
		pianoIniziale = InputDati.leggiIntero(msgPianoIniziale, minValPianoIniziale, numeroPiani);
		ascensore.setPortataMassima(portataMassima);
		ascensore.setNumeroPiani(numeroPiani);
		ascensore.setPianoAttuale(pianoIniziale);
		numeroChiamate = InputDati.leggiInteroPositivo(msgNumeroChiamate);
		for(int i = 1; i <= numeroChiamate; i++) {
			valido = 0;
			do {
				pianoPartenza = InputDati.leggiIntero(msgPianoPartenza, minValPianoIniziale, numeroPiani);;
				pianoDestinazione = InputDati.leggiIntero(msgPianoDestinazione, minValPianoIniziale, numeroPiani);;
				if(pianoPartenza != pianoDestinazione) {
					valido = 1;
				}
				else {
					System.out.println(msgPianoPartenzaDestinazioneUguali);
				}
			} while(valido == 0);
			ascensore.aggiungereChiamataAscensore(pianoPartenza, pianoDestinazione );
		}	
		return numeroChiamate;
	}
	
/**
 * Il metodo {@code impostareAttributiAscensoreConVariabiliCaricateDaFile} carica lo stato dell'ascensore da un file e gestisce le chiamate 
 * effettuate dai passeggeri all’ascensore che sono in sospeso. 
 *
 * <p>Il metodo prima di caricare lo stato dell’ascensore dal file stampa a video un messaggio per l’utente avvisandolo che le variabili 
 * dell’ascensore verranno impostate con lo stato dell’ascensore caricato dal file.</p>
 *
 * <p>Se il file non contiene chiamate effettuate dai passeggeri all’ascensore e non sono presenti passeggeri sull'ascensore, 
 * l'utente può aggiungere nuove chiamate effettuate dai passeggeri all’ascensore tramite input stando attento a inserire un valore 
 * per il piano di partenza del passeggero diverso dal valore del piano di destinazione del passeggero,
 *  utilizzando i diversi metodi della classe {@code InputDati} per leggere l'input da tastiera di valori interi.</p> 
 *
 * <p>Mentre se sull’ascensore sono già presenti dei passeggeri e le code delle chiamate effettuate all’ascensore sono vuote, il valore 
 * del numero di chiamate restituito è pari a 0.</p>
 *
 *  <p>Mentre  se sull'ascensore non sono presenti passeggeri ma le code delle chiamate effetuate all'ascensore contengono dei passeggeri 
 *  in attesa di salire sull'ascensore, il valore del numero delle chiamate restituito è pari alla somma delle dimensioni 
 *  delle due code delle chiamate.</p>
 *
 * @param ascensore L'oggetto ascensore di tipo Ascensore su cui caricare lo stato dell’ascensore caricato dal file.
 *
 * @param fileAscensore Il file da cui caricare lo stato dell'ascensore.
 *
 * @param numeroChiamate Il numero di chiamate effettuate dai passeggeri all’ascensore da impostare.
 *
 * @return Il valore aggiornato del numero di chiamate effettuate dai passeggeri all’ascensore.
 */
	private static int impostareAttributiAscensoreConVariabiliCaricateDaFile(Ascensore ascensore, int numeroChiamate, File fileAscensore) {
		 System.out.println(msgCaricareAscensoreFile);
		int pianoPartenza = 0, pianoDestinazione = 0,valido;
		 ascensore.caricareAscensoreFile(fileAscensore);
		if(ascensore.getCodaUp().isEmpty() == true && ascensore.getCodaDown().isEmpty() == true && ascensore.getPasseggeri().isEmpty() == true) {
			numeroChiamate = InputDati.leggiInteroPositivo(msgNumeroChiamate);
			for(int i = 1; i <= numeroChiamate; i++) {
				valido = 0;
				do {
					pianoPartenza = InputDati.leggiIntero(msgPianoPartenza, minValPianoIniziale, ascensore.getNumeroPiani());;
					pianoDestinazione = InputDati.leggiIntero(msgPianoDestinazione, minValPianoIniziale, ascensore.getNumeroPiani());;
					if(pianoPartenza != pianoDestinazione) {
						valido = 1;
					}
					else {
						System.out.println(msgPianoPartenzaDestinazioneUguali);
					}
				} while(valido == 0);
				ascensore.aggiungereChiamataAscensore(pianoPartenza, pianoDestinazione );
			}
		}
		else if(ascensore.getCodaUp().isEmpty() == true && ascensore.getCodaDown().isEmpty() == true && ascensore.getPasseggeri().isEmpty() == false) {
			numeroChiamate = 0;
		}
		else {
			numeroChiamate = ascensore.getCodaUp().size() + ascensore.getCodaDown().size();
		}
		return numeroChiamate;
	}
	
/**
 * Il metodo {@code impostareAttributiAscensoreSetRandom} viene usato per impostare le variabili dell’ascensore con un set di variabili 
 * con valori estratti a caso dall’intervallo compreso tra il valore minimo e il valore massimo impostato dall’utente. 	
 *
 * <p>Il metodo prima di procedere, stampa a video un messaggio per l’utente avvisandolo che le variabili dell’ascensore 
 * verranno settate con un valore estratto a caso dall’intervallo  compreso tra il valore minimo e il valore massimo 
 * impostato dall’utente.</p>
 *
 * <p>Il metodo chiede all’utente di impostare un valore che verrà usato per impostare la portata massima dell’ascensore il cui valore 
 * viene estratto a caso dall’intervallo compreso tra 7 e il valore impostato  
 * tramite  il metodo  {@code inizializzareStatoInizialeAscensoreRandom} della classe {@code Ascensore}.</p>
 *
  * <p>Il metodo chiede all’utente di impostare un valore che verrà usato per impostare il numero di piani percorribili dall’ascensore 
 * il cui valore viene estratto a caso dall’intervallo compreso tra 10  e il valore impostato  
 * tramite  il metodo  {@code inizializzareStatoInizialeAscensoreRandom} della classe {@code Ascensore}.</p>
 *
 * <p>Il metodo chiede all’utente di impostare un valore che verrà usato per impostare il numero di chiamate effettuate dai passeggeri 
 * all’ascensore il cui valore viene estratto a caso dall’intervallo compreso tra 5 e il valore impostato  
 * tramite  il metodo  {@code inizializzareStatoInizialeAscensoreRandom} della classe {@code Ascensore}.</p>
 *
 * <p>Il metodo chiede all’utente di impostare un valore che verrà usato per impostare il numero di passeggeri presenti sull’ascensore 
 * il cui valore viene estratto a caso dall’intervallo compreso tra 3 e il valore impostato  
 * tramite  il metodo  {@code inizializzareStatoInizialeAscensoreRandom} della classe {@code Ascensore}.</p>
 *
 * @param ascensore L'oggetto ascensore di tipo Ascensore le cui variabili devono essere impostate dal metodo.
 *
 * @param numeroChiamate Il numero delle chiamate  effettuate  all’ascensore che deve essere impostato dal metodo.
 *
 * @return Il valore aggiornato del numero delle chiamate  effettuate  all’ascensore.
 */
	private static int impostareAttributiAscensoreSetRandom(Ascensore ascensore, int numeroChiamate) {
		System.out.println(msgCaricareAttributiAscensoreSetRandom);
		int portataMassimaRandom = InputDati.leggiInteroConMinimo(msgPortataMassimaRandom, minValPortataMassimaRandom);
		int numeroPianiRandom = InputDati.leggiInteroConMinimo(msgNumeroPianiRandom, minValNumeroPianiRandom);
		int numeroChiamateRandom = InputDati.leggiInteroConMinimo(msgNumeroChiamateRandom, minValNumeroChiamateRandom);
		int numeroPasseggeriRandom = InputDati.leggiInteroConMinimo(msgNumeroPasseggeriRandom, minValNumeroPasseggeriRandom);
		numeroChiamate = ascensore.inizializzareStatoInizialeAscensoreRandom(portataMassimaRandom, numeroPianiRandom, numeroChiamateRandom , numeroPasseggeriRandom );
		return numeroChiamate;
	}

/**
 * Il metodo {@code stampareBenvenutoConVerificaEsistenzaFile} stampa un messaggio di benvenuto all'interno di due stringhe di trattini, 
 * e informa l'utente se il file esiste o meno.
 * 	
 * @param fileAscensore Il file utilizzato per salvare e caricare le variabili dell'ascensore.
 * Il metodo verifica l'esistenza di questo file.
 */
	private static void stampareBenvenutoConVerificaEsistenzaFile(File fileAscensore) {
		System.out.println(msgTrattini);
		System.out.println(msgBenvenuto);
		if(fileAscensore.exists() == true) {
			System.out.println(msgFileEsiste);
		} else {
			System.out.println(msgFileNonEsiste);
		}
		System.out.println(msgTrattini);
	}
	
/**
 * Il metodo {@code eliminazioneFileAscensoreSceltaUtente} viene usato per chiedere all’utente se vuole eliminare 
 * il file utilizzato per salvare su file e caricare da file le variabili dell’ascensore, 
 * e se l’utente decide di farlo il file viene eliminato.
 *
 * <p>Come prima operazione tramite il metodo {@code sceltaUtenteEffettuata} si chiede all’utente se vuole eliminare o meno 
 * il file  utilizzato per salvare su file e caricare da file le variabili dell’ascensore, 
 * salvando la scelta dell’utente in una variabile locale del metodo.</p> 	
 *
* <p>Poi se l’utente ha scelto di eliminare il file, esso viene  eliminato tramite il metodo {@code delete} che ritorna un valore booleano 
* di vero o falso a seconda che l’eliminazione del file sia andata a buon fine o meno stampando a video  un messaggio 
* per avvisare l’utente seguito da una stringa di trattini.</p>
 *
  *<p>Mentre se l’utente ha deciso di non eliminare il file, esso non viene eliminato e si stampa a video una stringa di trattini .</p>
 *
 * @param fileAscensore Il file utilizzato per salvare su file e caricare da file le variabili dell’ascensore, 
 * che viene eliminato se l’utente decide di farlo.
 */
	private static void eliminazioneFileAscensoreSceltaUtente(File fileAscensore) {
		int delete = 0;
		delete = sceltaEffettuataUtente(msgEliminareFile);
		if(delete == 1) {
			if(fileAscensore.delete()) {
				System.out.println(msgFileEliminato);
				System.out.println(msgTrattini);
			}
			else {
				System.out.println(msgFileNonEliminato);
				System.out.println(msgTrattini);
			}
		}
		else {
			System.out.println(msgTrattini);
		}
	}
	
/**
 * Il metodo {@code sceltaEffettuataUtente} viene usato per far compiere all'utente 
 * una scelta relativa a far compiere o meno una determinata operazione al programma. 	
 *
 * <p>L'utente inserisce un valore tramite tastiera utilizzando il metodo {@code leggiIntero} della classe {@code InputDati},
 * che viene verificato per cui se equivale a 1 o 0 quel valore viene restituito altrimenti si stampa un messaggio d'avviso per l'utente 
 * effettuando un'iterazione fino a che il valore Inserito dal'utente sia corretto.</p>
 *
 * @param message Il messaggio da passare al metodo {@code leggiIntero} della classe {@code InputDati} da utilizzare come messaggio 
 * per avvisarE l'utente riguardo quale operazione verrà eseguita o meno a seconda della scelta effettuata. 
 *
 * @return Il valore di 1 o 0 impostato dall'utente per compiere una scelta, 
 * dove 1 equivale a true per cui si esegue quell'operazione mentre 0 equivale a false per cui non si esegue quell'operazione. 
 */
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
