package comandi;

import Attrezzi.Attrezzo;
import Diadia.IO;
import Diadia.IOConsole;
import Diadia.Partita;

public class ComandoPrendi implements Comando {
	
	private String attrezzo;
	private IO io;
	static final private String nome="prendi";

	@Override
	public void esegui(Partita partita) {
		// TODO Auto-generated method stub
		
		if(this.attrezzo== null) {
			this.io.mostraMessaggio("Studente dimmi un oggetto vero!!");
			return;
		}
		
		if(!partita.getStanzaCorrente().hasAttrezzo(this.attrezzo)) {
			this.io.mostraMessaggio("non è presente l attrezzo");
			return;
		}
		
		Attrezzo a = partita.getStanzaCorrente().getAttrezzo(this.attrezzo);
		
		if(partita.getStanzaCorrente().removeAttrezzo(a)) {
			
			if(partita.getGiocatore().getBorsa().addAttrezzo(a)) {
				this.io.mostraMessaggio("hai preso l oggetto");
			} else {
				partita.getStanzaCorrente().addAttrezzo(a);
			}
		}
	}

	@Override
	public void setParametro(String parametro) {
		this.attrezzo=parametro;
		
	}

	@Override
	public void setIoConsole(IO io) {
		// TODO Auto-generated method stub
		this.io=io;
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
