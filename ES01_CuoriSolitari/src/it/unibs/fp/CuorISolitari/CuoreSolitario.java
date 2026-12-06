package it.unibs.fp.CuorISolitari;

public class CuoreSolitario {
		private static final int maxEtaAffini = 15;
		private String pseudonimo;
	private int eta;
	private int dif;
	private char sesso;
	public CuoreSolitario(String pseudonimo, int eta, char sesso) {
		super();
		this.pseudonimo = pseudonimo;
		this.eta = eta;
		this.sesso = sesso;
	}
	public String getPseudonimo() {
		return pseudonimo;
	}
	public void setPseudonimo(String pseudonimo) {
		this.pseudonimo = pseudonimo;
	}
	public int getEta() {
		return eta;
	}
	public void setEta(int eta) {
		this.eta = eta;
	}
	public char getSesso() {
		return sesso;
	}
	public void setSesso(char sesso) {
		this.sesso = sesso;
	}
	public String toString() {
		String descrizione = getPseudonimo()+" - "+getEta()+" - "+getSesso();
		return descrizione;
	}
	
	public Boolean isAffine(CuoreSolitario altro) {
		if(this.getSesso() != altro.getSesso()) {
			if(this.getEta() > altro.getEta())
				dif = this.getEta() - altro.getEta();
			else
				dif = altro.getEta() - this.getEta();
			if(dif < maxEtaAffini)
				return true;
			else
				return false;
		}
		else
			return false;
	}
}
