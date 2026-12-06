package it.unibs.fp.CuorISolitari;

import it.unibs.fp.mylib.InputDati;

public class Main {

	private static final String sessiAmmessi = "M F";
	private static final String msgSesso = "INSERISCI UN SESSO: ";
	private static final String msgEta = "INSERISCI UN ETA': ";
	private static final String msgPseudonimo = "INSERISCI UNO PSEUDONIMO: ";
	private static final String msgBenvenuto = "Benvenuto in Cuori Solitari";

	public static void main(String[] args) {
		System.out.println(msgBenvenuto);
		CuoreSolitario c1 = creaCuoreSolitario();
		CuoreSolitario c2 = creaCuoreSolitario();
		System.out.println("Calcolo affinità tra: "+c1.toString()+" e "+c2.toString());
		if(c1.isAffine(c2))
			System.out.println(c1.getPseudonimo()+" è affine a "+c2.getPseudonimo());
		else
			System.out.println(c1.getPseudonimo()+" non  è affine a "+c2.getPseudonimo());
	}
	private static CuoreSolitario creaCuoreSolitario() {
		String pseudonimo = InputDati.leggiStringaNonVuota(msgPseudonimo);
		int eta = InputDati.leggiIntero(msgEta, 18, 120);
		char sesso = InputDati.leggiUpperChar(msgSesso, sessiAmmessi);
		return new CuoreSolitario(pseudonimo, eta, sesso);
	 	}
	}
