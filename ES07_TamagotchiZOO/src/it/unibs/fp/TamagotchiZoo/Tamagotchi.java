package it.unibs.fp.TamagotchiZoo;

public class Tamagotchi {
	protected static final String msgFormatoSazieta = "Il mio grado di sazieta é: %d";
	protected static final String msgFormatoSoddisfazione = "Il mio grado di soddisfazione è: %d";
	protected static final double percentualeAumentoSazieta = 0.1;
	protected static final int maxValSazietaInfelice = 90;
	protected static final int valDivisioneDiminuizioneSoddisfazione = 4; 
	protected static final int maxSazieta = 100;
	protected static final int maxSoddisfazione = 100;
	protected static final int maxSogliaSazieta = 70;
	protected static final int maxSogliaSoddisfazione = 80;
	protected static final int minSogliaSoddisfazione = 30;
	protected static final int minSogliaSazieta = 30;
	protected static final int valDivisioneDiminuizioneSazieta = 2;
	private int sazieta;
	private int soddisfazione;
	int tipo;
	private String nome;
	public Tamagotchi(int sazieta, int soddisfazione,String nome) {
		this.sazieta = sazieta;
		this.soddisfazione = soddisfazione;
		this.nome = nome;
	}
	public String getNome() {
		return nome;
	}
	public int getSazieta() {
		return sazieta;
	}
	public void setSazieta(int sazieta) {
		this.sazieta = sazieta;
	}
	public int getSoddisfazione() {
		return soddisfazione;
	}
	public void setSoddisfazione(int soddisfazione) {
		this.soddisfazione = soddisfazione;
	}
	
	public void aggiungiCarezze(int carezze) {
		soddisfazione = Math.min(maxSoddisfazione, soddisfazione + carezze);
		sazieta = Math.max(0, sazieta - (carezze / valDivisioneDiminuizioneSazieta));
	}
	public void daiBiscottii(int biscotti) {
		for(int i = 1; i <= biscotti; i++) {
			this.sazieta = (int) (this.sazieta + (this.sazieta * percentualeAumentoSazieta));
		}
		sazieta = Math.min(maxSazieta, sazieta);
		soddisfazione = + Math.max(0, soddisfazione - (biscotti / valDivisioneDiminuizioneSoddisfazione));
	}
	public boolean isInfelice() {
		if(soddisfazione < minSogliaSoddisfazione || sazieta < minSogliaSazieta || sazieta > maxValSazietaInfelice) {
			return true;
		}
		else {
			return false;
		}
	}
	public boolean isFelice() {
		if(soddisfazione >= maxSogliaSoddisfazione && (sazieta >= maxSogliaSazieta && sazieta <= maxValSazietaInfelice)) {
			return true;
		}
		else {
			return false;
		}
	}
	public boolean isMorto() {
		if(soddisfazione == 0 || sazieta == 0 || sazieta == maxSazieta) {
			return true;
		}
		else {
			return false;
		}
	}
	public String toString() {
		String descrizione = String.format(msgFormatoSoddisfazione,this.soddisfazione)+String.format(msgFormatoSazieta, this.sazieta);
		return descrizione;
	}
}
