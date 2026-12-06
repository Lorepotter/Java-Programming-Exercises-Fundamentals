package it.unibs.fp.Ascensore;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * La classe {@code TesterChiamataAscensore} è una classe di test per la classe {@link ChiamataAscensore},
 * che verifica il corretto funzionamento dei metodi della classe {@link ChiamataAscensore}.
 */
public class TesterChiamataAscensore {
/**
 * La stringa stringaAttesaAlto vien usata dal metodo {@code testToString} per testare il metodo {@link ChiamataAscensore#toString()},
 * quando il passeggero vuole spostarsi verso l'alto partendo da un piano di partenza per raggiungere un determinato piano di destinazione.
 * 
 * <p>Il valore attuale della costante è: "Questo passeggero vuole salire al %d° piano partendo dal %d° piano.".</p>	
 */
	private static final String stringaAttesaAlto = "Questo passeggero vuole salire al %d° piano partendo dal %d° piano.";
/**
 * La stringa stringaAttesaBasso vien usata dal metodo {@code testToString} per testare il metodo {@link ChiamataAscensore#toString()},
 * quando il passeggero vuole spostarsi verso il basso partendo da un piano di partenza per raggiungere un determinato piano di destinazione.
 * 
 * <p>Il valore attuale della costante è: "Questo passeggero vuole scendere al %d° piano partendo dal %d° piano.".</p>	
	 */	
	private static final String stringaAttesaBasso = "Questo passeggero vuole scendere al %d° piano partendo dal %d° piano.";
/**
 * L'oggetto chiamataUno di tipo {@link ChiamataAscensore} utilizzato nei metodi di test ,
 * per verificare il funzionamento dei metodi della classe {@link ChiamataAscensore}.
 */	
	private ChiamataAscensore chiamataUno;
/**
 * L'oggetto chiamataDue di tipo {@link ChiamataAscensore} utilizzato nei metodi di test ,
 * per verificare il funzionamento dei metodi della classe {@link ChiamataAscensore}.
 */   
	private ChiamataAscensore chiamataDue;

/**
 * Il metodo {@code setUp} inizializza un oggetto di tipo {@link ChiamataAscensore} prima di ogni test.
 *
 * <p>Prima di ciascun metodo di test, si esegue il metodo  {@code setUp} per impostare lo stato iniziale dell’oggetto 
 * di tipo {@link ChiamataAscensore}, prima di testare i metodi della classe {@link ChiamataAscensore}.</p>
*/	
    @BeforeEach
    public void setUp() {
        chiamataUno = new ChiamataAscensore(3, 7);
        chiamataDue = new ChiamataAscensore(9, 5);
    }

/**    
 * Il metodo {@code testCostruttore} è il test del costruttore della classe {@link ChiamataAscensore}.
 *
 * <p>Il test verifica che il piano di partenza e il piano di destinazione del passeggero, 
 * la variabile booleana inAttesa e la direzione presa dal passeggero siano impostati correttamente quando si crea un nuovo oggetto.</p>
 */
    @Test
    public void testCostruttore() {
        assertEquals(3, chiamataUno.getPianoPartenza());
        assertEquals(9, chiamataDue.getPianoPartenza());
        assertEquals(7, chiamataUno.getPianoDestinazione());
        assertEquals(5, chiamataDue.getPianoDestinazione());
        assertEquals(false, chiamataUno.isInAttesa());
        assertEquals(false, chiamataDue.isInAttesa());
        assertEquals(DirezioniChiamataAscensore.Up, chiamataUno.getDirezione());
        assertEquals(DirezioniChiamataAscensore.Down, chiamataDue.getDirezione());
    }

/**
 * Il metodo {@code testGetPianoPartenza} è il test del metodo {@link ChiamataAscensore#getPianoPartenza()}.
 *
 * <p>Il test verifica che il metodo {@link ChiamataAscensore#getPianoPartenza()} restituisca il piano di partenza corretto del passeggero.</p>
 */
    @Test
    public void testGetPianoPartenza() {
        assertEquals(3, chiamataUno.getPianoPartenza());
        assertEquals(9, chiamataDue.getPianoPartenza());
    }

/**
 * Il metodo {@code testGetPianoDestinazione} è il test del metodo {@link ChiamataAscensore#getPianoDestinazione()}.
 *
 * <p>Il test verifica che il metodo {@link ChiamataAscensore#getPianoDestinazione()} 
 * restituisca il piano di destinazione corretto del passeggero.</p>
 */
    @Test
    public void testGetPianoDestinazione() {
        assertEquals(7, chiamataUno.getPianoDestinazione());
        assertEquals(5, chiamataDue.getPianoDestinazione());
    }

/**
 * Il metodo {@code testIsInAttesa} è il test del metodo {@link ChiamataAscensore#isInAttesa()}.
 *
 * <p>Il test verifica che il metodo {@link ChiamataAscensore#isInAttesa()} restituisca il valore booleano corretto della variabile inAttesa.</p>
 */
    @Test
    public void testIsInAttesa() {
    	assertEquals(false, chiamataUno.isInAttesa());
        assertEquals(false, chiamataDue.isInAttesa());
    }
  
/**
 * Il metodo {@code testGetDirezione} è il test del metodo {@link ChiamataAscensore#getDirezione()}.
 *
 * <p>Il test verifica che il metodo {@link ChiamataAscensore#getDirezione()} 
 * restituisca il valore corretto della direzione presa dal passeggero.</p>
 */    
    @Test
    public void testGetDirezione() {
        assertEquals(DirezioniChiamataAscensore.Up, chiamataUno.getDirezione());
        assertEquals(DirezioniChiamataAscensore.Down, chiamataDue.getDirezione());
    }
    
/**
 * Il metodo {@code testSetPianoPartenza} è il  test del metodo {@link ChiamataAscensore#setPianoPartenza(int)}.
 *
 * <p>Il test verifica che il metodo {@link ChiamataAscensore#setPianoPartenza(int)} aggiorni correttamente il piano di partenza del passeggero.</p>
 */    
    @Test
    public void testSetPianoPartenza() {
        chiamataUno.setPianoPartenza(8);
    	assertEquals(8, chiamataUno.getPianoPartenza());
    	chiamataDue.setPianoPartenza(1);
    	assertEquals(1, chiamataDue.getPianoPartenza());
    }

/**
 * Il metodo {@code testSetPianoDestinazione} è il  test del metodo {@link ChiamataAscensore#setPianoDestinazione(int)}.
 *
 * <p>Il test verifica che il metodo {@link ChiamataAscensore#setPianoDestinazione(int)} 
 * aggiorni correttamente il piano di destinazione del passeggero.</p>
 */    
    @Test
    public void testSetPianoDestinazione() {
        chiamataUno.setPianoDestinazione(2);
    	assertEquals(2, chiamataUno.getPianoDestinazione());
    	chiamataDue.setPianoDestinazione(12);
    	assertEquals(12, chiamataDue.getPianoDestinazione());
    }

/**
 * Il metodo {@code testSetInAttesa} è il  test del metodo {@link ChiamataAscensore#setInAttesa(boolean)}.
 *
 * <p>Il test verifica che il metodo {@link ChiamataAscensore#setInAttesa(boolean)} 
 * aggiorni correttamente il valore booleano della variabile inAttesa.</p>
 */    
    @Test
    public void testSetInAttesa() {
    	chiamataUno.setInAttesa(true);
    	assertEquals(true, chiamataUno.isInAttesa());
    	chiamataDue.setInAttesa(true);
    	assertEquals(true, chiamataDue.isInAttesa());
    }
   
/**
 * Il metodo {@code testSetDirezione} è il  test del metodo {@link ChiamataAscensore#setDirezione(DirezioniChiamataAscensore)}.
 *
 * <p>Il test verifica che il metodo {@link ChiamataAscensore#setDirezione(DirezioniChiamataAscensore)} 
 * aggiorni correttamente il valore della direzione presa dal passeggero.</p>
 */    
    @Test
    public void testSetDirezione() {
    	chiamataUno.setDirezione(DirezioniChiamataAscensore.Down);
    	assertEquals(DirezioniChiamataAscensore.Down, chiamataUno.getDirezione());
    	chiamataDue.setDirezione(DirezioniChiamataAscensore.Up);
    	assertEquals(DirezioniChiamataAscensore.Up, chiamataDue.getDirezione());
    }
    
/**
 * Il metodo {@code testToString} è il  test del metodo {@link ChiamataAscensore#toString()}.
 *
 * <p>Il test verifica che il metodo {@link ChiamataAscensore#toString()} restituisca la stringa descrittiva corretta 
 * relativa al passeggero che effettua una chiamata all'ascensore.</p>    
 */    
    @Test
    public void testToString() {
    	String alto = String.format(stringaAttesaAlto, chiamataUno.getPianoDestinazione(), chiamataUno.getPianoPartenza());
    	String basso = String.format(stringaAttesaBasso, chiamataDue.getPianoDestinazione(), chiamataDue.getPianoPartenza());
    	assertEquals(alto, chiamataUno.toString());
    	assertEquals(basso, chiamataDue.toString());
    }
}
