package Giocatore;

public class Giocatore {
	
	static final private int CFU_INIZIALI = 20;
	
	private int cfu;
	private Borsa borsa;
	
	
	
	public Giocatore() {
		this.cfu = CFU_INIZIALI;
		this.borsa = new Borsa();
		
	}
	
	public Borsa getBorsa() {
		return this.borsa;
	}
	
	public int getCfu() {
		return this.cfu;
	}

	public void setCfu(int cfu) {
		this.cfu = cfu;		
	}
	
	public void setBorsa(Borsa borsa) {
		this.borsa = borsa;
	}
	
	@Override
	public String toString() {
    	StringBuilder risultato = new StringBuilder();
    	
    	risultato.append("hai a disposizione ancora "+this.cfu+" cfu\n");
    	risultato.append(this.borsa.toString());
    	
    	return risultato.toString();
    }
}
