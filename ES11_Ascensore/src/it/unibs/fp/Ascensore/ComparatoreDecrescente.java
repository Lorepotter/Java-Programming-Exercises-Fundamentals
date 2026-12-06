package it.unibs.fp.Ascensore;
import java.io.Serializable;
import java.util.Comparator;

/**
 * La classe {@code ComparatoreDecrescente} viene utilizzata per 
 * comparare e ordinare le chiamate effettuate all'ascensore dai passeggeri che si spostano verso il basso.
 *
 * <p>La classe {@code ComparatoreDecrescente} implementa l'interfaccia {@link Serializable} che viene utilizzata 
 * per serializzare le informazioni che verranno salvate su file e deserializzare le informazioni caricate da file.</p>
 *
 * <p>La classe {@code ComparatoreDecrescente} implementa l'interfaccia {@link Comparator<ChiamataAscensore>} che viene utilizzata 
 * per comparare le chiamate effettuate all'ascensore per poterle ordinare.</p>
 *
 * @author Lorenzo
 */
public class ComparatoreDecrescente implements Comparator<ChiamataAscensore> , Serializable {
/**
 * La costante serialVersionUID viene usata durante la serializzazione e la deserializzazione della classe.  	
 *
 * <p>Il valore corrente della costante è: 6L.</p>
 */    
	private static final long serialVersionUID = 6L;
    
/**
 * Il metodo {@code compare} confronta e ordina due chiamate effettuate all'ascensore dai passeggeri,
 * ordinandole in base ai piani di partenza mettendo prima quella con il piano di partenza maggiore.
 *
 * @param c1 La prima chiamata effettuata all'ascensore dal passeggero da confrontare e ordinare.
 *
 * @param c2 La seconda chiamata effettuata all'ascensore dal passeggero da confrontare e ordinare.
 *
 * @return Un valore negativo se il piano di partenza di {@code c1} è maggiore di quello di {@code c2};
 * zero se i piani di partenza sono uguali;
 * un valore positivo se il piano di partenza di {@code c1} è inferiore a quello di {@code c2}.
 */
	@Override
    public int compare(ChiamataAscensore c1, ChiamataAscensore c2) {
		Integer chiamata1 = c1.getPianoPartenza();
        Integer chiamata2 = c2.getPianoPartenza();
        Integer risultato = chiamata2.compareTo(chiamata1);
        return risultato;
    }
}
