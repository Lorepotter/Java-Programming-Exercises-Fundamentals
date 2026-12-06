package it.unibs.fp.Ascensore;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.io.File;
import java.util.ArrayList;
import java.util.PriorityQueue;

/**
 * La classe {@code TesterAscensore} è una classe di test per la classe {@link Ascensore},
 * che verifica il corretto funzionamento dei metodi della classe {@link Ascensore}.
 */
public class TesterAscensore {
/**
 * La costante minValPortataMassima viene usata dal metodo {@code  testInizializzareStatoInizialeAscensoreRandom} per testare  
 * il metodo {@link Ascensore#inizializzareStatoInizialeAscensoreRandom (int, int, int, int)}, usandola come valore minimo 
 * dell’intervallo usato per estrarre a caso un valore per impostare la portata massima dell’ascensore.   
 * 
 * <p>Il valore attuale della costante è: 50.</p>	
 */
    private final int minValPortataMassima = 50;
/**
 * La costante minValNumeroPiani viene usata dal metodo {@code  testInizializzareStatoInizialeAscensoreRandom} per testare  
 * il metodo {@link Ascensore#inizializzareStatoInizialeAscensoreRandom (int, int, int, int)}, usandola come valore minimo 
 * dell’intervallo usato per estrarre a caso un valore per impostare il numero di piani su cui su sposta l’ascensore.   
 * 
 * <p>Il valore attuale della costante è: 1.</p>	
 */
    private final int minValNumeroPiani = 1;
/**
 * La costante minValPianoIniziale viene usata dal metodo {@code  testInizializzareStatoInizialeAscensoreRandom} per testare  
 * il metodo {@link Ascensore#inizializzareStatoInizialeAscensoreRandom (int, int, int, int)}, usandola come valore minimo 
 * dell’intervallo usato per estrarre a caso un valore per impostare il piano iniziale da cui inizia a spostarsi l’ascensore.   
 * 
 * <p>Il valore attuale della costante è: 1.</p>	
 */
    private final int minValPianoIniziale = 1;
/**
 * La costante minValNumeroChiamate viene usata dal metodo {@code  testInizializzareStatoInizialeAscensoreRandom} per testare  
 * il metodo {@link Ascensore#inizializzareStatoInizialeAscensoreRandom (int, int, int, int)}, usandola come valore minimo 
 * dell’intervallo usato per estrarre a caso un valore per impostare il numero di chiamate effettuate dai passeggeri all’ascensore.   
 * 
 * <p>Il valore attuale della costante è: 1.</p>	
 */
    private final int minValNumeroChiamate = 1;
/**
 * La costante minValNumeroPasseggeri viene usata dal metodo {@code  testInizializzareStatoInizialeAscensoreRandom} per testare  
 * il metodo {@link Ascensore#inizializzareStatoInizialeAscensoreRandom (int, int, int, int)}, usandola come valore minimo 
 * dell’intervallo usato per estrarre a caso un valore per impostare il numero di passeggeri presenti sull’ascensore.   
 * 
 * <p>Il valore attuale della costante è: 1.</p>	
 */
    private final int minValNumeroPasseggeri = 1;
/**
 * La stringa msgPasseggeroSpostarsiAlto viene usata dal metodo {@code testStampareStatoAscensore} per testare 
 * il metodo {@link Ascensore#stampareStatoAscensore (int)}, quando il passeggero vuole spostarsi verso l'alto partendo da 
 * un piano di partenza per raggiungere un determinato piano di destinazione.
 * 
 * <p>Il valore attuale della costante è:"Questo passeggero vuole salire al %d° piano partendo dal %d° piano.".</p>	
 */
    private static final String msgPasseggeroSpostarsiAlto = "Questo passeggero vuole salire al %d° piano partendo dal %d° piano.";
/**
 * La stringa msgPasseggeroSpostarsiBasso vien usata dal metodo {@code testStampareStatoAscensore} per testare 
 * il metodo {@link Ascensore#stampareStatoAscensore (int)}, quando il passeggero vuole spostarsi verso il basso partendo da 
 * un piano di partenza per raggiungere un determinato piano di destinazione.
 * 
 * <p>Il valore attuale della costante è:"Questo passeggero vuole scendere al %d° piano partendo dal %d° piano.".</p>	
 */	
    private static final String msgPasseggeroSpostarsiBasso = "Questo passeggero vuole scendere al %d° piano partendo dal %d° piano.";
/**
 * La stringa msgNumeroChiamateAscensore vien usata dal metodo {@code testStampareStatoAscensore} per testare 
 * il metodo {@link Ascensore#stampareStatoAscensore (int)}, quando si deve stampare una stringa descrittiva 
 * relativa al numero di chiamate effettuate all'ascensore dai passeggeri.
 * 
 * <p>Il valore attuale della costante è:"Al momento sono state effettuate %d chiamate all'ascensore:".</p>	
 */	
    private static final String msgNumeroChiamateAscensore = "Al momento sono state effettuate %d chiamate all'ascensore:";
/**
 * La stringa msgNumeroPasseeggeriAscensore vien usata dal metodo {@code testStampareStatoAscensore} per testare 
 * il metodo {@link Ascensore#stampareStatoAscensore (int)}, quando si deve stampare una stringa descrittiva 
 * relativa al numero di passeggeri presenti sull'ascensore.
 * 
 * <p>Il valore attuale della costante è:"Al momento ci sono %d passeggeri sull'ascensore.".</p>	
 */	
    private static final String msgNumeroPasseeggeriAscensore = "Al momento ci sono %d passeggeri sull'ascensore.";
/**
 * La stringa msgStatoAscensorePartenza vien usata dal metodo {@code testStampareStatoAscensore} per testare 
 * il metodo {@link Ascensore#stampareStatoAscensore (int)}, quando si deve stampare una stringa descrittiva 
 * relativa allo stato iniziale dell'ascensore.
 * 
 * <p>Il valore attuale della costante è:"Questo Ascensore ha una portata massima di %d persone, 
 * può muoversi sù e giù di %d piani partendo dal %d° piano.".</p>	
 */	
    private static final String msgStatoAscensorePartenza = "Questo Ascensore ha una portata massima di %d persone, può muoversi sù e giù di %d piani partendo dal %d° piano.";
/**
 * L'oggetto ascensore di tipo {@link Ascensore} utilizzato nei metodi di test ,
 * per verificare il funzionamento dei metodi della classe {@link Ascensore}.
 */
	private Ascensore ascensore;
	
/**
 * Il metodo {@code setUp} inizializza un oggetto di tipo {@link Ascensore} prima di ogni test.
 * 
 * <p>Prima di ciascun metodo di test, si esegue il metodo  {@code setUp} per impostare lo stato iniziale 
 * dell’oggetto di tipo {@link Ascensore}, prima di testare i metodi della classe {@link Ascensore}.</p>
 */	
	@BeforeEach
	public void SetUp() {
		ascensore = new Ascensore(10, 15, 6);
	}
	
/**	
 * Il metodo {@code testCostruttore} è il test del costruttore della classe {@link Ascensore}.
 *
 * <p>Il test verifica che la portata massima, il numero di piani e il piano attuale dell’ascensore; e la direzione presa dall'ascensore, 
 * siano impostati correttamente quando si crea un nuovo oggetto.</p>
 */	
	@Test
	public void testCostruttore() {
		assertEquals(10, ascensore.getPortataMassima());
		assertEquals(15, ascensore.getNumeroPiani());
		assertEquals(6, ascensore.getPianoAttuale());
		assertEquals(DirezioniAscensore.Stop, ascensore.getDirezione());
	}
	
/**	
 * Il metodo {@code testGetPortataMassima} è il test del metodo {@link Ascensore#getPortataMassima()}.
 *
 * <p>Il test verifica che il metodo {@link Ascensore#getPortataMassima()} restituisca il valore corretto della portata massima dell'ascensore.</p>
 */	
	@Test
	public void testGetPortataMassima() {
		assertEquals(10, ascensore.getPortataMassima());
	}
	
/**	
 * Il metodo {@code testGetNumeroPiani} è il test del metodo {@link Ascensore#getNumeroPiani()}.
 *
 * <p>Il test verifica che il metodo {@link Ascensore#getNumeroPiani()} restituisca il valore corretto del numero di piani  dell'ascensore.</p>
 */	
	@Test
	public void testGetNumeroPiani() {
		assertEquals(15, ascensore.getNumeroPiani());
	}
	
/**	
 * Il metodo {@code testGetPianoAttuale} è il test del metodo {@link Ascensore#getPianoAttuale()}.
 *
 * <p>Il test verifica che il metodo {@link Ascensore#getPianoAttuale()} restituisca il valore corretto del piano attuale  dell'ascensore.</p>
 */	
	@Test
	public void testGetPianoAttuale() {
		assertEquals(6, ascensore.getPianoAttuale());
	}
	
/**	
 * Il metodo {@code testGetDirezione} è il test del metodo {@link Ascensore#getDirezione()}.
 *
 * <p>Il test verifica che il metodo {@link Ascensore#getDirezione()} restituisca il valore corretto della direzione presa dall'ascensore.</p>
 */	
	@Test
	public void testGetDirezione() {
		assertEquals(DirezioniAscensore.Stop, ascensore.getDirezione());
	}
	
/**	
 * Il metodo {@code testGetPasseggeri} è il test del metodo {@link Ascensore#getPasseggeri()}.
 *
 * <p>Il test verifica che il metodo {@link Ascensore#getPasseggeri()} 
 * restituisca il valore corretto dell'elenco di passeggeri presenti sull'ascensore.</p>
 */	
	@Test
	public void testGetPasseggeri() {
		Passeggero p1 = new Passeggero(10);
		Passeggero p2 = new Passeggero(4);
		ArrayList<Passeggero> passeggeri = ascensore.getPasseggeri();
		passeggeri.add(p1);
		passeggeri.add(p2);
	    assertEquals(2, passeggeri.size());
	    assertTrue(passeggeri.contains(p1));
	    assertTrue(passeggeri.contains(p2));
	}
	
/**	
 * Il metodo {@code testGetCodaUp} è il test del metodo {@link Ascensore#getCodaUp()}.
 *
 * <p>Il test verifica che il metodo {@link Ascensore#getCodaUp()} 
 * restituisca il valore corretto della coda delle chiamate effettuate all'ascensore dai passeggeri che desiderano spostarsi verso l'alto.</p>
 */	
	@Test
	public void testGetCodaUp() {
		ChiamataAscensore c1 = new ChiamataAscensore(3, 11);
		ChiamataAscensore c2 = new ChiamataAscensore(2, 9);
		PriorityQueue<ChiamataAscensore> codaUp = ascensore.getCodaUp();
		codaUp.add(c1);
		codaUp.add(c2);
	    assertEquals(2, codaUp.size());
	    assertTrue(codaUp.contains(c1));
	    assertTrue(codaUp.contains(c2));
	}
	
/**	
 * Il metodo {@code testGetCodaDown} è il test del metodo {@link Ascensore#getCodaDown()}.
 *
 * <p>Il test verifica che il metodo {@link Ascensore#getCodaDown()} 
 * restituisca il valore corretto della coda delle chiamate effettuate all'ascensore dai passeggeri che desiderano spostarsi verso il basso.</p>
 */	
	@Test
	public void testGetCodaDown() {
		ChiamataAscensore c1 = new ChiamataAscensore(11, 3);
		ChiamataAscensore c2 = new ChiamataAscensore(12, 4);
		PriorityQueue<ChiamataAscensore> codaDown = ascensore.getCodaDown();
		codaDown.add(c1);
		codaDown.add(c2);
	    assertEquals(2, codaDown.size());
	    assertTrue(codaDown.contains(c1));
	    assertTrue(codaDown.contains(c2));
	}
	
/**	
 * Il metodo {@code testSetPortataMassima} è il test del metodo {@link Ascensore#setPortataMassima(int)}.
 *
 * <p>Il test verifica che il metodo {@link Ascensore#setPortataMassima(int)} aggiorni correttamente il valore della portata massima dell'ascensore.</p>
 */	
	@Test
	public void testSetPortataMassima() {
		ascensore.setPortataMassima(20);
		assertEquals(20, ascensore.getPortataMassima());
	}

/**	
 * Il metodo {@code testSetNumeroPiani} è il test del metodo {@link Ascensore#setNumeroPiani(int)}.
 *
 * <p>Il test verifica che il metodo {@link Ascensore#setNumeroPiani(int)} aggiorni correttamente il valore del numero di piani  dell'ascensore.</p>
 */	
	@Test
	public void testSetNumeroPiani() {
		ascensore.setNumeroPiani(24);
		assertEquals(24, ascensore.getNumeroPiani());
	}
	
/**	
 * Il metodo {@code testSetPianoAttuale} è il test del metodo {@link Ascensore#setPianoAttuale(int)}.
 *
 * <p>Il test verifica che il metodo {@link Ascensore#setPianoAttuale(int)} aggiorni correttamente il valore del piano attuale  dell'ascensore.</p>
 */	
	@Test
	public void testSetPianoAttuale() {
		ascensore.setPianoAttuale(14);
		assertEquals(14, ascensore.getPianoAttuale());
	}
	
/**	
 * Il metodo {@code testSetDirezione} è il test del metodo {@link Ascensore#setDirezione(DirezioneAscensore)}.
 *
 * <p>Il test verifica che il metodo {@link Ascensore#setDirezione(DirezioneAscensore)} aggiorni correttamente il valore 
 * della direzione presa dall'ascensore.</p>
 */
	@Test
	public void testSetDirezione() {
		ascensore.setDirezione(DirezioniAscensore.Down);
		assertEquals(DirezioniAscensore.Down, ascensore.getDirezione());
	}
	
/**	
 * Il metodo {@code testSetPasseggeri} è il test del metodo {@link Ascensore#setPasseggeri(ArrayList<Passeggero>)}.
 *
 * <p>Il test verifica che il metodo {@link Ascensore#setPasseggeri(ArrayList<Passeggero>)} 
 * aggiorni corrrettamente il valore dell'elenco di passeggeri presenti sull'ascensore.</p>
 */	
	@Test
	public void testSetPasseggeri() {
	    Passeggero p1 = new Passeggero(11);
	    Passeggero p2 = new Passeggero(14);
	    ArrayList<Passeggero> passeggeri = new ArrayList<Passeggero>();
	    passeggeri.add(p1);
	    passeggeri.add(p2);
	    ascensore.setPasseggeri(passeggeri);
	    ArrayList<Passeggero> passeggeriAscensore = ascensore.getPasseggeri();
	    assertEquals(2, passeggeriAscensore.size());
	    assertTrue(passeggeriAscensore.contains(p1));
	    assertTrue(passeggeriAscensore.contains(p2));
	}

/**	
 * Il metodo {@code testSetCodaUp} è il test del metodo {@link Ascensore#setCodaUp(PriorityQueue<ChiamataAscensore>)}.
 *
 * <p>Il test verifica che il metodo {@link Ascensore#setCodaUp(PriorityQueue<ChiamataAscensore>)} 
 * aggiorni correttamente il valore della coda delle chiamate effettuate all'ascensore dai passeggeri che desiderano spostarsi verso l'alto.</p>
 */	
	@Test
	public void testSetCodaUp() {
	    ChiamataAscensore c1 = new ChiamataAscensore(8, 13);
	    ChiamataAscensore c2 = new ChiamataAscensore(12, 14);
	    PriorityQueue<ChiamataAscensore> codaUp = new PriorityQueue<ChiamataAscensore>(new ComparatoreCrescente());
	    codaUp.add(c1);
	    codaUp.add(c2);
	    ascensore.setCodaUp(codaUp);
	    PriorityQueue<ChiamataAscensore> codaUpAscensore = ascensore.getCodaUp();
	    assertEquals(2, codaUpAscensore.size());
	    assertTrue(codaUpAscensore.contains(c1));
	    assertTrue(codaUpAscensore.contains(c2));
	}

/**	
 * Il metodo {@code testSetCodaDown} è il test del metodo {@link Ascensore#setCodaDown(PriorityQueue<ChiamataAscensore>)}.
 *
 * <p>Il test verifica che il metodo {@link Ascensore#setCodaDown(PriorityQueue<ChiamataAscensore>)} 
 * aggiorni correttamente il valore della coda delle chiamate effettuate all'ascensore dai passeggeri che desiderano spostarsi verso il basso.</p>
 */	
	@Test
	public void testSetCodaDown() {
	    ChiamataAscensore c1 = new ChiamataAscensore(15, 4);
	    ChiamataAscensore c2 = new ChiamataAscensore(14, 6);
	    PriorityQueue<ChiamataAscensore> codaDown = new PriorityQueue<ChiamataAscensore>(new ComparatoreDecrescente());
	    codaDown.add(c1);
	    codaDown.add(c2);
	    ascensore.setCodaDown(codaDown);
	    PriorityQueue<ChiamataAscensore> codaDownAscensore = ascensore.getCodaDown();
	    assertEquals(2, codaDownAscensore.size());
	    assertTrue(codaDownAscensore.contains(c1));
	    assertTrue(codaDownAscensore.contains(c2));
	}
	
/**
 * Il metodo {@code testStampareStatoAscensore} è il test del metodo {@link Ascensore#stampareStatoAscensore(int)}.
 * 
 *  <p>Il test verifica che il metodo {@link Ascensore#stampareStatoAscensore(int)} restituisca il valore corretto della stringa descrittiva 
 *  relativa allo stato attuale dell'ascensore.</p>	
 */
	@Test
	public void testStampareStatoAscensore() {
	    ArrayList<Passeggero> p = ascensore.getPasseggeri();
	    PriorityQueue<ChiamataAscensore> codaUp = ascensore.getCodaUp();
	    PriorityQueue<ChiamataAscensore> codaDown = ascensore.getCodaDown();
	    p.add(new Passeggero(11));
	    p.add(new Passeggero(3));
	    codaUp.add(new ChiamataAscensore(4, 11));
	    codaUp.add(new ChiamataAscensore(6, 14));
	    codaDown.add(new ChiamataAscensore(13, 6));
	    codaDown.add(new ChiamataAscensore(12, 7));
	    StringBuffer stringaAttesaBuffer = new StringBuffer();
	    stringaAttesaBuffer.append(String.format(msgStatoAscensorePartenza, ascensore.getPortataMassima(), ascensore.getNumeroPiani(), ascensore.getPianoAttuale())).append("\n");
	    stringaAttesaBuffer.append(String.format(msgNumeroPasseeggeriAscensore, ascensore.getPasseggeri().size())).append("\n");
	    stringaAttesaBuffer.append(String.format(msgPasseggeroSpostarsiAlto, 11, 6)).append("\n");
	    stringaAttesaBuffer.append(String.format(msgPasseggeroSpostarsiBasso, 3, 6)).append("\n");
	    int numeroChiamate = ascensore.getCodaUp().size() + ascensore.getCodaDown().size();
	    stringaAttesaBuffer.append(String.format(msgNumeroChiamateAscensore, numeroChiamate)).append("\n");
	    for (ChiamataAscensore chiamata : codaUp) {
	        stringaAttesaBuffer.append(chiamata.toString()).append("\n");
	    }
	    for (ChiamataAscensore chiamata : codaDown) {
	        stringaAttesaBuffer.append(chiamata.toString()).append("\n");
	    }
	    String stringaAttesa = stringaAttesaBuffer.toString();
	    String risultato = ascensore.stampareStatoAscensore(numeroChiamate);
	    assertEquals(stringaAttesa, risultato);
	}


/**
 * Il metodo {@code testInizializzareStatoInizialeAscensoreRandom} è il test del metodo {@link Ascensore#inizializzareStatoInizialeAscensoreRandom(int, int, int, int)}.
 * 
 * <p>Il test verifica che il metodo {@link Ascensore#inizializzareStatoInizialeAscensoreRandom(int, int, int, int)}imposti nel modo corretto 
 * le variabili dell'ascensore, estraendo a caso un valore compreso tra il valore minimo e il valore massimo.</p>	
 */
	@Test
    public void testInizializzareStatoInizialeAscensoreRandom() {
        int portataMassimaRandom = 50, numeroPianiRandom = 24, numeroChiamateRandom = 20, numeroPasseggeriRandom = 15;
        int numeroChiamate = ascensore.inizializzareStatoInizialeAscensoreRandom(portataMassimaRandom, numeroPianiRandom, numeroChiamateRandom, numeroPasseggeriRandom);
        assertTrue(ascensore.getPortataMassima() >= minValPortataMassima && ascensore.getPortataMassima() <= portataMassimaRandom);
        assertTrue(ascensore.getNumeroPiani() >= minValNumeroPiani && ascensore.getNumeroPiani() <= numeroPianiRandom);
        assertTrue(ascensore.getPianoAttuale() >= minValPianoIniziale && ascensore.getPianoAttuale() <= ascensore.getNumeroPiani());
       assertTrue(ascensore.getPasseggeri().size() >= minValNumeroPasseggeri && ascensore.getPasseggeri().size() <= numeroPasseggeriRandom);
        for (Passeggero passeggero : ascensore.getPasseggeri()) {
            assertTrue(passeggero.getPianoDestinazione() >= minValPianoIniziale && passeggero.getPianoDestinazione() <= ascensore.getNumeroPiani());
        }
        assertEquals(numeroChiamateRandom, numeroChiamate);
        int lunghezzaCode = ascensore.getCodaUp().size() + ascensore.getCodaDown().size();
        assertTrue(lunghezzaCode >= minValNumeroChiamate && lunghezzaCode <= numeroChiamateRandom);
        for (ChiamataAscensore chiamata : ascensore.getCodaUp()) {
            assertTrue(chiamata.getPianoPartenza() >= minValPianoIniziale && chiamata.getPianoPartenza() <= ascensore.getNumeroPiani());
            assertTrue(chiamata.getPianoDestinazione() >= minValPianoIniziale && chiamata.getPianoDestinazione() <= ascensore.getNumeroPiani());
        }
        for (ChiamataAscensore chiamata : ascensore.getCodaDown()) {
            assertTrue(chiamata.getPianoPartenza() >= minValPianoIniziale && chiamata.getPianoPartenza() <= ascensore.getNumeroPiani());
            assertTrue(chiamata.getPianoDestinazione() >= minValPianoIniziale && chiamata.getPianoDestinazione() <= ascensore.getNumeroPiani());
        }
    }
	
/**
 * Il metodo {@code testAggiungereChiamataAscensore} è il test del metodo {@link Ascensore#aggiungereChiamataAscensore(int, int)}.
 * 
 * <p>Il test verifica che il metodo {@link Ascensore#aggiungereChiamataAscensore(int, int)} agginga nel modo corretto le chiamate 
 * effettuate all'ascensore dai passeggeri, alla corretta coda delle chiamate.</p>  	
 */
    @Test
    public void testAggiungereChiamataAscensore() {
        ascensore.aggiungereChiamataAscensore(4, 12);
        ascensore.aggiungereChiamataAscensore(13, 2);
        PriorityQueue<ChiamataAscensore> codaUp = ascensore.getCodaUp();
        PriorityQueue<ChiamataAscensore> codaDown = ascensore.getCodaDown();
        assertEquals(1, codaUp.size());
        assertEquals(1, codaDown.size());
        assertEquals(4, codaUp.peek().getPianoPartenza());
        assertEquals(12, codaUp.peek().getPianoDestinazione());
        assertEquals(13, codaDown.peek().getPianoPartenza());
        assertEquals(2, codaDown.peek().getPianoDestinazione());
    }

/**
 * Il metodo {@code testCaricarePasseggeriAscensoreSenzaPasseggeriInAttesa} è il test del metodo {@link Ascensore#caricarePasseggeriAscensore(int)}.
 * 
 * <p>Il test verifica che il metodo {@link Ascensore#caricarePasseggeriAscensore(int)} carichi in modo corretto i passeggeri sull'ascensore,
 * senza che nessun passeggero debba aspettare di salire sull'ascensore perchè esso non è ancora pieno.</p>      
 */
    @Test
    public void testCaricarePasseggeriAscensoreSenzaPasseggeriInAttesa() {
        ascensore.aggiungereChiamataAscensore(6, 12);
        ascensore.caricarePasseggeriAscensore(ascensore.getPianoAttuale());;
        assertEquals(1, ascensore.getPasseggeri().size());
        assertEquals(12, ascensore.getPasseggeri().get(0).getPianoDestinazione());
    }

/**
 * Il metodo {@code testCaricarePasseggeriAscensoreConPasseggeriInAttesa} è il test del metodo {@link Ascensore#caricarePasseggeriAscensore(int)}.
 * 
 * <p>Il test verifica che il metodo {@link Ascensore#caricarePasseggeriAscensore(int)} carichi in modo corretto i passeggeri sull'ascensore,
 * con qualche passeggero che deve aspettare di salire sull'ascensore perchè esso è pieno.</p>      
 */    
    @Test
    public void testCaricarePasseggeriAscensoreConPasseggeriInAttesa() {
        ascensore.aggiungereChiamataAscensore(6, 8);
        ascensore.aggiungereChiamataAscensore(6, 3);
        ascensore.aggiungereChiamataAscensore(6, 4);
        ascensore.aggiungereChiamataAscensore(6, 2);
        ascensore.caricarePasseggeriAscensore(ascensore.getPianoAttuale());
        assertEquals(3, ascensore.getPasseggeri().size());
        assertEquals(8, ascensore.getPasseggeri().get(0).getPianoDestinazione());
        assertEquals(3, ascensore.getPasseggeri().get(1).getPianoDestinazione());
        assertEquals(4, ascensore.getPasseggeri().get(2).getPianoDestinazione());
        assertEquals(2, ascensore.getPasseggeri().get(3).getPianoDestinazione());
        assertEquals(1, ascensore.getCodaDown().size());
        assertEquals(6, ascensore.getCodaDown().peek().getPianoPartenza());
        assertEquals(2, ascensore.getCodaDown().peek().getPianoDestinazione());
        assertEquals(true, ascensore.getCodaDown().peek().isInAttesa());
    }

/**
 * Il metodo {@code testScaricarePasseggeriAscensore} è il test del metodo {@link Ascensore#scaricarePasseggeriAscensore(int)}.     
 *
 * <p>Il test verifica che il metodo {@link Ascensore#scaricarePasseggeriAscensore(int)} scarichi correttamente dall'ascensore i passeggeri 
 * che hanno raggiunto il proprio piano di destinazione.</p>
 */
    @Test
    public void testScaricarePasseggeriAscensore() {
        ascensore.aggiungereChiamataAscensore(11, 6);
        ascensore.scaricarePasseggeriAscensore(ascensore.getPianoAttuale());
        assertEquals(0, ascensore.getPasseggeri().size());
    }

/**
 * Il metodo {@code testIsPasseggeriInAttesa} è il test del metodo {@link Ascensore#isPasseggeriInAttesa()}.
 * 
 * <p>Il test verifica che il metodo {@link Ascensore#isPasseggeriInAttesa()} verifichi nel modo corretto se ci sono o meno
 * passeggeri in attesa di salire sull'ascensore perchè esso è pieno.</p>         
 */
    @Test
    public void testIsPasseggeriInAttesa() {
        assertFalse(ascensore.isPasseggeriInAttesa());
        ascensore.aggiungereChiamataAscensore(6, 8);
        ascensore.simulareAscensore(null); 
        assertTrue(ascensore.isPasseggeriInAttesa());
    }

/**
 * Il metodo {@code testSimulareAscensore} è il test del metodo {@link Ascensore#simulareAscensore(File)}.
 * 
 * <p>Il test verifica che il metodo {@link Ascensore#simulareAscensore(File)} effettui nel modo corretto la simulazione dell'ascensore.</p>
 *       
 */
    @Test
    public void testSimulareAscensore() {
        ascensore.aggiungereChiamataAscensore(2, 11);
        ascensore.aggiungereChiamataAscensore(14, 3);
        ascensore.aggiungereChiamataAscensore(10, 13);
        ascensore.simulareAscensore(null);
        assertEquals(0, ascensore.getCodaUp().size());
        assertEquals(0, ascensore.getCodaDown().size());
        assertEquals(13, ascensore.getPianoAttuale());
    }

/**
 * Il metodo {@code testSalvareECaricareAscensore} è il test dei metodi: {@link Ascensore#salvareAscensoreFile(File)}, {@link Ascensore#caricareAscensoreFile(File)}.
 * 
 * <p>Il test verifica che il metodo {@link Ascensore#salvareAscensoreFile(File)} salvi correttamente su file lo stato attuale dell'ascensore.</p>
 * 
 * <p>Il test verifica che il metodo {@link Ascensore#caricareAscensoreFile(File)} carichi correttamente da file lo stato attuale dell'ascensore.</p>       
 */
    @Test
    public void testSalvareECaricareAscensore() {
        ascensore.aggiungereChiamataAscensore(2, 15);
        ascensore.setPianoAttuale(11);
        ArrayList<Passeggero> passeggeri = new ArrayList<>();
        passeggeri.add(new Passeggero(7));
        ascensore.setPasseggeri(passeggeri);
        File file = new File("ascensoreTest.txt");
        ascensore.salvareAscensoreFile(file);
        Ascensore nuovoAscensore = new Ascensore(12, 21, 4);
        nuovoAscensore.caricareAscensoreFile(file);
        assertEquals(1, nuovoAscensore.getCodaUp().size());
        assertEquals(11, nuovoAscensore.getPianoAttuale());
        assertEquals(1, nuovoAscensore.getPasseggeri().size());
        assertEquals(7, nuovoAscensore.getPasseggeri().get(0).getPianoDestinazione());
        file.delete(); 
    }
}
