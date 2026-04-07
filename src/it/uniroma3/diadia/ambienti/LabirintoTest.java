package it.uniroma3.diadia.ambienti;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class LabirintoTest {

    private Labirinto labirinto;

    public LabirintoTest() {
        this.labirinto = new Labirinto();
    }

    @Test
    public void testGetStanzaInizialeNotNull() {
        assertNotNull(this.labirinto.getStanzaIniziale());
    }

    @Test
    public void testGetStanzaInizialeNome() {
        assertEquals("Atrio", this.labirinto.getStanzaIniziale().getNome());
    }

    @Test
    public void testGetStanzaVincenteNotNull() {
        assertNotNull(this.labirinto.getStanzaVincente());
    }

    @Test
    public void testGetStanzaVincenteNome() {
        assertEquals("Biblioteca", this.labirinto.getStanzaVincente().getNome());
    }
}