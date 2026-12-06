package it.unibs.fp.Ascensore;
import java.io.Serializable;

/**
 * L'enum {@code DirezioniChiamataAscensore} rappresenta le direzioni che un passeggero può prendere 
 * salendo sull'ascensore spostandosi verso l'alto o verso il basso,
 * quando effettua una chiamata all'ascensore per muoversi sull'ascensore 
 * spostandosi da un piano di partenza a un piano di destinazione. 
 *
 * <p>L'enum {@code DirezioniChiamataAscensore} implementa l'interfaccia {@link Serializable} che viene utilizzata per 
 * serializzare le informazioni che verranno salvate su file e deserializzare le informazioni caricate da file.</p>
 *
 * @author Lorenzo
 */
public enum DirezioniChiamataAscensore implements Serializable {
/**
 * il passeggero che effettua una chiamata all'ascensore si vuole spostare verso l'alto, 
 * partendo da un piano di partenza inferiore al piano di destinazione.
 */
	Up, 
/**
 * il passeggero che effettua una chiamata all'ascensore si vuole spostare verso il basso, 
 * partendo da un piano di partenza superiore al piano di destinazione. 	
 */
	Down
}

