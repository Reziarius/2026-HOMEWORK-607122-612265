package comandi;

import static org.junit.jupiter.api.Assertions.*;

import java.awt.PageAttributes;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import Attrezzi.Attrezzo;
import Diadia.IOConsole;
import Diadia.Partita;

class ComandoPrendiTest {

	private Comando comandoPrendi;
	private Partita partita;
	
	
	@BeforeEach
	public void setUp() {
		comandoPrendi=new ComandoPrendi();
		comandoPrendi.setParametro("osso");
		comandoPrendi.setIoConsole(new IOConsole());
		this.partita=new Partita();
		
	}
	
	@Test
	void testGetNomeCorretto() {
		assertEquals(comandoPrendi.getNome(),"prendi");
	}
	@Test
	void testGetNomeSbagliato() {
		assertNotEquals(this.comandoPrendi.getNome(),"comando non valido");
	}
	@Test
	void testGetParametroCorretto() {
		assertEquals(this.comandoPrendi.getParametro(),"osso");
	}
	@Test
	void testGetParametroSbagliato() {
		assertNotEquals(this.comandoPrendi.getParametro(),"Lungo artiglio");
	}
	@Test
	void testGetParametroNull() {
		this.comandoPrendi.setParametro(null);
		assertNull(this.comandoPrendi.getParametro());
	}
	
	//METODO ESEGUI DA IMPLEMENTARE DOPO IOSIMULATOR
	
	
	@Test
	void testEseguiSuccesso() {
		comandoPrendi.esegui(partita);
		assertFalse(this.partita.getStanzaCorrente().hasAttrezzo("osso"));
		assertTrue(this.partita.getGiocatore().getBorsa().hasAttrezzo("osso"));
	}
	
	@Test
	void testEseguiFallimentoBorsaPiena() {
		Attrezzo claymore=new Attrezzo("Claymore",10);
		this.partita.getGiocatore().getBorsa().addAttrezzo(claymore);
		comandoPrendi.esegui(partita);
		assertTrue(this.partita.getStanzaCorrente().hasAttrezzo("osso"));
		assertFalse(this.partita.getGiocatore().getBorsa().hasAttrezzo("osso"));
	}
}
