/**
 * @file GestoreSalvataggiTest.java
 * @brief Il file contiene la classe che testa la classe GestoreSalvataggi.
 */
package it.unisa.diem.se.prenoteasygruppo1.model.persistenza;

import it.unisa.diem.se.prenoteasygruppo1.model.aule.Aula;
import java.io.*;
import java.util.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.io.TempDir;

/**
 * @brief Test della classe GestoreSalvataggi
 *
 * @see GestoreSalvataggi
 * @see Scrivibile
 */
public class GestoreSalvataggiTest {
    private static final String INTESTAZIONE = "codice;nome";

    /**Cartella temporanea*/
    @TempDir
    File cartella;

    /**file nella cartella temporanea*/
    private File file;
    
    /**aula di test*/
    private Aula aula1;
    /**seconda aula di test*/
    private Aula aula2;
    /**Lista di oggetti scrivibili*/
    private List<Aula> lista;
    /**Oracolo dei test che scrivono correttamente la lista*/
    private List<String> oracolo;
    

    
    @BeforeEach
    public void setUp() {
        file = new File(cartella, "salvataggio.csv");
        aula1 = new Aula("AB12345CD", "De Candia", "E1", 0, 100);
        aula2 = new Aula("EF67890GH", "Aula Due", "E2", 1, 50);
        lista= new LinkedList<>();
        lista.add(aula1);
        lista.add(aula2);
        oracolo=new LinkedList<>();
        oracolo.add(aula1.getIntestazione());
        oracolo.add(aula1.toRow());
        oracolo.add(aula2.toRow());
    }
    
    /**
     * @brief metodo per estrarre le righe dal file
     * 
     * @throws IOException se la lettura non va a buon fine
     * 
     * @return la lista di righe del file
     */
    private List<String> leggiRighe() throws IOException {
        List<String> righe = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String riga;
            while ((riga = br.readLine()) != null) {
                righe.add(riga);
            }
        }
        return righe;
    }
    
    
    /**
     * @brief rende il contenuto del file non valido
     * 
     * questo metodo fa fallire il test nel caso in cui il test precedente
     * generi un file che soddisferebbe il test successivo, anche se quest'ultimo 
     * non andasse a buon fine
     * 
     * @throws IOException se la scrittura non va a buon fine
     */
    private void invalidaIlVecchioContenuto() throws IOException {
        try (PrintWriter pw = new PrintWriter(file)) {
            for (int i = 1; i <= 5; i++) {
                pw.println("vecchio" + i);
            }
        }
    }
    
    
    /**
     * @test
     * @brief Salvataggio su un file non esistente
     *
     * ID: TC-GS-01.1
     * Test item: salva(String, List)
     * Input: file non esistente, due elementi
     * Oracolo: true; il file contiene intestazione e due righe in ordine
     */
    @Test
    void testSalvaNuovoFile() throws IOException {
        invalidaIlVecchioContenuto();
        assertTrue(GestoreSalvataggi.salva(file.getPath(), lista));
        assertEquals(oracolo, leggiRighe());
    }
    
    /**
     * @test
     * @brief Sovrascrittura di un file esistente
     *
     * ID: TC-GS-01.2
     * Test item: salva(String, List)
     * Input: file con contenuto precedente, due elementi
     * Oracolo: true; il contenuto precedente non è più presente
     */
    @Test
    void testSalvaSovrascrive() throws IOException {
        invalidaIlVecchioContenuto();

        assertTrue(GestoreSalvataggi.salva(file.getPath(), lista));
        assertEquals(oracolo, leggiRighe());
    }
    
    /**
     * @test
     * @brief Lista vuota su un file esistente
     *
     * ID: TC-GS-01.3
     * Test item: salva(String, List)
     * Input: file con contenuto precedente, lista vuota
     * Oracolo: true; il file esiste ed è vuoto
     */
    @Test
    void testSalvaListaVuota() throws IOException {
        invalidaIlVecchioContenuto();

        assertTrue(GestoreSalvataggi.salva(file.getPath(), new LinkedList<Aula>()));
        assertTrue(file.exists());
        assertEquals(0, file.length());
    }
    
    /**
     * @test
     * @brief Percorso non scrivibile
     *
     * ID: TC-GS-01.4
     * Test item: salva(String, List)
     * Input: il percorso di una cartella al posto di un file
     * Oracolo: false
     */
    @Test
    void testSalvaPercorsoNonValido() {
        assertFalse(GestoreSalvataggi.salva(cartella.getPath(), lista));
    }
    
}
