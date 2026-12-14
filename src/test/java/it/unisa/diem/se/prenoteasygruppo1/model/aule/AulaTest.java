/**
 * @file AulaTest.java
 * @brief Il file contiene la classe che testa che testa la classe Aula.
 */
package it.unisa.diem.se.prenoteasygruppo1.model.aule;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import it.unisa.diem.se.prenoteasygruppo1.model.persistenza.Scrivibile;

import static org.junit.jupiter.api.Assertions.*;

/**
 * @brief Test della classe Aula
 * 
 * @see Aula
 * @see Scrivibile
 * @see NodoAlberoAule
 * 
 */

public class AulaTest {
    
    private Aula aula;
    private String CODICE = "AB12345CD";
    private String NOME = "De Candia";
    private String EDIFICIO = "E1";
    private int PIANO = 0;
    private int CAPIENZA = 100;

    /**
    * @brief Costruttore di default per la classe di test AulaTest.
    */
    public AulaTest() {
    }
    
    /**
    * @brief Inizializza l'istanza di Aula prima di ogni test.
    */
    @BeforeEach
    public void setUp() {
        aula = new Aula(CODICE, NOME, EDIFICIO, PIANO, CAPIENZA);
    }
    
    /**
    * @brief Ripulisce il riferimento all'istanza di Aula al termine di ogni test.
    */
    @AfterEach
    public void tearDown() {
        aula = null;
    }

    /**
     * @test
     * @brief Metodo che testa il costruttore con parametro capienza non valid
     * 
     * ID: TC-AUL-01.1
     * Test item: Aula(String , String nome, String edificio,int piano, int capienza),
     * Input: new Aula(CODICE, NOME, EDIFICIO, PIANO, -1)
     * Oracolo: viene lanciata una IllegalArgumentException
     */

    @Test
    public void testCostruttoreCapienzaNegativa(){
        assertThrows(IllegalArgumentException.class, () -> new Aula(CODICE, NOME, EDIFICIO, PIANO, -1));
    }

    /**
     * @test
     * @brief Metodo che testa il costruttore e i getter
     * 
     * ID: TC-AUL-01.2
     * Test item: Aula(String , String nome, String edificio,int piano, int capienza),
     *            getCodice(), getNome(), getEdificio(), getPiano(), getCapienza().
     * Input: new Aula(CODICE, NOME, EDIFICIO, PIANO, CAPIENZA),
     *        aula.getCodice()),
     *        aula.getNome()),
     *        aula.getEdificio()),
     *        aula.getPiano()),
     *        aula.getCapienza()).
     * Oracolo: CODICE == aula.getCodice()),
                NOME == aula.getNome()),
                EDIFICIO == aula.getEdificio()),
                PIANO == aula.getPiano()),
                CAPIENZA == aula.getCapienza()).
     * 
     */
    @Test
    void testCostruttoreEGetter() {
        assertEquals(CODICE, aula.getCodice());
        assertEquals(NOME, aula.getNome());
        assertEquals(EDIFICIO, aula.getEdificio());
        assertEquals(PIANO, aula.getPiano());
        assertEquals(CAPIENZA, aula.getCapienza());
    }

    /**
     * @test
     * @brief Metodo che testa il costruttore, i setter e i getter
     * 
     * ID: TC-AUL-02.1
     * Test item: Aula(String , String nome, String edificio,int piano, int capienza),
     *            setNome(String), setEdificio(String), setPiano(int), setCapienza(int),
     *            getCodice(), getNome(), getEdificio(), getPiano(), getCapienza().
     * Input: new Aula(CODICE, NOME, EDIFICIO, PIANO, CAPIENZA), 
     *        setNome("Nuovo Nome"), 
     *        getNome(),
     *        setEdificio("Nuovo Edificio"), 
     *        getEdificio(),
     *        setPiano("-1"),   
     *        getPiano(), 
     *        setCapienza("10000").
     *        getCapienza().
     * Oracolo: "Nuovo Nome" == aula.getNome(),
     *          "Nuovo Edificio" == aula.getEdificio(),
     *          -1, aula.getPiano(),
     *          10000, aula.getCapienza()
     */
    @Test
    public void testCostruttoreSetterEGetter() {

        aula.setNome("Nuovo Nome");
        assertEquals("Nuovo Nome", aula.getNome());

        aula.setEdificio("Nuovo Edificio");
        assertEquals("Nuovo Edificio", aula.getEdificio());

        aula.setPiano(-1);
        assertEquals(-1, aula.getPiano());

        aula.setCapienza(10000);
        assertEquals(10000, aula.getCapienza());
    }

