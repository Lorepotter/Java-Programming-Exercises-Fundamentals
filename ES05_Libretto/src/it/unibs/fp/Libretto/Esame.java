package it.unibs.fp.Libretto;

public class Esame {
	private String materia;
	private int cfu;
	private int voto;
	public Esame(String materia, int cfu, int voto) {
		super();
		this.materia = materia;
		this.cfu = cfu;
		this.voto = voto;
	}
	public String getMateria() {
		return materia;
	}
	public void setMateria(String materia) {
		this.materia = materia;
	}
	public int getCfu() {
		return cfu;
	}
	public void setCfu(int cfu) {
		this.cfu = cfu;
	}
	public int getVoto() {
		return voto;
	}
	public void setVoto(int voto) {
		this.voto = voto;
	}
	public String toString() {
		String descrizione = "L'esame del corso: "+this.getMateria()+" dal valore di: "+this.getCfu()+"cfu, è stato superato con il voto: "+this.getVoto()+".";
		return descrizione;
	}
	
	
}
