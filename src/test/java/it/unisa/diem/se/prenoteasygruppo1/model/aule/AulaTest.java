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
public class AulaTest {
    
    public AulaTest() {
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
     * Test of getCodice method, of class Aula.
     */
    @Test
    public void testGetCodice() {
        System.out.println("getCodice");
        Aula instance = null;
        String expResult = "";
        String result = instance.getCodice();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of getNome method, of class Aula.
     */
    @Test
    public void testGetNome() {
        System.out.println("getNome");
        Aula instance = null;
        String expResult = "";
        String result = instance.getNome();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of getEdificio method, of class Aula.
     */
    @Test
    public void testGetEdificio() {
        System.out.println("getEdificio");
        Aula instance = null;
        String expResult = "";
        String result = instance.getEdificio();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of getPiano method, of class Aula.
     */
    @Test
    public void testGetPiano() {
        System.out.println("getPiano");
        Aula instance = null;
        int expResult = 0;
        int result = instance.getPiano();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of getCapienza method, of class Aula.
     */
    @Test
    public void testGetCapienza() {
        System.out.println("getCapienza");
        Aula instance = null;
        int expResult = 0;
        int result = instance.getCapienza();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of setNome method, of class Aula.
     */
    @Test
    public void testSetNome() {
        System.out.println("setNome");
        String nome = "";
        Aula instance = null;
        instance.setNome(nome);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of setEdificio method, of class Aula.
     */
    @Test
    public void testSetEdificio() {
        System.out.println("setEdificio");
        String edificio = "";
        Aula instance = null;
        instance.setEdificio(edificio);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of setPiano method, of class Aula.
     */
    @Test
    public void testSetPiano() {
        System.out.println("setPiano");
        int piano = 0;
        Aula instance = null;
        instance.setPiano(piano);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of setCapienza method, of class Aula.
     */
    @Test
    public void testSetCapienza() {
        System.out.println("setCapienza");
        int capienza = 0;
        Aula instance = null;
        instance.setCapienza(capienza);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of getIntestazione method, of class Aula.
     */
    @Test
    public void testGetIntestazione() {
        System.out.println("getIntestazione");
        Aula instance = null;
        String expResult = "";
        String result = instance.getIntestazione();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of toRow method, of class Aula.
     */
    @Test
    public void testToRow() {
        System.out.println("toRow");
        Aula instance = null;
        String expResult = "";
        String result = instance.toRow();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of getEtichetta method, of class Aula.
     */
    @Test
    public void testGetEtichetta() {
        System.out.println("getEtichetta");
        Aula instance = null;
        String expResult = "";
        String result = instance.getEtichetta();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of getFigli method, of class Aula.
     */
    @Test
    public void testGetFigli() {
        System.out.println("getFigli");
        Aula instance = null;
        List<NodoAlberoAule> expResult = null;
        List<NodoAlberoAule> result = instance.getFigli();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of equals method, of class Aula.
     */
    @Test
    public void testEquals() {
        System.out.println("equals");
        Object obj = null;
        Aula instance = null;
        boolean expResult = false;
        boolean result = instance.equals(obj);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of hashCode method, of class Aula.
     */
    @Test
    public void testHashCode() {
        System.out.println("hashCode");
        Aula instance = null;
        int expResult = 0;
        int result = instance.hashCode();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }
    
}
