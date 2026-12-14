/**
 * @file PianoTest.java
 * @brief Il file contiene la classe che testa la classe Piano.
 */
package it.unisa.diem.se.prenoteasygruppo1.model.aule;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * @brief Test della classe Piano
 *
 * @see NodoAlberoAule
 * @see Piano
 * @see Edificio
 * @see Aula
 */
public class PianoTest {

    private Piano PIANO;
    private int NUMERO;
    private Aula AULA1;
    private Aula AULA2;
    private Aula AULA3;

    /**
    * @brief Costruttore di default per la classe di test PianoTest.
    */
    public PianoTest() {
    }

    /**
    * @brief Inizializza l'istanza di Piano prima di ogni test.
    */
    @BeforeEach
    public void setUp() {
        NUMERO = 1;
        PIANO = new Piano(NUMERO);
        AULA1 = new Aula("CODICE1", "NOME1", "EDIFICIO1", 1, 101);
        AULA2 = new Aula("CODICE2", "NOME2", "EDIFICIO2", 1, 102);
        AULA3 = new Aula("CODICE3", "NOME3", "EDIFICIO3", 1, 104);

        PIANO.addAula(AULA1);
        PIANO.addAula(AULA2);
        PIANO.addAula(AULA3);
    }

    /**
    * @brief Ripulisce il riferimento all'istanza di Piano al termine di ogni test.
    */
    @AfterEach
    public void tearDown() {
        NUMERO = 0;
        PIANO = null;
        AULA1 = null;
        AULA2 = null;
        AULA3 = null;
    }

    /**
     * @test
     * @brief Metodo che testa il costruttore e i getter
     *
     * ID: TC-PIA-01
     * Test item: Piano(int numero),
     *            getNumero(),
     *            getAule(),
     *            getEtichetta(),
     *            getFigli().
     * Input:   NUMERO = 1,
     *          PIANO = new Piano(NUMERO),
     *          AULA1 = new Aula("CODICE1", "NOME1", "EDIFICIO1", 1, 101),
     *          AULA2 = new Aula("CODICE2", "NOME2", "EDIFICIO2", 1, 102),
     *          AULA3 = new Aula("CODICE3", "NOME3", "EDIFICIO3", 1, 104),
     *          PIANO.addAula(AULA1),
     *          PIANO.addAula(AULA2),
     *          PIANO.addAula(AULA3),
     *          PIANO.getNumero(),
     *          PIANO.getAule(),
     *          PIANO.getEtichetta(),
     *          PIANO.getFigli().
     * Oracolo: NUMERO == PIANO.getNumero(),
     *          true == PIANO.getAule().contains(AULA1),
     *          true == PIANO.getAule().contains(AULA2),
     *          true == PIANO.getAule().contains(AULA3),
     *          3 == PIANO.getAule().size(),
     *          ("Piano " + NUMERO).equals(PIANO.getEtichetta()),
     *          true == PIANO.getFigli().contains(AULA1),
     *          true == PIANO.getFigli().contains(AULA2),
     *          true == PIANO.getFigli().contains(AULA3),
     *          3 == PIANO.getFigli().size().
     */
    @Test
    void testCostruttoreEGetter() {
        assertEquals(NUMERO, PIANO.getNumero());

        assertTrue(PIANO.getAule().contains(AULA1));
        assertTrue(PIANO.getAule().contains(AULA2));
        assertTrue(PIANO.getAule().contains(AULA3));
        assertEquals(3, PIANO.getAule().size());

        assertEquals("Piano " + NUMERO, PIANO.getEtichetta());

        assertTrue(PIANO.getFigli().contains(AULA1));
        assertTrue(PIANO.getFigli().contains(AULA2));
        assertTrue(PIANO.getFigli().contains(AULA3));
        assertEquals(3, PIANO.getFigli().size());
    }

    /**
     * @test
     * @brief Metodo che testa addAula(Aula)
     *
     * ID: TC-PIA-02
     * Test item: PIANO.addAula(aula4).
     * Input:   NUMERO = 1,
     *          PIANO = new Piano(NUMERO),
     *          AULA1 = new Aula("CODICE1", "NOME1", "EDIFICIO1", 1, 101),
     *          AULA2 = new Aula("CODICE2", "NOME2", "EDIFICIO2", 1, 102),
     *          AULA3 = new Aula("CODICE3", "NOME3", "EDIFICIO3", 1, 104),
     *          PIANO.addAula(AULA1),
     *          PIANO.addAula(AULA2),
     *          PIANO.addAula(AULA3),
     *        new Aula("CODICE4", "NOME4", "EDIFICIO4", 1, 105),
     *        PIANO.addAula(aula4).
     * Oracolo: true == PIANO.addAula(aula4),
     *          true == PIANO.getAule().contains(aula4),
     *          4 == PIANO.getAule().size().
     */
    @Test
    public void testAddAula() {
        Aula aula4 = new Aula("CODICE4", "NOME4", "EDIFICIO4", 1, 105);
        assertTrue(PIANO.addAula(aula4));
        assertTrue(PIANO.getAule().contains(aula4));
        assertEquals(4, PIANO.getAule().size());
    }

