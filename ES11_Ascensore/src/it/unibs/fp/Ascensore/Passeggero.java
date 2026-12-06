package it.unibs.fp.Ascensore;
import java.io.Serializable;

/**
 * La classe {@code Passeggero} rappresenta i passeggeri che vogliono utilizzare 
 * l'ascensore cercando di arrivare a un piano di destinazione.
 *
 * <p>La classe {@code Passeggero} implementa l'interfaccia {@link Serializable} che viene utilizzata 
 * per serializzare le informazioni che verranno salvate su file e deserializzare le informazioni caricate da file.</p>
 *
 * @author Lorenzo
 */
public class Passeggero implements Serializable {
/**
 * La costante serialVersionUID viene usata durante la serializzazione e la deserializzazione della classe.
 * 
 * <p>Il valore corrente della costante è: 3L.</p>
 */
	private static final long serialVersionUID = 3L;
/**
 * Il piano di destinazione del passeggero.
 */
	private int pianoDestinazione;

/**
 * Il costruttore costruisce un nuovo oggetto di tipo {@code Passeggero} con il piano di destinazione specificato.
 *
 * @param pianoDestinazione Il piano di destinazione del passeggero.
 */
	public Passeggero(int pianoDestinazione) {
        this. pianoDestinazione = pianoDestinazione;
    }	
    
/**
 * Il metodo {@code getPianoDestinazione} restituisce il piano di destinazione del passeggero.
 *
 * @return Il piano di destinazione del passeggero.
 */
    public int getPianoDestinazione() {
		return pianoDestinazione;
	}
	
/**
 * Il metodo {@code setPianoDestinazione} imposta il piano di destinazione del passeggero con il piano di destinazione specificato.	
 *
 * @param pianoDestinazione Il piano di destinazione del passeggero da impostare.
 */
    public void setPianoDestinazione(int pianoDestinazione) {
		this.pianoDestinazione = pianoDestinazione;
	}
}
