package it.unibs.fp.TamagotchiZoo;
import it.unibs.fp.mylib.InputDati;
import java.util.ArrayList;
import java.util.Iterator;

	public class TamagotchiZoo {
	private static final String msgMorto = "Il tamagotchi è morto, ci dispiace.";
	private static final String msgCreazioneTamagotchiGordo = "Creazione di un tamagotchi gordo: ";
	private static final String msgCreazioneTamagotchiTriste = "Creazione di un tamagotchi triste: ";
	private static final String msgCreazioneTamagotchiClassico = "Creazione di un tamagotchi classico: ";
	private static final String RICHIESTA_NOME = "Inserisci il nome del tamagotchi che vuoi creare: ";
	private static final int MAX_SODDISFAZIONE = 100;
	private static final int MAX_SAZIETA = 100;
	private static final String RICHIESTA_SAZIETA = "Inserisci il valore iniziale della sazieta' del tuo Tamagotchi:";
	private static final String RICHIESTA_AFFETTO = "Inserisci il valore iniziale della soddisfazione affettiva del tuo Tamagotchi:";
	private static final String msgFelice = "Il tamagotchi è felice.";
	private static final String msgInfelice = "Il tamagotchi è triste.";
	
	private ArrayList<Tamagotchi> tamagotchiZoo;
	public TamagotchiZoo(int a, int b, String c) {
		a = 0;
		b = 0;
		c = "0";
		this.tamagotchiZoo = new ArrayList<Tamagotchi>();
	}
		
	
	public void creazioneTamagotchiZoo(int scelta) {
		Tamagotchi tamagotchi = new Tamagotchi(0, 0, "C");
		if(scelta == 1) {
			tamagotchi = creaTamagotchi();
		}
		if(scelta == 2) {
			tamagotchi = creaTamagotchiTriste();
		}
		if(scelta == 3) {
			tamagotchi = creaTamagotchiGordo();
		}
		tamagotchiZoo.add(tamagotchi);
	}
	public Tamagotchi creaTamagotchi() {
		String nome;
		int sazieta, soddisfazione;
		System.out.println(msgCreazioneTamagotchiClassico);
		nome = InputDati.leggiStringaNonVuota(RICHIESTA_NOME);
		soddisfazione = InputDati.leggiIntero(RICHIESTA_AFFETTO, 0, MAX_SODDISFAZIONE);
		sazieta = InputDati.leggiIntero(RICHIESTA_SAZIETA, 0, MAX_SAZIETA);
		return new Tamagotchi(sazieta, soddisfazione, nome);
	}
	public TamagotchiTriste creaTamagotchiTriste() {
		String nome;
		int sazieta,soddisfazione;
		System.out.println(msgCreazioneTamagotchiTriste);
		nome = InputDati.leggiStringaNonVuota(RICHIESTA_NOME);
		soddisfazione = InputDati.leggiIntero(RICHIESTA_AFFETTO, 0, MAX_SODDISFAZIONE);
		sazieta = InputDati.leggiIntero(RICHIESTA_SAZIETA, 0, MAX_SAZIETA);
		return new TamagotchiTriste(soddisfazione, sazieta, nome);
	}
	public TamagotchiGordo creaTamagotchiGordo() {
		String nome;
		int sazieta, soddisfazione;
		System.out.println(msgCreazioneTamagotchiGordo);
		nome = InputDati.leggiStringaNonVuota(RICHIESTA_NOME);
		soddisfazione = InputDati.leggiIntero(RICHIESTA_AFFETTO, 0, MAX_SODDISFAZIONE);
		sazieta = InputDati.leggiIntero(RICHIESTA_SAZIETA, 0, MAX_SAZIETA);
		return new TamagotchiGordo(soddisfazione, sazieta, nome);
	}
	public void aggiungiCarezzeSingoliTamagotchi(int carezze) {
		for(Tamagotchi tama: tamagotchiZoo) {
			tama.aggiungiCarezze(carezze);
		}
	}
	public void daiBiscottiSingoliTamagotchi(int biscotti) {
		for(Tamagotchi tama: tamagotchiZoo) {
			tama.daiBiscottii(biscotti);
		}
	}
	public void eliminazioneSingoliTamagotchiMorti() {
		Iterator<Tamagotchi> iteratore = tamagotchiZoo.iterator();
		while(iteratore.hasNext()) {
			Tamagotchi tama = iteratore.next();
			if(tama.isMorto() == true) {
				iteratore.remove();
				System.out.println(msgMorto);
			}
		}
	}
	public void visualizzaStatoSingoloTamagotchi() {
		for(int i = 0; i < tamagotchiZoo.size(); i++) {
			Tamagotchi tama = tamagotchiZoo.get(i);
			if(tama.isFelice()) {
				System.out.println(msgFelice);
			}
			if(tama.isInfelice()) {
				System.out.println(msgInfelice);
			}
		}
	}
	public void visualizzaValoriInterniTamagotchi() {
		for(int i = 0; i < tamagotchiZoo.size(); i++) {
			Tamagotchi tama = tamagotchiZoo.get(i);
			System.out.println(tama.toString());
		}
	}
	public boolean tuttiTamagotchiMorti() {
		if(tamagotchiZoo.isEmpty()) {
			return true;
		}
		else {
			return false;
		}
	}
}
