package it.uniroma3.diadia;

import it.uniroma3.diadia.ambienti.Stanza;
import it.uniroma3.diadia.attrezzi.Attrezzo;
import it.uniroma3.diadia.giocatore.Borsa;

public class DiaDia {

	static final private String MESSAGGIO_BENVENUTO = ""+
			"Ti trovi nell'Universita', ma oggi e' diversa dal solito...\n" +
			"Meglio andare al piu' presto in biblioteca a studiare. Ma dov'e'?\n"+
			"I locali sono popolati da strani personaggi, " +
			"alcuni amici, altri... chissa!\n"+
			"Ci sono attrezzi che potrebbero servirti nell'impresa:\n"+
			"puoi raccoglierli, usarli, posarli quando ti sembrano inutili\n" +
			"o regalarli se pensi che possano ingraziarti qualcuno.\n\n"+
			"Per conoscere le istruzioni usa il comando 'aiuto'.";
	
	static final private String[] elencoComandi = {"vai", "aiuto", "fine", "prendi", "posa"};

	private Partita partita;
	private IOConsole io; // L'intermediario

	// Il costruttore ora prende l'intermediario e lo salva
	public DiaDia(IOConsole console) {
		this.io = console;
		this.partita = new Partita();
	}

	public void gioca() {
		String istruzione; 
		this.io.mostraMessaggio(MESSAGGIO_BENVENUTO); 
		do {
			istruzione = this.io.leggiRiga(); 
		} while (!processaIstruzione(istruzione));
	}   

	private boolean processaIstruzione(String istruzione) {
		Comando comandoDaEseguire = new Comando(istruzione);
		String nomeComando = comandoDaEseguire.getNome();
		String parametro = comandoDaEseguire.getParametro();
		
		if(nomeComando == null) {
			return false;
		}
		
		if(nomeComando.equals("fine")) {
			this.fine(); 
			return true;
		} else if (nomeComando.equals("vai")) {
			this.vai(parametro);
		} else if (nomeComando.equals("aiuto")) {
			this.aiuto();
		} else if (nomeComando.equals("prendi")) {
			this.prendi(parametro);
		} else if (nomeComando.equals("posa")) {
			this.posa(parametro);
		} else {
			this.io.mostraMessaggio("Comando sconosciuto");
		}
		
		if (this.partita.vinta()) {
			this.io.mostraMessaggio("Hai vinto!");
			return true;
		} else {
			return false;
		}
	}   

	private void aiuto() {
		StringBuilder risultato = new StringBuilder();
		for(int i=0; i< elencoComandi.length; i++) {
			risultato.append(elencoComandi[i]).append(" ");
		}
		this.io.mostraMessaggio(risultato.toString());
	}

	private void vai(String direzione) {
		if(direzione==null) {
			this.io.mostraMessaggio("Dove vuoi andare ?");
			return;
		}
		Stanza prossimaStanza = this.partita.getStanzaCorrente().getStanzaAdiacente(direzione);
		if (prossimaStanza == null) {
			this.io.mostraMessaggio("Direzione inesistente");
		} else {
			this.partita.setStanzaCorrente(prossimaStanza);
			int cfu = this.partita.getCfu();
			this.partita.setCfu(cfu-1);
		}
		this.io.mostraMessaggio(partita.getStanzaCorrente().getDescrizione());
	}

	private void prendi(String nomeAttrezzo) {
		if (nomeAttrezzo == null) {
			this.io.mostraMessaggio("Cosa vuoi prendere? Specifica un attrezzo.");
			return;
		}

		Stanza stanzaCorrente = this.partita.getStanzaCorrente();
		Attrezzo attrezzoDaPrendere = stanzaCorrente.getAttrezzo(nomeAttrezzo);

		if (attrezzoDaPrendere != null) {
			if (this.partita.getGiocatore().getBorsa().addAttrezzo(attrezzoDaPrendere)) {
				stanzaCorrente.removeAttrezzo(attrezzoDaPrendere);
				this.io.mostraMessaggio("Hai preso: " + nomeAttrezzo);
			} else {
				this.io.mostraMessaggio("La tua borsa è piena! Non puoi prendere " + nomeAttrezzo);
			}
		} else {
			this.io.mostraMessaggio("L'attrezzo '" + nomeAttrezzo + "' non è presente in questa stanza.");
		}
	}

	private void posa(String nomeAttrezzo) {
		if (nomeAttrezzo == null) {
			this.io.mostraMessaggio("Cosa vuoi posare? Specifica un attrezzo.");
			return;
		}

		Borsa borsaGiocatore = this.partita.getGiocatore().getBorsa();
		Attrezzo attrezzoDaPosare = borsaGiocatore.getAttrezzo(nomeAttrezzo);

		if (attrezzoDaPosare != null) {
			if (this.partita.getStanzaCorrente().addAttrezzo(attrezzoDaPosare)) {
				borsaGiocatore.removeAttrezzo(nomeAttrezzo);
				this.io.mostraMessaggio("Hai posato: " + nomeAttrezzo);
			} else {
				this.io.mostraMessaggio("Non c'è più spazio in questa stanza per posare " + nomeAttrezzo);
			}
		} else {
			this.io.mostraMessaggio("L'attrezzo '" + nomeAttrezzo + "' non è presente nella tua borsa.");
		}
	}

	private void fine() {
		this.io.mostraMessaggio("Grazie di aver giocato!");
	}

	public static void main(String[] argc) {
		
		IOConsole console = new IOConsole(); 
		DiaDia gioco = new DiaDia(console);  
		gioco.gioca();
	}
}