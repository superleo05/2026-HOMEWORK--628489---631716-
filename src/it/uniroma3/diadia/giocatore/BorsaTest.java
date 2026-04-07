package it.uniroma3.diadia.giocatore;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import it.uniroma3.diadia.attrezzi.Attrezzo;

public class BorsaTest {

    private Borsa borsaVuota;
    private Attrezzo piombo;
    private Attrezzo piuma;

    public BorsaTest() {
        this.borsaVuota = new Borsa();
        this.piombo = new Attrezzo("piombo", 10);
        this.piuma = new Attrezzo("piuma", 1);
    }

    @Test
    public void testAddAttrezzo_Base() {
        assertTrue(this.borsaVuota.addAttrezzo(piuma));
    }

    @Test
    public void testAddAttrezzo_TroppoPesante() {
        Attrezzo incudine = new Attrezzo("incudine", 20);
        assertFalse(this.borsaVuota.addAttrezzo(incudine));
    }

    @Test
    public void testAddAttrezzo_BorsaPiena() {
        this.borsaVuota.addAttrezzo(piombo);
        assertFalse(this.borsaVuota.addAttrezzo(piuma));
    }

    @Test
    public void testGetAttrezzo_Presente() {
        this.borsaVuota.addAttrezzo(piuma);
        assertEquals(piuma, this.borsaVuota.getAttrezzo("piuma"));
    }

    @Test
    public void testGetAttrezzo_Assente() {
        assertNull(this.borsaVuota.getAttrezzo("piuma"));
    }

    @Test
    public void testGetAttrezzo_Vuoto() {
        assertNull(this.borsaVuota.getAttrezzo("piombo"));
    }

    @Test
    public void testRemoveAttrezzo_Presente() {
        this.borsaVuota.addAttrezzo(piuma);
        assertEquals(piuma, this.borsaVuota.removeAttrezzo("piuma"));
    }

    @Test
    public void testRemoveAttrezzo_Assente() {
        assertNull(this.borsaVuota.removeAttrezzo("piuma"));
    }

    @Test
    public void testRemoveAttrezzo_SvuotaBorsa() {
        this.borsaVuota.addAttrezzo(piuma);
        this.borsaVuota.removeAttrezzo("piuma");
        assertTrue(this.borsaVuota.isEmpty());
    }
}