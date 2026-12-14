/**
 * @file EdificioTest.java
 * @brief Il file contiene la classe che testa la classe Edificio.
 */
package it.unisa.diem.se.prenoteasygruppo1.model.aule;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * @brief Test della classe Edificio
 *
 * @see NodoAlberoAule
 * @see Piano
 * @see Edificio
 * @see Aula
 */
public class EdificioTest {

    private Edificio edificio;
    private String NOME;
    private Aula aula1Piano1;
    private Aula aula2Piano1;
    private Aula aula1Piano2;

    /**
    * @brief Costruttore di default per la classe di test EdificioTest.
    */
    public EdificioTest() {
    }

    /**
    * @brief Inizializza l'istanza di Edificio prima di ogni test.
    */
    @BeforeEach
    public void setUp() {
        NOME = "F2";
        edificio = new Edificio(NOME);
        aula1Piano1 = new Aula("CODICE1", "NOME1", NOME, 1, 100);
        aula2Piano1 = new Aula("CODICE2", "NOME2", NOME, 1, 120);
        aula1Piano2 = new Aula("CODICE3", "NOME3", NOME, 2, 80);
    }

    /**
    * @brief Ripulisce il riferimento all'istanza di Edificio al termine di ogni test.
    */
    @AfterEach
    public void tearDown() {
        edificio = null;
        aula1Piano1 = null;
        aula2Piano1 = null;
        aula1Piano2 = null;
    }

    /**
     * @test
     * @brief Metodo che testa il costruttore e i getter su un edificio vuoto
     *
     * ID: TC-EDI-01
     * Test item: Edificio(String nome),
     *            getNome(),
     *            getPiani(),
     *            getPiano(int numero),
     *            getAule(),
     *            getEtichetta(),
     *            getFigli().
     * Input: new Edificio(NOME),
     *        edificio.getNome(),
     *        edificio.getPiani(),
     *        edificio.getPiano(1),
     *        edificio.getAule(),
     *        edificio.getEtichetta(),
     *        edificio.getFigli().
     * Oracolo: NOME.equals(edificio.getNome()),
     *          true == edificio.getPiani().isEmpty(),
     *          null == edificio.getPiano(1),
     *          true == edificio.getAule().isEmpty(),
     *          ("Edificio " + NOME).equals(edificio.getEtichetta()),
     *          true == edificio.getFigli().isEmpty().
     */
    @Test
    public void testCostruttoreEStatoIniziale() {
        assertEquals(NOME, edificio.getNome());
        assertTrue(edificio.getPiani().isEmpty());
        assertNull(edificio.getPiano(1));
        assertTrue(edificio.getAule().isEmpty());
        assertEquals("Edificio " + NOME, edificio.getEtichetta());
        assertTrue(edificio.getFigli().isEmpty());
    }

    /**
     * @test
     * @brief Metodo che testa addAula(Aula) su piani uguali e differenti
     *
     * ID: TC-EDI-02
     * Test item: edificio.addAula(Aula),
     *            getPiani(),
     *            getPiano(int),
     *            getAule(),
     *            getFigli().
     * Input: aula1Piano1, aula2Piano1, aula1Piano2.
     * Oracolo: true == edificio.addAula(aula1Piano1),
     *          true == edificio.addAula(aula2Piano1),
     *          true == edificio.addAula(aula1Piano2),
     *          2 == edificio.getPiani().size(),
     *          3 == edificio.getAule().size(),
     *          true == edificio.getAule().contains(aula1Piano1),
     *          true == edificio.getAule().contains(aula2Piano1),
     *          true == edificio.getAule().contains(aula1Piano2),
     *          true == edificio.getPiano(1).getAule().contains(aula1Piano1),
     *          true == edificio.getPiano(1).getAule().contains(aula2Piano1),
     *          2 == edificio.getPiano(1).getAule().size(),
     *          true == edificio.getPiano(2).getAule().contains(aula1Piano2),
     *          1 == edificio.getPiano(2).getAule().size(),
     *          2 == edificio.getFigli().size().
     */
    @Test
    public void testAddAula() {
        assertTrue(edificio.addAula(aula1Piano1));
        assertTrue(edificio.addAula(aula2Piano1));
        assertTrue(edificio.addAula(aula1Piano2));

        assertEquals(2, edificio.getPiani().size());
        assertEquals(3, edificio.getAule().size());
        assertTrue(edificio.getAule().contains(aula1Piano1));
        assertTrue(edificio.getAule().contains(aula2Piano1));
        assertTrue(edificio.getAule().contains(aula1Piano2));

        assertNotNull(edificio.getPiano(1));
        assertTrue(edificio.getPiano(1).getAule().contains(aula1Piano1));
        assertTrue(edificio.getPiano(1).getAule().contains(aula2Piano1));
        assertEquals(2, edificio.getPiano(1).getAule().size());

        assertNotNull(edificio.getPiano(2));
        assertTrue(edificio.getPiano(2).getAule().contains(aula1Piano2));
        assertEquals(1, edificio.getPiano(2).getAule().size());

        assertEquals(2, edificio.getFigli().size());
    }

