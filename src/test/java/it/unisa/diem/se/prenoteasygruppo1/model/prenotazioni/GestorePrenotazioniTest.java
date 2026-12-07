/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unisa.diem.se.prenoteasygruppo1.model.prenotazioni;

import it.unisa.diem.se.prenoteasygruppo1.model.aule.Aula;
import it.unisa.diem.se.prenoteasygruppo1.model.aule.RisolutoreAule;
import it.unisa.diem.se.prenoteasygruppo1.model.docenti.Docente;
import it.unisa.diem.se.prenoteasygruppo1.model.docenti.RisolutoreDocenti;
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
public class GestorePrenotazioniTest {
    
    public GestorePrenotazioniTest() {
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
     * Test of setRisolutori method, of class GestorePrenotazioni.
     */
    @Test
    public void testSetRisolutori() {
        System.out.println("setRisolutori");
        RisolutoreAule aule = null;
        RisolutoreDocenti docenti = null;
        GestorePrenotazioni instance = null;
        instance.setRisolutori(aule, docenti);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of addPrenotazione method, of class GestorePrenotazioni.
     */
    @Test
    public void testAddPrenotazione_Prenotazione() {
        System.out.println("addPrenotazione");
        Prenotazione prenotazione = null;
        GestorePrenotazioni instance = null;
        boolean expResult = false;
        boolean result = instance.addPrenotazione(prenotazione);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of addPrenotazione method, of class GestorePrenotazioni.
     */
    @Test
    public void testAddPrenotazione_Prenotazione_LocalDate() {
        System.out.println("addPrenotazione");
        Prenotazione prenotazione = null;
        LocalDate dataDiFine = null;
        GestorePrenotazioni instance = null;
        boolean expResult = false;
        boolean result = instance.addPrenotazione(prenotazione, dataDiFine);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of modificaPrenotazione method, of class GestorePrenotazioni.
     */
    @Test
    public void testModificaPrenotazione() {
        System.out.println("modificaPrenotazione");
        Prenotazione prenotazione = null;
        Docente nuovoDocente = null;
        Aula nuovaAula = null;
        TipoAttivita nuovoTipoAttivita = null;
        String nuovoNomeAttivita = "";
        LocalDate nuovaData = null;
        LocalTime nuovaOraInizio = null;
        LocalTime nuovaOraFine = null;
        GestorePrenotazioni instance = null;
        boolean expResult = false;
        boolean result = instance.modificaPrenotazione(prenotazione, nuovoDocente, nuovaAula, nuovoTipoAttivita, nuovoNomeAttivita, nuovaData, nuovaOraInizio, nuovaOraFine);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of removePrenotazione method, of class GestorePrenotazioni.
     */
    @Test
    public void testRemovePrenotazione() {
        System.out.println("removePrenotazione");
        Prenotazione prenotazione = null;
        GestorePrenotazioni instance = null;
        boolean expResult = false;
        boolean result = instance.removePrenotazione(prenotazione);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of removePrenotazioni method, of class GestorePrenotazioni.
     */
    @Test
    public void testRemovePrenotazioni_Docente() {
        System.out.println("removePrenotazioni");
        Docente docente = null;
        GestorePrenotazioni instance = null;
        boolean expResult = false;
        boolean result = instance.removePrenotazioni(docente);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of removePrenotazioni method, of class GestorePrenotazioni.
     */
    @Test
    public void testRemovePrenotazioni_Aula() {
        System.out.println("removePrenotazioni");
        Aula aula = null;
        GestorePrenotazioni instance = null;
        boolean expResult = false;
        boolean result = instance.removePrenotazioni(aula);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of searchPrenotazione method, of class GestorePrenotazioni.
     */
    @Test
    public void testSearchPrenotazione_Prenotazione() {
        System.out.println("searchPrenotazione");
        Prenotazione prenotazione = null;
        GestorePrenotazioni instance = null;
        boolean expResult = false;
        boolean result = instance.searchPrenotazione(prenotazione);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of searchPrenotazione method, of class GestorePrenotazioni.
     */
    @Test
    public void testSearchPrenotazione_3args() {
        System.out.println("searchPrenotazione");
        LocalDate data = null;
        LocalTime oraInizio = null;
        LocalTime oraFine = null;
        GestorePrenotazioni instance = null;
        List<Prenotazione> expResult = null;
        List<Prenotazione> result = instance.searchPrenotazione(data, oraInizio, oraFine);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of getPrenotazioni method, of class GestorePrenotazioni.
     */
    @Test
    public void testGetPrenotazioni() {
        System.out.println("getPrenotazioni");
        GestorePrenotazioni instance = null;
        List<Prenotazione> expResult = null;
        List<Prenotazione> result = instance.getPrenotazioni();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of getAuleOccupate method, of class GestorePrenotazioni.
     */
    @Test
    public void testGetAuleOccupate() {
        System.out.println("getAuleOccupate");
        LocalDate data = null;
        LocalTime oraInizio = null;
        LocalTime oraFine = null;
        GestorePrenotazioni instance = null;
        List<Aula> expResult = null;
        List<Aula> result = instance.getAuleOccupate(data, oraInizio, oraFine);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of getPrenotazioniConDocente method, of class GestorePrenotazioni.
     */
    @Test
    public void testGetPrenotazioniConDocente() {
        System.out.println("getPrenotazioniConDocente");
        Docente docente = null;
        GestorePrenotazioni instance = null;
        List<Prenotazione> expResult = null;
        List<Prenotazione> result = instance.getPrenotazioniConDocente(docente);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of isRicorrente method, of class GestorePrenotazioni.
     */
    @Test
    public void testIsRicorrente() {
        System.out.println("isRicorrente");
        Prenotazione p = null;
        GestorePrenotazioni instance = null;
        boolean expResult = false;
        boolean result = instance.isRicorrente(p);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of inizioRicorrenza method, of class GestorePrenotazioni.
     */
    @Test
    public void testInizioRicorrenza() {
        System.out.println("inizioRicorrenza");
        Prenotazione p = null;
        GestorePrenotazioni instance = null;
        LocalDate expResult = null;
        LocalDate result = instance.inizioRicorrenza(p);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of fineRicorrenza method, of class GestorePrenotazioni.
     */
    @Test
    public void testFineRicorrenza() {
        System.out.println("fineRicorrenza");
        Prenotazione p = null;
        GestorePrenotazioni instance = null;
        LocalDate expResult = null;
        LocalDate result = instance.fineRicorrenza(p);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of fromRow method, of class GestorePrenotazioni.
     */
    @Test
    public void testFromRow() {
        System.out.println("fromRow");
        String row = "";
        GestorePrenotazioni instance = null;
        boolean expResult = false;
        boolean result = instance.fromRow(row);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }
    
}
