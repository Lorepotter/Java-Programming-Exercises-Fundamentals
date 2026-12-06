package it.unibs.fp.Ascensore;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.PriorityQueue;

/**
 * La classe {@code AscensoreData} viene utilizzata per 
 * salvare su file e caricare da file le variabili che compongono la classe Ascensore.
 *
 * <p>La classe {@code AscensoreData} implementa l'interfaccia {@link Serializable} che viene utilizzata 
 * per serializzare le informazioni che verranno salvate su file e deserializzare le informazioni caricate da file.</p> 
 *
 * @author Lorenzo
 */
public class AscensoreData implements Serializable {
/**
 * La costante serialVersionUID viene usata durante la serializzazione e la deserializzazione della classe.    
 *
 * <p>Il valore corrente della costante è: 7L.</p>
   */
    private static final long serialVersionUID = 7L;
/**
 * La portata massima dell'ascensore. 	
 */
    private int portataMassima;
/**
 * Il numero di piani che l'ascensore può percorrere.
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
 * Il costruttore costruisce un oggetto di tipo {@code AscensoreData} con la portata massima, il numero dei piani, il piano attuale, la direzione, 
 * l'elenco dei passeggeri, la coda up delle chiamate all'ascensore e la coda down delle chiamate all'ascensore specificati.     
 *
 * @param portataMassima La portata massima dell'ascensore.
 *
 * @param numeroPiani il numero di piani che l’ascensore può percorrere.
 *
 * @param pianoAttuale  Il piano attuale a cui si trova l'ascensore.
 *
 * @param direzione La direzione con cui si sta muovendo l'ascensore.
 *
 * @param passeggeri L'elenco di passeggeri presenti sull'ascensore.
 *
 * @param codaUp La coda delle chiamate effettuate all'ascensore dai passeggeri per spostarsi verso l'alto.
 *
 * @param codaDown La coda delle chiamate effettuate all'ascensore dai passeggeri per spostarsi verso il basso.
 */
    public AscensoreData(int portataMassima, int numeroPiani, int pianoAttuale, DirezioniAscensore direzione,
                         ArrayList<Passeggero> passeggeri,
                         PriorityQueue<ChiamataAscensore> codaUp,
                         PriorityQueue<ChiamataAscensore> codaDown) {
        this.portataMassima = portataMassima;
        this.numeroPiani = numeroPiani;
        this.pianoAttuale = pianoAttuale;
        this.direzione = direzione;
        this.passeggeri = passeggeri;
        this.codaUp = codaUp;
        this.codaDown = codaDown;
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
 * Il metodo {@code getNumeroPiani} restituisce il numero di piani che l’ascensore può percorrere.     
 
 * @return Il numero di piani che l’ascensore può percorrere.
 */
    public int getNumeroPiani() {
        return numeroPiani;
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
 * Il metodo {@code getDirezione} restituisce la direzione dell'ascensore.     
 *
 * @return La direzione attuale dell'ascensore.
 */
    public DirezioniAscensore getDirezione() {
    	return direzione;
    }
            
/**
 * Il metodo {@code getPasseggeri} restituisce l'elenco dei passeggeri presenti sull'ascensore.     
 *
 * @return L'elenco di passeggeri presenti sull'ascensore.
 */
    public ArrayList<Passeggero> getPasseggeri() {
        return passeggeri;
    }
    
/**
 * Il metodo {@code getCodaUp} restituisce la coda delle chiamate effettuate all'ascensore dai passeggeri per spostarsi verso l'alto.     
 *
 * @return La coda delle chiamate effettuate all'ascensore dai passeggeri per spostarsi verso l'alto.
 */
    public PriorityQueue<ChiamataAscensore> getCodaUp() {
        return codaUp;
    }
    
/**
 * Il metodo {@code getCodaDown} restituisce la coda delle chiamate effettuate all'ascensore dai passeggeri per spostarsi verso il basso.     
 *
 * @return La coda delle chiamate effettuate all'ascensore dai passeggeri per spostarsi verso il basso.
 */
    public PriorityQueue<ChiamataAscensore> getCodaDown() {
        return codaDown;
    }
}
