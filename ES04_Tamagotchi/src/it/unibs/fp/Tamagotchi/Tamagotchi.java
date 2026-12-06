package it.unibs.fp.Tamagotchi;

public class Tamagotchi {
	 static final String msgFormatoSazieta = "Il mio grado di sazieta é: %d";
	private static final String msgFormatoSoddisfazione = "Il mio grado di soddisfazione è: %d";
	private static final double percentualeAumentoSazieta = 0.1;
	private static final int maxValSazietaInfelice = 90;
	private static final int valDivisioneDiminuizioneSoddisfazione = 4; 
	private static final int maxSazieta = 100;
	private static final int maxSoddisfazione = 100;
	private static final int maxSogliaSazieta = 70;
	private static final int maxSogliaSoddisfazione = 80;
	private static final int minSogliaSoddisfazione = 30;
	private static final int minSogliaSazieta = 30;
	private static final int valDivisioneDiminuizioneSazieta = 2;
	private int sazieta;
	private int soddisfazione;
	private String nome;
	public Tamagotchi(int sazieta, int soddisfazione, String nome) {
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
		if(soddisfazione > maxSogliaSoddisfazione && (sazieta > maxSogliaSazieta && sazieta < maxValSazietaInfelice)) {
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
		StringBuffer descrizione = new StringBuffer();
		descrizione.append(String.format(msgFormatoSoddisfazione,this.soddisfazione));
		descrizione.append(String.format(msgFormatoSazieta, this.sazieta));
		return descrizione.toString();
	}
}
