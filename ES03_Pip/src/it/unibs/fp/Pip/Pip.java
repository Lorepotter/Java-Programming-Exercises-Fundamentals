package it.unibs.fp.Pip;

public class Pip {
	private String nome;
	private Punto posizioneiniziale;
	private Punto posizione;
	private int tempoVita;
	private double distanza;
	public Pip(String nome, Punto posizioneiniziale, int tempoVita) {
		super();
		this.nome = nome;
		this.posizioneiniziale = posizioneiniziale;
		this.posizione =  posizioneiniziale;
		this.tempoVita = tempoVita;
		this.distanza = 0;
	}
	public String getNome() {
		return nome;
	}
	public String toString() {
		String descrizione = "il nome di pip è: "+this.getNome()+", si trova alla posizione: "+this.getPosizione()+", il suo tempo di vita è: "+this.getTempoVita()+String.format(" e si trova a una distanza di: %.2f", this.getDistanza())+".";
		return descrizione;
	}
	
	public Punto getPosizione() {
		return  posizione;
	}
	public int getTempoVita() {
		return tempoVita;
	}
	public double getDistanza() {
		return distanza;
	}
	public void spostamento(double deltaX, double deltaY) {
		double spostamentoX = posizione.getX() + deltaX;
		double spostamentoY = posizione.getY() + deltaY;
		posizione.setX(spostamentoX);;
		posizione.setY(spostamentoY);;
		this.distanza += distanza(deltaX, deltaY);
		this.tempoVita -= (int) distanza;
	}
	public double distanza(double deltaX, double deltaY) {
		double d1 = Math.pow(deltaX, 2);
		double d2 = Math.pow(deltaY, 2);
		return Math.sqrt(d1 + d2);
	}
}
