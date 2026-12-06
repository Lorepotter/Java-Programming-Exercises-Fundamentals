package it.unibs.fp.Ascensore;
import java.io.Serializable;

/**
 *  L'enum {@code DirezioniAscensore} rappresenta le direzioni che l'ascensore può prendere, 
 * potendo spostarsi verso l'alto o il basso oppure può rimanere fermo.
 *
 * <p>L'enum {@code DirezioniAscensore} implementa l'interfaccia {@link Serializable} che viene utilizzata per 
 * serializzare le informazioni che verranno salvate su file e deserializzare le informazioni caricate da file.</p>
 *
 * @author Lorenzo
 */
public enum DirezioniAscensore implements Serializable {
/**
 * L'ascensore rimane fermo senza muoversi..	
 */
	Stop,
/**
 * L'ascensore si sposta verso l'alto.  
 */
	Up, 
/**
 *L'ascensore si sposta verso il basso.	
 */
	Down
}

