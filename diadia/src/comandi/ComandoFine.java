package comandi;

import Diadia.IOConsole;
import Diadia.IO;
import Diadia.Partita;

public class ComandoFine implements Comando {
	
	private IO io;
	

	@Override
	public void esegui(Partita partita) {
		// TODO Auto-generated method stub
		
		this.io.mostraMessaggio("Grazie di aver giocato!");  // si desidera smettere
		partita.setFinita();
		
	}

	@Override
	public void setParametro(String parametro) {
		// TODO Auto-generated method stub
	}

	@Override
	public void setIoConsole(IO io) {
		this.io = io;
	}
	
	

}
