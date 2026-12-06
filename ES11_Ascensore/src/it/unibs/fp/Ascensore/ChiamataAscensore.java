package it.unibs.fp.Ascensore;
import java.io.Serializable;

/**
 * La classe {@code ChiamataAscensore} rappresenta le chiamate effettuate all'ascensore 
 * dai passeggeri spostandosi dal piano di partenza al piano di destinazione secondo una direzione.
 *
 * <p>La classe {@code ChiamataAscensore} implementa l'interfaccia {@link Serializable} che viene utilizzata 
 * per serializzare le informazioni che verranno salvate su file e deserializzare le informazioni caricate da file.</p>
 *
 * @author Lorenzo
 */
public class ChiamataAscensore implements Serializable {
/**
  *La costante serialVersionUID viene usata durante la serializzazione e la deserializzazione della classe.
 *
 * <p>Il valore corrente della costante è: 4L.</p>
 */
	private static final long serialVersionUID = 4L;
/**
 * La costante msgPasseggeroSpostarsiAlto viene usata nel metodo toString quando il passeggero si sposta verso l'alto.  	
 *
 * <p>Il valore corrente della costante è: "Questo passeggero vuole salire al %d° piano partendo dal %d° piano.".</p>
 */
	private static final String msgPasseggeroSpostarsiAlto = "Questo passeggero vuole salire al %d° piano partendo dal %d° piano.";
/**
 * La costante msgPasseggeroSpostarsiBasso viene usata nel metodo toString quando il passeggero si sposta verso il basso. 	
 *
 * <p>Il valore corrente della costante è: "Questo passeggero vuole scendere al %d° piano partendo dal %d° piano.".</p>
 */
	private static final String msgPasseggeroSpostarsiBasso = "Questo passeggero vuole scendere al %d° piano partendo dal %d° piano.";
/**
 * Il piano di partenza del passeggero.  
 */
	private int pianoPartenza;
/**
 * Il piano di destinazione del passeggero.
 */
    private int pianoDestinazione;
/**
 * La variabile booleana che indica se il passeggero è in attesa o meno di salire sull'ascensore.
 */
    private boolean inAttesa;
/**
 * La direzione presa dal passeggero per muoversi verso l'alto o il basso sull'ascensore.
 *
 * <p>La direzione vale Up, se il passeggero vuole spostarsi verso l'alto.</p>
 *
 * <p>La direzione vale Down, se il passeggero vuole spostarsi verso il basso.</p>
 */
    private DirezioniChiamataAscensore direzione;
    
