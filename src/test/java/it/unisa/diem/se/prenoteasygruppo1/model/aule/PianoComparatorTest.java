/**
 * @file PianoComparatorTest.java
 * @brief Il file contiene la classe che testa la classe PianoComparator.
 */
package it.unisa.diem.se.prenoteasygruppo1.model.aule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * @brief Test della classe PianoComparator.
 *
 * @see PianoComparator
 * @see Piano
 */

public class PianoComparatorTest {

    private PianoComparator comparatore;
    private Piano base;

    private final int NUMERO = 1;
    
    /**
    * @brief Inizializza il comparatore e l'istanza base di Piano prima di ogni test.
    */
    @BeforeEach
    public void setUp(){
        comparatore = new PianoComparator();
        base = new Piano(NUMERO);
    }

    /**
    * @brief Ripulisce i riferimenti al comparatore e all'istanza di Piano dopo ogni test.
    */
    @AfterEach
    public void tearDown(){
        comparatore = null;
        base = null;
    }

    /**
     * 
     * @test
     * @brief Test del metodo compare di PianoComparator
     *
     * ID: TC-PCT-01
     * Test item: compare(Piano, Piano)
     * Input:   comparatore = new PianoComparator(),
     *          base = new Piano(1),
     *          comparatore.compare(base, base),
     *          comparatore.compare(base, new Piano(NUMERO)),
     *          comparatore.compare(base, new Piano(1000)),
     *          comparatore.compare(new Piano(1000), base).
     * Oracolo:
     *          0 == comparatore.compare(base, base)),
     *          0 == comparatore.compare(base, new Piano(NUMERO)),
     *          1 == comparatore.compare(base, new Piano(1000)),
     *          -1 == comparatore.compare(new Piano(1000), base).
     */
    @Test
    public void compareTest(){
        assertEquals(0, comparatore.compare(base, base));
        assertEquals(0, comparatore.compare(base, new Piano(NUMERO)));
        assertEquals(-1, comparatore.compare(base, new Piano(1000)));
        assertEquals(1, comparatore.compare(new Piano(1000), base));
    }
}