/**
 * @file GestoreDocentiTest.java
 * @brief Il file contiene la classe che testa la classe GestoreDocenti.
 */
package it.unisa.diem.se.prenoteasygruppo1.model.docenti;

import it.unisa.diem.se.prenoteasygruppo1.model.prenotazioni.IntPrenotazioniDocenti;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.io.TempDir;

/**
 * @brief Test della classe GestoreDocenti
 *
 * @see GestoreDocenti
 * @see Docente
 * @see IntPrenotazioniDocenti
 */
public class GestoreDocentiTest {

    /** Cartella temporanea creata per i file CSV di test*/
    @TempDir
    File cartella;

    private File file;
    private GestoreDocenti gestore;
    private IntPrenotazioniDocenti prenotazioniStub;
    private Docente docente1;
    private Docente docente2;
    private Docente docente3;
    private final String NOME_1 = "Mario";
    private final String COGNOME_1 = "Rossi";
    private final String EMAIL_1 = "m.rossi@unisa.it";
    private final String NOME_2 = "Anna Maria";
    private final String COGNOME_2 = "Bianchi";
    private final String EMAIL_2 = "am.bianchi@unisa.it";
    private final String NOME_3 = "Luigi";
    private final String COGNOME_3 = "De Luca";
    private final String EMAIL_3 = "l.deluca@unisa.it";
    private int prenotazioniRimosseCount;
    private Docente ultimoDocenteRimosso;

    /**
     * @brief Costruttore di default. 
     */
    public GestoreDocentiTest() {
    }

    /**
     * @brief Configura il file temporaneo, lo stub delle prenotazioni e il gestore dei docenti. 
     */
    @BeforeEach
    public void setUp() {
        prenotazioniRimosseCount = 0;
        ultimoDocenteRimosso = null;

        prenotazioniStub = new IntPrenotazioniDocenti() {

            @Override
            public boolean removePrenotazioni(Docente docente) {
                prenotazioniRimosseCount++;
                ultimoDocenteRimosso = docente;
                return true;
            }
        };

        file = new File(cartella, "docenti.csv");
        gestore = new GestoreDocenti(prenotazioniStub, file.getPath());

        docente1 = new Docente(NOME_1, COGNOME_1, EMAIL_1);
        docente2 = new Docente(NOME_2, COGNOME_2, EMAIL_2);
        docente3 = new Docente(NOME_3, COGNOME_3, EMAIL_3);
    }

    /**
     * @brief Ripulisce i riferimenti creati per il test del gestore docenti. 
     */
    @AfterEach
    public void tearDown() {
        file = null;
        gestore = null;
        prenotazioniStub = null;
        docente1 = null;
        docente2 = null;
        docente3 = null;
        ultimoDocenteRimosso = null;
        prenotazioniRimosseCount = 0;
    }

    /**
    * @brief Legge tutte le righe del file CSV temporaneo usato nei test.
    *
    * @return Lista delle righe lette dal file di test.
    *
    * @throws IOException Se si verifica un errore durante la lettura del file.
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
     * @test
     * @brief Metodo che testa il costruttore e lo stato iniziale del gestore
     *
     * ID: TC-GDO-01
     * Test item: GestoreDocenti(IntPrenotazioniDocenti, String),
     *            getDocenti(),
     *            getDocentiConEmail(String).
     * Input: new GestoreDocenti(prenotazioniStub, file.getPath()),
     *        gestore.getDocenti(),
     *        gestore.getDocentiConEmail(EMAIL_1).
     * Oracolo: 0 == gestore.getDocenti().size(),
     *          null == gestore.getDocentiConEmail(EMAIL_1).
     */
    @Test
    public void testStatoIniziale() {
        assertEquals(0, gestore.getDocenti().size());
        assertNull(gestore.getDocentiConEmail(EMAIL_1));
    }

