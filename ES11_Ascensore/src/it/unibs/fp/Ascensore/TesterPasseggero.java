package it.unibs.fp.Ascensore;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * La classe {@code TesterPasseggero} è una classe di test per la classe {@link Passeggero},
 * che verifica il corretto funzionamento dei metodi della classe {@link Passeggero}.
 */
public class TesterPasseggero {
/**
 * L'oggetto passeggero di tipo {@link Passeggero} utilizzato nei metodi di test ,
 * per verificare il funzionamento dei metodi della classe {@link Passeggero}.
 */
	private Passeggero passeggero;
	
/**
 * Il metodo {@code setUp} inizializza un oggetto di tipo {@link Passeggero} prima di ogni test.
 *
 * <p>Prima di ciascun metodo di test, si esegue il metodo  {@code setUp} per impostare lo stato iniziale dell’oggetto di tipo {@link Passeggero} 
 * prima di testare i metodi della classe {@link Passeggero}.</p>
 */
    @BeforeEach
    public void setUp() {
        passeggero = new Passeggero(3);
    }

/**
 * Il metodo {@code testCostruttore} è il test del costruttore della classe {@link Passeggero}.
 *
 * <p>Il test  verifica che il piano di destinazione sia impostato correttamente quando si crea un nuovo oggetto.</p>
 */
    @Test
    public void testCostruttore() {
        assertEquals(3, passeggero.getPianoDestinazione());
    }

/**
 * Il metodo {@code testGetPianoDestinazione} è il test del metodo {@link Passeggero#getPianoDestinazione()}.
 *
 * <p>Il test verifica che il metodo {@link Passeggero#getPianoDestinazione()} restituisca il piano di destinazione corretto del passeggero.</p>
 */
    @Test
    public void testGetPianoDestinazione() {
        assertEquals(3, passeggero.getPianoDestinazione());
    }

/**
 * Il metodo {@code testSetPianoDestinazione} è il  test del metodo {@link Passeggero#setPianoDestinazione(int)}.
 *
 * <p>Il test verifica che il metodo {@link Passeggero#setPianoDestinazione(int)} aggiorni correttamente il piano di destinazione del passeggero.</p>
 */
    @Test
    public void testSetPianoDestinazione() {
       passeggero.setPianoDestinazione(5);
       assertEquals(5, passeggero.getPianoDestinazione());
    }
}
