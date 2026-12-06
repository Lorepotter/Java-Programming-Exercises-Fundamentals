package it.unibs.fp.FigureGeometriche;



import java.util.ArrayList;
import java.util.List;

import it.unibs.fp.mylib.InputDati;
import it.unibs.fp.mylib.MyMenu;

public class Main {
	private static final String msgFormatoArea = "L'area della figur vale: %.2f";
	private static final String msgFormatoPerimetro = "il perimetro della figura vale: %.2f";
	private static final String msgListaVuota = "Attenzione: la lista è attualmente vuota, creare una figura geometrica";
	private static final String msgCreaRettangolo = "Crea un nuovo Rettangolo:";
	private static final String msgAltezza = "Inserisci l'altezza: ";
	private static final String msgBase = "Inserisci la base: ";
	private static final String msgCreaQuadrato = "Crea un nuovo quadrato:";
	private static final String msgLato = "Inserisci il lato:";
	private static final String msgCreaCerchio = "Crea un nuovo cerchio:";
	private static final String msgRaggio = "Inserisci il raggio:";
	private static final String TITOLO ="Gestione figure geometriche:";
	private static final String[] OPZIONI_MENU = {
			"Visualizza le lista di figure con il calcolo dell'area delle figure",
			"Crea un Rettangolo",
			"Crea un Quadrato",
			"Crea un Cerchio"
	};
	private static List<FigureGeometriche> elencoFigure;
	public static void main(String[] args) {
		 elencoFigure = new ArrayList<FigureGeometriche>();
		 MyMenu menu = new MyMenu(TITOLO, OPZIONI_MENU);
		 int scelta = 0;
		 do {
			 scelta = menu.scegli();
			 switch(scelta) {
			 	case 1: {
			 		//VISUALIZZAZIONE LISTA FIGURE E CALCOLO AREA
			 		visualizzafigura();
			 		break;
			 	}
			 	case 2: {
			 		//CREAZIONE RETTANGOLO
			 		Rettangolo nuovoRettangolo  = CreaRettangolo();
			 		elencoFigure.add(nuovoRettangolo);
			 		break;
			 	}
			 	case 3: {
			 		//CREAZIONE QUADRATO
			 		Quadrato nuovoQuadrato = creaQUadrato();
			 		elencoFigure.add(nuovoQuadrato);
			 		break;
			 	}
			 	case 4: {
			 		//CREAZIONE DI UN NUOVO CERCHIO
			 		Cerchio nuovoCerchio = creaCerchio();
			 		elencoFigure.add(nuovoCerchio);
			 		break;
			 	}
			 }
		 }while(scelta != 0);
;	}
	private static void visualizzafigura() {
		if(elencoFigure.isEmpty()) {
			System.out.println(msgListaVuota);
		}
		else {
			for(FigureGeometriche figura: elencoFigure) {
				System.out.println(figura.toString());
				System.out.println(String.format(msgFormatoPerimetro, figura.calcolaPerimetro()));
				System.out.println(String.format(msgFormatoArea, figura.calcolaArea()));
			}
		}
	}
	private static Rettangolo CreaRettangolo() {
		System.out.println(msgCreaRettangolo);
		double base = InputDati.leggiDoubleConMinimo(msgBase, 0);
		double altezza = InputDati.leggiDoubleConMinimo(msgAltezza, 0);
		return new Rettangolo(base, altezza);
	}
	private static Quadrato creaQUadrato() {
		System.out.println(msgCreaQuadrato);
		double lato = InputDati.leggiDoubleConMinimo(msgLato, 0);
		return new Quadrato(lato);
	}
	private static Cerchio creaCerchio() {
		System.out.println(msgCreaCerchio);
		double raggio =InputDati.leggiDoubleConMinimo(msgRaggio, 0);
		return new Cerchio(raggio);
	}

}
