package it.unibs.fp.Ascensore;
import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.PriorityQueue;
import java.util.Iterator;
import it.unibs.fp.mylib.EstrazioniCasuali;
import it.unibs.fp.mylib.InputDati;
import it.unibs.fp.mylib.ServizioFile;

/**
 * La classe {@code Ascensore} rappresenta l'ascensore 
 * su cui si spostano i passeggeri e viene usata per effettuare la simulazione dell'ascensore. .
 *
 * <p>La classe {@code Ascensore} implementa l'interfaccia {@link Serializable} che viene utilizzata 
 * per serializzare le informazioni che verranno salvate su file e deserializzare le informazioni caricate da file.</p>
 *
 * @author Lorenzo
 */
public class Ascensore implements Serializable{
/**
 * La costante serialVersionUID viene usata durante la serializzazione e la deserializzazione della classe. 	
 *
 * <p>Il valore corrente della costante è: 1L.</p>
 */
	private static final long serialVersionUID = 1L;
/**
 * La costante msgSimulazioneTerminataChiamataEmergenza viene usata  per indicare all’utente 
 * che la simulazione dell?ascensore è terminata a causa di una chiamata d’emergenza all’ascensore .
 *
 * <p>Il valore corrente della costante è: "Simulazione terminata perchè è stata effettuata una chiamata d'emergenza all'ascensore.".</p>
 */
	private static final String msgSimulazioneTerminataChiamataEmergenza = "Simulazione terminata perchè è stata effettuata una chiamata d'emergenza all'ascensore.";
/**
 * La costante msgChiamataEmergenza viene usata per chiedere all’utente se vuole effettuare  una chiamata d’emergenza all’ascensore.
 *
 * <p>Il valore corrente della costante è: "Se si desidera effettuare una chiamata d'emergenza all'ascensore 
 * a un determinato piano scrivere 1 altrimenti scrivere 0: ".</p>
 */
	private static final String msgChiamataEmergenza = "Se si desidera effettuare una chiamata d'emergenza all'ascensore a un determinato piano scrivere 1 altrimenti scrivere 0: ";
/**
 * La costante msgPianoEmergenza viene usata  per chiedere all’utente 
 * a quale piano a cui si troverà l’ascensore, vuole effettuare la chiamata d’emergenza all’ascensore.
 *
 * <p>Il valore corrente della costante è: "Inserire il valore del piano a cui si vuole effettuare la chiamata di emergenza dell'ascensore: ".</p>
 */
	private static final String msgPianoEmergenza = "Inserire il valore del piano a cui si vuole effettuare la chiamata di emergenza dell'ascensore: ";
/**
 * La costante msgChiamataEmergenzaEffettuata  viene usata  
 * per stampare a video a quale piano è stata effettuata la chiamata d’emergenza all’ascensore.
 *
 * <p>Il valore corrente della costante è: "Chiamata d'emergenza effettuata al ".</p>
 */
	private static final String msgChiamataEmergenzaEffettuata = "Chiamata d'emergenza effettuata al ";
/**
 * La costante msgPasseggeroSpostarsiAlto viene usata  per stampare a video 
 * lo spostamento di un  passeggero sull’ascensore che si muove verso l’alto.
 *
 * <p>Il valore corrente della costante è: "Questo passeggero vuole salire al %d° piano partendo dal %d° piano.".</p>
 */
	private static final String msgPasseggeroSpostarsiAlto = "Questo passeggero vuole salire al %d° piano partendo dal %d° piano.";
/**
 * La costante msgPasseggeroSpostarsiBasso viene usata  per stampare a video 
 * lo spostamento di un  passeggero sull’ascensore che si muove verso il basso.
 *
 * <p>Il valore corrente della costante è: "Questo passeggero vuole scendere al %d° piano partendo dal %d° piano.".</p>
 */
	private static final String msgPasseggeroSpostarsiBasso = "Questo passeggero vuole scendere al %d° piano partendo dal %d° piano.";
/**
 * La costante msgPasseggeriAttesaBasso viene usata per stampare a video il numero di passeggeri in attesa 
 * di salire sull’ascensore perché è pieno per spostarsi verso il basso.
 *
 * <p>Il valore corrente della costante è: " passeggeri in attesa di salire sull'ascensore per spostarsi 
 * verso il basso poichè l'ascensore è pieno: ".</p>
 */
	private static final String msgPasseggeriAttesaBasso = " passeggeri in attesa di salire sull'ascensore per spostarsi verso il basso poichè l'ascensore è pieno: ";
/**
 * La costante msgPasseggeriAttesaAlto viene usata per stampare a video il numero di passeggeri in attesa 
 * di salire sull’ascensore perché è pieno per spostarsi verso l’alto.
 *
 * <p>Il valore corrente della costante è: " passeggeri in attesa di salire sull'ascensore per spostarsi 
 * verso l’alto poichè l'ascensore è pieno: ".</p>
 */
	private static final String msgPasseggeriAttesaAlto = " passeggeri in attesa di salire sull'ascensore per spostarsi verso l'alto poichè l'ascensore è pieno: ";
/**
 * La costante msgEccezioniGenerateImpostazioneVariabiliAscensore viene usata per avvisare l'utente delle eccezioni generate 
 * durante l'impostazione delle variabili dell'ascensore con quelle caricate dal file.
 * 
 * <p>Il valore corrente della costante è: "Attenzione: eccezioni generate durante l'impostazione 
 * delle variabili dell'ascensore con quelle caricate da file: ".</p> 
 */
	private static final String msgEccezioniGenerateImpostazioneVariabiliAscensore ="Attenzione: eccezioni generate durante l'impostazione delle variabili dell'ascensore con quelle caricate da file: ";
/**
 * La costante msgClassCastExceptionAscensoreData viene usata  per avvisare l’utente 
 * che si è verificata un'eccezzione di tipo ClassCastException durante 
 * il casting da una classe a un'altra dell'oggetto caricato da file per impostare le variabili dell'ascensore con quelle caricate da file.
 *
 * <p>Il valore corrente della costante è: "Eccezione generata durante il casting dalla classe Object alla classe AscensoreData: ".</p>
 */
	private static final String msgClassCastExceptionAscensoreData = "Eccezione generata durante il casting dalla classe Object alla classe AscensoreData: ";
/**
 * La costante msgErroreFile viene usata 
 * per avvisare l’utente che il file da cui si sta tentando di caricare le variabili dell’ascensore non contiene dati validi.
 *
 * <p>Il valore corrente della costante è: "Errore: il file non contiene dati dell'ascensore validi.".</p>
 */
	private static final String msgErroreFile = "Errore: il file non contiene dati dell'ascensore validi.";
/**
 * La costante minValNumeroChiamate viene usata  nel metodo che inizializza il set delle variabili dell’ascensore estraendo 
 * un valore a caso tra la costante e il valore passato per quanto riguarda il numero delle chiamate effettuate all’ascensore.
 *
 * <p>Il valore corrente della costante è: 5.</p>
 */
	private static final int minValNumeroChiamate = 5;
/**
 * La costante minValNumeroPasseggeri viene usata  nel metodo che inizializza il set delle variabili dell’ascensore estraendo 
 * un valore a caso tra la costante e il valore passato per quanto riguarda il numero dei passeggeri presenti sull’ascensore.
 *
 * <p>Il valore corrente della costante è: 3.</p>
 */
	private static final int minValNumeroPasseggeri = 3;
/**
 * La costante minValPianoIniziale viene usata  nel metodo che inizializza il set delle variabili dell’ascensore estraendo 
 *  un valore a caso tra la costante e il valore passato per quanto riguarda il piano iniziale a cui si trova l’ascensore.
 *
 * <p>Il valore corrente della costante è: 0.</p>
 */
	private static final int minValPianoIniziale = 0;
/**
 * La costante minValNumeroPiani viene usata  nel metodo che inizializza il set delle variabili dell’ascensore estraendo 
 * un valore a caso tra la costante e il valore passato per quanto riguarda il numero dei piani che l’ascensore può percorrere.
 *
 * <p>Il valore corrente della costante è: 10.</p>
 */
	private static final int minValNumeroPiani = 10;
/**
 * La costante minValPortataMassima viene usata  nel metodo che inizializza il set delle variabili dell’ascensore estraendo 
 * un valore a caso tra la costante e il valore passato per quanto riguarda la portata massima dell’ascensore.
 *
 * <p>Il valore corrente della costante è: 7.</p>
 */
	private static final int minValPortataMassima = 7;
/**
 * La costante msgInterrompereSimulazioneSalvareAscensoreFile viene usata  durante la simulazione dell’ascensore per chiedere all’utente 
 * se vuole terminare la simulazione salvando i dati su file.
 *
 * <p>Il valore corrente della costante è: "Se si desidera interrompere la simulazione in questo punto salvando l'ascensore su file 
 * scrivere 1 altrimenti scrivere 0: ".</p>
 */
	private static final String msgInterrompereSimulazioneSalvareAscensoreFile = "Se si desidera interrompere la simulazione in questo punto salvando l'ascensore su file scrivere 1 altrimenti scrivere 0: ";
/**
 * La costante msgSalvareAscensoreSimulazione viene usata  per chiedere all’utente prima di iniziare la simulazione dell’ascensore, 
 * se vuole effettuare il salvataggio su file alla fine della simulaizone o in un putno specifico terminando 
 * la simulazione prima del suo reale termine.
 *
 * <p>Il valore corrente della costante è: "Se si desidera effettuare il salvataggio dell'ascensore su file durante la simulazione 
 * per interromperla in un punto specifico scrivere 1,\nAltrimenti scrivere 0 per salvare l'ascensore su filE alla fine della simulazione: ".</p>
 */
	private static final String msgSalvareAscensoreSimulazione = "Se si desidera effettuare il salvataggio dell'ascensore su file durante la simulazione per interromperla in un punto specifico scrivere 1,\nAltrimenti scrivere 0 per salvare l'ascensore su filE alla fine della simulazione: ";
/**
 * La costante msgNonValido viene usata  nel metodo utilizzato per far prendere delle scelte all’utente 
 * segnalando che ha inserito un input non valido dovendo riprovare con 1 o 0.
 *
 * <p>Il valore corrente della costante è: "Attenzione: input non valido, riprovare inserendo 1 o 0.".</p>
 */
	private static final String msgNonValido = "Attenzione: input non valido, riprovare inserendo 1 o 0.";
/**
 * La costante msgNumeroChiamateAscensore viene usata  nel metodo che stampa a video lo stato attuale dell’ascensore 
 * stampando il numero di chiamate effettuate all’ascensore.
 *
 * <p>Il valore corrente della costante è: "Al momento sono state effettuate %d chiamate all'ascensore:".</p>
 */
	private static final String msgNumeroChiamateAscensore = "Al momento sono state effettuate %d chiamate all'ascensore:";
/**
 * La costante msgNumeroPasseeggeriAscensore viene usata  nel metodo che stampa a video lo stato attuale dell’ascensore 
 * stampando il numero di passeggeri presenti sull’ascensore.
 *
 * <p>Il valore corrente della costante è: "Al momento ci sono %d passeggeri sull'ascensore.".</p>
 */
	private static final String msgNumeroPasseeggeriAscensore = "Al momento ci sono %d passeggeri sull'ascensore.";
/**
 * La costante msgStatoAscensorePartenza viene usata  nel metodo che stampa a video lo stato attuale dell’ascensore 
 * stampando lo stato di partenza dell’ascensore cioè stampando la portata massima, il numero dei piani e il piano iniziale dell’ascensore.
 *
 * <p>Il valore corrente della costante è: "Questo Ascensore ha una portata massima di %d persone, può muoversi sù e giù di %d piani partendo dal %d° piano.".</p>
 */
	private static final String msgStatoAscensorePartenza = "Questo Ascensore ha una portata massima di %d persone, può muoversi sù e giù di %d piani partendo dal %d° piano.";
/**
 * La costante msgSimulazioneInterrotta viene usata  quando la simulazione viene interrotta prima che sia finita salvando l’ascensore su file.
 *
 * <p>Il valore corrente della costante è: "La simulazione é stata interrotta in questo punto salvando su file l'ascensore.".</p>
 */
	private static final String msgSimulazioneInterrotta = "La simulazione é stata interrotta in questo punto salvando su file l'ascensore.";
/**
 * La costante msgSimulazioneTerminata viene usata quando la simulazione dell’ascensore è terminata senza essere stata 
 * interrotta non avendo più passeggeri sull’ascensore e passeggeri in coda in attesa di salire sull’ascensore.
 *
 * <p>Il valore corrente della costante è: "Simulazione terminata. Non ci sono più passeggeri né chiamate in coda all'ascensore, 
 * salvando su file lo stato di partenza dell'ascensore.".</p>
 */
	private static final String msgSimulazioneTerminata = "Simulazione terminata. Non ci sono più passeggeri né chiamate in coda all'ascensore, salvando su file lo stato di partenza dell'ascensore.";
/**
 * La costante msgAscensoreSalvareNelCicloEdEmergenza viene usata per stampare a video un messaggio per l'utente quando sceglie di effettuare una 
 * chiamata d'emergenza all'ascensore dopo aver scelto di voler salvare su file l'ascensore in un punto specifico della simulazione interrompendola.   
 *
 * <p>Il valore corrente della costante é: "Attenzione: l'utente ha scelto di salvare lo stato dell'ascensore in un punto specifico 
 * della simulazione interrompendola,\nE ha scelto anche di effettuare una chiamata d'emergenza all'ascensore.\nAllora viene impostato 
 * automaticamente che si vuole effettuare una chiamata d'emergenza all'ascensore,\nSalvando su file il risultato della 
 * chiamata d'emergenza all'ascensore.".</p> 
 */
	private static final String msgAscensoreSalvareNelCicloEdEmergenza = "Attenzione: l'utente ha scelto di salvare lo stato dell'ascensore in un punto specifico della simulazione interrompendola,\nE ha scelto anche di effettuare una chiamata d'emergenza all'ascensore.\nAllora viene impostato automaticamente che si vuole effettuare una chiamata d'emergenza all'ascensore,\nSalvando su file il risultato della chiamata d'emergenza all'ascensore.";
/**
 * La costante msgPianoAttualeAscensore viene usata  per stampare a video il piano attuale 
 * dei passeggeri o dell’ascensore.
 *
 * <p>Il valore corrente della costante è: "° piano.".</p>
 */
	private static final String msgPianoAttualeAscensore = "° piano.";
/**
 * La costante msgPosizioneAscensoreSalito viene usata per stampare a video lo spostamento dell’ascensore che si èspostato verso l’alto.
 	 *
 * <p>Il valore corrente della costante è: "L’ascensore è salito al ".</p>
 */
	private static final String msgPosizioneAscensoreSalito = "L’ascensore è salito al ";
/**
 * La costante msgPosizioneAscensoreSceso viene usata per stampare a video lo spostamento dell’ascensore che si èspostato verso il basso.
 *
 * <p>Il valore corrente della costante è: "L’ascensore è sceso al ".</p>
 */
	private static final String msgPosizioneAscensoreSceso = "L’ascensore è sceso al ";
/**
 * La costante msgPosizioneAscensoreIniziale viene usata per stampare la posizione iniziale dell’ascensore all’inizio della simulazione.
 *
 * <p>Il valore corrente della costante è: "La simulazione dell'ascensore è iniziata\nL’ascensore inizia a muoversi dal ".</p>
 */
	private static final String msgPosizioneAscensoreIniziale = "La simulazione dell'ascensore è iniziata.\nL’ascensore inizia a muoversi dal ";
/**
 * La costante msgPosizioneAscensore viene usata stampare a video la posizione attuale dell’ascensore dopo il suo spostamento.
 *
 * <p>Il valore corrente della costante è: "L’ascensore ora si trova al ".</p>
 */
	private static final String msgPosizioneAscensore = "L’ascensore ora si trova al ";
/**
 * La costante msgPasseggeriPresentiAscensore viene usata per stampare a video quanti passeggeri sono presenti sull’ascensore.
 *
 * <p>Il valore corrente della costante è: "%d passeggeri si trovano sull’ascensore.".</p>
 */
	private static final String msgPasseggeriPresentiAscensore = "%d passeggeri si trovano sull’ascensore.";
/**
 * La costante msgPasseggeriScaricatiAscensore viene usata per stampare a video quanti passeggeri sono scesi dall’ascensore.
 *
 * <p>Il valore corrente della costante è: "%d passeggeri sono scesi dall'ascensore.".</p>
 */
	private static final String msgPasseggeriScaricatiAscensore = "%d passeggeri sono scesi dall'ascensore.";
/**
 * La costante msgPasseggeriCaricatiAscensore viene usata per stampare a video quanti passeggeri sono saliti sull’ascensore.
 *
 * <p>Il valore corrente della costante è: "%d passeggeri sono saliti sull'ascensore.".</p>
 */
	private static final String msgPasseggeriCaricatiAscensore = "%d passeggeri sono saliti sull'ascensore.";
/**
 * La costante msgPasseggeriPossonoSalireScendereAscensore viene usata per stampare a video un messaggio per l’utente che indica che i passeggeri possono salire e scendere dall’ascnesore.
 *
 * <p>Il valore corrente della costante è: "\nOra i passeggeri possono salire e scendere dall'ascensore.".</p>
 */
	private static final String msgPasseggeriPossonoSalireScendereAscensore = "\nOra i passeggeri possono salire e scendere dall'ascensore.";
/**
 * La portata massima dell'ascensore. 	
 */
	private int portataMassima;
/**
 * Il numero di piani che l’ascensore può percorrere..     
*/
	private int numeroPiani;
/**
 * Il piano attuale a cui si trova l'ascensore.     
 */
	private int pianoAttuale;
/**
 * La direzione presa dall'ascensore durante il suo movimento.
 *
 * <p>Se la direzione è impostata con Stop, allora significa che l'ascensore è fermo.</p>
 *
 * <p>Mentre se la direzione è impostata con  Up, allora significa che l'ascensore sta salendo.</p>
 *
 * <p>Mentre se la direzione è impostata con Down, allora significa che l'ascensore sta scendendo.</p>
 */
	    private DirezioniAscensore direzione;
/**
 * L'elenco di passeggeri presenti sull'ascensore.     
 */
	private ArrayList<Passeggero> passeggeri;
/**
 * La coda delle chiamate di passeggeri all'ascensore che vogliono spostarsi verso l'alto.     
 */
	private PriorityQueue<ChiamataAscensore> codaUp;
/**
 * La coda delle chiamate di passeggeri all'ascensore che vogliono spostarsi verso il basso.     
 */
	private PriorityQueue<ChiamataAscensore> codaDown;	
    
/**
 * Il costruttore costruisce un nuovo oggetto di tipo {@code Ascensore} con la portata massima, il numero di piani e il piano attuale specificati.
 *
 * <p>La direzione dell'ascensore appena creato viene inizialmente impostata a con Stop, indicando che l’ascensore è fermo.</p>
 *
 * <p>L'elenco dei passeggeri e le code delle chiamate all'ascensore vengono inizializzate,
 * creando un nuovo oggetto di tipo {@code ArrayList<Passeggero>} per l'elenco dei passeggeri,
 * e due oggetti di tipo {@code PriorityQueue<ChiamataAscensore>} per le code: codaUp e codaDown.</p>
 *
 * @param portataMassima la portata massima dell'ascensore.
 *
 * @param numeroPiani il numero di piani che l’ascensore può percorrere.
 *
 * @param pianoIniziale il piano iniziale in cui si trova l'ascensore al momento della creazione.
 */
	public Ascensore (int portataMassima, int numeroPiani, int pianoIniziale) {
        this.portataMassima = portataMassima;
        this.numeroPiani = numeroPiani;
        this. pianoAttuale = pianoIniziale;
        this.direzione = DirezioniAscensore.Stop;
        this.passeggeri = new ArrayList<Passeggero>();
        this.codaUp = new PriorityQueue<ChiamataAscensore>(new ComparatoreCrescente());
        this.codaDown = new PriorityQueue<ChiamataAscensore>(new ComparatoreDecrescente());
    }
	
/**
 * Il metodo {@code getPortataMassima} restituisce la portata massima dell'ascensore.     
 *
 * @return La portata massima dell'ascensore.
 */
	public int getPortataMassima() {
		return portataMassima;
	}
	
/**
 * Il metodo {@code setPortataMassima} imposta la portata massima dell'ascensore con la portata massima specificata.     
 *
 ** @param portataMassima La portata massima dell'ascensore da impostare.
 */
	public void setPortataMassima(int  portataMassima) {
		this.portataMassima = portataMassima;
	}
	
/**
 * Il metodo {@code getNumeroPiani} restituisce il numero di piani che l’ascensore può percorrere.     
 *
 * @return IL numero di piani che l’ascensore può percorrere.
 */
	public int getNumeroPiani() {
		return numeroPiani;
	}
	
/**
 * Il metodo {@code setNumeroPiani} imposta il numero di piani che l’ascensore può percorrere con il numero dei piani specificato.     
 *
 * @param numeroPiani IL numero dei piani dell'ascensore da impostare.
	 */
	public void setNumeroPiani(int numeroPiani) {
		this.numeroPiani = numeroPiani;
	}
	
/**
 * Il metodo {@code getPianoAttuale} restituisce il piano attuale a cui si trova l'ascensore.     
 *
 * @return Il piano attuale a cui si trova l'ascensore.
	 */
	public int getPianoAttuale() {
		return pianoAttuale;
	}
	
/**
 * Il metodo {@code setPianoAttuale} imposta  il piano attuale a cui si trova l'ascensore con il piano attuale specificato.     
 *
 * @param pianoAttuale Il piano attuale dell'ascensore da impostare.
 */
	public void setPianoAttuale(int pianoAttuale) {
		this.pianoAttuale = pianoAttuale;
	}
	
/**
 * Il metodo {@code getDirezione} restituisce la direzione dell'ascensore.     
 *
 * @return La direzione attuale dell'ascensore.
	 */
	public DirezioniAscensore getDirezione() {
		return direzione;
	}
		
/**
 * Il metodo {@code setDirezione} imposta la direzione dell'ascensore con la direzione specificata.     
 *
 * @param direzione La direzione dell'ascensore da impostare.
 */
	public void setDirezione(DirezioniAscensore direzione) {
		this.direzione = direzione;
	}
		
/**
 * Il metodo {@code getPasseggeri} restituisce l'elenco dei passeggeri presenti sull'ascensore.     
 *
 * @return L'elenco di passeggeri presenti sull'ascensore.
 */
	public ArrayList<Passeggero> getPasseggeri() {
		return this.passeggeri;
	}
	
/**
 * Il metodo {@code setPasseggeri} imposta l'elenco dei passeggeri presenti sull'ascensore con l'elenco di passeggeri specificato.     
 *
 *@param p L'elenco di passeggeri dell'ascensore da impostare.
 */
	public void setPasseggeri(ArrayList<Passeggero> p) {
		this.passeggeri = p;
	}
	
/**
 * Il metodo {@code getCodaUp} restituisce la coda delle chiamate effettuate all'ascensore dai passeggeri per spostarsi verso l'alto.     
 *
 * @return La coda delle chiamate effettuate all'ascensore dai passeggeri per spostarsi verso l'alto.
 */
	public PriorityQueue<ChiamataAscensore> getCodaUp() {
		return this.codaUp;
	}
	
/**
 * Il metodo {@code setCodaUp} imposta la coda delle chiamate effettuate all'ascensore 
 * dai passeggeri per spostarsi verso l'alto con la coda di chiamate all'ascensore specificata.     
 *
  @param codaUp La coda delle chiamate effettuate all'ascensore dai passeggeri per spostarsi verso l'alto.
 */
	public void setCodaUp(PriorityQueue<ChiamataAscensore> codaUp) {
		this.codaUp = codaUp;
	}
	
/**
 * Il metodo {@code getCodaDown} restituisce la coda delle chiamate effettuate all'ascensore dai passeggeri per spostarsi verso il basso.     
 *
 * @return La coda delle chiamate effettuate all'ascensore dai passeggeri per spostarsi verso il basso.
 */
	public PriorityQueue<ChiamataAscensore> getCodaDown() {
		return this.codaDown;
	}
	
/**
 * Il metodo {@code setCodaDown} imposta la coda delle chiamate effettuate all'ascensore 
 * dai passeggeri per spostarsi verso il basso con la coda delle chiamate specificata.     
 *
 * @param codaDown La coda delle chiamate effettuate all'ascensore dai passeggeri per spostarsi verso il basso.
 */
	public void setCodaDown(PriorityQueue<ChiamataAscensore> codaDown) {
		this.codaDown = codaDown;
	}
	
/**
  * Il metodo {@code aggiungereChiamataAscensore} viene usato per creare una nuova chiamata all'ascensore utilizzando il piano di partenza e il piano di destinazione del passeggero,
 * e la aggiunge alla coda appropriata: codaUp o codaDown, in base alla direzione della chiamata.
 *
 * @param pianoPartenza Il piano di partenza del passeggero.
 *
 * @param pianoDestinazione Il piano di destinazione del passeggero.
 */
	public void aggiungereChiamataAscensore (int pianoPartenza, int pianoDestinazione) {
		ChiamataAscensore chiamata = new ChiamataAscensore(pianoPartenza, pianoDestinazione);
		if (chiamata.getDirezione() == DirezioniChiamataAscensore.Up) {
            codaUp.add(chiamata);
        } else {
            codaDown.add(chiamata);
        }
    }
	
/**
* Il metodo {@code caricarePasseggeriCodaUp} viene usato per far salire sull'ascensore i passeggeri 
* che desiderano muoversi verso l’alto che si trovano al piano attuale dell'ascensore.
*
* <p>Se la coda delle chiamate effettuate all’ascensore per spostarsi verso l’alto non è vuota, si itera su di essa spostando dalla coda all’elenco dei passeggeri quelli che si trovano al piano attuale dell’ascensore.</p>
*
* <p>I passeggeri, che si trovano al piano attuale dell’ascensore, vengono trasferiti dalla codaUp all’elenco dei passeggeri presenti sull’ascensore, 
* fino a quando non si raggiunge la portata massima dell'ascensore. Poi tramite il metodo {@code remove} eseguito sulla coda delle chiamate si rimuovno uno alla volta i passeggeri che sono saliti sull’ascensore.</p>
*
* <p>Durante l’iterazione sulla coda, si tiene traccia del numero di passeggeri che sono saliti sull’ascensore.</p>
*
* <p>Se un passeggero non può essere caricato a causa della mancanza di spazio sull’ascensore,
* viene segnato come "in attesa" segnando la variabile inAttesa di quel passeggero come true e esso non viene rimosso dalla coda.</p>
*
* @param contaCaricati Il numero di passeggeri caricati finora sull'ascensore.
*
* @param valoreAttualePianoAttuale Il valore del piano attuale a cui si trova l'ascensore.
*
* @return Il numero aggiornato di passeggeri saliti sull'ascensore.
*/
	private int caricarePasseggeriCodaUp(int contaCaricati, int valoreAttualePianoAttuale) {
		Iterator<ChiamataAscensore> iteratore = codaUp.iterator();
		if(codaUp.isEmpty() == false) {
			while(iteratore.hasNext()) {
				ChiamataAscensore chiamata = iteratore.next();
				if (chiamata.getPianoPartenza() == valoreAttualePianoAttuale) {
	                if (passeggeri.size() < portataMassima) {
	                    passeggeri.add(new Passeggero(chiamata.getPianoDestinazione()));
	                    contaCaricati++;
	                    iteratore.remove();
	                } else {
	                	chiamata.setInAttesa(true);
	                }
	            }
			}
		}
		return contaCaricati;
	}
	
/**
* Il metodo {@code caricarePasseggeriCodaDown} viene usato per far salire sull'ascensore i passeggeri 
* che desiderano muoversi verso il basso che si trovano al piano attuale dell'ascensore.
*
* <p>Se la coda delle chiamate effettuate all’ascensore per spostarsi verso il basso non è vuota, si itera su di essa spostando dalla coda all’elenco dei passeggeri quelli che si trovano al piano attuale dell’ascensore.</p>
*
* <p>I passeggeri, che si trovano al piano attuale dell’ascensore, vengono trasferiti dalla codaDown all’elenco dei passeggeri presenti sull’ascensore, 
* fino a quando non si raggiunge la portata massima dell'ascensore. Poi tramite il metodo {@code remove} eseguito sulla coda delle chiamate si rimuovno uno alla volta i passeggeri che sono saliti sull’ascensore.</p>
*
* <p>Durante l’iterazione sulla coda, si tiene traccia del numero di passeggeri che sono saliti sull’ascensore.</p>
*
* <p>Se un passeggero non può essere caricato a causa della mancanza di spazio sull’ascensore,
* viene segnato come "in attesa" segnando la variabile inAttesa di quel passeggero come true e esso non viene rimosso dalla coda.</p>
*
* @param contaCaricati Il numero di passeggeri caricati finora sull'ascensore.
*
* @param valoreAttualePianoAttuale Il valore del piano attuale a cui si trova l'ascensore.
*
* @return Il numero aggiornato di passeggeri saliti sull'ascensore.
*/
	private int caricarePasseggeriCodaDown(int contaCaricati, int valoreAttualePianoAttuale) {
		Iterator<ChiamataAscensore> iteratore = codaDown.iterator();
		if(codaDown.isEmpty() == false) {
	        while(iteratore.hasNext()) {
	            ChiamataAscensore chiamata = iteratore.next();
	        	if (chiamata.getPianoPartenza() == valoreAttualePianoAttuale) {
	                if (passeggeri.size() < portataMassima) {
	                    passeggeri.add(new Passeggero(chiamata.getPianoDestinazione()));
	                    contaCaricati++;
	                    iteratore.remove();
	                } else {
	                	chiamata.setInAttesa(true);
	                }
	            }
	        }
		}
		return contaCaricati;
	}
	
/**
 * Il metodo {@code caricarePasseggeriAscensore} viene usato per far salire  sull'ascensore i passeggeri che hanno effettuato 
 * una chiamata all'ascensore per spostarsi verso l'alto o il basso partendo dal proprio piano di partenza..
 *
 * <p>Se ci sono dei passeggeri in attesa di salire sull'ascensore per spostarsi verso l'alto o il basso, 
 * quei passeggeri salgono sull'ascensore tramite i metodi: {@code caricarePasseggeriCodaUp} e {@code caricarePasseggeriCodaDown}
 *
 * <p>Invocando i due metodi utilizzati per far salire i passeggeri  sull'ascensore, si tiene traccia  del numero di passeggeri saliti  sull'ascensore.</p>
 * 
 * @param valoreAttualePianoAttuale Il valore del piano attuale a cui si trova l'ascensore.
 * 
 * @return Il numero di passeggeri caricati sull'ascensore.
 */
	public  int caricarePasseggeriAscensore(int valoreAttualePianoAttuale) {
	    int contaCaricati = 0;
	    if (codaUp.isEmpty() == false) {
	        contaCaricati = caricarePasseggeriCodaUp(contaCaricati, valoreAttualePianoAttuale);
	    }
	    if (codaDown.isEmpty() == false) {
	    	contaCaricati = caricarePasseggeriCodaDown(contaCaricati, valoreAttualePianoAttuale);
	    }
	    return contaCaricati;
	}
	
/**
 * Il metodo {@code scaricarePasseggeriAscensore} viene usato per far scendere dall'ascensore i passeggeri che sono arrivati 
 * al proprio piano di destinazione.
 *
 * <p>Il metodo itera sull'elenco di passeggeri presenti sull'ascensore verificando quali passeggeri devono essere scaricati dall'ascensore.</p>
 *
 * <p>Se un passeggero è arrivato al proprio piano di destinazione e deve scendere dall'ascensore, quel passeggero viene rimosso 
 * dall'elenco di passeggeri presenti sull'ascensore tenendo conto del numero di passeggeri scaricati dall'ascensore.</p>
 *
 * @param valoreAttualePianoAttuale Il valore del piano attuale a cui si trova l'ascensore.
 *
 * @return il numero di passeggeri scesi dall’ascensore.
 */
 public int scaricarePasseggeriAscensore(int valoreAttualePianoAttuale) {
		int contaScaricati = 0;
		Iterator<Passeggero> itera = passeggeri.iterator();
		while(itera.hasNext()) {
			Passeggero p = itera.next();
			if(p.getPianoDestinazione() == valoreAttualePianoAttuale) {
				itera.remove();
				contaScaricati++;
			}
		}
		return contaScaricati;
	}

/**
 * Il metodo {@code stampareStatoPasseggeriCaricati} viene usato per stampare a video quanti passeggeri sono saliti sull'ascensore, 
 * quanti passeggeri sono presenti sull'ascensore e se ci sono passeggeri in attesa di salire sull'ascensore perché l'ascensore è pieno. 	
 *
 * <p>Se ci sono  passeggeri in attesa di salire sull’ascensore perché l’ascensore è pieno verificandolo tramite 
 * il metodo buleano {@code isPasseggeriInAttesa} il metodo  stampa a video quanti passeggeri sono in attesa di salire sull'ascensore.</p>
 *
 * <p>Se ci sono passeggeri in attesa di salire sull'ascensore per spostarsi verso l'alto o il basso, viene stampato a video 
 * un messaggio per l'utente segnalando il numero di passeggeri in attesa stampando anche da quale piano essi devono salire 
 * sull'ascensore e da a quale piano devono scendere dall'ascensore .</p>
 *
 *<p>Se il numero dei passeggeri saliti sull'ascensore è diverso da 0, allora il metodo stampa a video il numero di passeggeri saliti sull'ascensore e quanti passeggeri sono presenti sull'ascensore.</p>
 *
 * @param contaCaricati Il numero di passeggeri saliti sull'ascensore.
 */
 	private void stampareStatoPasseggeriCaricati(int contaCaricati) {
 		if(isPasseggeriInAttesa() == true && codaUp.isEmpty() == false) {
 	    	System.out.println(codaUp.size()+msgPasseggeriAttesaAlto);
 	    	for(ChiamataAscensore chiamata: codaUp) {
 	    		System.out.println(chiamata.toString());
 	    	}
 		}
 	    else if(isPasseggeriInAttesa() == true && codaDown.isEmpty() == false) {
 	    	System.out.println(codaDown.size()+msgPasseggeriAttesaBasso);
 	    	for(ChiamataAscensore chiamata: codaDown) {
 	    		System.out.println(chiamata.toString());
 	    	}
 	    }
 	    if(contaCaricati != 0){
 		    System.out.println(String.format(msgPasseggeriCaricatiAscensore, contaCaricati));
 			System.out.println(String.format(msgPasseggeriPresentiAscensore, this.getPasseggeri().size()));
 	    }
 	}

/**
 * Il metodo {@code stampareStatoPasseggeriScaricati} viene usato per stampare a video quanti passeggeri sono scesi dall'ascensore e 
 * quanti passeggeri sono presenti sull'ascensore. 	
 *
 * <p>Se il numero dei passeggeri scesi dall'ascensore è diverso da 0, allora il metodo stampa a video il numero di passeggeri scesi dall'ascensore e quanti passeggeri sono presenti sull'ascensore.</p>
 *
 * @param contaScaricati Il numero di passeggeri scesi dall'ascensore.
 *
 * @param size Il numero di passeggeri presenti sull'ascensore.
 */
 	private void stampareStatoPasseggeriScaricati(int contaScaricati, int size) {
 		if(contaScaricati != 0) {
			System.out.println(String.format(msgPasseggeriScaricatiAscensore, contaScaricati));
			System.out.println(String.format(msgPasseggeriPresentiAscensore, size));
		}
 	}
 	
/**
 * Il metodo {@code isPasseggeriInAttesa} viene usato per verificare se ci sono passeggeri che 
 * hanno effettuato una chiamata all'ascensore per spostarsi verso l'alto o il basso,
 * che sono in attesa di salire sull'ascensore perchè è pieno. 	
 *
 * <p>Se ci sono passeggeri che hanno effettuato una chiamata all'ascensore per spostarsi verso l'alto o il basso 
 * che sono in attesa di salire sull'ascensore perché è pieno, 
 * il metodo ritorna il valore true altrimenti ritorna il valore false.</p>
 *
 * @return Il valore buleano di vero o falso a seconda che le condizioni poste nel metodo siano vere oppure false.
 */
    public boolean isPasseggeriInAttesa() {
        for (ChiamataAscensore chiamata : codaUp) {
            if (chiamata.isInAttesa()) {
                return true;
            }
        }
        for (ChiamataAscensore chiamata : codaDown) {
            if (chiamata.isInAttesa()) {
                return true;
            }
        }
        return false;
    }
    
/**
 * Il metodo {@code simulareAscensore} gestisce la simulazione del funzionamento dell'ascensore,  consentendo allutente di effettuare 
 * operazioni come la gestione delle chiamate d'emergenza all’ascensore,  il caricamento e lo scaricamento dei passeggeri dall’ascensore, 
 * e il salvataggio dello stato dell'ascensore su file alla fine della simulazione o in un suo punto specifico interrompendola.
 *
 * <p>Prima di avviare la simulazione dell’ascensore, tramite il metodo {@code sceltaEffettuataUtente} si chiede all’utente se vuole salvare 
 * su file lo stato attuale dell’ascensore alla fine della simulazione o salvarlo in un punto specifico della simulazione dell’ascensore 
 * interrompendola salvando il valore restituito dal metodo nella variabile locale salva.  Inoltre, tramite il metodo 
 * {@code sceltaEffettuataUtente} si chiede all’utente se vuole effettuare una chiamata d’emergenza all’ascensore salvando il valore 
 * restituito dal metodo nella variabile locale emergenza.</p>
 * 
 * <p>Se l’utente ha deciso di effettuare una chiamata d’emergenza all’ascensore dopo aver deciso di salvare su file lo stato attuale 
 * dell’ascensore in un punto specifico della simulazione interronpendola, il valore della variabile salva viene impostato con 0 
 * per cui si effettuerà la chiamata d’emergenza all’ascensore salvando su file l’ascensore alla fine della simulazione stampando a video 
 * un messaggio d’avviso per l’utente. Seil valore della variabile  emergenza equivale ad 1 per cui l’utente desidera effettuare una chiamata 
 * d’emergenza all’ascensore, si chiede all’utente a quale piano desidera effettuare la chiamata d’emergenza 
 * all’ascensore utilizzando il metodo {@code leggiIntero} della classe {@code InputDati}.</p> 
 *
 * <p>Inoltre prima di procedere, si stampa a video un messaggio per l’utente avvisandolo che la simulazione dell’ascensore sta per 
 * iniziare e che l’ascensore inizia a muoversi da un determinato piano . Dopo di che si avvia la simulazione effettuando un iterazione 
 * all’interno  della quale avviene la simulazione. La simulazione continua fino a quando non ci sono più passeggeri presenti sull’ascensore 
 * che devono essre gestiti, o chiamate effettuate all’ascensore dai passeggeri che sono in sospeso.</p>
 *
 * <p>Durante la simulazione, il metodo verifica se ci sono chiamate di emergenza da gestire;  se ci sono passeggeri che 
 * devono salire o sono in attesa  di salire sull’ascensore; se ci sono passeggeri a bordo dell'ascensore che devono scendere dall’ascensore; 
 * se si deve salvare su file lo stato attuale dell’ascensore interrompendo la simulazione in un determinato punto o meno; decidendo  di conseguenza 
 * quale operazione eseguire tramite un metodo apposito, permettendo anche lo spostamento dell’ascensore..</p>
 *
 * <p>Come prima operazione all’interno dell’iterazione in cui avviene la simulazione dell’ascensore; il metodo verifica se il valore del piano attuale dell’ascensore equivale al valore del piano d’emergenza dove effettuare la chiamata d’emergenza all’ascensore, per cui se i due valori equivalgono e il  valore della variabile emergenza equivale ad 1 si esegue il metodo {@code chiamataEmergenzaAscensore } passando al metodo il piano d’emergenza dell’ascensore in modo da effettuare la chiamata d’emergenza all’ascensore, per poi salvare su file l’ascensore tramite il metodo {@code salvareAscensoreFile}, e infine si termina l’iterazione tramite l’operatore {@code break}.</p>
 *
 * <p>Poi tramite i seguenti  metodi: {@code gestireSpostamentoAscensoreConChiamate} e {@code gestireSpostamentoAscensoreConPasseggeri}, 
 * l’ascensore si sposta verso l’alto e il basso permettendo la salita  dei passeggeri sull’ascensore e la discesa dei passeggeri dall’ascensore.
 * Il metodo {@code gestireSpostamentoAscensoreConChiamate} viene eseguito se non ci sono passeggeri in attesa di salire sull’ascensore perché 
 * è pieno verificato tramite il metodo {@code isPasseggeriInAttesa}, e le code che contengono le chiamate dei passeggeri effettuate all’ascensore non sono vuote.
 * Mentre il metodo {@code gestireSpostamentoAscensoreConPasseggeri} viene eseguito solo se  ci sono passeggeri presenti sull’ascensore.</p>
 *
 * <p>Dopo aver eseguito la chiamata d’emergenza all’ascensore se l’utente ha deciso di farlo, si verifica se si può eseguire il metodo {@code gestireSpostamentoAscneosreConChiamate} eseguendolo altrimenti si passa al passo successivo.</p>
 *
 * <p>Poi si esegue il metodo {@code gestireSpostamentoAscensoreConPasseggeri}, se può essere eseguito altrimenti si procede.
 * Quindi si invoca il metodo {@code gestireSpostamentoAscensoreConPasseggeriInAttesa} che serve quando ci sono passeggeri in attesa di salire sull’ascensore perché è pieno ma l’elenco di passeggeri presenti sull’ascensore è vuoto. 
 * Quindi con questo metodo si imposta il piano attuale dell’ascensore con il primo passeggero presente nella coda delle chiamate effettuate all’ascensore 
 * per muoversi verso l’alto o il basso se si è in una condizione che potrebbe portare a un ciclo infinito avendo passeggeri in attesa di salire sull’ascensore a un determinato piano 
 * mentre l’ascensore rimane fermo a un piano perché tutti i passeggeri che erano presenti sull’ascensore sono scesi.</p>
 *
 * <p>Infine se il valore della variabile salva equivale ad 1 per cui l’utente vuole salvare su file lo stato attuale dell’ascensore 
 * interrompendo la simulazione in un suo punto specifico , tramite il metodo {@code salvareAscensoreFileNelCiclo} passando al metodo 
 * le variabili locali salva e salvaNelCIclo e l’oggetto fileAscensore di tipo {@code FIle}, si chiede all’utente se vuole salvare su file 
 * l’ascensore nel punto attuale in cui si trova la simulazione. Il metodo imposta il valore della variabile salvaNelCiclo e se è pari ad 1 
 * l’iterazione in cui avviene la simulazione viene terminata con l’operatore{@code break}.</p>
 *
 * <p>Dopo che l’iterazione della simulazione   dell’ascensore è terminata, tramite il metodo {@code operazioniEffettuareCicloTerminato } 
 * si stampa a video un messaggio per l’utente relativo al motivo della terminazione della simulazione dell’ascensore.</p>
 *
 * @param fileAscensore Il file utilizzato per salvare lo stato attuale dell'ascensore durante la simulazione.
 */
    public void simulareAscensore(File fileAscensore) {
        int salva = 0, salvaNelCiclo = 0, emergenza = 0, pianoEmergenza  = 0;
        salva = sceltaEffettuataUtente(msgSalvareAscensoreSimulazione);
        emergenza = sceltaEffettuataUtente(msgChiamataEmergenza);
        if(salva == 1 && emergenza == 1) {
        	salva = 0;
        	System.out.println(msgAscensoreSalvareNelCicloEdEmergenza);
        }
        if(emergenza == 1) {
        	pianoEmergenza = InputDati.leggiIntero(msgPianoEmergenza, minValPianoIniziale, numeroPiani);
        }
        System.out.println(msgPosizioneAscensoreIniziale+pianoAttuale+msgPianoAttualeAscensore);
        while (this.getPasseggeri().isEmpty() == false || this.getCodaUp().isEmpty() == false || this.getCodaDown().isEmpty() == false) {
        	if(pianoAttuale == pianoEmergenza && emergenza == 1) {
        		chiamataEmergenzaAscensore(pianoAttuale);
        		this.salvareAscensoreFile(fileAscensore);
        		break;
        	}
    		if(isPasseggeriInAttesa() == false && (this.getCodaUp().isEmpty() == false ||this.getCodaDown().isEmpty() == false)) {
    			gestireSpostamentoAscensoreConChiamate();
        	}
        	if (this.getPasseggeri().isEmpty() == false) {
            	gestireSpostamentoAscensoreConPasseggeri();
            }
            gestireSpostamentoAscensoreConPasseggeriInAttesa();
            salvaNelCiclo = salvareAscensoreFileNelCiclo(salva, salvaNelCiclo, fileAscensore);
            if(salvaNelCiclo == 1) {
            	break;
            }
        }  
    	operazioniEffettuareCicloTerminato(salva, emergenza, fileAscensore);
   }
    
/**
 * Il metodo {@code salvareAscensoreFileNelCiclo viene usato per effettuare il salvataggio su file dello stato attuale dell’ascensore 
 * a seconda di diverse condizioni} .     
 *
 * <p>Se il valore della variabile salva è pari a 1 significa che l’utente desidera salvare su file 
 * lo stato attuale della simulazione  dell’ascensore in un punto specifico interrompendola, per cui  
 * dopo aver stampato a video un messaggio per l’utente relativo al piano attuale a cui si trova l’ascensore si chiede all’utente 
 * se vuole salvare l’ascensore su file interrompendo la simulazione dell’ascensore. 
 *
 * <p>Tramite il metodo {@code sceltaEffettuataUtente} si chiede all’utente se vuole salvare su file lo stato attuale  dell’ascensore 
 * interrompendo la simulazione dell’ascensore nel punto attuale in cui si trova salvando la scelta dell’utente nella variabile SalvaNelCiclo.</P>
 *
 * <p>Se il valore della variabile salvaNelCiclo   è pari a 1, lo stato attuale dell’ascensore viene salvato sul file 
 * tramite il metodo {@code salvareAscensoreFile} altrimenti se il valore della variabile salvaNelCiclo   è pari a 0, il salvataggio 
 * dell’ascensore sul file non avviene.</P>
 *
 * @param salva Il valore di 1 o 0 della variabile salva dove 0 indica che l’utente vuole salvare lo stato attuale dell’ascensore 
 * alla fine della simulazione dell’ascensore, mentre 1 indica che  l’utente vuole salvare lo stato attuale dell’ascensore in 
 * un punto specifico della simulazione interrompendola.
 *
 * @param salvaNelCiclo Il valore della variabile salvaNelCiclo da impostare nel metodo per indicare o meno che si vuole 
 * interrompere la simulazione dell’ascensore nel punto attuale in cui si trova.
 *
 * @param fileAscensore Il file da utilizzare per salvare le variabili dell’ascensore.
 *
 * @return Il valore aggiornato della variabile salvaNelCiclo.

 */
    private int salvareAscensoreFileNelCiclo(int salva, int salvaNelCiclo, File fileAscensore) {
    	if(salva == 1) {
    		System.out.println(msgPosizioneAscensore+pianoAttuale+msgPianoAttualeAscensore);
        	salvaNelCiclo = sceltaEffettuataUtente(msgInterrompereSimulazioneSalvareAscensoreFile);
        	if(salvaNelCiclo == 1) {
        		this.salvareAscensoreFile(fileAscensore);
        	}
        }
        return salvaNelCiclo;
    }
    
/**
 * Il metodo {@code operazioniEffettuareCicloTerminato} viene usato per stampare a video un messaggio per l’utente relativo al motivo 
 * della terminazione della simulazione dell’ascensore.     
 *
 * <p>Se il valore della variabile emergenza  è pari a 1, allora l’ascensore si  è fermato perché è avvenuta 
 * una chiamata d’emergenza all’ascensoreper cui  si stampa a video un messaggio per l’utente avvisandolo che  la simulazione dell’ascensore 
 * è terminata perché è stata effetuata una chiamata d’emergenza all’ascensore.</p>
 *
 * <p>Mentre se il valore della variabile emergenza  è pari a 0 e il valore della variabile salva è pari a 0, allora si salva su file  
 * lo stato attuale dell’ascensore tramite il metodo {@code salvareAscensoreFile} per poi stampare a video un messaggio per avvisare l’utente 
 * che la simulazione dell’ascensore è terminata perché non ci sono più passeggeri sull’ascensore e non ci sono più 
 * passeggeri in attesa di salire sull’ascensore. </p>
 *
 * <p>Mentre se il valore della variabile emergenza  è pari a 0 e il valore della variabile salva è pari a 1, allora   si stampa a video 
 * un messaggio per avvisare l’utente che la simulazione dell’ascensore è terminata perché è stata interrotta in un suo punto specifico 
 * per salvare su file lo stato attuale dell’ascensore.</p>
 *
 * @param salva Il valore di 1 o 0 della variabile salva dove 0 indica che l’utente vuole salvare lo stato attuale dell’ascensore 
 * alla fine della simulazione dell’ascensore, mentre 1 indica che  l’utente vuole salvare lo stato attuale dell’ascensore in 
 * un punto specifico della simulazione interrompendola.
 *
 * @param fileAscensore Il file da utilizzare per salvare le variabili dell’ascensore.
 *
 * @param emergenza Il valore di 1 o 0 della variabile emergenza dove 0 indica che non si è effettuata una chiamata d’emergenza all’ascensore, 
 * mentre 1 indica che si è effettuata una chiamata d’emergenza all’ascensore,
 */
    private void operazioniEffettuareCicloTerminato(int salva, int emergenza, File fileAscensore) {
    	if(emergenza == 1) {
    		System.out.println(msgSimulazioneTerminataChiamataEmergenza);
    	}
    	else {
	    	if(salva == 0) {
	    		this.salvareAscensoreFile(fileAscensore);
	    		System.out.println(msgSimulazioneTerminata);
	    	}
	    	else {
	    		System.out.println(msgSimulazioneInterrotta);
	    	}
    	}
    }
    
/**
 * Il metodo {@code gestireSpostamentoAscensoreConChiamate } gestisce lo spostamento dell'ascensore quando  ci sono passeggeri che hanno effettuato
 * delle chiamate  all’ascensore per muoversi verso l’alto o il basso. 
 *
 * <p>Se la coda delle  chiamate  effettuate all’ascensore dai passeggeri per spostarsi verso l’alto contiene dei passeggeri e la coda delle chiamate per muoversi verso il basso è vuota,  
 * si verifica se il valore del piano di partenza del primo passeggero in coda per spostarsi verso l’alto equivale al valore del piano attuale dell’ascensore, 
 * per cui se è vera questa condizione si imposta il valore della direzione dell’ascensore con il valore di Stop.
 * Altrimenti se la condizione è falsa il valore della direzione dell’ascensore viene impostata con il valore di Up, e si imposta il valore del piano attuale dell’ascensore con 
 * il valore del piano di partenza del primo passeggero in coda in attesa di salire sull’ascensore per muoversi verso l’alto.</p> 
 *
 * <p>Altrimenti se la coda delle  chiamate  effettuate all’ascensore dai passeggeri per spostarsi verso il basso contiene dei passeggeri e la coda delle chiamate per muoversi verso l’alto è vuota,  
 * si verifica se il valore del piano di partenza del primo passeggero in coda per spostarsi verso il basso equivale al valore del piano attuale dell’ascensore, 
 * per cui se è vera questa condizione si imposta il valore della direzione dell’ascensore con il valore di Stop.
 * Altrimenti se la condizione è falsa il valore della direzione dell’ascensore viene impostata con il valore di Down, e si imposta il valore del piano attuale dell’ascensore con 
 * il valore del piano di partenza del primo passeggero in coda in attesa di salire sull’ascensore per muoversi verso il basso.</p> 
 *
 * <p>Altrimenti se la coda delle  chiamate  effettuate all’ascensore dai passeggeri per spostarsi verso l’alto contiene dei passeggeri e la coda delle chiamate per muoversi verso il basso contiene dei passeggeri,  
 * si verifica se il valore del piano di partenza del primo passeggero in coda per spostarsi verso l’alto equivale al valore del piano attuale, 
 * o se il valore del piano di partenza del primo passeggero in coda per spostarsi verso il basso equivale al valore del piano attuale dell’ascensore, 
 * per cui se è vera questa condizione si imposta il valore della direzione dell’ascensore con il valore di Stop.
 * Altrimenti se la condizione è falsa, si verifica se  Il piano di partenza del primo passeggero in coda per spostarsi verso l’alto dista di meno dal piano attuale rispetto 
 * al piano di partenza del primo passeggero in coda per spostarsi verso il basso,
 * per cui se questa condizione è vera il valore della direzione dell’ascensore viene impostata con il valore di Up, e si imposta il valore del piano attuale dell’ascensore con 
 * il valore del piano di partenza del primo passeggero in coda in attesa di salire sull’ascensore per muoversi verso l’alto.
 * Altrimenti se la condizione è falsa il valore della direzione dell’ascensore viene impostata con il valore di Down, e si imposta il valore del piano attuale dell’ascensore con 
 * il valore del piano di partenza del primo passeggero in coda in attesa di salire sull’ascensore per muoversi verso il basso.</p> 
 *
 * <p>Il metodo tiene traccia del valore del piano attuale  dell’ascensore salvandolo nella variabile locale valoreInizialePianoAttuale, 
 * prima che venga impostato con il valore del piano di partenza dei passeggeri in coda per salire sull’ascensore.</p> 
 *
 * <p>Dopo aver impostato il valore del piano attuale con 
 * il valore del piano di partenza dei passeggeri in coda per salire sull’ascensore, si usa il metodo {@code stamparePosizioneEStatoAttualeAscensore} 
 * passando il valore della variabile locale valoreInizialePianoAttuale e il metodo stampa a video
 * un messaggio per avvisare l’utente relativo alla posizione attuale e allo stato attuale dell’ascensore,
 * stampando anche quanti passeggeri sono saliti e scesi dall’ascensore.</p>
 *
 * <p>Infine dopo aver eseguito il metodo {@code stamparePosizioneEStatoAttualeAscensore}, 
 * se ci sono passeggeri in attesa di salire sull’ascensore perché esso è pieno verificato tramite il metodo {@code isPasseggeriInAttesa}, si 
 * imposta il valore della direzione dell’ascensore con il valore di Stop .</p>
 */
    private void gestireSpostamentoAscensoreConChiamate() {
    	int valoreInizialePianoAttuale = pianoAttuale;
        if (this.getCodaUp().isEmpty() == false && this.getCodaDown().isEmpty() == true) {
        	if(this.getCodaUp().peek().getPianoPartenza() == pianoAttuale) {
        		direzione = DirezioniAscensore.Stop;
        	} else {
        		pianoAttuale = this.getCodaUp().peek().getPianoPartenza();
    	    	direzione = DirezioniAscensore.Up;
        	}
        } else if (this.getCodaDown().isEmpty() == false && this.getCodaUp().isEmpty() == true) {
        	if(this.getCodaDown().peek().getPianoPartenza() == pianoAttuale) {
        		direzione = DirezioniAscensore.Stop;
            } else {
            	pianoAttuale = this.getCodaDown().peek().getPianoPartenza();;
            	direzione = DirezioniAscensore.Down;
            }
        } else if (this.getCodaUp().isEmpty() == false && this.getCodaDown().isEmpty() == false) {
        	int pianoPartenzaPrimoPasseggeroCodaUp = this.getCodaUp().peek().getPianoPartenza(); 
    	    int pianoPartenzaPrimoPasseggeroCodaDown = this.getCodaDown().peek().getPianoPartenza(); 
    	    if(pianoPartenzaPrimoPasseggeroCodaUp == pianoAttuale || pianoPartenzaPrimoPasseggeroCodaDown == pianoAttuale) {
    	    	direzione = DirezioniAscensore.Stop;
    	    } else if (Math.abs(pianoAttuale - pianoPartenzaPrimoPasseggeroCodaUp) <= Math.abs(pianoAttuale - pianoPartenzaPrimoPasseggeroCodaDown)) {
    	    	pianoAttuale = pianoPartenzaPrimoPasseggeroCodaUp;
    	    	direzione = DirezioniAscensore.Up;
    	    } else {
    	    	pianoAttuale = pianoPartenzaPrimoPasseggeroCodaDown;
    	    	direzione = DirezioniAscensore.Down;
    	    }
    	}
        stamparePosizioneEStatoAttualeAscensore(valoreInizialePianoAttuale);
        if(isPasseggeriInAttesa() == true) {
        	direzione = DirezioniAscensore.Stop;
        }
    }
    
/**
 *Il metodo {@code gestireSpostamentoAscensoreConPasseggeri } gestisce lo spostamento dell'ascensore quando ci sono passeggeri 
 *a bordo dell’ascensore che devono raggiungere un piano di destinazione. 
 *
 * <p>Il metodo determina se ci sono passeggeri che devono spostarsi verso l’alto o verso il basso in base alla destinazione dei passeggeri 
 * a bordo per capire se deve incrementare o decrementare di un unità il valore del piano attuale dell’ascensore  
 * muovendo l’ascensore verso l’alto o il basso.</p>
 *
 * <p>Infatti, il metodo come prima operazione itera sull’elenco di passeggeri presenti a bordo dell’ascensore, verificando se ci sono 
 * passeggeri che desiderano che l’ascensore si sposti verso l’alto o verso il basso impostando con il valore di true 
 * una variabile booleana per tener traccia del desiderio dei passseggeri altrimenti essa verrà impostata con il valore di false. </p>
 *
 * <p>Se ci sono passeggeri che devono raggiungere un piano di destinazione che si trova 
 * più in alto del piano attuale, si imposta  con il valore di true il valore della variabile  booleana passeggeriSpostarsiAlto che segnala 
 * che i passeggeri desiderano che l’ascensore si sposti verso l’alto, altrimenti la variabile booleana viene impostata con il valore di false.</p>
 * 
 * <p>Mentre se ci sono passeggeri che devono raggiungere un piano di destinazione che si trova più in basso del piano attuale, si imposta  
 * con il valore di true il valore della variabile  booleana  passeggeriSpostarsiBasso che segnala che i passeggeri desiderano che l’ascensore 
 * si sposti verso il basso, altrimenti la variabile booleana 
 * viene impostata con il valore di false.</p>
 *
 * <p>Poi il metodo verifica che certe condizioni siano vere prima di poter incrementare o decrementare il piano attuale dell’ascensore 
 * in modo da spostare l’ascensore.</p>
 *
 * <p>Se il valore della direzione dell’ascensore equivale ad Up  e se i passeggeri desiderano che l’ascensore si sposti verso l’alto 
 * verificato tramite la variabile booleana passeggeriSpostarsiAlto, il piano attuale dell’ascensore viene incrementato di un unità. 
 * Mentre se i passeggeri non desiderano che l’ascensore salga ma il valore della direzione dell’ascensore equivale ad Up, 
 * il valore della direzione viene impostato con il valore di Stop per cui l’ascensore si ferma.</p>
 *
 * <p>Se il valore della direzione dell’ascensore equivale ad Down e se i passeggeri desiderano che l’ascensore si sposti verso il basso 
 * verificato tramite la variabile booleana passeggeriSpostarsiBasso, il piano attuale dell’ascensore viene decrementato di un unità. 
 * <p>Mentre se i passeggeri non desiderano che l’ascensore scenda ma il valore della direzione dell’ascensore equivale ad Down, 
 * il valore della direzione viene impostato con il valore di Stop per cui l’ascensore si ferma.</p>
 *
 * <p>Il metodo tiene traccia del valore del piano attuale  dell’ascensore  salvandolo nella variabile locale valoreInizialePianoAttuale, 
 * prima che venga incrementato o decrementato.</p> 
 *
 * <p>Dopo aver incrementato o decrementato il valore del piano attuale dell’ascensore, si passa al metodo {@code stamparePosizioneEStatoAttualeAscensore} il valore della variabile valoreInizialePianoAttuale che contiene il valore del piano attuale dell’ascensore prima che venga incrementato o decrementato. 
 * Quindi  tramite questo metodo si stampa a video un messaggio per l’utente dicendo a che piano si trova attualmente l’ascensore dicendo se è salito o sceso a un determinato piano. 
 * Poi i passeggeri possono salire e scendere dall’ascensore tramite il metodo {@code stampareStatoPasseggeriSalitiScesiAscensore} invocato dal metodo, 
 * stampando a video dei messaggi per l’utente indicando quanti passeggeri sono saliti o scesi dall’ascensore e quanti si trova ora sull’ascensore.</p>
 *
 * <p>Infine se al momento il valore della direzione dell’ascensore equivale ad Stop e ci sono passeggeri a bordo dell’ascensore, 
 * allora il valore   della direzione dell’ascensore viene Impostata con Up o Down; a seconda che il piano di destinazione del primo 
 * passeggero dell’elenco dei passeggeri presenti sull’ascensore si trovi più in alto o in basso del piano attuale dell’ascensore.</p>
 */
    private void gestireSpostamentoAscensoreConPasseggeri() {
    	int valoreInizialePianoAttuale = pianoAttuale;
		boolean PasseggeriSpostarsiAlto = false;
	    boolean PasseggeriSpostarsiBasso = false;
	    for (int i = 0; i < this.getPasseggeri().size(); i++) {
	        Passeggero ppasseggero = passeggeri.get(i);
	    	if (ppasseggero.getPianoDestinazione() > pianoAttuale) {
	        	PasseggeriSpostarsiAlto = true;
	        }
	        if (ppasseggero.getPianoDestinazione() < pianoAttuale) {
	        	PasseggeriSpostarsiBasso = true;
	        }
	    }
	    if (direzione == DirezioniAscensore.Up) { 
	        if (PasseggeriSpostarsiAlto == true) {
	            pianoAttuale++;
	        } else {
	            direzione = DirezioniAscensore.Stop; 
	        }
	    } else if (direzione == DirezioniAscensore.Down) { 
	        if (PasseggeriSpostarsiBasso == true) {
	            pianoAttuale--;
	        } else {
	            direzione = DirezioniAscensore.Stop; 
	        }
	    }
	    stamparePosizioneEStatoAttualeAscensore(valoreInizialePianoAttuale);
	    if (direzione == DirezioniAscensore.Stop && this.getPasseggeri().isEmpty() == false) {
	        Passeggero passeggeroABordoAscensore = passeggeri.get(0);
	        if (passeggeroABordoAscensore.getPianoDestinazione() > pianoAttuale) {
	            direzione = DirezioniAscensore.Up; 
	        } else if (passeggeroABordoAscensore.getPianoDestinazione() < pianoAttuale) {
	            direzione = DirezioniAscensore.Down; 
	        }
	    }
    }

/**
 * Il metodo {@code gestireSpostamentoAscensoreConPasseggeriInAttesa} viene usato per gestire lo spostamento dell'ascensore,
 * quando ci sono passeggeri in attesa di salire sull'ascensore perché è pieno evitando di creare un ciclo infinito 
 * durante l'esecuzione della simulazione dell'ascensore. 
 * 
 * <p>Se l’elenco dei passeggeri presenti sull’ascensore è vuoto, 
 * e ci sono passeggeri in attesa di salire sull’ascensore 
 * verificato tramite il metodo {@code isPasseggeriInAttesa}, si imposta il piano attuale dell’ascensore 
 * con il piano di partenza del primo passeggero in attesa di salire sull’ascensore 
 * per muoversi verso l’alto o il basso.</p>
 *
 * <p>Il metodo tiene traccia del valore del piano attuale  dell’ascensore salvandolo nella variabile locale valoreInizialePianoAttuale, 
 * prima che venga impostato con il valore del piano di partenza deL primo passeggero in coda per salire sull’ascensore.</p> 
 *
 * <p>Dopo aver impostato il valore del piano attuale con 
 * il valore del piano di partenza del primo passeggero in coda per salire sull’ascensore,  si usa il metodo {@code stamparePosizioneEStatoAttualeAscensore} 
 * passando il valore della variabile locale valoreInizialePianoAttuale e il metodo stampa a video
 * un messaggio per avvisare l’utente relativo alla posizione attuale e allo stato attuale dell’ascensore,
 * stampando anche quanti passeggeri sono saliti e scesi dall’ascensore.</p>
 */
    private void gestireSpostamentoAscensoreConPasseggeriInAttesa() {
    	int valoreInizialePianoAttuale = pianoAttuale;	
        	if (this.getPasseggeri().isEmpty() == true && isPasseggeriInAttesa() == true) {
        		if(codaUp.isEmpty() == false) {
        			pianoAttuale = codaUp.peek().getPianoPartenza();
                } else if(codaDown.isEmpty() == false) {
                	pianoAttuale = codaDown.peek().getPianoPartenza();
                }
        		stamparePosizioneEStatoAttualeAscensore(valoreInizialePianoAttuale);
        	}
        }
    
/**
 * Il metodo {@code stampareStatoPasseggeriSalitiScesiAscensore} viene usato per far salire e scendere i passeggeri dall'ascensore  stampando lo stato delle operazioni effettuate.
 * 
 * <p>Si tiene traccia nelle variabili contaCaricati e contaScaricati, il numero di passeggeri saliti e scesi dall'ascensore. 
 * I passeggeri salgono e scendono dall’ascensore tramite i metodi {@code caricarePasseggeriAscensore} e {@code scaricarePasseggeriAscensore}. 
 * Nella variabile intera size si tiene traccia del numero di passeggeri presenti sull’ascensore prima che esso venga modificato dai passeggeri che salgono sull’ascensore.</p>
 *
 * <p>Se almeno un passeggero sale o scende dall'ascensore, viene stampato a video un messaggio per l'utente indicando a quale piano 
 * si trova attualmente l'ascensore.Poi tramite i metodi {@code stampareStatoPasseggeriCaricati} e {@code stampareStatoPasseggeriScaricati},
 * si stampa a video il numero di passeggeri saliti e scesi dall'ascensore e quanti passeggeri si trovano sull'ascensore.</p>
 *
 * @param valoreAttualePianoAttuale Il valore del piano attuale a cui si trova l'ascensore.
 */
    private void stampareStatoPasseggeriSalitiScesiAscensore(int valoreAttualePianoAttuale) {
     	int contaCaricati = 0, contaScaricati = 0, size = 0;
     	contaScaricati = scaricarePasseggeriAscensore(valoreAttualePianoAttuale);
     	size = this.getPasseggeri().size();
     	contaCaricati = caricarePasseggeriAscensore(valoreAttualePianoAttuale);
     	if(contaScaricati != 0 || contaCaricati != 0) {
	     	System.out.println(msgPosizioneAscensore+valoreAttualePianoAttuale+msgPianoAttualeAscensore+msgPasseggeriPossonoSalireScendereAscensore);
		    stampareStatoPasseggeriScaricati(contaScaricati, size);
	     	stampareStatoPasseggeriCaricati(contaCaricati);
     	}
     }
    
/**
 *Il metodo {@code stamparePosizioneEStatoAttualeAscensore} serve per stampare a video la posizione attuale dell'ascensore, lo stato attuale dell'ascensore 
 * e quanti passeggeri sono saliti e scesi dall'ascensore.
 * 
 * <p>Se il valore del piano attuale dell'ascensore è superiore al valore del piano passato al metodo,
 * si effettua un ciclo fino a che i due valori non sono uguali. All'interno del ciclo si incrementa dii un unità il valore del piano passato al metodo; 
 * si stampa un messaggio a video dicendo all'utente che l'ascensore è salito al piano equivalente al valore ottenuto dall'operazione precedente;
 * Infine tramite il metodo {@code stampareStatoPasseggeriSalitiScesiAscensore}, si stampa a video un messaggio per l'utente relativo 
 * alla posizione attuale dell'ascensore e si dice all'utente quanti passeggeri sono saliti e scesi dall'ascensore.</p>
 *
 * <p>Se il valore del piano attuale dell'ascensore è inferiore al valore del piano passato al metodo,
 * si effettua un ciclo fino a che i due valori non sono uguali. All'interno del ciclo si incrementa dii un unità il valore del piano passato al metodo; 
 * si stampa un messaggio a video dicendo all'utente che l'ascensore è sceso al piano equivalente al valore ottenuto dall'operazione precedente;
 * Infine tramite il metodo {@code stampareStatoPasseggeriSalitiScesiAscensore}, si stampa a video un messaggio per l'utente relativo 
 * alla posizione attuale dell'ascensore e si dice all'utente quanti passeggeri sono saliti e scesi dall'ascensore.</p>
 *
 * <p>Se il valore del piano passato al metodo è uguale al valore del piano attuale,tramite il metodo {@code stampareStatoPasseggeriSalitiScesiAscensore }, si stampa a video un messaggio per l'utente relativo 
 *  alla posizione attuale dell'ascensore e si dice all'utente quanti passeggeri sono saliti e scesi dall'ascensore 
 *
 * @param valoreInizialePianoAttuale Il valore del piano attuale a cui si trova l'ascensore.
 */
    private void stamparePosizioneEStatoAttualeAscensore(int valoreInizialePianoAttuale) {
    	 if(pianoAttuale > valoreInizialePianoAttuale) {
    		 	while(pianoAttuale != valoreInizialePianoAttuale) {
    		 			valoreInizialePianoAttuale++;
    		 			System.out.println(msgPosizioneAscensoreSalito+valoreInizialePianoAttuale+msgPianoAttualeAscensore);
    		 			stampareStatoPasseggeriSalitiScesiAscensore(valoreInizialePianoAttuale);
    		 	}	 
    	 } else if(pianoAttuale < valoreInizialePianoAttuale) {
    		 while(pianoAttuale != valoreInizialePianoAttuale) {
    			 valoreInizialePianoAttuale--;
    			 System.out.println(msgPosizioneAscensoreSceso+valoreInizialePianoAttuale+msgPianoAttualeAscensore);
    			 stampareStatoPasseggeriSalitiScesiAscensore(valoreInizialePianoAttuale);
    		 } 
    	 } else {
    		 stampareStatoPasseggeriSalitiScesiAscensore(valoreInizialePianoAttuale);
    	 }
     }
     
/**
 * Il metodo {@code chiamataEmergenzaAscensore} viene usato per effettuare una chiamata d'emergenza all'ascensore 
 * a un determinato piano a cui si trova l'ascensore. 	
 
 * <p>Prima di effettuare operazioni, il metodo stampa un messaggio per l'utente indicando che si è effetuata una chiamata d'emergenza 
 * al piano scelto al quale effettuare la chiamata d'emergenza all'ascensore.</p>
 *
 * <p>Poi il metodo effettua un'iterazione sull'elenco di passeggeri presenti sull'ascensore aggiungendo alla coda delle chiamate effettuate 
 * all'ascensore i passeggeri che erano sull'ascensore determinando se devono spostarsi verso l'alto o il basso a seconda 
 * che il piano di destinazione dei passeggeri sia minore o maggiore del piano scelto.</p>
 *
 * <p>Dopo che l'iterazione è terminata, tramite il metodo {@code clear} tutti i passeggeri vengono eliminati 
 * dall'elenco dei passeggeri presenti sull'ascensore .</p>
 *
 * <p>Infine il metodo stampa a video lo stato attuale dell'ascensore dopo aver effettuato la chiamata d'emergenza all'ascensore 
 * tramite il metodo {@code stampareStatoAscensore} passando il numero di chiamate effettuate all'ascensore ricavato 
 * dalla somma delle dimensioni delle code di chiamate effettuate all'ascensore dai passeggeri.</p>
 *
 * @param pianoAttuale Il piano attuale a cui si trova l'ascensore al quale viene effettuata la chiamata d'emergenza all'ascensore. 
 */
     private void chiamataEmergenzaAscensore(int pianoAttuale) {
		System.out.println(msgChiamataEmergenzaEffettuata+pianoAttuale+msgPianoAttualeAscensore);
		for(Passeggero p: passeggeri) {
			if(p.getPianoDestinazione() > pianoAttuale) {
				codaUp.add(new ChiamataAscensore(pianoAttuale, p.getPianoDestinazione()));
			} else if(p.getPianoDestinazione() < pianoAttuale) {
				codaDown.add(new ChiamataAscensore(pianoAttuale, p.getPianoDestinazione()));
			}
		}
		passeggeri.clear();
		int numeroChiamate = codaUp.size() + codaDown.size();
		stampareStatoAscensore(numeroChiamate);
	}

/**
 * Il metodo {@code stampareStatoPasseggeri} viene usato per creare una stringa descrittiva relativa 
 * allo stato attuale dei passeggeri presenti sull'ascensore..  
 *
 * <p>Il metodo utilizza un oggetto di tipo StringBuffer per creare la stringa descrittiva, 
 * aggiungendo diverse stringhe tramite il metodo append .</p>
 *
 * <p>Si itera sull'elenco di passeggeri presenti sull'ascensore; aggiungendo allo StringBuffer creato una stringa riguardo 
 * il piano di partenza e il piano di destinazione di ogni singolo passeggero assumendo che il piano di partenza dei passeggeri sia il piano attuale a cui si trova l'ascensore.</p>
 *
 * <p>Le stringhe descrittive relative allo stato dei passeggeri possono essere: il passeggero si sposta verso  l’alto 
 * o il passeggero si sposta verso  il basso.</p>
* 
 * <p>Il passeggero si sposta verso  l'alto se il piano di destinazione del passeggero è maggiore del piano attuale dell'ascensore, 
 * altrimenti se il piano di destinazione è minore del piano, attuale dell'ascensore il passeggero si sposta  verso il basso.</p>
 *
 * @return La stringa descrittiva dello stato attuale dei passeggeri.
 */
	private String stampareStatoPasseggeri() {
	    StringBuffer output = new StringBuffer();
	    for(int i = 0; i < passeggeri.size(); i++) {
	        Passeggero p = passeggeri.get(i);
	    	if (p.getPianoDestinazione() > pianoAttuale) {
	            output.append(String.format(msgPasseggeroSpostarsiAlto, p.getPianoDestinazione(), pianoAttuale)).append("\n");
	        } else if (p.getPianoDestinazione() < pianoAttuale) {
	            output.append(String.format(msgPasseggeroSpostarsiBasso, p.getPianoDestinazione(), pianoAttuale)).append("\n");
	        }
	    }
	    return output.toString();      
	}
	
/**
 * Il metodo {@code stampareStatoAscensore} viene usato per creare una stringa descrittiva relativa 
 * allo stato attuale dell'ascensore riguardo lo stato di partenza dei passeggeri, 
 * il numero di passeggeri presenti sull'ascensore e il relativo stato attuale, 
 * il numero di chiamate effettuate all'ascensore e il relativo stato attuale..  
 *
 * <p>Il metodo utilizza un oggetto di tipo StringBuffer per creare la stringa descrittiva, 
 * aggiungendo diverse stringhe tramite il metodo append .</p>
 *
 * <p>Si aggiunge all'oggetto StringBuffer creato, la stringa descrittiva riguardo lo stato iniziale'dell'ascensore  
 * stampando i valori della portata massima dell'ascensore, il numero di piani percorribili dall'ascensore 
 * e il piano da cui parte l'ascensore per muoversi.</p>
 *   	
 * <p>Poi si aggiunge all'oggetto StringBuffer creato, la stringa descrittiva riguardo il numero di passeggeri presenti sull'ascensore 
 * seguita dalle stringhe descrittive restituite dal metodo {@code stampareStatoPasseggeri} 
 * eseguito per ogni singolo passeggero iterando sull’elenco di passeggeri presenti sull’ascensore.</p>   
 *   
 * <p>Poi si aggiunge all'oggetto StringBuffer creato, la stringa descrittiva riguardo il numero di chiamate effettuato all'ascensore 
 * dai passeggeri seguito dalle stringhe descrittive restituite  dal metodo {@code otoString} eseguito sui passeggeri 
 * presenti nelle code delle chiamate effettuate all'ascensore iterando su di esse.</p>   
 *   
 * <p>Infine il metodo stampa a video la stringa formata utilizzando il metodo toString sull'oggetto 
 * di tipo StringBuffer a cui sono state concatenate le stringhe riguardo lo stato attuale dell'ascensore .</p>
 *   
 * @param numeroChiamate Il numero di chiamate effettuate all'ascensore da utilizzare per stampare lo stato attuale delle chiamate effettuate all'ascensore.
 *
 * @return La stringa descrittiva dello stato attuale dell'ascensore.
 */
	public String stampareStatoAscensore(int numeroChiamate) {
	    StringBuffer output = new StringBuffer();
	    output.append(String.format(msgStatoAscensorePartenza, this.getPortataMassima(), this.getNumeroPiani(), this.getPianoAttuale())).append("\n");
	    output.append(String.format(msgNumeroPasseeggeriAscensore, passeggeri.size())).append("\n");
	    output.append(stampareStatoPasseggeri());
	    output.append(String.format(msgNumeroChiamateAscensore, numeroChiamate)).append("\n");
	    for (ChiamataAscensore chiamata : this.getCodaUp()) {
	        output.append(chiamata.toString()).append("\n");
	    }
	    for (ChiamataAscensore chiamata : this.getCodaDown()) {
	        output.append(chiamata.toString()).append("\n");
	    }
	    System.out.print(output.toString());  
	    return output.toString();      
	}

/**
* Il metodo {@code inizializzareStatoInizialeAscensoreRandom} viene usato per impostare le variabili dell'ascensore con dei 
* valori estratti a caso dall'intervallo compreso tra il valore minimo di quella variabile e il valore massimo inserito dall'utente.  
*
* <p>Tramite il metodo  {@code estraiIntero} della classe {@code EstrazioniCasuali}, la portata massima dell'ascensore viene impostata  con un valore casuale 
* estratto a caso dall'intervallo compreso tra il valore minimo pari a 7,  e il valore massimo che è quello impostato dall'utente.</p>
*
* <p>Tramite il metodo  {@code estraiIntero} della classe {@code EstrazioniCasuali},  il numero dei piani percorribili dall'ascensore viene impostato 
* con un valore casuale estratto a caso dall'intervallo compreso tra il valore minimo pari a 10, e il valore massimo 
* che è quello impostato dall'utente.</p>
*
* <p>Tramite il metodo  {@code estraiIntero} della classe {@code EstrazioniCasuali}, il piano iniziale da cui inizia a muoversi l'ascensore 
* viene impostato con un valore casuale estratto a caso dall'intervallo compreso tra il valore minimo pari a 0, e il valore massimo 
* pari al numero di piani percorribili dall’ascensore.</p>
*
* <p>Tramite il metodo  {@code estraiIntero} della classe {@code EstrazioniCasuali}, il numero di passeggeri presenti sull'ascensore  viene impostato 
* con un valore estratto acaso dall’intervallo compreso tra il valore minimo pari a 3, e il valore massimo 
* che è stato impostato dall'utente.</p>
*
* <p>Dopo aver impostato il numero di passeggeri presenti sull’ascensore, si effettua un iterazione per impostare il piano di destinazione 
* di ogni singolo passeggero  con un valore estratto a caso tramitei il metodo  {@code estraiIntero} della classe {@code EstrazioniCasuali} 
* estraendo a caso un valore dall’intervallo compreso tra il valore minimo e il numero di piani percorribili dall’ascensore assicurandosi che il valore del piano di destinazione di ogni singolo passeggero sia diverso dal valore del piano attuale dell’ascensore.</p>
*
* <p>Tramite il metodo  {@code estraiIntero} della classe {@code EstrazioniCasuali}, il numero   di chiamate effettuate all’ascensore dai passeggeri 
* per spostarsi verso l’alto o il basso viene impostato con un valore estratto acaso dall’intervallo compreso tra il valore minimo pari a 5, 
* e il valore massimo che è stato impostato dall'utente.</p>
*
* <p>Dopo aver impostato il numero di chiamate effettuate all’ascensore dai passeggeri, si effettua un iterazione per impostare 
* il piano di partenza e il piano di destinazione di ogni singolo passeggero che ha effettuato una chiamata all’ascensore 
* con un valore estratto a caso.</p> 
*
* <p>Tramite il metodo  {@code estraiIntero} della classe {@code EstrazioniCasuali}, si estrae a caso un valore dall’intervallo compreso tra 
*  il valore minimo e il numero di piani percorribili dall’ascensore per impostare il piano di partenza e il piano di destinazione 
*  di ogni singolo passeggero che ha effettuato una chiamata all’ascensore assicurandosi che il piano di partenza 
* e il piano di destinazione abbiano due valori diversi.</p>
*
* @param portataMassimaRandom Il valore inserito dall’utente da utilizzare per impostare la portata massima dell’ascensore 
* estraendo un valore a caso dall’intervallo compreso  tra il valore minimo e il valore impostato dall’utente.
*
* @param numeroPianiRandom Il valore inserito dall’utente da utilizzare per impostare il numero di piani percorribili dall’ascensore 
* estraendo un valore a caso dall’intervallo compreso  tra il valore minimo e il valore impostato dall’utente.
*
* @param numeroChiamateRandom Il valore inserito dall’utente da utilizzare per impostare il numero di chiamate effetuate all’ascensore 
* estraendo un valore a caso dall’intervallo compreso  tra il valore minimo e il valore impostato dall’utente.
*
* @param numeroPasseggeriRandom Il valore inserito dall’utente da utilizzare per impostare il numero di passeggeri presenti sull’ascensore 
* estraendo un valore a caso dall’intervallo compreso  tra il valore minimo e il valore impostato dall’utente.
*
* @return Il numero di chiamate effettuate all'ascensore dai passeggeri per spostarsi verso l'alto o il basso.
*/
	public int inizializzareStatoInizialeAscensoreRandom(int portataMassimaRandom, int numeroPianiRandom, int numeroChiamateRandom, int numeroPasseggeriRandom) {
		int pianoPartenza = 0, pianoDestinazione = 0, valido = 0, validooo = 0, numeroChiamate = 0, numeroPasseggeri = 0;
		this.setPortataMassima(EstrazioniCasuali.estraiIntero(minValPortataMassima, portataMassimaRandom));
		this.setNumeroPiani(EstrazioniCasuali.estraiIntero(minValNumeroPiani, numeroPianiRandom));
		this.setPianoAttuale(EstrazioniCasuali.estraiIntero(minValPianoIniziale, this.numeroPiani));
		numeroChiamate = EstrazioniCasuali.estraiIntero(minValNumeroChiamate, numeroChiamateRandom);
		numeroPasseggeri = EstrazioniCasuali.estraiIntero(minValNumeroPasseggeri, numeroPasseggeriRandom);
		for(int i = 0; i < numeroPasseggeri; i++) {
			validooo = 0;
			int pianoDestinazioneee = 0;
			do {
				pianoDestinazioneee = EstrazioniCasuali.estraiIntero(minValPianoIniziale, this.getNumeroPiani());
				if(pianoDestinazioneee != pianoAttuale) {
					validooo = 1;
				}
			} while(validooo == 0);
			passeggeri.add(new Passeggero(pianoDestinazioneee));
		}
		for(int i = 0; i < numeroChiamate; i++) {
			valido = 0;
			do {
				pianoPartenza = EstrazioniCasuali.estraiIntero(minValPianoIniziale, this.getNumeroPiani());
				pianoDestinazione = EstrazioniCasuali.estraiIntero(minValPianoIniziale, this.getNumeroPiani());
				if(pianoPartenza != pianoDestinazione) {
					valido = 1;
				}
			} while(valido == 0);
			this.aggiungereChiamataAscensore(pianoPartenza, pianoDestinazione );
		}
		return numeroChiamate;
	}
	
/**
 * Il metodo {@code salvareAscensoreFile} viene usato per salvare su file 
 * lo stato attuale dell'ascensore salvando su file le variabili attuali dell'ascensore.  	
 *
 * <p>Il metodo crea un oggetto di tipo AscensoreData passando al costruttore della classe 
 * le variabili attuali dell'ascensore da utilizzare per effettuare il salvataggio su file dell'ascensore.</p>
 *
 * <p>Poi tramite il metodo  {@code salvaSingoloOggetto} della classe {@code ServizioFile} passando al metodo il file su cu i salvare l'ascensore, 
 * si salva sul file passato l'oggetto di tipo AscensoreData appena creato contenente le variabili attuali dell'ascensore.</p>
 *
 * @param fileAscensore Il file da utilizzare per salvare su file lo stato attuale dell'ascensore. 
 */
	public void salvareAscensoreFile(File fileAscensore) {
        AscensoreData data = new AscensoreData(this.getPortataMassima(), this.getNumeroPiani(), this.getPianoAttuale(), this.getDirezione(), this.getPasseggeri(), this.getCodaUp(), this.getCodaDown());
        ServizioFile.salvaSingoloOggetto(fileAscensore, data);
	}
	
/**
 * Il metodo {@code caricareAscensoreFile} viene usato per effettuare il caricamento da file dello stato attuale dell'ascensore 
 * impostando le variabili dell'ascensore con le variabili ottenute dal caricamento dal file.  	
 *
 * <p>Tramite il metodo  {@code caricaSingoloOggetto} della classe {@code ServizioFile} passando al metodo il file da utilizzare per il caricamento, 
 * si imposta un oggetto di tipo Object con l'oggetto caricato dal file.</p>
 *
 * <p>Se l'oggetto caricato è di tipo AscensoreData verificato tramite l'operatore {@code instanceof} 
 * si esegue il metodo {@code caricareVariabiliAscensore passando} l'oggetto caricato dal file per 
 * impostare le variabili dell'ascensore con le variabili caricate dal file.</p>
 *
 * <p>Se l'oggetto caricato dal file non è di tipo AscensoreData, si stampa a video un messaggio di errore per l'utente.</p>
 *
 * @param fileAscensore Il file da utilizzare per caricare da file lo stato attuale dell'ascensore.
 */
	public void caricareAscensoreFile(File fileAscensore) {
		Object obj = ServizioFile.caricaSingoloOggetto(fileAscensore);
        if (obj instanceof AscensoreData) {
        	caricareVariabiliAscensoreFile(obj);
        } else {
            System.out.println(msgErroreFile);
        }
    }
	
/**
 * Il metodo {@code caricareVariabiliAscensoreFile} viene usato per impostare le variabili dell'ascensore 
 * utilizzando le variabili contenute in un oggetto caricato da un file.
 * 
 * <p>Il metodo utilizza un costrutto try-catch per gestire eventuali eccezioni 
 * che potrebbero verificarsi durante l'esecuzione. Nel blocco try, l'oggetto 
 * fornito viene castato a {@code AscensoreData}, e le variabili dell'ascensore 
 * vengono impostate utilizzando i metodi setter. Nel blocco catch, se si verifica 
 * un'eccezione, viene stampato un messaggio di errore appropriato e la traccia 
 * dello stack dell'eccezione.</p>
 * 
 * <p>Il cast dell'oggetto viene eseguito dal tipo {@code Object} al tipo 
 * {@code AscensoreData}. Successivamente, le variabili dell'ascensore vengono 
 * impostate con i valori ottenuti tramite i metodi getter della classe 
 * {@code AscensoreData}.</p>
 * 
 * @param obj L'oggetto caricato dal file da utilizzare per impostare le variabili 
 * dell'ascensore. Deve essere un'istanza di {@code AscensoreData}.
 */
	private void caricareVariabiliAscensoreFile(Object obj) {
		try {
        	AscensoreData data = (AscensoreData) obj;
            this.setPortataMassima(data.getPortataMassima());
            this.setNumeroPiani(data.getNumeroPiani());
            this.setPianoAttuale(data.getPianoAttuale());
            this.setDirezione(data.getDirezione());
            this.setPasseggeri(data.getPasseggeri());
            this.setCodaUp(data.getCodaUp());
            this.setCodaDown(data.getCodaDown());
        } catch(Exception e) {
        	if(e instanceof ClassCastException) {
        		System.out.println(msgClassCastExceptionAscensoreData);
            	e.printStackTrace();
        	} else {
        		System.out.println(msgEccezioniGenerateImpostazioneVariabiliAscensore);
        		e.printStackTrace();
        	}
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
	private int sceltaEffettuataUtente(String message) {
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
