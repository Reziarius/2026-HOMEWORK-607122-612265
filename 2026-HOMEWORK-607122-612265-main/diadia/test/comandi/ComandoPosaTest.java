package comandi;

import static org.junit.jupiter.api.Assertions.*;

import java.awt.PageAttributes;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import Attrezzi.Attrezzo;
import Diadia.IOConsole;
import Diadia.Partita;

class ComandoPosaTest {

	private Comando comandoPosa;
	private Partita partita;
	private Attrezzo lamaIncantata;
	
	@BeforeEach
	public void setUp() {
		comandoPosa=new ComandoPosa();
		comandoPosa.setParametro("lamaIncantata");
		comandoPosa.setIoConsole(new IOConsole());
		this.partita=new Partita();
		this.lamaIncantata=new Attrezzo("lamaIncantata", 6);
		this.partita.getGiocatore().getBorsa().addAttrezzo(lamaIncantata);
	}
	
	@Test
	void testGetNomeCorretto() {
		assertEquals(comandoPosa.getNome(),"posa");
	}
	@Test
	void testGetNomeSbagliato() {
		assertNotEquals(this.comandoPosa.getNome(),"comando non valido");
	}
	@Test
	void testGetParametroCorretto() {
		assertEquals(this.comandoPosa.getParametro(),"lamaIncantata");
	}
	@Test
	void testGetParametroSbagliato() {
		assertNotEquals(this.comandoPosa.getParametro(),"Lungo artiglio");
	}
	@Test
	void testGetParametroNull() {
		this.comandoPosa.setParametro(null);
		assertNull(this.comandoPosa.getParametro());
	}

	
	@Test
	void testEseguiSuccesso() {
		comandoPosa.esegui(partita);
		assertTrue(this.partita.getStanzaCorrente().hasAttrezzo("lamaIncantata"));
		assertFalse(this.partita.getGiocatore().getBorsa().hasAttrezzo("lamaIncantata"));
	}
	
	@Test
	void testEseguiFallimentoStanzaPiena() {
		this.partita.getStanzaCorrente().addAttrezzo(lamaIncantata);
		this.partita.getStanzaCorrente().addAttrezzo(lamaIncantata);
		this.partita.getStanzaCorrente().addAttrezzo(lamaIncantata);
		this.partita.getStanzaCorrente().addAttrezzo(lamaIncantata);
		this.partita.getStanzaCorrente().addAttrezzo(lamaIncantata);
		this.partita.getStanzaCorrente().addAttrezzo(lamaIncantata);
		this.partita.getStanzaCorrente().addAttrezzo(lamaIncantata);
		this.partita.getStanzaCorrente().addAttrezzo(lamaIncantata);
		this.partita.getStanzaCorrente().addAttrezzo(lamaIncantata);
		this.partita.getStanzaCorrente().addAttrezzo(lamaIncantata);
		comandoPosa.esegui(this.partita);
		assertEquals(this.partita.getGiocatore().getBorsa().getPeso(),6);
		
	}
}
