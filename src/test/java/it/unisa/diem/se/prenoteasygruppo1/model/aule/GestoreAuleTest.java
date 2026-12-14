/**
 * @file GestoreAuleTest.java
 * @brief Il file contiene la classe che testa la classe GestoreAule.
 */
package it.unisa.diem.se.prenoteasygruppo1.model.aule;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import it.unisa.diem.se.prenoteasygruppo1.model.prenotazioni.IntPrenotazioniAule;

import static org.junit.jupiter.api.Assertions.*;

/**
 * @brief Test della classe GestoreAule.
 *
 * Ogni test verifica un insieme coeso di funzionalità, evitando di
 * ripetere le stesse asserzioni in test diversi. Le aule vengono inserite
 * dal metodo popola() nell'ordine aula3 (E2), aula1 (E1), aula2 (E1): in
 * questo modo l'edificio E2 precede E1 nell'albero e vengono esercitati
 * anche i cicli che scartano gli edifici non corrispondenti.
 *
 * @see GestoreAule
 * @see Aula
 * @see IntPrenotazioniAule
 */
public class GestoreAuleTest {
    /** Cartella temporanea creata per i file CSV di test*/
    @TempDir
    File cartella;

    private File file;

    private GestoreAule gestore;

    private IntPrenotazioniAule prenotazioniStub;

    private Aula aula1;
    private Aula aula2;
    private Aula aula3;

    private final String CODICE_1 = "1";
    private final String NOME_1 = "AULA_1";
    private final String EDIFICIO_1 = "E1";
    private final int PIANO_1 = 1;
    private final int CAPIENZA_1 = 1000;

    private final String CODICE_2 = "2";
    private final String NOME_2 = "AULA_2";
    private final String EDIFICIO_2 = "E1";
    private final int PIANO_2 = 1;
    private final int CAPIENZA_2 = 50;

    private final String CODICE_3 = "3";
    private final String NOME_3 = "AULA_3";
    private final String EDIFICIO_3 = "E2";
    private final int PIANO_3 = 1;
    private final int CAPIENZA_3 = 100;

    /** Numero di invocazioni di removePrenotazioni() sullo stub. */
    private int prenotazioniRimosseCount;

    /** Ultima aula passata a removePrenotazioni() sullo stub. */
    private Aula ultimaAulaRimossa;

    /** Aule che lo stub restituisce come occupate. */
    private List<Aula> auleOccupateStub;

    /**
    * @brief Costruttore di default per la classe di test GestoreAuleTest.
    */
    public GestoreAuleTest() {
    }

    /**
     * @brief Crea uno stub delle prenotazioni, il gestore (vuoto) e le tre aule di prova.
     *
     * Non serve un metodo di tearDown: JUnit crea una nuova istanza della
     * classe per ogni test e @c cartella è ripulita automaticamente.
     */
    @BeforeEach
    public void setUp() {
        prenotazioniRimosseCount = 0;
        ultimaAulaRimossa = null;
        auleOccupateStub = new ArrayList<>();

        prenotazioniStub = new IntPrenotazioniAule() {

            @Override
            public List<Aula> getAuleOccupate(LocalDate data, LocalTime oraInizio, LocalTime oraFine) {
                return auleOccupateStub;
            }

            @Override
            public boolean removePrenotazioni(Aula aula) {
                prenotazioniRimosseCount++;
                ultimaAulaRimossa = aula;
                return true;
            }
        };

        file = new File(cartella, "aule.csv");
        gestore = new GestoreAule(prenotazioniStub, file.getPath());

        aula1 = new Aula(CODICE_1, NOME_1, EDIFICIO_1, PIANO_1, CAPIENZA_1);
        aula2 = new Aula(CODICE_2, NOME_2, EDIFICIO_2, PIANO_2, CAPIENZA_2);
        aula3 = new Aula(CODICE_3, NOME_3, EDIFICIO_3, PIANO_3, CAPIENZA_3);
    }