    /**
     * @test
     * @brief Metodo che testa removeAula(Aula) e la rimozione di piani vuoti
     *
     * ID: TC-EDI-03
     * Test item: edificio.removeAula(Aula),
     *            getPiano(int),
     *            getPiani(),
     *            getAule().
     * Input: aula1Piano1, aula2Piano1, aula1Piano2.
     * Oracolo: false == edificio.removeAula(aula1Piano1),
     *          true == edificio.addAula(aula1Piano1),
     *          true == edificio.addAula(aula2Piano1),
     *          true == edificio.addAula(aula1Piano2),
     *          true == edificio.removeAula(aula1Piano1),
     *          false == edificio.getAule().contains(aula1Piano1),
     *          true == edificio.getAule().contains(aula2Piano1),
     *          true == edificio.getAule().contains(aula1Piano2),
     *          2 == edificio.getPiani().size(),
     *          2 == edificio.getAule().size(),
     *          true == edificio.removeAula(aula2Piano1),
     *          null == edificio.getPiano(1),
     *          false == edificio.getAule().contains(aula2Piano1),
     *          true == edificio.getAule().contains(aula1Piano2),
     *          1 == edificio.getPiani().size(),
     *          1 == edificio.getAule().size().
     */
    @Test
    public void testRemoveAula() {
        assertFalse(edificio.removeAula(aula1Piano1));

        assertTrue(edificio.addAula(aula1Piano1));
        assertTrue(edificio.addAula(aula2Piano1));
        assertTrue(edificio.addAula(aula1Piano2));

        assertTrue(edificio.removeAula(aula1Piano1));
        assertFalse(edificio.getAule().contains(aula1Piano1));
        assertTrue(edificio.getAule().contains(aula2Piano1));
        assertTrue(edificio.getAule().contains(aula1Piano2));
        assertEquals(2, edificio.getPiani().size());
        assertEquals(2, edificio.getAule().size());
        assertNotNull(edificio.getPiano(1));

        assertTrue(edificio.removeAula(aula2Piano1));
        assertNull(edificio.getPiano(1));
        assertFalse(edificio.getAule().contains(aula2Piano1));
        assertTrue(edificio.getAule().contains(aula1Piano2));
        assertEquals(1, edificio.getPiani().size());
        assertEquals(1, edificio.getAule().size());
    }

    /**
     * @test
     * @brief Metodo che testa getEtichetta()
     *
     * ID: TC-EDI-04
     * Test item: edificio.getEtichetta().
     * Input: edificio.getEtichetta().
     * Oracolo: ("Edificio " + NOME).equals(edificio.getEtichetta()).
     */
    @Test
    public void testGetEtichetta() {
        assertEquals("Edificio " + NOME, edificio.getEtichetta());
    }

    /**
     * @test
     * @brief Metodo che testa toString()
     *
     * ID: TC-EDI-04
     * Test item: edificio.toString().
     * Input: edificio.toString().
     * Oracolo: ("Edificio " + NOME).equals(edificio.toString()).
     */
    @Test
    public void testToString() {
        assertEquals("Edificio " + NOME, edificio.toString());
    }
}