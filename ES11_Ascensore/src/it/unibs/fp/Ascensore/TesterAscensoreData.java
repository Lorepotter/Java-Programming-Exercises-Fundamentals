package it.unibs.fp.Ascensore;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.PriorityQueue;

/**
 * La classe {@code TesterAscensoreData} è una classe di test per la classe {@link AscensoreData},
 * che verifica il corretto funzionamento dei metodi della classe {@link AscensoreData}.
 */
public class TesterAscensoreData {
/**
 * L'oggetto ascensoreData di tipo {@link AscensoreData} utilizzato nei metodi di test ,
 * per verificare il funzionamento dei metodi della classe {@link AscensoreData}.
 */	
	private AscensoreData ascensoreData;
/**
 * Gli oggetti p1 e p2 di tipo {@link Passeggero} utilizzati per impostare l'elenco di passeggeri presenti sull'ascensore. 	
 */
	private Passeggero p1, p2;
/**
 * Gli oggetti c1, c2, c3 e c4 di tipo {@link ChiamataAscensore} utilizzati per impostare le code delle chiamate 
 * effettuate ell'ascensore dai passeggeri per spostarsi verso l'alto o il baso. 	
 */	
	private ChiamataAscensore c1, c2, c3, c4;
/**
 * l'oggetto passeggeri di tipo {@link ArrayList<Passeggero>} utilizzato per inizializzare l'elenco di passeggeri presenti sull'ascensore.	
 */
	private ArrayList<Passeggero> passeggeri;
/**
 * L'oggetto codaUp di tipo {@link PriorityQueue<ChiamataAscensore>} utilizzato per inizializzare la coda delle chiamate  
 * effettuate all'ascensore  dai passeggeri per spostarsi verso l'alto.	
 */
	private PriorityQueue<ChiamataAscensore> codaUp;
/**
 * L'oggetto codaDown di tipo {@link PriorityQueue<ChiamataAscensore>} utilizzato per inizializzare la coda delle chiamate  
 * effettuate all'ascensore  dai passeggeri per spostarsi verso il basso.	
 */	
	private PriorityQueue<ChiamataAscensore> codaDown;
	
/**
 * Il metodo {@code setUp} inizializza un oggetto di tipo {@link AscensoreData} prima di ogni test.
 * 
 * <p>Prima di ciascun metodo di test, si esegue il metodo  {@code setUp} per impostare lo stato iniziale 
 * dell’oggetto di tipo {@link AscensoreData}, prima di testare i metodi della classe {@link AscensoreData}.</p>
 */
	@BeforeEach
	public void SetUp() {
		passeggeri = new ArrayList<Passeggero>();
		p1 = new Passeggero(5);
		p2 = new Passeggero(7);
		passeggeri.add(p1);
		passeggeri.add(p2);
		codaUp = new PriorityQueue<ChiamataAscensore>(new ComparatoreCrescente());
		c1 = new ChiamataAscensore(5, 8);
		c2 = new ChiamataAscensore(3, 7);
		codaUp.add(c1);
		codaUp.add(c2);
		codaDown = new PriorityQueue<ChiamataAscensore>(new ComparatoreDecrescente());
		c3 = new ChiamataAscensore(5, 8);
		c4 = new ChiamataAscensore(3, 7);
		codaDown.add(c3);
		codaDown.add(c4);
		ascensoreData = new AscensoreData (10, 12, 5, DirezioniAscensore.Up, passeggeri, codaUp, codaDown);
	}

/**	/**	
 * Il metodo {@code testCostruttore} è il test del costruttore della classe {@link AscensoreData}.
 *
 * <p>Il test verifica che la portata massima, il numero di piani e il piano attuale dell’ascensore; la direzione presa dall'ascensore, 
 * l’elenco di passeggeri presenti sull’ascensore e le code delle chiamate effettuate all’ascensore 
 * siano impostati correttamente quando si crea un nuovo oggetto.</p>
 */
	@Test
	public void testCostruttore() {
		assertEquals(10, ascensoreData.getPortataMassima());
		assertEquals(12, ascensoreData.getNumeroPiani());
		assertEquals(5, ascensoreData.getPianoAttuale());
		assertEquals(DirezioniAscensore.Up, ascensoreData.getDirezione());
		assertEquals(2, ascensoreData.getPasseggeri().size());
	    assertTrue(ascensoreData.getPasseggeri().contains(p1));
	    assertTrue(ascensoreData.getPasseggeri().contains(p2));
	    assertEquals(2, ascensoreData.getCodaUp().size());
	    assertTrue(ascensoreData.getCodaUp().contains(c1));
	    assertTrue(ascensoreData.getCodaUp().contains(c2));
		assertEquals(2, ascensoreData.getCodaDown().size());
	    assertTrue(ascensoreData.getCodaDown().contains(c3));
	    assertTrue(ascensoreData.getCodaDown().contains(c4));
	}

/**	
* Il metodo {@code testGetPortataMassima} è il test del metodo {@link AscensoreData#getPortataMassima()}.
*
* <p>Il test verifica che il metodo {@link AscensoreData#getPortataMassima()} restituisca il valore corretto della portata massima dell'ascensore.</p>
*/	
	@Test
	public void testGetPortataMassima() {
		assertEquals(10, ascensoreData.getPortataMassima());
	}
	
/**	
 * Il metodo {@code testGetNumeroPiani} è il test del metodo {@link AscensoreData#getNumeroPiani()}.
 *
 * <p>Il test verifica che il metodo {@link AscensoreData#getNumeroPiani()} restituisca il valore corretto del numero di piani  dell'ascensore.</p>
 */	
	@Test
	public void testGetNumeroPiani() {
		assertEquals(12, ascensoreData.getNumeroPiani());
	}
	
/**	
 * Il metodo {@code testGetPianoAttuale} è il test del metodo {@link AscensoreData#getPianoAttuale()}.
 *
 * <p>Il test verifica che il metodo {@link AscensoreData#getPianoAttuale()} restituisca il valore corretto del piano attuale  dell'ascensore.</p>
 */	
	@Test
	public void testGetPianoAttuale() {
		assertEquals(5, ascensoreData.getPianoAttuale());
	}
	
/**	
 * Il metodo {@code testGetDirezione} è il test del metodo {@link AscensoreData#getDirezione()}.
 *
 * <p>Il test verifica che il metodo {@link AscensoreData#getDirezione()} restituisca il valore corretto della direzione presa dall'ascensore.</p>
 */		
	@Test
	public void testGetDirezione() {
		assertEquals(DirezioniAscensore.Up, ascensoreData.getDirezione());
	}
	
/**	
 * Il metodo {@code testGetPasseggeri} è il test del metodo {@link AscensoreData#getPasseggeri()}.
 *
 * <p>Il test verifica che il metodo {@link AscensoreData#getPasseggeri()} 
 * restituisca il valore corretto dell'elenco di passeggeri presenti sull'ascensore.</p>
 */		
	@Test
	public void testGetPasseggeri() {
		assertEquals(2, ascensoreData.getPasseggeri().size());
	    assertTrue(ascensoreData.getPasseggeri().contains(p1));
	    assertTrue(ascensoreData.getPasseggeri().contains(p2));
	}
	
/**	
 * Il metodo {@code testGetCodaUp} è il test del metodo {@link AscensoreData#getCodaUp()}.
 *
 * <p>Il test verifica che il metodo {@link AscensoreData#getCodaUp()} 
 * restituisca il valore corretto della coda delle chiamate effettuate all'ascensore dai passeggeri che desiderano spostarsi verso l'alto.</p>
 */	
	@Test
	public void testGetCodaUp() {
		assertEquals(2, ascensoreData.getCodaUp().size());
	    assertTrue(ascensoreData.getCodaUp().contains(c1));
	    assertTrue(ascensoreData.getCodaUp().contains(c2));
	}

/**	
 * Il metodo {@code testGetCodaDown} è il test del metodo {@link AscensoreData#getCodaDown()}.
 *
 * <p>Il test verifica che il metodo {@link AscensoreData#getCodaDown()} 
 * restituisca il valore corretto della coda delle chiamate effettuate all'ascensore dai passeggeri che desiderano spostarsi verso il basso.</p>
 */	
	@Test
	public void testGetCodaDown() {
		assertEquals(2, ascensoreData.getCodaDown().size());
	    assertTrue(ascensoreData.getCodaDown().contains(c3));
	    assertTrue(ascensoreData.getCodaDown().contains(c4));
	}
}
