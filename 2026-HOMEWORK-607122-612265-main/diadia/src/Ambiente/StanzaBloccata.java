package Ambiente;

import Attrezzi.Attrezzo;

public class StanzaBloccata extends Stanza{
	
	private String attrezzoSbloccante;
	private String direzBloccata;
	private String descFinale = "complimenti, puoi accedere in tutte le direzione disponibili grazie a "+ this.attrezzoSbloccante+"!\n";
	

	public StanzaBloccata(String nome, String attrezzoSbloccante, String direzBloccata) {
		super(nome);
		this.attrezzoSbloccante=attrezzoSbloccante;
		this.direzBloccata=direzBloccata;
	}
	
	
	public void setAttrezzoSbloccante(String attrezzoSbloccante) {
		this.attrezzoSbloccante=attrezzoSbloccante;
	}
	
	public String getAttrezzoSbloccante() {
		return this.attrezzoSbloccante;
	}
	
	public void setDirezBloccata(String direzBloccata) {
		this.direzBloccata=direzBloccata;
	}
	
	public String getdirezBloccata() {
		return this.direzBloccata;
	}
	
	
	@Override
	public Stanza getStanzaAdiacente(String direzione) {
		
		if(!this.hasAttrezzo(this.attrezzoSbloccante) && direzione.equals(this.direzBloccata)) {
			return this;
		}else {
			return super.getStanzaAdiacente(direzione);
		}
	}
	
	
	@Override
	public String getDescrizione() {
		
		if(this.hasAttrezzo(this.attrezzoSbloccante)) {
			return this.descFinale + super.getDescrizione();
		} else {
			
			StringBuilder risultato = new StringBuilder();
	    	risultato.append(this.getNome());
	    	risultato.append("\nUscite: ");
	    	for (String direzione : this.getDirezioni())
	    		if (direzione!=null) {
	    			if(direzione.equals(this.direzBloccata)) {
	    				risultato.append(" " + direzione + "è BLOCCATA, TI SERVE "+ this.attrezzoSbloccante +"!\n");
	    			} else {
	    				risultato.append(" " + direzione);
	    			}
	    		}	
	    	risultato.append("\nAttrezzi nella stanza: ");
	    	for (Attrezzo attrezzo : this.getAttrezzi()) {
	    		if(attrezzo !=null) {
	        		risultato.append(attrezzo.toString()+" ");
	    		}
	    	}
	    	return risultato.toString();
		}
	}
	
	
	
	

}