 /**
  * Il costruttore costruisce un oggetto di tipo {@code ChiamataAscensore} con il piano di partenza e il piano di destinazione specificati.
  *
  * <p>La variabile inAttesa è impostata come falsa di default per ogni nuovo oggetto di tipo ChiamataAscensore.</p>
  *
  * <p>La direzione dell'oggetto di tipo ChiamataAscensore effettuata dal passeggero viene impostata a seconda 
  * che il piano di destinazione sia maggiore o minore del piano di partenza.</p>
  *
  * @param pianoPartenza Il piano di partenza del passeggero che effettua la chiamata all'ascensore.
  *
  * @param pianoDestinazione Il piano di destinazione del passeggero che effettua la chiamata all'ascensore.
  */
    public ChiamataAscensore(int pianoPartenza, int pianoDestinazione) {
        this.pianoPartenza = pianoPartenza;
        this.pianoDestinazione = pianoDestinazione;
        this.inAttesa = false;
        if(pianoDestinazione > pianoPartenza) {
        	this.direzione = DirezioniChiamataAscensore.Up;
        }
        else {
        	this.direzione = DirezioniChiamataAscensore.Down;
        }
    }
    
/**
 * Il metodo {@code getPianoPartenza } restituisce il piano di partenza 
 * del passeggero che effettua la chiamata all'ascensore.
 *
 * @return Il piano di partenza del passeggero che effettua la chiamata all'ascensore.
 */
	public int getPianoPartenza() {
		return  pianoPartenza;
	}
	
/**
 * Il metodo {@code setPianoPartenza } imposta il piano di partenza del passeggero 
 * che effettua la chiamata all'ascensore con il piano di partenza specificato.
 *
 * @param pianoPartenza Il piano di partenza del passeggero che effettua la chiamata all'ascensore da impostare.
 */
	public void setPianoPartenza(int pianoPartenza) {
		this.pianoPartenza = pianoPartenza;
	}
	
/**
 * Il metodo {@code getPianoDestinazione} restituisce il piano di destinazione 
 * del passeggero che effettua la chiamata all'ascensore.
 *
 * @return Il piano di destinazione del passeggero che effettua la chiamata all'ascensore.
 */
	public int getPianoDestinazione() {
		return pianoDestinazione;
	}
	
/**
 * Il metodo {@code setPianoDestinazione} imposta il piano di destinazione 
 * del passeggero che effettua la chiamata all'ascensore con il piano di destinazione specificato. 	
 *
 * @param pianoDestinazione Il piano di destinazione del passeggero che effettua la chiamata all'ascensore da impostare.
 */
	public void setPianoDestinazione(int pianoDestinazione) {
		this.pianoDestinazione = pianoDestinazione;
	}
	
/**
 * Il metodo {@code getDestinazione} restituisce la direzione  presa 
 * dal passeggero che effettua la chiamata all'ascensore.
 *
 * @return La direzione presa dal passeggero che effettua la chiamata all'ascensore.
 */
	public DirezioniChiamataAscensore getDirezione() {
		return direzione;
	}
	
/**
 * Il metodo {@code setDestinazione} imposta la direzione presa 
 * dal passeggero che effettua la chiamata all'ascensore con la direzione specificata.
 *
 * @param direzione La direzione presa dal passeggero che effettua la chiamata all'ascensore da impostare. 
 */
	public void setDirezione(DirezioniChiamataAscensore direzione) {
		this.direzione = direzione;
	}
	
/**
 * Il metodo {@code isInAttesa} restituisce il valore booleano della variabile inAttesa 
 * per sapere se il passeggero che effettua la chiamata è in attesa di salire sull'ascensore.
 *
 * @return Il valore booleano della variabile inAttesa per sapere se il passeggero che effettua la chiamata è in attesa di salire sull'ascensore.
 */
	public boolean isInAttesa() {
		return inAttesa;
	}
	
/**
 * Il metodo {@code setInAttesa} imposta il valore booleano della variabile inAttesa 
 * per sapere se il passeggero che effettua la chiamata all'ascensore è in attesa di salire sull'ascensore con il valore booleano specificato.
 *
 * @param inAttesa Il valore booleano della variabile inAttesa per sapere se il passeggero che effettua la chiamata è in attesa di salire sull'ascensore da impostare.
 */
	public void setInAttesa(boolean inAttesa) {
		this.inAttesa = inAttesa;
	}
	
/**
 * Il metodo toString restituisce una stringa descrittiva 
 * relativa al piano di partenza e al piano di destinazione del passeggero che effettua la chiamata all'ascensore.
 *
  * <p>La stringa descrittiva varia a seconda della direzione presa dal passeggero che effettua la chiamata all'ascensore.</p>
 *
 * <p>Se la direzione presa è quella di spostarsi verso l'alto, si otterrà la stringa descrittiva 
 * per cui il passeggero si vuole spostare verso l'alto partendo dal suo piano di partenza per arrivare al suo piano di destinazione.</p>
 *
 * <p>Se la direzione presa è quella di spostarsi verso il basso, si otterrà la stringa descrittiva 
 * per cui il passeggero si vuole spostare verso il basso partendo dal suo piano di partenza per arrivare al suo piano di destinazione.</p>  
 *
 * @return La stringa descrittiva relativa al piano di partenza e al piano di destinazione del passeggero che effettua la chiamata all'ascensore. 	
 */
	@Override
	public String toString() {
		String msg = ""; 
		if(this.direzione == DirezioniChiamataAscensore.Up) {
			msg = String.format(msgPasseggeroSpostarsiAlto, this.pianoDestinazione, this.pianoPartenza);
		}
		else {
			msg = String.format(msgPasseggeroSpostarsiBasso, this.pianoDestinazione, this.pianoPartenza);
		}
		return msg;
	}
}
