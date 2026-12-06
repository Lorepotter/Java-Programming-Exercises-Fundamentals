package it.unibs.fp.Pip;

public class Punto {
	private double x;
	private double y;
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
	public String toString() {
		String punto = "("+getX()+"; "+getY()+")";
		return punto;
	}
	public boolean equals(Punto altro) {
		if(this.getX() == altro.getX()) {
			if(this.getY() == altro.getY()) {
				return true;
			}
			else {
				return false;
			}
		}
		else {
			return false;
		}
	}
}
