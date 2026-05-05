package Ambiente;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import Attrezzi.Attrezzo;

class StanzaBuiaTest {

	private StanzaBuia stanzaBuia;
	private Attrezzo LarvaDelSole;
	
	@BeforeEach
	public void setUP() {
		stanzaBuia=new StanzaBuia("Tomba dei Giganti","LarvaDelSole");
	}
	
	@Test
	public void testGetDescrizioneBuio() {
		assertEquals("qui c'è buio pesto\n",stanzaBuia.getDescrizione());
	}
	@Test
	public void testGetDescrizioneNormale() {
		LarvaDelSole=new Attrezzo("LarvaDelSole",2);
		assertTrue(stanzaBuia.addAttrezzo(LarvaDelSole));
		assertNotEquals(stanzaBuia.getDescrizione(),"qui c'è buio pesto/n");
	}
}
