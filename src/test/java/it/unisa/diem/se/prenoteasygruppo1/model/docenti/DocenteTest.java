/** @file DocenteTest.java
 *  @brief Il file che contiene la classe che testa Docente  
 *  
 */
package it.unisa.diem.se.prenoteasygruppo1.model.docenti;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/***
 *@brief la classe che testa Aula
 * 
 */
public class DocenteTest {
    
    /**oggetto Docente*/
    private Docente docente;
    /**nome di default*/
    private String NOME="Giorgio";
    /**cognome di default*/
    private String COGNOME="Van Ni";
    /**email di default*/
    private String EMAIL="g.vanni@unisa.it";
    
    
    public DocenteTest() {
    }
    
    @BeforeAll
    public static void setUpClass() {
    }
    
    @AfterAll
    public static void tearDownClass() {
    }
    
    @BeforeEach
    public void setUp() {
        docente= new Docente(NOME,COGNOME,EMAIL);
    }
    
    @AfterEach
    public void tearDown() {
    }
    
    /**
     * @test
     * @brief Metodo che testa il costruttore e i getter
     * 
     * ID: TC-DOC-01
     * Test item: Docente(String, String, String), getNome(), getCognome(), getEmail()
     * Input: new Docente(NOME,COGNOME,EMAIL)
     * Oracolo: i campi del docente sono inizializzati correttamente
     * 
     */
    @Test
    void testCostruttoreEGetter() {
        assertEquals(NOME, docente.getNome());
        assertEquals(COGNOME, docente.getCognome());
        assertEquals(EMAIL, docente.getEmail());
    }
    
    /**
     * @test
     * @brief Metodo che testa setter e il getter del nome
     * 
     * ID: TC-DOC-02
     * Test item: Docente(String, String, String), getNome(), setNome(String)
     * Input: new Docente(NOME,COGNOME,EMAIL)
     *      setNome(String)
     * Oracolo: il campo nome del docente è modificato correttamente
     * 
     */
    @Test
    void testSetNome() {
        String nuovoNome= "Carletto";
        docente.setNome(nuovoNome);
        assertEquals(nuovoNome, docente.getNome());        
    }
    
    
    /**
     * @test
     * @brief Metodo che testa setter e il getter del cognome
     * 
     * ID: TC-DOC-03
     * Test item: Docente(String, String, String), getCognome(), setNome(String)
     * Input: new Docente(NOME,COGNOME,EMAIL)
     *      docente.setCognome(nuovo);
     * Oracolo: il campo nome del docente è modificato correttamente
     * 
     */
    @Test
    void testSetCognome() {
        String nuovo= "Sandrini";
        docente.setCognome(nuovo);
        assertEquals(nuovo, docente.getCognome());        
    }
    
    /**
     * @test
     * @brief Metodo che testa il formato dell'intestazione
     * 
     * ID: TC-DOC-04
     * Test item: Docente(String, String, String), getIntestazione()
     * Input: new Docente(NOME,COGNOME,EMAIL)
     *      getIntestazione()
     * Oracolo: Il metodo restituisce una stringa rappresentativa dei nomi dei campi dei docenti
     * 
     */
    @Test
    void testGetIntestazione() {
        
        assertEquals("NOME;COGNOME;EMAIL", docente.getIntestazione());        
    }

    /**
     * @test
     * @brief Metodo che testa il formato di una riga per il salvataggio di un docente
     * 
     * ID: TC-DOC-05
     * Test item: Docente(String, String, String), getRow()
     * Input: new Docente(NOME,COGNOME,EMAIL)
     *      toRow()
     * Oracolo: Il metodo restituisce una stringa rappresentativa dei campi dei docenti
     * 
     */
    @Test
    void testToRow() { 
        assertEquals(NOME+';'+COGNOME+';'+EMAIL, docente.toRow());        
    }
    
    /**
     * @test
     * @brief Metodo che verifica se l'oggetto docente è uguale a un oggetto nullo
     * 
     * ID: TC-DOC-06
     * Test item: Docente(String, String, String), equals(Object)
     * Input: new Docente(NOME,COGNOME,EMAIL)
     *       docente.equals(null)
     * Oracolo: docente.equals(null)=false
     * 
     */
    @Test
    void testEquals1() { 
        assertFalse(docente.equals(null));        
    }
    
    /**
     * @test
     * @brief Metodo che verifica se l'oggetto docente è uguale a sé stesso
     * 
     * ID: TC-DOC-07
     * Test item: Docente(String, String, String), equals(Object)
     * Input: new Docente(NOME,COGNOME,EMAIL)
     *       docente.equals(true)
     * Oracolo: docente.equals(docente)=true
     * 
     */
    @Test
    void testEquals2() { 
        assertFalse(docente.equals(docente));        
    }
    
    /**
     * @test
     * @brief Metodo che verifica se l'oggetto docente è uguale a un oggetto che ha solo l'email uguale
     * 
     * ID: TC-DOC-08
     * Test item: Docente(String, String, String), equals(Object)
     * Input: new Docente(NOME,COGNOME,EMAIL)
     *       docente.equals(true)
     * Oracolo: docente.equals(docente)=true
     * 
     */
    @Test
    void testEquals3() { 
        Docente d= new Docente ("diverso","diverso",EMAIL);
        assertTrue(docente.equals(d));        
    }
    
    
    /**
     * @test
     * @brief Metodo che verifica se l'oggetto docente effettua l'hashing sull'email
     * 
     * ID: TC-DOC-09
     * Test item: Docente(String, String, String), hashCode(Object)
     * Input: new Docente(NOME,COGNOME,EMAIL)
     *       docente.hashCode()
     * Oracolo: docente.hashCode()== EMAIL.hashCode()
     * 
     */
    @Test
    void testHashCode() { 
        Docente d= new Docente ("diverso","diverso",EMAIL);
        assertEquals(docente.hashCode(),EMAIL.hashCode());        
    }
    
    
}