    /**
     * @brief Inserisce nel gestore aula3, aula1 e aula2, in
     *        quest'ordine, verificando che l'inserimento riesca.
     */
    private void popola() {
        assertTrue(gestore.addAula(aula3));
        assertTrue(gestore.addAula(aula1));
        assertTrue(gestore.addAula(aula2));
    }

    /**
     * @brief Legge tutte le righe del file delle aule.
     *
     * @return la lista delle righe lette dal file
     * @throws IOException se la lettura del file fallisce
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
     * ID: TC-GAL-01
     * Test item: GestoreAule(IntPrenotazioniAule, String),
     *            getAule(),
     *            getEdifici(),
     *            getAulaConCodice(String),
     *            getAuleConNome(String),
     *            getAuleConCapienzaMinima(int),
     *            getAuleIn(String),
     *            getAuleIn(String, int),
     *            getAuleDisponibili(LocalDate, LocalTime, LocalTime).
     * Input: new GestoreAule(prenotazioniStub, file.getPath()),
     *        gestore.getAule(),
     *        gestore.getEdifici(),
     *        gestore.getAulaConCodice(CODICE_1),
     *        gestore.getAuleConNome(NOME_1),
     *        gestore.getAuleConCapienzaMinima(1),
     *        gestore.getAuleIn(EDIFICIO_1),
     *        gestore.getAuleIn(EDIFICIO_1, PIANO_1),
     *        gestore.getAuleDisponibili(data, inizio, fine).
     * Oracolo: true == gestore.getAule().isEmpty(),
     *          true == gestore.getEdifici().isEmpty(),
     *          null == gestore.getAulaConCodice(CODICE_1),
     *          true == gestore.getAuleConNome(NOME_1).isEmpty(),
     *          true == gestore.getAuleConCapienzaMinima(1).isEmpty(),
     *          true == gestore.getAuleIn(EDIFICIO_1).isEmpty(),
     *          true == gestore.getAuleIn(EDIFICIO_1, PIANO_1).isEmpty(),
     *          true == gestore.getAuleDisponibili(data, inizio, fine).isEmpty().
     */
    @Test
    public void testStatoIniziale() {
        assertTrue(gestore.getAule().isEmpty());
        assertTrue(gestore.getEdifici().isEmpty());
        assertNull(gestore.getAulaConCodice(CODICE_1));
        assertTrue(gestore.getAuleConNome(NOME_1).isEmpty());
        assertTrue(gestore.getAuleConCapienzaMinima(1).isEmpty());
        assertTrue(gestore.getAuleIn(EDIFICIO_1).isEmpty());
        assertTrue(gestore.getAuleIn(EDIFICIO_1, PIANO_1).isEmpty());
        assertTrue(gestore.getAuleDisponibili(
                LocalDate.of(2026, 12, 10), LocalTime.of(9, 0), 
                LocalTime.of(10, 0)).isEmpty());
    }

    /**
     * @test
     * @brief Metodo che testa addAula(aula), il rifiuto di codici duplicati e la
     *        creazione degli edifici
     *
     * ID: TC-GAL-02
     * Test item: addAula(Aula),
     *            getAule(),
     *            getEdifici(),
     *            getAulaConCodice(String).
     * Input: gestore.addAula(aula3),
     *        gestore.addAula(aula1),
     *        gestore.addAula(aula2),
     *        gestore.addAula(new Aula(CODICE_1, "ALTRO", "E9", 3, 10)),
     *        auleSorted = gestore.getAule(),
     *        auleSorted.sort(new AulaComparator()),
     *        gestore.getAulaConCodice(CODICE_2),
     *        gestore.getAulaConCodice("CODICE_INESISTENTE").
     * Oracolo: true == gestore.addAula(aula3),
     *          true == gestore.addAula(aula1),
     *          true == gestore.addAula(aula2),
     *          false == gestore.addAula(new Aula(CODICE_1, "ALTRO", "E9", 3, 10)),
     *          3 == gestore.getAule().size(),
     *          true == gestore.getAule().contains(aula1),
     *          true == gestore.getAule().contains(aula2),
     *          true == gestore.getAule().contains(aula3),
     *          2 == gestore.getEdifici().size(),
     *          aula2.equals(gestore.getAulaConCodice(CODICE_2)),
     *          null == gestore.getAulaConCodice("CODICE_INESISTENTE"),
     *          gestore.getAule() == auleSorted.
     */
    @Test
    public void testAddAula() {
        popola();

        Aula duplicatoCodice = new Aula(CODICE_1, "ALTRO", "E9", 3, 10);
        assertFalse(gestore.addAula(duplicatoCodice));

        assertEquals(3, gestore.getAule().size());
        assertTrue(gestore.getAule().contains(aula1));
        assertTrue(gestore.getAule().contains(aula2));
        assertTrue(gestore.getAule().contains(aula3));
        List<Aula> auleSorted = gestore.getAule();
        auleSorted.sort(new AulaComparator());
        assertEquals(gestore.getAule(), auleSorted);
        // il duplicato rifiutato non deve aver creato l'edificio E9
        assertEquals(2, gestore.getEdifici().size());

        assertEquals(aula2, gestore.getAulaConCodice(CODICE_2));
        assertNull(gestore.getAulaConCodice("CODICE_INESISTENTE"));
    }

