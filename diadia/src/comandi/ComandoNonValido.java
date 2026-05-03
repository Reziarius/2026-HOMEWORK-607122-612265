package comandi;

import Diadia.IOConsole;
import Diadia.IO;
import Diadia.Partita;

public class ComandoNonValido implements Comando{
	
	private IO io;

	@Override
	public void esegui(Partita partita) {
		// TODO Auto-generated method stub
		io.mostraMessaggio("comando non valido, riprova");
		
	}

	@Override
	public void setParametro(String parametro) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void setIoConsole(IO io) {
		// TODO Auto-generated method stub
		this.io=io;
		
	}
	

}
