package it.unibs.fp.PuntiRette;

public class Punto {
	private double x;
	private  double y;
	
	public Punto(double x, double y) {
		super();
		this.x = x;
		this.y = y;
	}
	public double getX() {
		return x;
	}
	public void setX(double x) {
		this.x = x;
	}
	public double getY() {
		return y;
	}
	public void setY(double y) {
		this.y = y;
	}
	
	public double distanza(Punto p) {
		double dif1 = this.getX() - p.getX();
		double dif2 = this.getY() -p.getY();
		double delta = (Math.pow(dif1, 2) + Math.pow(dif2, 2));
		double distanza = Math.sqrt(delta);
		return distanza;
	}
	public String toString() {
		String punto = "("+getX()+"; "+getY()+")";
		return punto;
	}
}
