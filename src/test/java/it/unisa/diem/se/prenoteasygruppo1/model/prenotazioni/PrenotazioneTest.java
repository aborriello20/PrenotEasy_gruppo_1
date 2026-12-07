/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unisa.diem.se.prenoteasygruppo1.model.prenotazioni;

import it.unisa.diem.se.prenoteasygruppo1.model.aule.Aula;
import it.unisa.diem.se.prenoteasygruppo1.model.docenti.Docente;
import java.time.LocalDate;
import java.time.LocalTime;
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
public class PrenotazioneTest {
    
    public PrenotazioneTest() {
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
     * Test of getDocente method, of class Prenotazione.
     */
    @Test
    public void testGetDocente() {
        System.out.println("getDocente");
        Prenotazione instance = null;
        Docente expResult = null;
        Docente result = instance.getDocente();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of getAula method, of class Prenotazione.
     */
    @Test
    public void testGetAula() {
        System.out.println("getAula");
        Prenotazione instance = null;
        Aula expResult = null;
        Aula result = instance.getAula();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of getTipoAttivita method, of class Prenotazione.
     */
    @Test
    public void testGetTipoAttivita() {
        System.out.println("getTipoAttivita");
        Prenotazione instance = null;
        TipoAttivita expResult = null;
        TipoAttivita result = instance.getTipoAttivita();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of getNomeAttivita method, of class Prenotazione.
     */
    @Test
    public void testGetNomeAttivita() {
        System.out.println("getNomeAttivita");
        Prenotazione instance = null;
        String expResult = "";
        String result = instance.getNomeAttivita();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of getData method, of class Prenotazione.
     */
    @Test
    public void testGetData() {
        System.out.println("getData");
        Prenotazione instance = null;
        LocalDate expResult = null;
        LocalDate result = instance.getData();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of getOraInizio method, of class Prenotazione.
     */
    @Test
    public void testGetOraInizio() {
        System.out.println("getOraInizio");
        Prenotazione instance = null;
        LocalTime expResult = null;
        LocalTime result = instance.getOraInizio();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of getOraFine method, of class Prenotazione.
     */
    @Test
    public void testGetOraFine() {
        System.out.println("getOraFine");
        Prenotazione instance = null;
        LocalTime expResult = null;
        LocalTime result = instance.getOraFine();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of setDocente method, of class Prenotazione.
     */
    @Test
    public void testSetDocente() {
        System.out.println("setDocente");
        Docente docente = null;
        Prenotazione instance = null;
        instance.setDocente(docente);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of setAula method, of class Prenotazione.
     */
    @Test
    public void testSetAula() {
        System.out.println("setAula");
        Aula aula = null;
        Prenotazione instance = null;
        instance.setAula(aula);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of setTipoAttivita method, of class Prenotazione.
     */
    @Test
    public void testSetTipoAttivita() {
        System.out.println("setTipoAttivita");
        TipoAttivita tipoAttivita = null;
        Prenotazione instance = null;
        instance.setTipoAttivita(tipoAttivita);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of setNomeAttivita method, of class Prenotazione.
     */
    @Test
    public void testSetNomeAttivita() {
        System.out.println("setNomeAttivita");
        String nomeAttivita = "";
        Prenotazione instance = null;
        instance.setNomeAttivita(nomeAttivita);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of setData method, of class Prenotazione.
     */
    @Test
    public void testSetData() {
        System.out.println("setData");
        LocalDate data = null;
        Prenotazione instance = null;
        instance.setData(data);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of setOraInizio method, of class Prenotazione.
     */
    @Test
    public void testSetOraInizio() {
        System.out.println("setOraInizio");
        LocalTime oraInizio = null;
        Prenotazione instance = null;
        instance.setOraInizio(oraInizio);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of setOraFine method, of class Prenotazione.
     */
    @Test
    public void testSetOraFine() {
        System.out.println("setOraFine");
        LocalTime oraFine = null;
        Prenotazione instance = null;
        instance.setOraFine(oraFine);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of getIntestazione method, of class Prenotazione.
     */
    @Test
    public void testGetIntestazione() {
        System.out.println("getIntestazione");
        Prenotazione instance = null;
        String expResult = "";
        String result = instance.getIntestazione();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of toRow method, of class Prenotazione.
     */
    @Test
    public void testToRow() {
        System.out.println("toRow");
        Prenotazione instance = null;
        String expResult = "";
        String result = instance.toRow();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }
    
}
