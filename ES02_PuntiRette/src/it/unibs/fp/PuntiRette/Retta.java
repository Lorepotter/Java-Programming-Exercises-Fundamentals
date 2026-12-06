package it.unibs.fp.PuntiRette;

public class Retta {
	private static final double EPSILON = 0.00001;
	private static final double UNO = 1.00;
	private static final double ZERO = 0.00;
	private double a;
	private double b;
	private int aCast;
	private int bCast;
	private int vert;
	private Boolean verticale;
	
	public Retta(Punto p1, Punto p2) {
		if(Math.abs(p1.getX() - p2.getX()) < EPSILON) {
			verticale = true;
		}
		else {
			verticale = false;
		}
		if(verticale) {
			this.b = p1.getX();
		}
		else {
			this.a = (p2.getY() - p1.getY()) / (p2.getX() - p1.getX());
			this.b = p2.getY() - (this.a * p2.getX());
		}
		this.aCast = (int) this.a;
		this.bCast = (int) this.b;
	}
	
	public String toString() {
		if(verticale) {
			vert = 1;
		}
		if(vert == 1) {
			if(Math.abs(this.b - (this.bCast + ZERO)) < EPSILON)  {
				return String.format("x = %d", this.bCast);
			}
			else {
			return String.format("x = %.2f", this.b);
			}
		}
		else if(Math.abs(this.a - UNO) < EPSILON && Math.abs(this.b - ZERO) < EPSILON) {
			String retta = "y = x";
			return retta;
		}
		else if(Math.abs(this.a + UNO) < EPSILON && Math.abs(this.b - ZERO) < EPSILON) {
			String retta = "y = -x";
			return retta;
		}
		else if(Math.abs(this.a - ZERO) < EPSILON && Math.abs(this.b - ZERO) > EPSILON) {
			if(Math.abs(this.b - (this.bCast + ZERO)) < EPSILON) {
				return String.format("y = %d", this.bCast);
			}
			else {
				return String.format("y = %.2f", this.b);
			}
		}
		else if(Math.abs(this.a - ZERO) > EPSILON && Math.abs(this.b - ZERO)< EPSILON) {
			if(Math.abs(this.a - (this.aCast + ZERO)) < EPSILON) {
				return String.format("y = %dx", this.aCast);
			}
			else {
				return String.format("y = %.2fx", this.a);
			}
		}
		else if(Math.abs(this.a - ZERO) < EPSILON && Math.abs(this.b - ZERO) < EPSILON) {
			String retta = "y = 0";
			return retta;
		}
		else {
			if(Math.abs(this.a - (this.aCast + ZERO)) < EPSILON && Math.abs(this.b - (this.bCast + ZERO)) < EPSILON) {
				if(Math.abs(this.a - UNO) < EPSILON) {
					return String.format("y = x + %d", this.bCast);
				}
				else if(Math.abs(this.a + UNO) < EPSILON) {
					return String.format("y = -x + %d", this.bCast);
				}
				else {
					return String.format("y = %dx + %d", this.aCast, this.bCast);
				}
			}
			else if(Math.abs(this.a - (this.aCast + ZERO)) < EPSILON) {
				if(Math.abs(this.a - UNO) < EPSILON) {
					return String.format("y = x + %.2f", this.b);
				}
				else if(Math.abs(this.a + UNO) < EPSILON) {
					return String.format("y = -x + %.2f", this.b);
				}
				else {
					return String.format("y = %dx + %.2f", this.aCast, this.b);
				}
			}
			else {
				return String.format("y = %.2f x+ %.2f", this.a, this.b);
			}
		}
	}
	boolean ifAppartiene(Punto p) {
		if(verticale) {
			if(Math.abs(this.b - p.getX()) < EPSILON) {
				return true;
			}
			else {
				return false;
			}
		}
		else {
			if(Math.abs(this.b - p.getY() + (this.a * p.getX())) < EPSILON) {
				return true;
			}
			else {
				return false;
			}
		}
	}
}

