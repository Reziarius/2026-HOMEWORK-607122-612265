package Ambiente;

import Attrezzi.Attrezzo;

public class StanzaBuia extends Stanza{
	
	private String attrezzoLuce;
	static final private String desc = "qui c'è un buio pesto\n";
	
	public StanzaBuia(String nome, String attrezzoLuce) {
		super(nome);
		this.attrezzoLuce=attrezzoLuce;
	}
	
	public void setAttrezzoLuce(String attrezzoLuce) {
		this.attrezzoLuce=attrezzoLuce;
	}
	
	@Override
    public String getDescrizione() {
    	
    	if(this.hasAttrezzo(attrezzoLuce)) {
            return super.getDescrizione();
    	} else {
    		
    		return desc;
    		
    	}
    }	
}