    /**
     * @test
     * @brief Metodo che testa removeAula(Aula)
     *
     * ID: TC-PIA-03
     * Test item: PIANO.removeAula(AULA2).
     * Input:   NUMERO = 1,
     *          PIANO = new Piano(NUMERO),
     *          AULA1 = new Aula("CODICE1", "NOME1", "EDIFICIO1", 1, 101),
     *          AULA2 = new Aula("CODICE2", "NOME2", "EDIFICIO2", 1, 102),
     *          AULA3 = new Aula("CODICE3", "NOME3", "EDIFICIO3", 1, 104),
     *          PIANO.addAula(AULA1),
     *          PIANO.addAula(AULA2),
     *          PIANO.addAula(AULA3),
     *          PIANO.removeAula(AULA2),
     *          PIANO.removeAula(AULA2),
     *          PIANO.removeAula(AULA3),
     *          PIANO.removeAula(AULA1).
     * Oracolo: true == PIANO.removeAula(AULA2),
     *          false == PIANO.getAule().contains(AULA2),
     *          true == PIANO.getAule().contains(AULA1),
     *          true == PIANO.getAule().contains(AULA3),
     *          2 == PIANO.getAule().size(),
     *          
     *          false == PIANO.removeAula(AULA2),
     *          
     *          true == PIANO.removeAula(AULA3),
     *          false == PIANO.getAule().contains(AULA3),
     *          true == PIANO.getAule().contains(AULA1),
     *          1 == PIANO.getAule().size(),
     * 
     *          true == PIANO.removeAula(AULA1),
     *          false == PIANO.getAule().contains(AULA1),
     *          ture == PIANO.getAule().isEmpty().
     */
    @Test
    public void testRemoveAula() {
        assertTrue(PIANO.removeAula(AULA2));
        assertFalse(PIANO.getAule().contains(AULA2));
        assertTrue(PIANO.getAule().contains(AULA1));
        assertTrue(PIANO.getAule().contains(AULA3));
        assertEquals(2, PIANO.getAule().size());

        assertFalse(PIANO.removeAula(AULA2));

        assertTrue(PIANO.removeAula(AULA3));
        assertTrue(PIANO.getAule().contains(AULA1));
        assertFalse(PIANO.getAule().contains(AULA3));
        assertEquals(1, PIANO.getAule().size());

        assertTrue(PIANO.removeAula(AULA1));
        assertFalse(PIANO.getAule().contains(AULA1));
        assertTrue(PIANO.getAule().isEmpty());
    }

    /**
     * @test
     * @brief Metodo che testa toString()
     *
     * ID: TC-PIA-04
     * Test item: PIANO.toString().
     * Input:   NUMERO = 1,
     *          PIANO = new Piano(NUMERO),
     *          AULA1 = new Aula("CODICE1", "NOME1", "EDIFICIO1", 1, 101),
     *          AULA2 = new Aula("CODICE2", "NOME2", "EDIFICIO2", 1, 102),
     *          AULA3 = new Aula("CODICE3", "NOME3", "EDIFICIO3", 1, 104),
     *          PIANO.addAula(AULA1),
     *          PIANO.addAula(AULA2),
     *          PIANO.addAula(AULA3),
     *          PIANO.toString().
     * Oracolo: "Piano " + NUMERO == PIANO.toString()
     */
    @Test
    public void testToString(){
        assertEquals("Piano " + NUMERO, PIANO.toString());
    }

    /**
     * @test
     * @brief Metodo che testa equals()
     *
     * ID: TC-PIA-05
     * Test item: PIANO.equals().
     * Input:   NUMERO = 1,
     *          PIANO = new Piano(NUMERO),
     *          AULA1 = new Aula("CODICE1", "NOME1", "EDIFICIO1", 1, 101),
     *          AULA2 = new Aula("CODICE2", "NOME2", "EDIFICIO2", 1, 102),
     *          AULA3 = new Aula("CODICE3", "NOME3", "EDIFICIO3", 1, 104),
     *          PIANO.equals(PIANO),
     *          PIANO.equals(new Piano(-130948023)),
     *          PIANO.equals(null)),
     *          PIANO.equals(PIANO.getNumero()).
     *          
     * Oracolo: true == PIANO.equals(PIANO),
     *          false == PIANO.equals(new Piano(-130948023)),
     *          false == PIANO.equals(null),
     *          false == PIANO.equals(PIANO.getNumero()).
     */
    @Test
    public void testEquals(){
        assertTrue(PIANO.equals(PIANO));
        assertFalse(PIANO.equals(new Piano(-130948023)));
        assertFalse(PIANO.equals(null));
        assertFalse(PIANO.equals(PIANO.getNumero()));
    }

    /**
     * @test
     * @brief Metodo che testa equals()
     *
     * ID: TC-PIA-05
     * Test item: PIANO.hashCode().
     * Input:   NUMERO = 1,
     *          PIANO = new Piano(NUMERO),
     *          AULA1 = new Aula("CODICE1", "NOME1", "EDIFICIO1", 1, 101),
     *          AULA2 = new Aula("CODICE2", "NOME2", "EDIFICIO2", 1, 102),
     *          AULA3 = new Aula("CODICE3", "NOME3", "EDIFICIO3", 1, 104),
     *          PIANO.hashCode(),
     *          new Piano(NUMERO).hashCode(),
     *          Integer.hashCode(NUMERO),
     *          new Piano(NUMERO + 1).hashCode().
     *          
     * Oracolo: PIANO.hashCode() == PIANO.hashCode(),
     *          PIANO.hashCode() == new Piano(NUMERO).hashCode(),
     *          assertEquals(PIANO.hashCode() == Integer.hashCode(NUMERO),
     *          assertNotEquals(PIANO.hashCode() != new Piano(NUMERO + 1).hashCode().
     */
    @Test
    public void testHashCode(){
        assertEquals(PIANO.hashCode(), PIANO.hashCode());
        assertEquals(PIANO.hashCode(), new Piano(NUMERO).hashCode());
        assertEquals(PIANO.hashCode(), Integer.hashCode(NUMERO));
        assertNotEquals(PIANO.hashCode(), new Piano(NUMERO + 1).hashCode());
    }
}