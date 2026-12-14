/**
 * @file GestoreCaricamentiTest.java
 * @brief Il file contiene la classe che testa la classe GestoreCaricamenti.
 */
package it.unisa.diem.se.prenoteasygruppo1.model.persistenza;

import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.DisabledOnOs;
import org.junit.jupiter.api.condition.OS;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.io.TempDir;

/**
 * @brief Test della classe GestoreCaricamenti
 *
 * @see GestoreCaricamenti
 * @see Caricabile
 */
public class GestoreCaricamentiTest {

    @TempDir
    File cartella;

    private File file;
    private List<String> righeCaricate;
    private boolean accettaTutteRighe;
    private Caricabile destinazioneStub;
     
    /** 
     * @brief Costruttore di default.
     */
    public GestoreCaricamentiTest() {
    }

    /** 
     * @brief Prepara il file CSV temporaneo e lo stub Caricabile prima di ogni test. 
     */
    @BeforeEach
    public void setUp() {
        new GestoreCaricamenti();
        righeCaricate = new ArrayList<>();
        accettaTutteRighe = true;

        // aggiunge le righe a lui passate ad una List 
        // se e solo se accettaTutteRighe è true e la riga non inizia con ERRORE
        destinazioneStub = (String row)  -> {
            if (row == null || row.trim().isEmpty()) {
                return false;
            }
            if (!accettaTutteRighe && row.startsWith("ERRORE")) {
                return false;
            }
            righeCaricate.add(row);
            return true;
        };

        file = new File(cartella, "dati.csv");
        try{
            file.createNewFile();
        }catch(IOException ex){
            return;
        }
    }

    /** 
     * @brief Ripulisce le strutture di supporto al termine del test di caricamento. 
     */
    @AfterEach
    public void tearDown() {
        file.delete();
        file = null;
        righeCaricate = null;
        destinazioneStub = null;
        accettaTutteRighe = true;
    }

    /**
    * @brief Scrive nel file CSV temporaneo le righe specificate per il test.
    *
    * @param[in] righe Sequenza di righe da scrivere nel file, una per linea.
    *
    * @throws IOException Se si verifica un errore durante la scrittura del file.
    */
    private void scriviRighe(String... righe) throws IOException {
        try (PrintWriter pw = new PrintWriter(file)) {
            for (String riga : righe) {
                pw.println(riga);
            }
        }
    }

    /**
     * @test
     * @brief Metodo che testa carica(String, Caricabile) su file inesistente o vuoto
     *
     * ID: TC-GCA-01
     * Test item: carica(String, Caricabile).
     * Input: GestoreCaricamenti.carica(fileNonEsistente.getPath(), destinazioneStub),
     *        GestoreCaricamenti.carica(file.getPath(), destinazioneStub) su file vuoto.
     * Oracolo: true == GestoreCaricamenti.carica(fileNonEsistente.getPath(), destinazioneStub),
     *          true == GestoreCaricamenti.carica(file.getPath(), destinazioneStub),
     *          0 == righeCaricate.size().
     */
    @Test
    public void testCaricaFileInesistenteOVuoto() throws IOException {
        //un file non esistente ritorna true poichè non devo caricare niente in memoria
        File fileNonEsistente = new File(cartella, "inesistente.csv");
        assertTrue(GestoreCaricamenti.carica(fileNonEsistente.getPath(), destinazioneStub));

        assertTrue(GestoreCaricamenti.carica(file.getPath(), destinazioneStub));
        assertEquals(0, righeCaricate.size());
    }

    /**
     * @test
     * @brief Metodo che testa carica(String, Caricabile) saltando l'intestazione e caricando le righe valide
     *
     * ID: TC-GCA-02
     * Test item: carica(String, Caricabile).
     * Input: GestoreCaricamenti.carica(file.getPath(), destinazioneStub) su file con intestazione e due righe valide.
     * Oracolo: true == GestoreCaricamenti.carica(file.getPath(), destinazioneStub),
     *          2 == righeCaricate.size(),
     *          "riga1" == righeCaricate.get(0),
     *          "riga2" == righeCaricate.get(1).
     */
    @Test
    public void testCaricaRigheValide() throws IOException {
        scriviRighe("INTESTAZIONE", "riga1", "riga2");

        assertTrue(GestoreCaricamenti.carica(file.getPath(), destinazioneStub));
        assertEquals(2, righeCaricate.size());
        assertEquals("riga1", righeCaricate.get(0));
        assertEquals("riga2", righeCaricate.get(1));
    }