    /**
     * @test
     * @brief Metodo che testa le ricerche per nome, capienza, edificio, piano e
     *        disponibilità
     *
     * ID: TC-GAL-03
     * Test item: getAuleConNome(String),
     *            getAuleConCapienzaMinima(int),
     *            getAuleIn(String),
     *            getAuleIn(String, int),
     *            getAuleDisponibili(LocalDate, LocalTime, LocalTime).
     * Input: gestore.getAuleConNome("_"),
     *        List\<Aula\> perNomeSorted = perNome,
     *        perNomeSorted.sort(new AulaComparator(),
     *        gestore.getAuleConNome("aula_1"),
     *        gestore.getAuleConNome("inesistente"),
     *        gestore.getAuleConCapienzaMinima(999),
     *        gestore.getAuleConCapienzaMinima(100),
     *        gestore.getAuleConCapienzaMinima(-1),
     *        gestore.getAuleConCapienzaMinima(1000000),
     *        gestore.getAuleIn(EDIFICIO_1),
     *        gestore.getAuleIn(EDIFICIO_1, PIANO_1),
     *        gestore.getAuleIn(EDIFICIO_1, 99),
     *        gestore.getAuleIn("INESISTENTE"),
     *        gestore.getAuleIn("INESISTENTE", PIANO_1),
     *        gestore.getAuleDisponibili(data, inizio, fine) senza aule occupate,
     *        gestore.getAuleDisponibili(data, inizio, fine) con aula1 occupata.
     * Oracolo: 3 == gestore.getAuleConNome("_").size(),
     *          true == perNome.contains(aula1)),
     *          true == perNome.contains(aula2)),
     *          true == perNome.contains(aula3)),
     *          perNome == perNomeSorted,
     * 
     *          1 == perNomeMinuscolo.size(),
     *          true == perNomeMinuscolo.contains(aula1),
     * 
     *          0 == gestore.getAuleConNome("inesistente").size(),
     *          0 == gestore.getAuleConNome("inesistente").size(),
     * 
     *          [aula1] == gestore.getAuleConCapienzaMinima(999),
     *          2 == gestore.getAuleConCapienzaMinima(100).size() (aula1 e aula3,
     *          valore limite incluso),
     *          3 == gestore.getAuleConCapienzaMinima(-1).size(),
     *          0 == gestore.getAuleConCapienzaMinima(1000000).size(),
     * 
     *          2 == gestore.getAuleIn(EDIFICIO_1).size(),
     *          2 == gestore.getAuleIn(EDIFICIO_1, PIANO_1).size(),
     *          auleInSorted == gestore.getAuleIn(EDIFICIO_1),
     *          auleInSorted == gestore.getAuleIn(EDIFICIO_1),
     * 
     *          3 aule disponibili senza occupate,
     *          auleDisponibiliSorted.sort(new AulaComparator());
     *          [aula2, aula3] disponibili con aula1 occupata.
     */
    @Test
    public void testRicerche() {
        popola();

        // ricerca per nome
        List<Aula> perNome = gestore.getAuleConNome("_");
        assertEquals(3, perNome.size());
        assertTrue(perNome.contains(aula1));
        assertTrue(perNome.contains(aula2));
        assertTrue(perNome.contains(aula3));
        List<Aula> perNomeSorted = perNome;
        perNomeSorted.sort(new AulaComparator());
        assertEquals(perNome, perNomeSorted);

        List<Aula> perNomeMinuscolo = gestore.getAuleConNome("aula_1");
        assertEquals(1, perNomeMinuscolo.size());
        assertTrue(perNomeMinuscolo.contains(aula1));
        assertEquals(0, gestore.getAuleConNome("inesistente").size());

        // ricerca per capienza minima
        List<Aula> perCapienzaMinima = gestore.getAuleConCapienzaMinima(999);
        assertEquals(1, perCapienzaMinima.size());
        assertTrue(perCapienzaMinima.contains(aula1));
        assertEquals(2, gestore.getAuleConCapienzaMinima(CAPIENZA_3).size());
        assertEquals(3, gestore.getAuleConCapienzaMinima(-1).size());
        assertEquals(0, gestore.getAuleConCapienzaMinima(1000000).size());

        // ricerca per edificio e piano
        assertEquals(2, gestore.getAuleIn(EDIFICIO_1).size());
        assertEquals(2, gestore.getAuleIn(EDIFICIO_1, PIANO_1).size());
        assertTrue(gestore.getAuleIn(EDIFICIO_1, 99).isEmpty());
        assertTrue(gestore.getAuleIn("INESISTENTE").isEmpty());
        assertTrue(gestore.getAuleIn("INESISTENTE", PIANO_1).isEmpty());

        List<Aula> auleInSorted = gestore.getAuleIn(EDIFICIO_1);
        auleInSorted.sort(new AulaComparator());
        assertEquals(auleInSorted, gestore.getAuleIn(EDIFICIO_1));

        // disponibilità
        LocalDate data = LocalDate.of(2026, 12, 10);
        LocalTime inizio = LocalTime.of(9, 0);
        LocalTime fine = LocalTime.of(10, 0);
        assertEquals(3, gestore.getAuleDisponibili(data, inizio, fine).size());
        List<Aula> auleDisponibiliSorted = gestore.getAuleDisponibili(data, inizio, fine);
        auleDisponibiliSorted.sort(new AulaComparator());

        auleOccupateStub = Collections.singletonList(aula1);
        List<Aula> disponibili = gestore.getAuleDisponibili(data, inizio, fine);
        assertEquals(2, disponibili.size());
        assertFalse(disponibili.contains(aula1));
        assertTrue(disponibili.contains(aula2));
        assertTrue(disponibili.contains(aula3));
    }

