package it.unibs.fp.FigureGeometriche;

public class Quadrato extends Rettangolo {
	public Quadrato(double lato) {
		super(lato, lato);
	}
	public double getLato() {
		return this.getBase();
	}
	public String toString() {
		return String.format("Quadrato con lato: %.2f", this.getLato());
	}
	
}
