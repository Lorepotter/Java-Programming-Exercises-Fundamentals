package it.unibs.fp.FigureGeometriche;

public class Cerchio extends FigureGeometriche {
	private double raggio;
	public Cerchio(double raggio) {
		this.raggio = raggio;
	}
	public double getRaggio() {
		return this.raggio;
	}
	public String toString() {
		return String.format("Cerchio con raggio = %.2f", this.raggio);
	}
	public double calcolaPerimetro() {
		return (2 * Math.PI * this.raggio);
	}
	public double calcolaArea() {
		double area = Math.PI*this.raggio*this.raggio;
		return area;
	}
}