    /**
     * @test
     * @brief Metodo che testa modificaAula(...) su parametri non validi, modifica
     *        senza spostamento e spostamenti di edificio e/o piano
     *
     * ID: TC-GAL-04
     * Test item: modificaAula(Aula, String, String, int, int),
     *            getAule(),
     *            getAuleIn(String),
     *            getAuleIn(String, int),
     *            getEdifici().
     * Input: gestore.modificaAula(null, "Nome", "E1", 1, 50),
     *        gestore.modificaAula(aulaNonRegistrata, "NuovoNome", "E1", 1, 100),
     *        gestore.modificaAula(aula1, null, "E1", 1, 100),
     *        gestore.modificaAula(aula1, "NuovoNome", null, 1, 100),
     *        gestore.modificaAula(aula1, "NuovoNome", "E1", 1, 0),
     *        gestore.modificaAula(aula1, "NuovoNome", "E1", 1, -1),
     *        gestore.modificaAula(aula1, "AULA_1_MOD", EDIFICIO_1, PIANO_1, 500),
     *        gestore.modificaAula(aula1, "AULA_1_SPOST", "E3", 2, 500),
     *        gestore.modificaAula(aula1, "AULA_1_PIANO", "E3", 3, 500),
     *        gestore.modificaAula(aula2, "AULA_2_SPOST", "E3", 2, CAPIENZA_2).
     * Oracolo: false su aula nulla, aula non registrata, nome nullo, edificio
     *          nullo e capienza non positiva, con aula1 invariata (NOME_1,
     *          CAPIENZA_1);
     *          true su modifica senza spostamento (2 aule in E1);
     *          true su spostamento in E3 piano 2 (1 aula in E1, 1 aula in E3 piano 2);
     *          true su cambio del solo piano (E3 piano 2 vuoto, 1 aula in E3 piano 3);
     *          true su spostamento di aula2 con svuotamento e rimozione di E1
     *          (E1 vuoto, 2 aule in E3, 2 edifici).
     */
    @Test
    public void testModificaAula() {
        popola();
        Aula aulaNonRegistrata = new Aula("99", "NON_REGISTRATA", "E1", 1, 10);

        // parametri non validi: lo stato non deve cambiare
        assertFalse(gestore.modificaAula(null, "Nome", "E1", 1, 50));
        assertFalse(gestore.modificaAula(aulaNonRegistrata, "NuovoNome", "E1", 1, 100));
        assertFalse(gestore.modificaAula(aula1, null, "E1", 1, 100));
        assertFalse(gestore.modificaAula(aula1, "NuovoNome", null, 1, 100));
        assertFalse(gestore.modificaAula(aula1, "NuovoNome", "E1", 1, 0));
        assertFalse(gestore.modificaAula(aula1, "NuovoNome", "E1", 1, -1));
        assertEquals(NOME_1, aula1.getNome());
        assertEquals(CAPIENZA_1, aula1.getCapienza());

        // nessuno spostamento (stesso edificio e stesso piano)
        assertTrue(gestore.modificaAula(aula1, "AULA_1_MOD", EDIFICIO_1, PIANO_1, 500));
        assertEquals("AULA_1_MOD", aula1.getNome());
        assertEquals(500, aula1.getCapienza());
        assertEquals(2, gestore.getAuleIn(EDIFICIO_1).size());

        // spostamento di edificio e piano (E1 resta con aula2)
        assertTrue(gestore.modificaAula(aula1, "AULA_1_SPOST", "E3", 2, 500));
        assertEquals("E3", aula1.getEdificio());
        assertEquals(2, aula1.getPiano());
        assertEquals(1, gestore.getAuleIn(EDIFICIO_1).size());
        assertEquals(1, gestore.getAuleIn("E3", 2).size());

        // spostamento del solo piano nello stesso edificio (E3: 2 -> 3)
        assertTrue(gestore.modificaAula(aula1, "AULA_1_PIANO", "E3", 3, 500));
        assertEquals(3, aula1.getPiano());
        assertTrue(gestore.getAuleIn("E3", 2).isEmpty());
        assertEquals(1, gestore.getAuleIn("E3", 3).size());

        // lo spostamento di aula2 svuota E1, che viene rimosso
        assertTrue(gestore.modificaAula(aula2, "AULA_2_SPOST", "E3", 2, CAPIENZA_2));
        assertTrue(gestore.getAuleIn(EDIFICIO_1).isEmpty());
        assertEquals(2, gestore.getAuleIn("E3").size());
        assertEquals(2, gestore.getEdifici().size());
    }

