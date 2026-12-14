/**
 * @file AulaComparatorTest.java
 * @brief Il file contiene la classe che testa la classe ComparatoreAule.
 */
package it.unisa.diem.se.prenoteasygruppo1.model.aule;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * @brief Test della classe AulaComparator
 *
 *
 * @see AulaComparator
 * @see Aula
 */
public class AulaComparatorTest {
    
    private AulaComparator comparatore;
    private Aula base;

    private String CODICE = "PTE-04";
    private String NOME = "De Candia";
    private String EDIFICIO = "E";
    private int PIANO = 1;
    private int CAPIENZA = 100;
    
    /**
    * @brief Costruttore di default per la classe di test AulaComparatorTest.
    */
    public AulaComparatorTest() {
    }
    
    /**
    * @brief Inizializza il comparatore e l'istanza base di Aula prima di ogni test.
    */
    @BeforeEach
    public void setUp() {
        comparatore = new AulaComparator();
        base = new Aula(CODICE, NOME, EDIFICIO, PIANO, CAPIENZA);
    }
    
    /**
     * @test
     * @brief Metodo che testa il confronto di aule con tutti i campi uguali
     *
     * ID: TC-CMP-01
     * Test item: compare(Aula a1, Aula a2)
     * Input: comparatore.compare(base, base),
     *        comparatore.compare(base, new Aula(CODICE, NOME, EDIFICIO, PIANO, CAPIENZA))
     * Oracolo: 0 == comparatore.compare(base, base)
     *          0 == comparatore.compare(base, new Aula(CODICE, NOME, EDIFICIO, PIANO, CAPIENZA))
     */
    @Test
    public void testCompareAuleUguali() {
        assertEquals(0, comparatore.compare(base, base));
        assertEquals(0, comparatore.compare(base, new Aula(CODICE, NOME, EDIFICIO, PIANO, CAPIENZA)));
    }
    
    /**
     * @test
     * @brief Metodo che testa il confronto per edificio
     *
     * ID: TC-CMP-02
     * Test item: compare(Aula a1, Aula a2)
     * Input: altra = new Aula("A", "Aaa", "E2", 0, CAPIENZA),
     *        comparatore.compare(base, altra),
     *        comparatore.compare(altra, base)
     * Oracolo: comparatore.compare(base, altra) < 0
     *          comparatore.compare(altra, base) > 0
     */
    @Test
    public void testCompareEdificioDiverso() {
        Aula altra = new Aula("A", "Aaa", "E2", 0, CAPIENZA);

        assertTrue(comparatore.compare(base, altra) < 0);
        assertTrue(comparatore.compare(altra, base) > 0);
    }

    /**
     * @test
     * @brief Metodo che testa il confronto per piano a parità di edificio
     *
     * ID: TC-CMP-03.1
     * Test item: compare(Aula a1, Aula a2)
     * Input: piuAlta = new Aula("A", "Aaa", EDIFICIO, PIANO + 1, CAPIENZA),
     *        interrato = new Aula("Z", "Zzz", EDIFICIO, -1, CAPIENZA),
     *        comparatore.compare(base, piuAlta),
     *        comparatore.compare(piuAlta, base),
     *        comparatore.compare(interrato, base)
     * Oracolo: comparatore.compare(base, piuAlta) < 0
     *          comparatore.compare(piuAlta, base) > 0
     *          comparatore.compare(interrato, base) < 0
     */
    @Test
    public void testComparePianoDiverso() {
        Aula piuAlta = new Aula("A", "Aaa", EDIFICIO, PIANO + 1, CAPIENZA);
        Aula interrato = new Aula("Z", "Zzz", EDIFICIO, -1, CAPIENZA);

        assertTrue(comparatore.compare(base, piuAlta) < 0);
        assertTrue(comparatore.compare(piuAlta, base) > 0);
        assertTrue(comparatore.compare(interrato, base) < 0);
    }
    
    /**
     * @test
     * @brief Metodo che testa il confronto numerico dei piani
     *
     * ID: TC-CMP-03.2
     * Test item: compare(Aula a1, Aula a2)
     * Input: piano2 = new Aula(CODICE, NOME, EDIFICIO, 2, CAPIENZA),
     *        piano10 = new Aula(CODICE, NOME, EDIFICIO, 10, CAPIENZA),
     *        comparatore.compare(piano2, piano10),
     *        comparatore.compare(piano10, piano2)
     * Oracolo: comparatore.compare(piano2, piano10) < 0
     *          comparatore.compare(piano10, piano2) > 0
     */
    @Test
    public void testComparePianoNumerico() {
        Aula piano2 = new Aula(CODICE, NOME, EDIFICIO, 2, CAPIENZA);
        Aula piano10 = new Aula(CODICE, NOME, EDIFICIO, 10, CAPIENZA);

        assertTrue(comparatore.compare(piano2, piano10) < 0);
        assertTrue(comparatore.compare(piano10, piano2) > 0);
    }
    
    /**
     * @test
     * @brief Metodo che testa il confronto per nome a parità di edificio e piano
     *
     * ID: TC-CMP-04
     * Test item: compare(Aula a1, Aula a2)
     * Input: altra = new Aula("A", "Zeta", EDIFICIO, PIANO, CAPIENZA),
     *        comparatore.compare(base, altra),
     *        comparatore.compare(altra, base)
     * Oracolo: comparatore.compare(base, altra) < 0
     *          comparatore.compare(altra, base) > 0
     */
    @Test
    public void testCompareNomeDiverso() {
        Aula altra = new Aula("A", "Zeta", EDIFICIO, PIANO, CAPIENZA);

        assertTrue(comparatore.compare(base, altra) < 0);
        assertTrue(comparatore.compare(altra, base) > 0);
    }
    
    
    /**
     * @test
     * @brief Metodo che testa che la capienza non influisca sul confronto
     *
     * ID: TC-CMP-05.2
     * Test item: compare(Aula a1, Aula a2)
     * Input: altra = new Aula(CODICE, NOME, EDIFICIO, PIANO, CAPIENZA + 500),
     *        comparatore.compare(base, altra)
     * Oracolo: comparatore.compare(base, altra) < 0
     *          comparatore.compare(altra, base) > 0
     */
    @Test
    public void testCompareCapienzaIgnorata() {
        Aula altra = new Aula(CODICE, NOME, EDIFICIO, PIANO, CAPIENZA + 500);

        assertTrue(comparatore.compare(base, altra) < 0);
        assertTrue(comparatore.compare(altra, base) > 0);
    }
    
    /**
     * @test
     * @brief Metodo che testa il confronto per codice a parità degli altri campi
     *
     * ID: TC-CMP-06
     * Test item: compare(Aula a1, Aula a2)
     * Input: altra = new Aula("C", NOME, EDIFICIO, PIANO, CAPIENZA),
     *        comparatore.compare(base, altra),
     *        comparatore.compare(altra, base)
     * Oracolo: comparatore.compare(base, altra) > 0
     *          comparatore.compare(altra, base) < 0
     */
    @Test
    public void testCompareCodiceDiverso() {
        Aula altra = new Aula("C", NOME, EDIFICIO, PIANO, CAPIENZA);

        assertTrue(comparatore.compare(base, altra) > 0);
        assertTrue(comparatore.compare(altra, base) < 0);
    }
    
    
    
}
