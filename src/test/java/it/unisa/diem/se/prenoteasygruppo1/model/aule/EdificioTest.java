/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unisa.diem.se.prenoteasygruppo1.model.aule;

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
public class EdificioTest {
    
    public EdificioTest() {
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
     * Test of getNome method, of class Edificio.
     */
    @Test
    public void testGetNome() {
        System.out.println("getNome");
        Edificio instance = null;
        String expResult = "";
        String result = instance.getNome();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of getPiani method, of class Edificio.
     */
    @Test
    public void testGetPiani() {
        System.out.println("getPiani");
        Edificio instance = null;
        List<Piano> expResult = null;
        List<Piano> result = instance.getPiani();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of getPiano method, of class Edificio.
     */
    @Test
    public void testGetPiano() {
        System.out.println("getPiano");
        int numero = 0;
        Edificio instance = null;
        Piano expResult = null;
        Piano result = instance.getPiano(numero);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of getAule method, of class Edificio.
     */
    @Test
    public void testGetAule() {
        System.out.println("getAule");
        Edificio instance = null;
        List<Aula> expResult = null;
        List<Aula> result = instance.getAule();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of addAula method, of class Edificio.
     */
    @Test
    public void testAddAula() {
        System.out.println("addAula");
        Aula aula = null;
        Edificio instance = null;
        boolean expResult = false;
        boolean result = instance.addAula(aula);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of removeAula method, of class Edificio.
     */
    @Test
    public void testRemoveAula() {
        System.out.println("removeAula");
        Aula aula = null;
        Edificio instance = null;
        boolean expResult = false;
        boolean result = instance.removeAula(aula);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of getEtichetta method, of class Edificio.
     */
    @Test
    public void testGetEtichetta() {
        System.out.println("getEtichetta");
        Edificio instance = null;
        String expResult = "";
        String result = instance.getEtichetta();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of getFigli method, of class Edificio.
     */
    @Test
    public void testGetFigli() {
        System.out.println("getFigli");
        Edificio instance = null;
        List<NodoAlberoAule> expResult = null;
        List<NodoAlberoAule> result = instance.getFigli();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }
    
}