    /**
     * @test
     * @brief Metodo che testa removeAula(aula), la rimozione a cascata delle
     *        prenotazioni e la rimozione degli edifici svuotati
     *
     * ID: TC-GAL-05
     * Test item: removeAula(Aula),
     *            getAule(),
     *            getEdifici().
     * Input: gestore.removeAula(null),
     *        gestore.removeAula(aulaNonRegistrata),
     *        gestore.removeAula(aula1),
     *        gestore.removeAula(aula2),
     *        gestore.removeAula(aula3).
     * Oracolo: false == gestore.removeAula(null),
     *          false == gestore.removeAula(aulaNonRegistrata),
     *          0 == prenotazioniRimosseCount,
     *          true == gestore.removeAula(aula1),
     *          1 == prenotazioniRimosseCount,
     *          aula1.equals(ultimaAulaRimossa),
     *          2 == gestore.getAule().size(),
     *          false == gestore.getAule().contains(aula1),
     *          2 == gestore.getEdifici().size(),
     *          true == gestore.removeAula(aula2) con svuotamento e rimozione di E1,
     *          1 == gestore.getEdifici().size(),
     *          true == gestore.removeAula(aula3),
     *          true == gestore.getEdifici().isEmpty().
     */
    @Test
    public void testRemoveAula() {
        popola();
        Aula aulaNonRegistrata = new Aula("99", "NON_REGISTRATA", "E1", 1, 10);

        assertFalse(gestore.removeAula(null));
        assertFalse(gestore.removeAula(aulaNonRegistrata));
        assertEquals(0, prenotazioniRimosseCount);

        // E1 resta con aula2
        assertTrue(gestore.removeAula(aula1));
        assertEquals(1, prenotazioniRimosseCount);
        assertEquals(aula1, ultimaAulaRimossa);
        assertEquals(2, gestore.getAule().size());
        assertFalse(gestore.getAule().contains(aula1));
        assertEquals(2, gestore.getEdifici().size());

        // la rimozione di aula2 svuota E1, che viene rimosso
        assertTrue(gestore.removeAula(aula2));
        assertEquals(2, prenotazioniRimosseCount);
        assertEquals(aula2, ultimaAulaRimossa);
        assertTrue(gestore.getAuleIn(EDIFICIO_1).isEmpty());
        assertEquals(1, gestore.getEdifici().size());

        assertTrue(gestore.removeAula(aula3));
        assertTrue(gestore.getAule().isEmpty());
        assertTrue(gestore.getEdifici().isEmpty());
    }

