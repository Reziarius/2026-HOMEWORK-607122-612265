package Diadia;

import Ambiente.Labirinto;
import Ambiente.Stanza;
import Giocatore.Giocatore;

/**
 * Questa classe modella una partita del gioco
 *
 * @author  docente di POO
 * @see Stanza
 * @version base
 */

public class Partita {



	private Stanza stanzaCorrente;
	private boolean finita;
	private Labirinto labirinto;
	private Giocatore giocatore;
	
	public Partita(){
		
		this.labirinto = new Labirinto();
		this.stanzaCorrente = this.labirinto.getStanzaIniziale();
		this.giocatore = new Giocatore();
		this.finita = false;

	}
	
	public Labirinto getLabirinto() {
		return this.labirinto;
	}


	public void setStanzaCorrente(Stanza stanzaCorrente) {
		this.stanzaCorrente = stanzaCorrente;
	}

	public Stanza getStanzaCorrente() {
		return this.stanzaCorrente;
	}
	
	public Giocatore getGiocatore() {
		return this.giocatore;
	}
	
	/**
	 * Restituisce vero se e solo se la partita e' stata vinta
	 * @return vero se partita vinta
	 */
	public boolean vinta() {
		return this.getStanzaCorrente()== this.labirinto.getStanzaVincente();
	}

	/**
	 * Restituisce vero se e solo se la partita e' finita
	 * @return vero se partita finita
	 */
	public boolean isFinita() {
		return finita || vinta() || (this.giocatore.getCfu() == 0);
	}

	/**
	 * Imposta la partita come finita
	 *
	 */
	public void setFinita() {
		this.finita = true;
	}

	public boolean giocatoreIsVivo() {
		
		
		return this.getGiocatore().getCfu() >0;
	}
	
	@Override
	public String toString() {
    	StringBuilder risultato = new StringBuilder();
    	risultato.append(this.stanzaCorrente.getDescrizione());
    	risultato.append(this.giocatore.toString());
    	
    	return risultato.toString();    	
	}

	public void setLabirinto(Labirinto labirinto) {
		this.labirinto=labirinto;
	}
}
