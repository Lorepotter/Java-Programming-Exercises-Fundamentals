package it.unibs.fp.PuntiRette;

import it.unibs.fp.mylib.InputDati;

public class Main {

	private static final String msgBenvenuto = "BENVENUTO IN PUNTI E RETTE";
	private static final String msgY = "INSERISCI COORDINATA y: ";
	private static final String msgX = "INSERISCI COORDINATA x: ";
	public static void main(String[] args) {
		System.out.println(msgBenvenuto);
		Punto p1 = creaPunto();
		Punto p2 = creaPunto();
		double dist = p1.distanza(p2);
		System.out.println("Distanza tra il punto: "+p1.toString()+" e il punto: "+p2.toString()+": "+String.format("%.2f", dist));
		Retta r = new Retta(p1, p2);
		System.out.println("Retta tra il punto: "+p1.toString()+" e il punto: "+p2.toString()+": "+r.toString());
		Punto p3 = creaPunto();
		if(r.ifAppartiene(p3)) {
			System.out.println("il punto: "+p3.toString()+" appartiene alla retta: "+r.toString()+".");
		}
		else {
			System.out.println("il punto: "+p3.toString()+" non appartiene alla retta: "+r.toString()+".");
		}
	}
	private static Punto creaPunto() {
		double x = InputDati.leggiDouble(msgX);
		double y = InputDati.leggiDouble(msgY);
		return new Punto(x, y);
	}

}
