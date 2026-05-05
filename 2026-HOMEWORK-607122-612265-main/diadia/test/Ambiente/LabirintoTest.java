package Ambiente;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;

import Ambiente.*;


import org.junit.jupiter.api.Test;

class LabirintoTest {

	private Labirinto labirinto;
    private Stanza tavolaRotonda; 
    private Stanza alberoMadre;

    @BeforeEach

    public void setUp() {
        labirinto = new Labirinto();
        tavolaRotonda =new Stanza("tavola rotonda");
        alberoMadre = new Stanza("albero madre");
    }

    @Test
    public void testSetANDGetStanzaIN() {
        labirinto.setStanzaIniziale(alberoMadre);
        assertSame(alberoMadre,labirinto.getStanzaIniziale());
        labirinto.setStanzaIniziale(null);
        assertNull(labirinto.getStanzaIniziale());
    }

    @Test
    public void testSetANDGetStanzaFIN() {
        labirinto.setStanzaIniziale(alberoMadre);;
        assertSame(alberoMadre,labirinto.getStanzaIniziale());
        labirinto.setStanzaVincente(null);
        assertNull(labirinto.getStanzaVincente());
    }
}
