package it.unibs.fp.ArchivioCD;

public class Brano {
	private static final String msgBrano = "Il brano intitolato: %s, dura %d min e %d sec.";
	private String titolo;
	private int minutiDurata;
	private int  secondiDurata;
	public Brano(String titolo, int minutiDurata, int secondiDurata) {
		super();
		this.titolo = titolo;
		this.minutiDurata = minutiDurata;
		this.secondiDurata = secondiDurata;
	}
	public String getTitolo() {
		return titolo;
	}
	public void setTitolo(String titolo) {
		this.titolo = titolo;
	}
	public int getMinutiDurata() {
		return minutiDurata;
	}
	public void setMinutiDurata(int minutiDurata) {
		this.minutiDurata = minutiDurata;
	}
	public int getSecondiDurata() {
		return secondiDurata;
	}
	public void setSecondiDurata(int secondiDurata) {
		this.secondiDurata = secondiDurata;
	}
	public String toString() {
		String descrizione = String.format(msgBrano, this.titolo, this.minutiDurata, this.secondiDurata);
		return descrizione;
	}
}
