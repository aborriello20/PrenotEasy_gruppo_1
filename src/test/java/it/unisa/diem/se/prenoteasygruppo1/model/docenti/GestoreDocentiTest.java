/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unisa.diem.se.prenoteasygruppo1.model.docenti;

import java.util.List;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author Antonio
 */
public class GestoreDocentiTest {
    
    public GestoreDocentiTest() {
    }
    
    @BeforeAll
    public static void setUpClass() {
    }
    
    @AfterAll
    public static void tearDownClass() {
    }
    
    @BeforeEach
    public void setUp() {
    }
    
    @AfterEach
    public void tearDown() {
    }

    /**
     * Test of getDocentiConEmail method, of class GestoreDocenti.
     */
    @Test
    public void testGetDocentiConEmail() {
        System.out.println("getDocentiConEmail");
        String email = "";
        GestoreDocenti instance = null;
        Docente expResult = null;
        Docente result = instance.getDocentiConEmail(email);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of addDocente method, of class GestoreDocenti.
     */
    @Test
    public void testAddDocente() {
        System.out.println("addDocente");
        Docente docente = null;
        GestoreDocenti instance = null;
        boolean expResult = false;
        boolean result = instance.addDocente(docente);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of modificaDocente method, of class GestoreDocenti.
     */
    @Test
    public void testModificaDocente() {
        System.out.println("modificaDocente");
        Docente docenteVecchio = null;
        String nuovoNome = "";
        String nuovoCognome = "";
        GestoreDocenti instance = null;
        boolean expResult = false;
        boolean result = instance.modificaDocente(docenteVecchio, nuovoNome, nuovoCognome);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of removeDocente method, of class GestoreDocenti.
     */
    @Test
    public void testRemoveDocente() {
        System.out.println("removeDocente");
        Docente docente = null;
        GestoreDocenti instance = null;
        boolean expResult = false;
        boolean result = instance.removeDocente(docente);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of getDocentiConNome method, of class GestoreDocenti.
     */
    @Test
    public void testGetDocentiConNome() {
        System.out.println("getDocentiConNome");
        String nome = "";
        GestoreDocenti instance = null;
        List<Docente> expResult = null;
        List<Docente> result = instance.getDocentiConNome(nome);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of getDocentiConCognome method, of class GestoreDocenti.
     */
    @Test
    public void testGetDocentiConCognome() {
        System.out.println("getDocentiConCognome");
        String cognome = "";
        GestoreDocenti instance = null;
        List<Docente> expResult = null;
        List<Docente> result = instance.getDocentiConCognome(cognome);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of getDocenti method, of class GestoreDocenti.
     */
    @Test
    public void testGetDocenti() {
        System.out.println("getDocenti");
        GestoreDocenti instance = null;
        List<Docente> expResult = null;
        List<Docente> result = instance.getDocenti();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of fromRow method, of class GestoreDocenti.
     */
    @Test
    public void testFromRow() {
        System.out.println("fromRow");
        String row = "";
        GestoreDocenti instance = null;
        boolean expResult = false;
        boolean result = instance.fromRow(row);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }
    
}
