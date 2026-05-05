package comandi;

import Diadia.IOConsole;
import Diadia.IO;
import Diadia.Partita;

public class ComandoGuarda implements Comando{
	
	private IO io;
	static final private String nome="guarda";

	@Override
	public void esegui(Partita partita) {
		
		this.io.mostraMessaggio("ecco a te la descrizione della stanza, della borsa e i cfu rimanenti:\n");
		
		this.io.mostraMessaggio(partita.toString());
	}

	@Override
	public void setParametro(String parametro) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void setIoConsole(IO io) {
		this.io = io;
	}
	
	public String getNome() {
		return this.nome;
	}

	@Override
	public String getParametro() {
		// TODO Auto-generated method stub
		return null;
	}

}
