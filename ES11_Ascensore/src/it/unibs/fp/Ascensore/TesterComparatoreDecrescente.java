package it.unibs.fp.Ascensore;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

/**
 * La classe {@code TesterComparatoreDecrescente} è una classe di test per la classe {@link ComparatoreDecrescente},
 * che verifica il corretto funzionamento dei metodi della classe {@link ComparatoreDecrescente}.
 */
public class TesterComparatoreDecrescente {
	
/**
 * Il metodo {@code testComparareChiamatePianoPartenzaUguali} verifica il funzionamento 
 * del metodo {@link ComparatoreCrescente#compare(ChiamataAscensore, ChiamataAscensore)}, quando le chiamate hanno lo stesso piano di partenza.
 * 
 * <p>Il risultato atteso dal test è 0, indicando che le chiamate sono considerate uguali.</p>
 */	
	@Test
	public void testComparareChiamatePianoPartenzaUguali() {
		ChiamataAscensore c2 = new ChiamataAscensore(5, 3);
		ChiamataAscensore c1 = new ChiamataAscensore(5, 3);
        ComparatoreDecrescente comparatore = new ComparatoreDecrescente ();
        int risultato = comparatore.compare(c1, c2);
        assertEquals(0, risultato);
	}
	
/**
 * Il metodo {@code testComparareChiamatePianoPartenzaMinore} verifica il funzionamento 
 * del metodo {@link ComparatoreCrescente#compare(ChiamataAscensore, ChiamataAscensore)}, quando la prima chiamata ha 
 * un piano di partenza superiore rispetto alla seconda.
 *
 * <p>Il risultato atteso dal test è un valore negativo, indicando che la prima chiamata è minore della seconda in ordine decrescente.</p>
 */
	@Test
    public void testComparareChiamatePianoPartenzaMinore() {
        ChiamataAscensore c2 = new ChiamataAscensore(4, 2);
        ChiamataAscensore c1 = new ChiamataAscensore(6, 5);
        ComparatoreDecrescente  comparatore = new ComparatoreDecrescente ();
        int risultato = comparatore.compare(c1, c2);
        assertTrue(risultato  < 0);
    }

/**
 *      * Il metodo {@code testComparareChiamatePianoPartenzaMaggiore} verifica il funzionamento * 
 *      del metodo {@link ComparatoreCrescente#compare(ChiamataAscensore, ChiamataAscensore)}, quando la prima chiamata 
 *      ha un piano di partenza inferiore rispetto alla seconda.
 *
 * <p>Il risultato atteso dal test è un valore positivo, indicando che la prima chiamata è maggiore della seconda in ordine decrescente.</p>
 */
	@Test
    public void testComparareChiamatePianoPartenzaMaggiore() {
        ChiamataAscensore c2 = new ChiamataAscensore(7, 3);
        ChiamataAscensore c1 = new ChiamataAscensore(4, 3);
        ComparatoreDecrescente  comparatore = new ComparatoreDecrescente ();
        int risultato = comparatore.compare(c1, c2);
        assertTrue(risultato  > 0);
	}
}