    /**
     * @test
     * @brief Metodo che testa fromRow(String) su righe valide, con spazi, duplicate e non valide
     *
     * ID: TC-GAL-06
     * Test item: fromRow(String),
     *            getAule(),
     *            getAulaConCodice(String).
     * Input: gestore.fromRow("  AB12345CD ;De Candia;E1; 0 ; 100 "),
     *        gestore.fromRow("EF67890GH;Aula Due;E2;1;50"),
     *        gestore.fromRow("EF67890GH;Aula Due;E2;1;50") (codice duplicato),
     *        gestore.fromRow("EF67890GH;Aula Due;E2;1"),
     *        gestore.fromRow("   ;Aula Due;E2;1;50"),
     *        gestore.fromRow("EF67890GH;;E2;1;50"),
     *        gestore.fromRow("EF67890GH;Aula Due;;1;50"),
     *        gestore.fromRow("EF67890GH;Aula Due;E2;x;50"),
     *        gestore.fromRow("EF67890GH;Aula Due;E2;1;0"),
     *        gestore.fromRow(null).
     * Oracolo: true == gestore.fromRow("  AB12345CD ;De Candia;E1; 0 ; 100 "),
     *          true == gestore.fromRow("EF67890GH;Aula Due;E2;1;50"),
     *          false su riga duplicata, con numero di campi errato, con campi
     *          testuali vuoti, con piano non numerico, con capienza non positiva
     *          e con riga nulla,
     *          2 == gestore.getAule().size(),
     *          true == gestore.getAule().contains(new Aula("AB12345CD", "De Candia", "E1", 0, 100)),
     *          null != gestore.getAulaConCodice("AB12345CD") (codice privato degli spazi),
     *          false == file.exists() (fromRow non salva).
     */
    @Test
    public void testFromRow() {
        // righe non valide
        assertFalse(gestore.fromRow(null));
        assertFalse(gestore.fromRow("EF67890GH;Aula Due;E2;1"));
        assertFalse(gestore.fromRow("   ;Aula Due;E2;1;50"));
        assertFalse(gestore.fromRow("EF67890GH;;E2;1;50"));
        assertFalse(gestore.fromRow("EF67890GH;Aula Due;;1;50"));
        assertFalse(gestore.fromRow("EF67890GH;Aula Due;E2;x;50"));
        assertFalse(gestore.fromRow("EF67890GH;Aula Due;E2;1;0"));
        assertTrue(gestore.getAule().isEmpty());

        // righe valide (la prima con spazi da eliminare)
        assertTrue(gestore.fromRow("  AB12345CD ;De Candia;E1; 0 ; 100 "));
        assertTrue(gestore.fromRow("EF67890GH;Aula Due;E2;1;50"));

        // codice duplicato
        assertFalse(gestore.fromRow("EF67890GH;Aula Due;E2;1;50"));

        assertEquals(2, gestore.getAule().size());
        assertTrue(gestore.getAule().contains(new Aula("AB12345CD", "De Candia", "E1", 0, 100)));
        assertNotNull(gestore.getAulaConCodice("AB12345CD"));
        assertFalse(file.exists());
    }

