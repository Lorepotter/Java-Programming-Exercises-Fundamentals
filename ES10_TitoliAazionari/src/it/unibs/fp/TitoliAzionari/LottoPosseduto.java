package it.unibs.fp.TitoliAzionari;

import java.io.Serializable;

public class LottoPosseduto implements Serializable {
	private static final long serialVersionUID = 3L;
	private static final String msgLottoTitoloAzionario = "Questo lotto è costituito da %d azioni del titolo azionario denominato: %s che vale %.2f €.";
	private TitoloAzionario titoloAzionario;
	private int numeroAzioni;
	public LottoPosseduto(TitoloAzionario titoloAzionario, int numeroAzioni) {
		super();
		this.titoloAzionario = titoloAzionario;
		this.numeroAzioni = numeroAzioni;
	}
	public TitoloAzionario getTitoloAzionario() {
		return titoloAzionario;
	}
	public void setTitoloAzionario(TitoloAzionario titoloAzionario) {
		this.titoloAzionario = titoloAzionario;
	}
	public int getNumeroAzioni() {
		return numeroAzioni;
	}
	public void setNumeroAzioni(int numeroAzioni) {
		this.numeroAzioni = numeroAzioni;
	}
	public String toString() {
		String d = String.format(msgLottoTitoloAzionario, this.numeroAzioni, this.titoloAzionario.getTitolo(), this.titoloAzionario.getValore());
		return d;
	}
	
}

