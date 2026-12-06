package it.unibs.fp.FigureGeometriche;

public class Rettangolo extends FigureGeometriche {
	private double base;
	private double altezza;
	public Rettangolo(double base, double altezza) {
		super();
		this.base = base;
		this.altezza = altezza;
	}
	public double getBase() {
		return base;
	}
	public void setBase(double base) {
		this.base = base;
	}
	public double getAltezza() {
		return altezza;
	}
	public void setAltezza(double altezza) {
		this.altezza = altezza;
	}
	
	public String toString() {
		return String.format("Rettangolo con base = %.2f, e altezza = %.2f", this.base, this.altezza);
	}
	public double calcolaPerimetro() {
		double baseDoppia = 2 * this.base;
		double altezzaDoppia = 2 * this.altezza;
		return (baseDoppia + altezzaDoppia);
	}
	public double calcolaArea() {
		return this.base * this.altezza;
	}
}
