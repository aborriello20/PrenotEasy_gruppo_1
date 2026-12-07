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
public class PianoTest {
    
    public PianoTest() {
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
     * Test of getNumero method, of class Piano.
     */
    @Test
    public void testGetNumero() {
        System.out.println("getNumero");
        Piano instance = null;
        int expResult = 0;
        int result = instance.getNumero();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of getAule method, of class Piano.
     */
    @Test
    public void testGetAule() {
        System.out.println("getAule");
        Piano instance = null;
        List<Aula> expResult = null;
        List<Aula> result = instance.getAule();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of addAula method, of class Piano.
     */
    @Test
    public void testAddAula() {
        System.out.println("addAula");
        Aula aula = null;
        Piano instance = null;
        boolean expResult = false;
        boolean result = instance.addAula(aula);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of removeAula method, of class Piano.
     */
    @Test
    public void testRemoveAula() {
        System.out.println("removeAula");
        Aula aula = null;
        Piano instance = null;
        boolean expResult = false;
        boolean result = instance.removeAula(aula);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of getEtichetta method, of class Piano.
     */
    @Test
    public void testGetEtichetta() {
        System.out.println("getEtichetta");
        Piano instance = null;
        String expResult = "";
        String result = instance.getEtichetta();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of getFigli method, of class Piano.
     */
    @Test
    public void testGetFigli() {
        System.out.println("getFigli");
        Piano instance = null;
        List<NodoAlberoAule> expResult = null;
        List<NodoAlberoAule> result = instance.getFigli();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }
    
}
