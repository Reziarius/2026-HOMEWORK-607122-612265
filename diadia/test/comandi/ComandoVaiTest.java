package comandi;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import Ambiente.Stanza;
import Diadia.IOConsole;
import Diadia.Partita;

class ComandoVaiTest {
	private Comando comandoVai;
	private Partita partita;
	
	
	@BeforeEach
	public void setUp() {
		comandoVai=new ComandoVai();
		comandoVai.setParametro("nord");
		this.partita=new Partita();
		this.comandoVai.setIoConsole(new IOConsole());
	}
	
	@Test
	void testGetNomeCorretto() {
		assertEquals(comandoVai.getNome(),"vai");
	}
	@Test
	void testGetNomeSbagliato() {
		assertNotEquals(this.comandoVai.getNome(),"comando non valido");
	}
	@Test
	void testGetParametroCorretto() {
		assertEquals(this.comandoVai.getParametro(),"nord");
	}
	@Test
	void testGetParametroSbagliato() {
		assertNotEquals(this.comandoVai.getParametro(),"sud");
	}
	@Test
	void testGetParametroNull() {
		this.comandoVai.setParametro(null);
		assertNull(this.comandoVai.getParametro());
	}
	
	//METODO ESEGUI DA IMPLEMENTARE DOPO IOSIMULATOR
	
	@Test
	void testEseguiSuccesso() {
		Stanza corrente=this.partita.getStanzaCorrente();
		this.comandoVai.esegui(this.partita);
		assertEquals(corrente.getStanzaAdiacente("nord"),this.partita.getStanzaCorrente());
	}
	
	@Test
	void testEseguiFallimento() {
		Stanza corrente=this.partita.getStanzaCorrente();
		this.comandoVai.setParametro(null);
		this.comandoVai.esegui(this.partita);
		
		assertEquals(corrente,this.partita.getStanzaCorrente());
		
		this.comandoVai.setParametro("franco");
		this.comandoVai.esegui(this.partita);
		
		assertEquals(corrente,this.partita.getStanzaCorrente());
		
	}
}
