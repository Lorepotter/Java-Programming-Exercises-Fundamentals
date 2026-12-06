package it.unibs.fp.Pip;

import java.util.Scanner;

public class Main  {

	private static final String msgCondizioniGameOver = "Condizioni che causano Game Over: tempo di vita minore di 0, valori della posizione di pip minori di -99,00 o maggiori di 99,00.";
	private static final String msgGameOver = "Attenzione: la posizione finale di pip e il suo tempo di vita dopo lo spostamento potrebbero causare un Game Over.";
	private static final String msgOffsetY = "Inserisci valore y per spostare ";
	private static final String msgOffsetX = "Inserisci valore x per spostare";
	private static final String msgTempoVita = "Inserisci tempo di vita:";
	private static final String msgY = "Inserisci y: ";
	private static final String msgX = "Inserisci x: ";
	private static final String msgNome = "Inserisci un nome: ";
	private static final double EXIT = 99.99;

	public static void main(String[] args) {
			Scanner sc = new Scanner(System.in);
			int scelta;
			Pip pip = null;
			do {
				System.out.println("0 esci\n1 crea Pip\n2 sposta Pip");
				scelta = sc.nextInt();
				if(pip == null && scelta == 2) {
					scelta = 1;
				}
				switch(scelta) {
					case 1: {
						pip = creaPip(sc, pip);
						System.out.println(pip.toString());
						break;
					}
					case 2: {
						System.out.println(msgGameOver);
						System.out.println(msgCondizioniGameOver);
						spostaPip(sc, pip);
						break;
					}
				}
				if(pip.getTempoVita() <= 0 || pip.getPosizione().getX() > EXIT || pip.getPosizione().getX() < -EXIT || pip.getPosizione().getY() > EXIT || pip.getPosizione().getY() < -EXIT) {
					System.out.println("GAME OVERRRR");
					break;
				}
				System.out.println(pip.toString());
			} while (scelta != 0);
	}
	private static Pip creaPip(Scanner sc, Pip pip) {
		String nome;
		double x, y;
		int tempoVita;
		System.out.println(msgNome);
		nome = sc.next();
		System.out.println(msgX);
		x = sc.nextDouble();
		System.out.println(msgY);
		y = sc.nextDouble();
		System.out.println(msgTempoVita);
		tempoVita = sc.nextInt();
		Punto punto  = new Punto(x, y);
		return new Pip(nome, punto, tempoVita);
	}
	private static void spostaPip(Scanner sc, Pip pip) {
		double offsetX;
		double offsetY;
		System.out.println(msgOffsetX+pip.getNome()+":");;
		offsetX = sc.nextDouble();
		System.out.println(msgOffsetY+pip.getNome()+":");
		offsetY = sc.nextDouble();
		pip.spostamento(offsetX, offsetY);
	}

}
