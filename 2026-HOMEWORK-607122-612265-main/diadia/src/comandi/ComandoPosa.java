package comandi;

import Attrezzi.Attrezzo;
import Diadia.IO;
import Diadia.IOConsole;
import Diadia.Partita;

public class ComandoPosa implements Comando{
	
	private String attrezzo;
	private IO io;
	static final private String nome="posa";

	@Override
	public void esegui(Partita partita) {
		// TODO Auto-generated method stub
		
		if(attrezzo== null) {
			this.io.mostraMessaggio("Studente dimmi un oggetto vero!!");
			return;
		}
		
		if(!partita.getGiocatore().getBorsa().hasAttrezzo(attrezzo)) {
			this.io.mostraMessaggio("non mi va bene come nome");
			return;
		}
		
		Attrezzo a =partita.getGiocatore().getBorsa().removeAttrezzo(attrezzo);
		
		if(partita.getStanzaCorrente().addAttrezzo(a)) {
			this.io.mostraMessaggio("è andato tutto bene , non c e l hai piu in borsa");
		} else {
			this.io.mostraMessaggio("stanza piena impossibile posare l attrezzo");
			partita.getGiocatore().getBorsa().addAttrezzo(a);
		}
	}

	@Override
	public void setParametro(String parametro) {
		// TODO Auto-generated method stub
		this.attrezzo = parametro;
		
	}

	@Override
	public void setIoConsole(IO io) {
		// TODO Auto-generated method stub
		this.io = io;
	}
	
	public String getNome() {
		return this.nome;
	}

	@Override
	public String getParametro() {
		// TODO Auto-generated method stub
		return this.attrezzo;
	}
}