    /**
     * @test
     * @brief Metodo che testa carica(String, Caricabile) quando una riga e' non valida ma prosegue sulle successive
     *
     * ID: TC-GCA-03
     * Test item: carica(String, Caricabile).
     * Input: GestoreCaricamenti.carica(file.getPath(), destinazioneStub) con riga "ERRORE;malformata" in mezzo a righe valide.
     * Oracolo: false == GestoreCaricamenti.carica(file.getPath(), destinazioneStub),
     *          2 == righeCaricate.size(),
     *          "riga1" == righeCaricate.get(0),
     *          "riga3" == righeCaricate.get(1).
     */
    @Test
    public void testCaricaConRigaNonValida() throws IOException {
        accettaTutteRighe = false;
        scriviRighe("INTESTAZIONE", "riga1", "ERRORE;malformata", "riga3");

        //ritorna false perchè una riga contiene ERRORE, non accettato dal Caricabile
        assertFalse(GestoreCaricamenti.carica(file.getPath(), destinazioneStub));
        
        //sono state caricate tutte le righe tranne INTESTAZIONE e ERRORE(...)
        assertEquals(2, righeCaricate.size());
        assertEquals("riga1", righeCaricate.get(0));
        assertEquals("riga3", righeCaricate.get(1));
    }

    /**
     * @test
     * @brief Metodo che testa carica(String, Caricabile) con parametri nulli, vuoti o percorso non leggibile.
     *
     * ID: TC-GCA-04
     * Test item: carica(String, Caricabile).
     * Input: GestoreCaricamenti.carica(null, destinazioneStub),
     *        GestoreCaricamenti.carica("", destinazioneStub),
     *        GestoreCaricamenti.carica(file.getPath(), null),
     *        GestoreCaricamenti.carica(cartella.getPath(), destinazioneStub).
     *
     * Oracolo: false == GestoreCaricamenti.carica(null, destinazioneStub),
     *          false == GestoreCaricamenti.carica("", destinazioneStub),
     *          false == GestoreCaricamenti.carica(file.getPath(), null),
     *          false == GestoreCaricamenti.carica(cartella.getPath(), destinazioneStub).
     */
    @Test
    public void testCaricaParametriNonValidi() {
        //provo a caricare un file null
        assertFalse(GestoreCaricamenti.carica(null, destinazioneStub));
       
        //provo a caricare un file senza nome
        assertFalse(GestoreCaricamenti.carica("", destinazioneStub));
        
        //provo a caricare un file ma destinazione è null
        assertFalse(GestoreCaricamenti.carica(file.getPath(), null));
        
        //provo a caricare una cartella 
        assertFalse(GestoreCaricamenti.carica(cartella.getPath(), destinazioneStub));
    }

    /**
     * @test
     * @brief Metodo che testa carica(String, Caricabile) con percorso non leggibile.
     *
     * ID: TC-GCA-04.1
     * Test item: carica(String, Caricabile).
     * Input:   file.setReadable(false),
     *          GestoreCaricamenti.carica(file.getPath(), destinazioneStub).
     *
     * Oracolo: false == GestoreCaricamenti.carica(file.getPath(), destinazioneStub).
     * 
     * @note questo test su windows fallisce, poichè il metodo setReadable(false) non toglie i .
     *       In ogni caso, il metodo carica(String, Caricabile) ritorna false se non si hanno i permessi in lettura.
     */
    @Test
    @DisabledOnOs(OS.WINDOWS)
    public void caricaFileNonLeggibileTest() {
        // provo a passare un file non leggibile
        file.setReadable(false);
        assertFalse(GestoreCaricamenti.carica(file.getPath(), destinazioneStub));
}
}