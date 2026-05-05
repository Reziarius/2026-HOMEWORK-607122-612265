package comandi;

import Diadia.IO;
import Diadia.IOConsole;
import Diadia.Partita;

public interface Comando {
	
	public void esegui(Partita partita);
	
	/**
	* set parametro del comando
	*/
	public void setParametro(String parametro);

	
	
	public void setIoConsole(IO io);

	public String getNome();

	public String getParametro();

}
