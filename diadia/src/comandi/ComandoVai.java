package comandi;

import Ambiente.Stanza;
import Diadia.IO;
import Diadia.IOConsole;
import Diadia.Partita;

public class ComandoVai implements Comando {
	
	private String direzione;
	private IO io;
	
		/**
		* esecuzione del comando
		*/
	@Override
	public void esegui(Partita partita) {
		
		Stanza  stanzaCorrente = partita.getStanzaCorrente();
		Stanza prossimaStanza = null;
		
		if (direzione==null) {
			io.mostraMessaggio("dove buoi andare? Devi specificare una direzione");
			
			return;
		}
		
		prossimaStanza= stanzaCorrente.getStanzaAdiacente(this.direzione);
		
		if(prossimaStanza==null) {
			io.mostraMessaggio("Direzione inesistente");
			return;
		}
		
		partita.setStanzaCorrente(prossimaStanza);
		io.mostraMessaggio(partita.getStanzaCorrente().getDescrizione());
		partita.getGiocatore().setCfu(partita.getGiocatore().getCfu()-1);	
	}
	
	
	@Override
	public void setParametro(String parametro) {
		this.direzione = parametro;
		
	}


	@Override
	public void setIoConsole(IO io) {
		this.io = io;
	}
}



