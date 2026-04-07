package it.uniroma3.diadia.giocatore;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class GiocatoreTest {

    private Giocatore giocatore;

    public GiocatoreTest() {
        this.giocatore = new Giocatore();
    }

    @Test
    public void testCfuIniziali() {
        assertEquals(20, this.giocatore.getCfu());
    }

    @Test
    public void testSetCfu() {
        this.giocatore.setCfu(10);
        assertEquals(10, this.giocatore.getCfu());
    }

    @Test
    public void testSetCfuZero() {
        this.giocatore.setCfu(0);
        assertEquals(0, this.giocatore.getCfu());
    }

    @Test
    public void testBorsaInizialeNonVuota() {
        assertNotNull(this.giocatore.getBorsa());
    }
}