    /**
     * @test
     * @brief Metodo che testa addDocente(Docente) e il rifiuto di email duplicate
     *
     * ID: TC-GDO-02
     * Test item: addDocente(Docente),
     *            getDocenti().
     * Input: gestore.addDocente(docente1),
     *        gestore.addDocente(docente2),
     *        gestore.addDocente(new Docente("Altro", "Cognome", EMAIL_1)).
     * Oracolo: true == gestore.addDocente(docente1),
     *          true == gestore.addDocente(docente2),
     *          false == gestore.addDocente(new Docente("Altro", "Cognome", EMAIL_1)),
     *          2 == gestore.getDocenti().size(),
     *          true == gestore.getDocenti().contains(docente1),
     *          true == gestore.getDocenti().contains(docente2).
     */
    @Test
    public void testAddDocente() {
        Docente duplicatoEmail = new Docente("Altro", "Cognome", EMAIL_1);

        assertTrue(gestore.addDocente(docente1));
        assertTrue(gestore.addDocente(docente2));
        assertFalse(gestore.addDocente(duplicatoEmail));

        assertEquals(2, gestore.getDocenti().size());
        assertTrue(gestore.getDocenti().contains(docente1));
        assertTrue(gestore.getDocenti().contains(docente2));
    }

    /**
     * @test
     * @brief Metodo che testa modificaDocente(Docente, String, String)
     *
     * ID: TC-GDO-03
     * Test item: modificaDocente(Docente, String, String),
     *            getDocenti().
     * Input: gestore.modificaDocente(docente3, "Giuseppe", "Verdi"),
     *        gestore.modificaDocente(docente1, null, "Verdi"),
     *        gestore.modificaDocente(docente1, "Giuseppe", null),
     *        gestore.modificaDocente(docente1, "Giuseppe", "Verdi").
     * Oracolo: false == gestore.modificaDocente(docente3, "Giuseppe", "Verdi"),
     *          false == gestore.modificaDocente(docente1, null, "Verdi"),
     *          false == gestore.modificaDocente(docente1, "Giuseppe", null),
     *          true == gestore.modificaDocente(docente1, "Giuseppe", "Verdi"),
     *          "Giuseppe" == docente1.getNome(),
     *          "Verdi" == docente1.getCognome(),
     *          1 == gestore.getDocenti().size(),
     *          true == gestore.getDocenti().contains(docente1).
     */
    @Test
    public void testModificaDocente() {
        gestore.addDocente(docente1);

        assertFalse(gestore.modificaDocente(docente3, "Giuseppe", "Verdi"));
        assertFalse(gestore.modificaDocente(docente1, null, "Verdi"));
        assertFalse(gestore.modificaDocente(docente1, "Giuseppe", null));
        assertTrue(gestore.modificaDocente(docente1, "Giuseppe", "Verdi"));

        assertEquals("Giuseppe", docente1.getNome());
        assertEquals("Verdi", docente1.getCognome());
        assertEquals(1, gestore.getDocenti().size());
        assertTrue(gestore.getDocenti().contains(docente1));
    }

    /**
     * @test
     * @brief Metodo che testa removeDocente(Docente) e la rimozione a cascata
     *
     * ID: TC-GDO-04
     * Test item: removeDocente(Docente),
     *            getDocenti().
     * Input: gestore.removeDocente(docente3),
     *        gestore.removeDocente(docente1).
     * Oracolo: false == gestore.removeDocente(docente3),
     *          0 == prenotazioniRimosseCount,
     *          true == gestore.removeDocente(docente1),
     *          1 == prenotazioniRimosseCount,
     *          docente1.equals(ultimoDocenteRimosso),
     *          1 == gestore.getDocenti().size(),
     *          false == gestore.getDocenti().contains(docente1),
     *          true == gestore.getDocenti().contains(docente2).
     */
    @Test
    public void testRemoveDocente() {
        gestore.addDocente(docente1);
        gestore.addDocente(docente2);

        assertFalse(gestore.removeDocente(docente3));
        assertEquals(0, prenotazioniRimosseCount);

        assertTrue(gestore.removeDocente(docente1));
        assertEquals(1, prenotazioniRimosseCount);
        assertEquals(docente1, ultimoDocenteRimosso);

        assertEquals(1, gestore.getDocenti().size());
        assertFalse(gestore.getDocenti().contains(docente1));
        assertTrue(gestore.getDocenti().contains(docente2));
    }