    /**
     * @test
     * @brief Metodo che testa il salvataggio su file tramite addAula, modificaAula e
     *        removeAula, anche su percorso non valido
     *
     * ID: TC-GAL-07
     * Test item: addAula(Aula),
     *            modificaAula(Aula, String, String, int, int),
     *            removeAula(Aula),
     *            salva().
     * Input: gestore.addAula(aula1),
     *        gestore.modificaAula(aula1, "AULA_1_MOD", EDIFICIO_1, PIANO_1, 500),
     *        gestore.removeAula(aula1),
     *        gestoreNonScrivibile.fromRow(aula1.toRow()),
     *        gestoreNonScrivibile.addAula(aula2),
     *        gestoreNonScrivibile.modificaAula(aulaCaricata, "AULA_1_ERR", EDIFICIO_1, PIANO_1, 500),
     *        gestoreNonScrivibile.removeAula(aulaCaricata).
     * Oracolo: true == gestore.addAula(aula1),
     *          2 == righeDopoAdd.size(),
     *          aula1.getIntestazione() == righeDopoAdd.get(0),
     *          aula1.toRow() == righeDopoAdd.get(1),
     *          true == gestore.modificaAula(aula1, "AULA_1_MOD", EDIFICIO_1, PIANO_1, 500),
     *          aula1.toRow() == righeDopoModifica.get(1),
     *          true == gestore.removeAula(aula1),
     *          0 == righeDopoRemove.size(),
     *          true == gestoreNonScrivibile.fromRow(aula1.toRow()),
     *          false == gestoreNonScrivibile.addAula(aula2),
     *          false == gestoreNonScrivibile.modificaAula(aulaCaricata, "AULA_1_ERR", EDIFICIO_1, PIANO_1, 500),
     *          false == gestoreNonScrivibile.removeAula(aulaCaricata).
     */
    @Test
    public void testSalvataggio() throws IOException {
        assertTrue(gestore.addAula(aula1));
        List<String> righeDopoAdd = leggiRighe();
        assertEquals(2, righeDopoAdd.size());
        assertEquals(aula1.getIntestazione(), righeDopoAdd.get(0));
        assertEquals(aula1.toRow(), righeDopoAdd.get(1));

        assertTrue(gestore.modificaAula(aula1, "AULA_1_MOD", EDIFICIO_1, PIANO_1, 500));
        List<String> righeDopoModifica = leggiRighe();
        assertEquals(2, righeDopoModifica.size());
        assertEquals(aula1.toRow(), righeDopoModifica.get(1));

        assertTrue(gestore.removeAula(aula1));
        assertEquals(0, leggiRighe().size());

        // percorso non scrivibile: salva() fallisce
        File percorsoNonScrivibile = new File(new File(cartella, "cartella_inesistente"), "aule.csv");
        GestoreAule gestoreNonScrivibile = new GestoreAule(prenotazioniStub, percorsoNonScrivibile.getPath());
        assertTrue(gestoreNonScrivibile.fromRow(aula1.toRow()));
        Aula aulaCaricata = gestoreNonScrivibile.getAulaConCodice(CODICE_1);
        assertNotNull(aulaCaricata);

        assertFalse(gestoreNonScrivibile.addAula(aula2));
        assertFalse(gestoreNonScrivibile.modificaAula(aulaCaricata, "AULA_1_ERR", EDIFICIO_1, PIANO_1, 500));
        assertFalse(gestoreNonScrivibile.removeAula(aulaCaricata));
    }
}