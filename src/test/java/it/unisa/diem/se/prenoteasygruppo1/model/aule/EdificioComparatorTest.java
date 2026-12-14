/**
 * @file EdificioComparatorTest.java
 * @brief Il file contiene la classe che testa la classe EdificioComparator.
 */
package it.unisa.diem.se.prenoteasygruppo1.model.aule;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * @brief Test della classe EdificioComparator.
 *
 * @see EdificioComparator
 * @see Edificio
 */
public class EdificioComparatorTest {

    private EdificioComparator comparatore;
    private Edificio base;

    private final String NOME = "E1";
    
    /**
    * @brief Inizializza il comparatore e l'istanza base di Edificio prima di ogni test.
    */
    @BeforeEach
    public void setUp(){
        comparatore = new EdificioComparator();
        base = new Edificio(NOME);
    }

    /**
    * @brief Ripulisce i riferimenti al comparatore e all'istanza di Edificio dopo ogni test.
    */
    @AfterEach
    public void tearDown(){
        comparatore = null;
        base = null;
    }

    /**
     * @test
     * @brief Test del metodo compare di EdificioComparator
     *
     * ID: TC-ECO-01
     * Test item: compare(Edificio, Edificio)
     * Input:   comparatore = new EdificioComparator(),
     *          base = new Edificio(NOME),
     *          comparatore.compare(base, base),
     *          comparatore.compare(base, new Edificio(NOME)),
     *          comparatore.compare(base, new Edificio("Successivo")),
     *          comparatore.compare(new Edificio("Successivo"), base),
     *          comparatore.compare(base, new Edificio("E2")),
     *          comparatore.compare(new Edificio("E2"), base).
     * Oracolo:
     *          0 == comparatore.compare(base, base),
     *          0 == comparatore.compare(base, new Edificio(NOME)),
     *          true == comparatore.compare(base, new Edificio("Successivo"))<0,
     *          true == comparatore.compare(new Edificio("Successivo"), base)>0,
     *          true == comparatore.compare(base, new Edificio("E2"))<0,
     *          true == comparatore.compare(new Edificio("E2"), base)>0.
     */
    @Test
    public void compareTest(){
        assertEquals(0, comparatore.compare(base, base));
        assertEquals(0, comparatore.compare(base, new Edificio(NOME)));
        assertTrue(comparatore.compare(base, new Edificio("Successivo"))<0);
        assertTrue(comparatore.compare(new Edificio("Successivo"), base)>0);
        assertTrue(comparatore.compare(base, new Edificio("E2"))<0);
        assertTrue(comparatore.compare(new Edificio("E2"), base)>0);
    }
}