    /**
     * @test
     * @brief Metodo che testa getDocentiConNome(String) e getDocentiConCognome(String)
     *
     * ID: TC-GDO-05
     * Test item: getDocentiConNome(String),
     *            getDocentiConCognome(String).
     * Input: gestore.getDocentiConNome("mar"),
     *        gestore.getDocentiConCognome("luca"),
     *        gestore.getDocentiConNome(null),
     *        gestore.getDocentiConCognome(null),
     *        gestore.getDocentiConNome("inesistente"),
     *        gestore.getDocentiConCognome("inesistente").
     * Oracolo: Collections.emptyList() == gestore.getDocentiConNome("maria")
     *          Collections.emptyList() == gestore.getDocentiConCognome("luca")
     *          2 == perNome.size(),
     *          true == perNome.contains(docente2),
     *          true == perNome.contains(docente1),
     *          null, gestore.getDocentiConNome(null),
     * 
     *          1 == perCognome.size(),
     *          true == perCognome.contains(docente3),
     *          0 == gestore.getDocentiConNome(null).size(),
     *          null, gestore.getDocentiConCognome(null)
     * 
     *          0 == gestore.getDocentiConCognome(null).size(),
     *          0 == gestore.getDocentiConNome("inesistente").size(),
     *          0 == gestore.getDocentiConCognome("inesistente").size().
     */
    @Test
    public void testRicercheNomeECognome() {
        //caso con collezione docenti vuota
        assertEquals(Collections.emptyList(), gestore.getDocentiConNome("maria"));
        assertEquals(Collections.emptyList(), gestore.getDocentiConCognome("luca"));

        gestore.addDocente(docente1);
        gestore.addDocente(docente2);
        gestore.addDocente(docente3);

        List<Docente> perNome = gestore.getDocentiConNome("mar");
        assertEquals(2, perNome.size());
        assertTrue(perNome.contains(docente2));
        assertTrue(perNome.contains(docente1));

        assertEquals(Collections.emptyList(), gestore.getDocentiConNome(null));

        List<Docente> perCognome = gestore.getDocentiConCognome("e luc");
        assertEquals(1, perCognome.size());
        assertTrue(perCognome.contains(docente3));

        assertEquals(Collections.emptyList(), gestore.getDocentiConCognome(null));

        assertEquals(0, gestore.getDocentiConNome(null).size());
        assertEquals(0, gestore.getDocentiConCognome(null).size());
        assertEquals(0, gestore.getDocentiConNome("inesistente").size());
        assertEquals(0, gestore.getDocentiConCognome("inesistente").size());
    }

    /**
     * @test
     * @brief Metodo che testa getDocentiConEmail(String)
     *
     * ID: TC-GDO-06
     * Test item: getDocentiConEmail(String).
     * Input: gestore.getDocentiConEmail(EMAIL_2),
     *        gestore.getDocentiConEmail("inesistente@unisa.it").
     * Oracolo: docente2.equals(gestore.getDocentiConEmail(EMAIL_2)),
     *          null == gestore.getDocentiConEmail("inesistente@unisa.it").
     */
    @Test
    public void testGetDocentiConEmail() {
        gestore.addDocente(docente1);
        gestore.addDocente(docente2);

        assertEquals(docente2, gestore.getDocentiConEmail(EMAIL_2));
        assertNull(gestore.getDocentiConEmail("inesistente@unisa.it"));
    }

