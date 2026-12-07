/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unisa.diem.se.prenoteasygruppo1.model.aule;

import java.time.LocalDate;
import java.time.LocalTime;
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
public class GestoreAuleTest {
    
    public GestoreAuleTest() {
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
     * Test of getAuleConCodice method, of class GestoreAule.
     */
    @Test
    public void testGetAuleConCodice() {
        System.out.println("getAuleConCodice");
        String codice = "";
        GestoreAule instance = null;
        Aula expResult = null;
        Aula result = instance.getAuleConCodice(codice);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of getAule method, of class GestoreAule.
     */
    @Test
    public void testGetAule() {
        System.out.println("getAule");
        GestoreAule instance = null;
        List<Aula> expResult = null;
        List<Aula> result = instance.getAule();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of getAuleConNome method, of class GestoreAule.
     */
    @Test
    public void testGetAuleConNome() {
        System.out.println("getAuleConNome");
        String nome = "";
        GestoreAule instance = null;
        List<Aula> expResult = null;
        List<Aula> result = instance.getAuleConNome(nome);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of getAuleConCapienzaMinima method, of class GestoreAule.
     */
    @Test
    public void testGetAuleConCapienzaMinima() {
        System.out.println("getAuleConCapienzaMinima");
        int capienza = 0;
        GestoreAule instance = null;
        List<Aula> expResult = null;
        List<Aula> result = instance.getAuleConCapienzaMinima(capienza);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of getAuleIn method, of class GestoreAule.
     */
    @Test
    public void testGetAuleIn_String() {
        System.out.println("getAuleIn");
        String edificio = "";
        GestoreAule instance = null;
        List<Aula> expResult = null;
        List<Aula> result = instance.getAuleIn(edificio);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of getAuleIn method, of class GestoreAule.
     */
    @Test
    public void testGetAuleIn_String_int() {
        System.out.println("getAuleIn");
        String edificio = "";
        int piano = 0;
        GestoreAule instance = null;
        List<Aula> expResult = null;
        List<Aula> result = instance.getAuleIn(edificio, piano);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of getAuleDisponibili method, of class GestoreAule.
     */
    @Test
    public void testGetAuleDisponibili() {
        System.out.println("getAuleDisponibili");
        LocalDate data = null;
        LocalTime oraInizio = null;
        LocalTime oraFine = null;
        GestoreAule instance = null;
        List<Aula> expResult = null;
        List<Aula> result = instance.getAuleDisponibili(data, oraInizio, oraFine);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of getEdifici method, of class GestoreAule.
     */
    @Test
    public void testGetEdifici() {
        System.out.println("getEdifici");
        GestoreAule instance = null;
        List<Edificio> expResult = null;
        List<Edificio> result = instance.getEdifici();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of addAula method, of class GestoreAule.
     */
    @Test
    public void testAddAula() {
        System.out.println("addAula");
        Aula aula = null;
        GestoreAule instance = null;
        boolean expResult = false;
        boolean result = instance.addAula(aula);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of modificaAula method, of class GestoreAule.
     */
    @Test
    public void testModificaAula() {
        System.out.println("modificaAula");
        Aula aula = null;
        String nuovoNome = "";
        String nuovoEdificio = "";
        int nuovoPiano = 0;
        int nuovaCapienza = 0;
        GestoreAule instance = null;
        boolean expResult = false;
        boolean result = instance.modificaAula(aula, nuovoNome, nuovoEdificio, nuovoPiano, nuovaCapienza);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of removeAula method, of class GestoreAule.
     */
    @Test
    public void testRemoveAula() {
        System.out.println("removeAula");
        Aula aula = null;
        GestoreAule instance = null;
        boolean expResult = false;
        boolean result = instance.removeAula(aula);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of fromRow method, of class GestoreAule.
     */
    @Test
    public void testFromRow() {
        System.out.println("fromRow");
        String row = "";
        GestoreAule instance = null;
        boolean expResult = false;
        boolean result = instance.fromRow(row);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }
    
}