    /**
     * @test
     * @brief Metodo che testa il setter di capienza con parametro capienza non valid
     * 
     * ID: TC-AUL-02.2
     * Test item: aula.setCapienza(-1).
     * Input:   new Aula(CODICE, NOME, EDIFICIO, PIANO, CAPIENZA), 
     *          aula.setCapienza(-1).
     * Oracolo: viene lanciata una IllegalArgumentException.
     * 
     */
    @Test
    public void testSetterCapienzaNegativa(){
        assertThrows(IllegalArgumentException.class, () -> aula.setCapienza(-1));
    }

    /**
     * @test
     * @brief Metodo che testa getIntestazione()
     * 
     * ID: TC-AUL-03.1
     * Test item: aula.getIntestazione().
     * Input:   new Aula(CODICE, NOME, EDIFICIO, PIANO, CAPIENZA), 
     *          aula.getIntestazione().
     * Oracolo: "CODICE;NOME;EDIFICIO;PIANO;CAPIENZA" == aula.getIntestazione()
     */
    @Test
    public void testGetIntestazione() {
        assertEquals("CODICE;NOME;EDIFICIO;PIANO;CAPIENZA", aula.getIntestazione());
    }

    
    /**
     * @test
     * @brief Metodo che testa toRow()
     * 
     * ID: TC-AUL-03.2
     * Test item: aula.toRow()
     * Input:   new Aula(CODICE, NOME, EDIFICIO, PIANO, CAPIENZA), 
     *          aula.toRow()
     * Oracolo: CODICE+";"+NOME+";"+EDIFICIO+";"+PIANO+";"+CAPIENZA == aula.toRow()
     */
    @Test
    public void testToRow() {
        assertEquals(CODICE+";"+NOME+";"+EDIFICIO+";"+PIANO+";"+CAPIENZA, aula.toRow());
    }

    /**
     * @test
     * @brief Metodo che testa getEtichetta().
     * 
     * ID: TC-AUL-04
     * Test item: getEtichetta()
     * Input:   new Aula(CODICE, NOME, EDIFICIO, PIANO, CAPIENZA), 
     *          getEtichetta()
     * Oracolo: NOME+" - "+CODICE == aula.getEtichetta()
     */
    @Test
    public void testGetEtichetta() {
        assertEquals(NOME+" - "+CODICE, aula.getEtichetta());
    }

    /**
     * @test
     * @brief Metodo che testa getFigli().
     * 
     * ID: TC-AUL-05
     * Test item:   new Aula(CODICE, NOME, EDIFICIO, PIANO, CAPIENZA), 
     *              getFigli().
     * Input: getFigli().
     * Oracolo: aula.getFigli().isEmpty() == true.
     */
    @Test
    public void testGetFigli() {
        assertTrue(aula.getFigli().isEmpty());
    }

    /**
     * @test
     * @brief Metodo che testa equals().
     * 
     * ID: TC-AUL-06
     * Test item: equals()
     * Input: aula.equals(null), 
     *        aula.equals(new Aula("diverso", "diverso", "diverso", "0", "0")), 
     *        aula.equals(aula),
     *        aula.equals(new Aula(CODICE, NOME, EDIFICIO, PIANO, CAPIENZA)).
     * Oracolo: false == aula.equals(null)
                false == aula.equals(new Aula("diverso", "diverso", "diverso", 0, 0))
                true == aula.equals(aula)
                true == aula.equals(new Aula(CODICE, NOME, EDIFICIO, PIANO, CAPIENZA))
     */
    @Test
    public void testEquals() {
        assertFalse(aula.equals(new Piano(1)));
        assertFalse(aula.equals(null));
        assertFalse(aula.equals(new Aula("diverso", "diverso", "diverso", 0, 10)));
        assertTrue(aula.equals(aula));
        assertTrue(aula.equals(new Aula(CODICE, NOME, EDIFICIO, PIANO, CAPIENZA)));
    }

    /**
     * @test
     * @brief Metodo che testa hashCode().
     * 
     * ID: TC-AUL-07
     * Test item: hashCode().
     * Input: aula.hashCode(),
     *        CODICE.hashCode(),
     *        aula.hashCode(),
     *        aula.getCodice().hashCode().
     * Oracolo: aula.hashCode()==CODICE.hashCode()
     *          aula.hashCode()==aula.getCodice().hashCode()
     */
    @Test
    public void testHashCode() {
        assertEquals(aula.hashCode(), CODICE.hashCode());
        assertEquals(aula.hashCode(), aula.getCodice().hashCode());
    }
   
}