    /**
     * @test
     * @brief Metodo che testa fromRow(String) su righe valide, con spazi e non valide
     *
     * ID: TC-GDO-07
     * Test item: fromRow(String),
     *            getDocenti().
     * Input: gestore.fromRow("Anna Maria;Bianchi;  am.bianchi@unisa.it  "),
     *        gestore.fromRow("Mario;Rossi"),
     *        gestore.fromRow(";Rossi;m.rossi@unisa.it"),
     *        gestore.fromRow(null).
     * Oracolo: true == gestore.fromRow("Anna Maria;Bianchi;  am.bianchi@unisa.it  "),
     *          false == gestore.fromRow("Mario;Rossi"),
     *          false == gestore.fromRow(";Rossi;m.rossi@unisa.it"),
     *          false == gestore.fromRow(null),
     *          1 == gestore.getDocenti().size(),
     *          true == gestore.getDocenti().contains(docente2).
     */
    @Test
    public void testFromRow() {
        assertTrue(gestore.fromRow("Anna Maria;Bianchi;  am.bianchi@unisa.it  "));
        assertFalse(gestore.fromRow("Mario;Rossi"));
        assertFalse(gestore.fromRow(";Rossi;m.rossi@unisa.it"));
        assertFalse(gestore.fromRow("Mario;;m.rossi@unisa.it"));
        assertFalse(gestore.fromRow(" ; ; ;"));
        assertFalse(gestore.fromRow(null));

        assertEquals(1, gestore.getDocenti().size());
        assertTrue(gestore.getDocenti().contains(docente2));
    }

    /**
     * @test
     * @brief Metodo che testa getDocenti() dopo aggiunte e rimozioni
     *
     * ID: TC-GDO-08
     * Test item: getDocenti().
     * Input: gestore.addDocente(docente1),
     *        gestore.addDocente(docente2),
     *        gestore.removeDocente(docente1),
     *        gestore.getDocenti().
     * Oracolo: 0 == gestore.getDocenti().size(),
     *          2 == dopoAggiunta.size(),
     *          true == dopoAggiunta.contains(docente1),
     *          true == dopoAggiunta.contains(docente2),
     *          1 == dopoRimozione.size(),
     *          false == dopoRimozione.contains(docente1),
     *          true == dopoRimozione.contains(docente2).
     */
    @Test
    public void testGetDocenti() {
        assertEquals(0, gestore.getDocenti().size());

        gestore.addDocente(docente1);
        gestore.addDocente(docente2);
        List<Docente> dopoAggiunta = gestore.getDocenti();
        assertEquals(2, dopoAggiunta.size());
        assertTrue(dopoAggiunta.contains(docente1));
        assertTrue(dopoAggiunta.contains(docente2));

        gestore.removeDocente(docente1);
        List<Docente> dopoRimozione = gestore.getDocenti();
        assertEquals(1, dopoRimozione.size());
        assertFalse(dopoRimozione.contains(docente1));
        assertTrue(dopoRimozione.contains(docente2));
    }

    /**
     * @test
     * @brief Metodo che testa il salvataggio su file tramite addDocente e removeDocente, anche su percorso non valido
     *
     * ID: TC-GDO-09
     * Test item: addDocente(Docente),
     *             removeDocente(Docente),
     *             salva().
     * Input: gestore.addDocente(docente1),
     *        gestore.removeDocente(docente1),
     *        gestoreNonScrivibile.addDocente(docente1).
     * Oracolo: 2 == righeDopoAdd.size(),
     *          docente1.getIntestazione() == righeDopoAdd.get(0),
     *          docente1.toRow() == righeDopoAdd.get(1),
     *          0 == righeDopoRemove.size(),
     *          false == gestoreNonScrivibile.addDocente(docente1).
     */
    @Test
    public void testSalva() throws IOException {
        assertTrue(gestore.addDocente(docente1));
        List<String> righeDopoAdd = leggiRighe();
        assertEquals(2, righeDopoAdd.size());
        assertEquals(docente1.getIntestazione(), righeDopoAdd.get(0));
        assertEquals(docente1.toRow(), righeDopoAdd.get(1));

        assertTrue(gestore.removeDocente(docente1));
        List<String> righeDopoRemove = leggiRighe();
        assertEquals(0, righeDopoRemove.size());

        GestoreDocenti gestoreNonScrivibile = new GestoreDocenti(prenotazioniStub, cartella.getPath());
        assertFalse(gestoreNonScrivibile.addDocente(docente1));
    }
}