package it.unibs.fp.TamagotchiZoo;

public class TamagotchiGordo extends Tamagotchi {
	private static final int valDivisioneDiminuizioneSazieta = 2;
	public  TamagotchiGordo(int sazieta, int soddisfazione, String nome) {
		super(sazieta, soddisfazione, nome);
	}
	public int getSazio() {
		return this.getSazieta();
	}
	public int getAffetto() {
		return this.getSoddisfazione();
	}
	public void setSazio(int sazieta) {
		this.setSazieta(sazieta);
	}
	public void setAffetto(int soddisfazione) {
		this.setSoddisfazione(soddisfazione);
	}
	public void aggiungiCarezze(int carezze) {
		this.setAffetto(maxSoddisfazione);;
		int sazieta = this.getSazio();
		sazieta = Math.max(0, sazieta - (carezze / valDivisioneDiminuizioneSazieta));
		this.setSazio(sazieta);
	}
	public void daiBiscottii(int biscotti) {
		int sazieta = this.getSazio(); 
		int soddisfazione = this.getAffetto();
		for(int i = 1; i <= biscotti; i++) {
			sazieta = (int)(sazieta + (sazieta * percentualeAumentoSazieta));
		}
		sazieta = Math.min(maxSazieta, sazieta);
		soddisfazione = + Math.max(0, soddisfazione - (biscotti / valDivisioneDiminuizioneSoddisfazione));
		this.setSazio(sazieta);
		this.setAffetto(soddisfazione);
	}
	public boolean isInfelice() {
		if(this.getSazio() < minSogliaSazieta) {
			return true;
		}
		else {
			return false;
		}
	}
	public boolean isFelice() {
		if(this.getSazio() >= minSogliaSazieta) {
			return true;
		}
		else {
			return false;
		}
	}
	public boolean isMorto() {
		if(this.getSazio() == 0) {
			return true;
		}
		else {
			return false;
		}
	}
	public String toString() {
		String descrizione = String.format(msgFormatoSoddisfazione,this.getAffetto())+String.format(msgFormatoSazieta, this.getSazio());
		return descrizione;
	}
		
}