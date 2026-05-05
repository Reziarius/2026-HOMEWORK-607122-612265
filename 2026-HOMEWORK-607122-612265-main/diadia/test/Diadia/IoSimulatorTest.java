package Diadia;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import Ambiente.StanzaBuia;
import Ambiente.StanzaMagica;
import Attrezzi.Attrezzo;
import comandi.FabbricaDiComandi;
import Ambiente.Labirinto;
import Ambiente.Stanza;
import Ambiente.StanzaBloccata;

class IoSimulatorTest {

	private IO iosim;

	private DiaDia gioco;
	
	@BeforeEach
	public void setUp() {
	}
		
	@Test
	public void testPartitaFinita() {
		String[] comandiAttuali= {"vai sud","prendi lanterna","vai nord","posa lanterna","vai nord"};
	
		iosim=new IoSimulator(comandiAttuali);
		this.gioco=new DiaDia(iosim);
		this.gioco.gioca();
		assertEquals(this.gioco.getPartita().getGiocatore().getCfu(),17);
		assertTrue(this.gioco.getPartita().isFinita());
		}
	
	
	@Test
	public void testPartitaStanzeParticolari() {
		String[] comandi= {"vai nord","posa pattoDiArtorias",
		"posa lamachaos","posa lamachaos","guarda","vai nord",};
		iosim=new IoSimulator(comandi);
		this.gioco=new DiaDia(iosim);
		
		Stanza cameraDeiSegreti=new StanzaBuia("cameraDeiSegreti", "basilisco");
		Stanza abisso=new StanzaBloccata("Abisso", "pattoDiArtorias","nord");
		Stanza hogwarts=new StanzaMagica("hogwarts", 1);
		Stanza alberoMadre=new Stanza("alberoMadre");

		/*camerasegreti->abisso->hogwats->alneroMadre
		 * 
		 * 
		 * 
		 * 
		 * 
		 */
		cameraDeiSegreti.impostaStanzaAdiacente("nord", abisso);
		abisso.impostaStanzaAdiacente("sud", cameraDeiSegreti);
		abisso.impostaStanzaAdiacente("nord", hogwarts);
		hogwarts.impostaStanzaAdiacente("sud", abisso);
		hogwarts.impostaStanzaAdiacente("nord",alberoMadre);
		alberoMadre.impostaStanzaAdiacente("sud",hogwarts);
		String desAbisso=abisso.getDescrizione();
		String desHog=hogwarts.getDescrizione();
		
		Labirinto l=new Labirinto(cameraDeiSegreti,alberoMadre);
		this.gioco.getPartita().setLabirinto(l);
		this.gioco.getPartita().setStanzaCorrente(cameraDeiSegreti);

		
		Attrezzo basilisco= new Attrezzo("basilisco",1);
		Attrezzo artorias= new Attrezzo("pattoDiArtorias",1);
		Attrezzo lamaChaos= new Attrezzo("lamachaos",2);
		
		this.gioco.getPartita().getGiocatore().getBorsa().addAttrezzo(lamaChaos);
		this.gioco.getPartita().getGiocatore().getBorsa().addAttrezzo(lamaChaos);
		this.gioco.getPartita().getGiocatore().getBorsa().addAttrezzo(basilisco);
		this.gioco.getPartita().getGiocatore().getBorsa().addAttrezzo(artorias);
		
		this.gioco.gioca();
		this.gioco.getPartita().getGiocatore().setCfu(this.gioco.getPartita().getGiocatore().getCfu()+1);
		String descPartita=this.gioco.getPartita().toString();
		
		assertEquals(""+
				"Ti trovi nell'Universita', ma oggi e' diversa dal solito...\n" +
				"Meglio andare al piu' presto in biblioteca a studiare. Ma dov'e'?\n"+
				"I locali sono popolati da strani personaggi, " +
				"alcuni amici, altri... chissa!\n"+
				"Ci sono attrezzi che potrebbero servirti nell'impresa:\n"+
				"puoi raccoglierli, usarli, posarli quando ti sembrano inutili\n" +
				"o regalarli se pensi che possano ingraziarti qualcuno.\n\n"+
				"Per conoscere le istruzioni usa il comando 'aiuto'.",iosim.leggiOutput());
		assertEquals("qui c'è buio pesto\n",iosim.leggiOutput());
		assertEquals(desAbisso,iosim.leggiOutput());
		assertEquals("è andato tutto bene , non c e l hai piu in borsa",iosim.leggiOutput());
		assertEquals(desHog,iosim.leggiOutput());
		assertEquals("è andato tutto bene , non c e l hai piu in borsa",iosim.leggiOutput());
		assertEquals("è andato tutto bene , non c e l hai piu in borsa",iosim.leggiOutput());
		
		assertEquals(hogwarts.getDescrizione()+descPartita,iosim.leggiOutput());
		assertEquals(alberoMadre.getDescrizione(),iosim.leggiOutput());
		assertEquals("Hai vinto!",iosim.leggiOutput());
	
	}
}

