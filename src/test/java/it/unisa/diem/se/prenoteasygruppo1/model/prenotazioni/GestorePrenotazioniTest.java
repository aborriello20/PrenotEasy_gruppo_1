/**
 * @file GestorePrenotazioniTest.java
 * @brief Il file contiene la classe che testa la classe GestorePrenotazioni.
 */
package it.unisa.diem.se.prenoteasygruppo1.model.prenotazioni;

import it.unisa.diem.se.prenoteasygruppo1.model.aule.Aula;
import it.unisa.diem.se.prenoteasygruppo1.model.docenti.Docente;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Arrays;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import static org.junit.jupiter.api.Assertions.*;

/**
 * @brief Test della classe GestorePrenotazioni.
 *
 * I risolutori di aule e docenti sono espressi come lambda (le interfacce
 * hanno un solo metodo) e non servono altri stub. I test verificano il
 * comportamento dichiarato nella documentazione, non l'implementazione corrente.
 *
 * @see GestorePrenotazioni
 * @see Prenotazione
 */
public class GestorePrenotazioniTest {
    /** Cartella temporanea creata per i file CSV di test*/
    @TempDir
    File cartella;

    private File file;
    private GestorePrenotazioni gestore;

    private Aula aula1;
    private Aula aula2;
    private Docente docente1;
    private Docente docente2;

    /** Prenotazione di default: docente1, aula1, DATA_1, 9:00-11:00. */
    private Prenotazione base;

    private final TipoAttivita TIPO_1 = TipoAttivita.LEZIONE;
    private final String NOME_ATTIVITA_1 = "Ingegneria del Software";
    private final LocalDate DATA_1 = LocalDate.of(2026, 12, 10);
    private final LocalTime INIZIO_1 = LocalTime.of(9, 0);
    private final LocalTime FINE_1 = LocalTime.of(11, 0);

    /** 
     * @brief costruttore di default.
     */
    public GestorePrenotazioniTest() {
    }

    /**
     * @brief Crea aule, docenti, la prenotazione di default e il gestore (vuoto)
     *        con i risolutori basati su lambda.
     */
    @BeforeEach
    public void setUp() {
        aula1 = new Aula("1", "AULA_1", "E1", 1, 100);
        aula2 = new Aula("2", "AULA_2", "E1", 1, 50);
        docente1 = new Docente("Mario", "Rossi", "m.rossi@unisa.it");
        docente2 = new Docente("Anna Maria", "Bianchi", "am.bianchi@unisa.it");
        base = new Prenotazione(docente1, aula1, TIPO_1, NOME_ATTIVITA_1, DATA_1, INIZIO_1, FINE_1);

        file = new File(cartella, "prenotazioni.csv");
        gestore = new GestorePrenotazioni(file.getPath());
        gestore.setRisolutori(
                //se codice è 1 restituisce aula1, altrimenti aula2
                codice -> codice.equals("1") ? aula1 : codice.equals("2") ? aula2 : null,
                //se email coincide con quella di docente1 resituisce docente 1
                //se email coincide con quella di docente2 restituisce docente 2
                email -> email.equals(docente1.getEmail()) ? docente1
                        : email.equals(docente2.getEmail()) ? docente2 : null);
    }

    /**
     * @test
     * @brief Metodo che testa lo stato iniziale, addPrenotazione(Prenotazione) e il
     *        rifiuto delle prenotazioni in conflitto
     *
     * ID: TC-GPR-01
     * Test item: GestorePrenotazioni(String),
     *            addPrenotazione(Prenotazione),
     *            getPrenotazioni().
     * Input: gestore.getPrenotazioni(),
     *        gestore.addPrenotazione(base),
     *        gestore.addPrenotazione(stessa aula, altro docente, 10:00-12:00),
     *        gestore.addPrenotazione(stesso docente, altra aula, 10:00-12:00),
     *        gestore.addPrenotazione(stessa aula, 11:00-12:00),
     *        gestore.addPrenotazione(stessa aula, giorno successivo),
     *        gestore.addPrenotazione(altra aula e altro docente, 9:00-11:00).
     * Oracolo: true == gestore.getPrenotazioni().isEmpty(),
     *          true == gestore.addPrenotazione(base),
     *          false su conflitto di aula,
     *          false su conflitto di docente,
     *          true su fascia adiacente, su altra data e su aula e docente liberi,
     *          4 == gestore.getPrenotazioni().size().
     */
    @Test
    public void testAddPrenotazione() {
        assertTrue(gestore.getPrenotazioni().isEmpty());
        assertTrue(gestore.addPrenotazione(base));
        assertEquals(1, gestore.getPrenotazioni().size());

        // conflitto di aula 
        assertFalse(gestore.addPrenotazione(new Prenotazione(docente2, aula1, TIPO_1,
                NOME_ATTIVITA_1, DATA_1, LocalTime.of(10, 0), LocalTime.of(12, 0))));
        
        // conflitto di docente
        assertFalse(gestore.addPrenotazione(new Prenotazione(docente1, aula2, TIPO_1,
                NOME_ATTIVITA_1, DATA_1, LocalTime.of(10, 0), LocalTime.of(12, 0))));

        // fascia adiacente
        assertTrue(gestore.addPrenotazione(new Prenotazione(docente1, aula1, TIPO_1,
                NOME_ATTIVITA_1, DATA_1, FINE_1, LocalTime.of(12, 0))));
        // altra data
        assertTrue(gestore.addPrenotazione(new Prenotazione(docente1, aula1, TIPO_1,
                NOME_ATTIVITA_1, DATA_1.plusDays(1), INIZIO_1, FINE_1)));
        // aula e docenti liberi
        assertTrue(gestore.addPrenotazione(new Prenotazione(docente2, aula2, TIPO_1,
                NOME_ATTIVITA_1, DATA_1, INIZIO_1, FINE_1)));

        assertEquals(4, gestore.getPrenotazioni().size());
        assertTrue(gestore.searchPrenotazione(base));
    }

    /**
     * @test
     * @brief Metodo che testa addPrenotazione(Prenotazione, LocalDate) per le
     *        prenotazioni ricorrenti
     *
     * ID: TC-GPR-02
     * Test item: addPrenotazione(Prenotazione, LocalDate),
     *            getPrenotazioni().
     * Input: gestore.addPrenotazione(base, DATA_1 + 14 giorni),
     *        altro.addPrenotazione(base, DATA_1),
     *        conflitto.addPrenotazione(base, DATA_1 + 14 giorni) con conflitto
     *        sulla seconda occorrenza.
     * Oracolo: true == gestore.addPrenotazione(base, DATA_1 + 14 giorni),
     *          3 == gestore.getPrenotazioni().size() (DATA_1, +7, +14),
     *          true == gestore.searchPrenotazione(occorrenza a +7 e a +14),
     *          true e 1 occorrenza con dataDiFine == data iniziale,
     *          false e nessuna occorrenza inserita con conflitto su una occorrenza.
     */
    @Test
    public void testAddPrenotazioneRicorrente() {
        assertTrue(gestore.addPrenotazione(base, DATA_1.plusDays(14)));
        assertEquals(3, gestore.getPrenotazioni().size());
        assertTrue(gestore.searchPrenotazione(new Prenotazione(docente1, aula1, TIPO_1,
                NOME_ATTIVITA_1, DATA_1.plusDays(7), INIZIO_1, FINE_1)));
        assertTrue(gestore.searchPrenotazione(new Prenotazione(docente1, aula1, TIPO_1,
                NOME_ATTIVITA_1, DATA_1.plusDays(14), INIZIO_1, FINE_1)));

        GestorePrenotazioni altro = new GestorePrenotazioni(file.getPath());
        assertTrue(altro.addPrenotazione(base, DATA_1));
        assertEquals(1, altro.getPrenotazioni().size());

        GestorePrenotazioni conflitto = new GestorePrenotazioni(file.getPath());
        assertTrue(conflitto.addPrenotazione(new Prenotazione(docente2, aula1, TIPO_1,
                NOME_ATTIVITA_1, DATA_1.plusDays(7), INIZIO_1, FINE_1)));
        assertFalse(conflitto.addPrenotazione(base, DATA_1.plusDays(14)));
        assertEquals(1, conflitto.getPrenotazioni().size());
    }

    /**
     * @test
     * @brief Metodo che testa modificaPrenotazione(...) con modifica valida e in
     *        conflitto
     *
     * ID: TC-GPR-03
     * Test item: modificaPrenotazione(Prenotazione, Docente, Aula, TipoAttivita,
     *                                 String, LocalDate, LocalTime, LocalTime),
     *            searchPrenotazione(Prenotazione).
     * Input: gestore.modificaPrenotazione(p2, docente2, aula1, ..., 9:00-11:00),
     *        gestore.modificaPrenotazione(base, docente1, aula1, ..., 14:00-16:00).
     * Oracolo: false se la nuova fascia è in conflitto con base,
     *          true == gestore.searchPrenotazione(p2) dopo la modifica fallita
     *          (la prenotazione originale viene ripristinata),
     *          2 == gestore.getPrenotazioni().size(),
     *          true su modifica valida,
     *          false == gestore.searchPrenotazione(base),
     *          true == gestore.searchPrenotazione(nuova prenotazione).
     */
    @Test
    public void testModificaPrenotazione() {
        Prenotazione p2 = new Prenotazione(docente2, aula2, TIPO_1, NOME_ATTIVITA_1, DATA_1, INIZIO_1, FINE_1);
        assertTrue(gestore.addPrenotazione(base));
        assertTrue(gestore.addPrenotazione(p2));

        // conflitto: p2 verrebbe spostata nell'aula di base alla stessa ora
        assertFalse(gestore.modificaPrenotazione(p2, docente2, aula1, TIPO_1,
                NOME_ATTIVITA_1, DATA_1, INIZIO_1, FINE_1));
        assertTrue(gestore.searchPrenotazione(p2));
        assertEquals(2, gestore.getPrenotazioni().size());

        // modifica valida
        assertTrue(gestore.modificaPrenotazione(base, docente1, aula1, TIPO_1,
                NOME_ATTIVITA_1, DATA_1, LocalTime.of(14, 0), LocalTime.of(16, 0)));
        assertFalse(gestore.searchPrenotazione(base));
        assertTrue(gestore.searchPrenotazione(new Prenotazione(docente1, aula1, TIPO_1,
                NOME_ATTIVITA_1, DATA_1, LocalTime.of(14, 0), LocalTime.of(16, 0))));
        assertEquals(2, gestore.getPrenotazioni().size());
    }

    /**
     * @test
     * @brief Metodo che testa removePrenotazione(Prenotazione) e le rimozioni per
     *        docente e per aula
     *
     * ID: TC-GPR-04
     * Test item: removePrenotazione(Prenotazione),
     *            removePrenotazioni(Docente),
     *            removePrenotazioni(Aula),
     *            getPrenotazioni().
     * Input: gestore.removePrenotazione(nonPresente),
     *        gestore.removePrenotazione(base),
     *        gestore.removePrenotazioni(docente2),
     *        gestore.removePrenotazioni(aula2).
     * Oracolo: false == gestore.removePrenotazione(nonPresente),
     *          true == gestore.removePrenotazione(base),
     *          true == gestore.removePrenotazioni(docente2) e nessuna
     *          prenotazione di docente2 rimasta,
     *          true == gestore.removePrenotazioni(aula2) e nessuna
     *          prenotazione in aula2 rimasta,
     *          1 == gestore.getPrenotazioni().size().
     */
    @Test
    public void testRimozioni() {
        Prenotazione p2 = new Prenotazione(docente2, aula1, TIPO_1, NOME_ATTIVITA_1, DATA_1,
                LocalTime.of(12, 0), LocalTime.of(13, 0));
        Prenotazione p3 = new Prenotazione(docente1, aula2, TIPO_1, NOME_ATTIVITA_1, DATA_1,
                LocalTime.of(14, 0), LocalTime.of(15, 0));
        Prenotazione p4 = new Prenotazione(docente1, aula1, TIPO_1, NOME_ATTIVITA_1,
                DATA_1.plusDays(1), INIZIO_1, FINE_1);
        Prenotazione nonPresente = new Prenotazione(docente2, aula2, TIPO_1, NOME_ATTIVITA_1,
                DATA_1, INIZIO_1, FINE_1);
        assertTrue(gestore.addPrenotazione(base));
        assertTrue(gestore.addPrenotazione(p2));
        assertTrue(gestore.addPrenotazione(p3));
        assertTrue(gestore.addPrenotazione(p4));

        assertFalse(gestore.removePrenotazione(nonPresente));
        assertEquals(4, gestore.getPrenotazioni().size());

        assertTrue(gestore.removePrenotazione(base));
        assertFalse(gestore.searchPrenotazione(base));
        assertEquals(3, gestore.getPrenotazioni().size());

        assertTrue(gestore.removePrenotazioni(docente2));
        assertTrue(gestore.getPrenotazioniConDocente(docente2).isEmpty());

        assertTrue(gestore.removePrenotazioni(aula2));
        assertFalse(gestore.searchPrenotazione(p3));

        assertEquals(1, gestore.getPrenotazioni().size());
        assertTrue(gestore.searchPrenotazione(p4));
    }

    /**
     * @test
     * @brief Metodo che testa le ricerche per prenotazione, per fascia oraria, per
     *        docente e per aula, e getAuleOccupate(LocalDate, LocalTime, LocalTime)
     *
     * ID: TC-GPR-05
     * Test item: searchPrenotazione(Prenotazione),
     *            searchPrenotazione(LocalDate, LocalTime, LocalTime),
     *            getPrenotazioniConDocente(Docente),
     *            getPrenotazioniConAula(Aula),
     *            getAuleOccupate(LocalDate, LocalTime, LocalTime).
     * Input: gestore.searchPrenotazione(base), gestore.searchPrenotazione(nonPresente),
     *        gestore.searchPrenotazione(DATA_1, 10:00, 12:00),
     *        gestore.searchPrenotazione(DATA_1, 11:00, 12:00),
     *        gestore.searchPrenotazione(DATA_1 + 1, 10:00, 12:00),
     *        gestore.getPrenotazioniConDocente(docente1 / docente2),
     *        gestore.getPrenotazioniConAula(aula1 / aula2),
     *        gestore.getAuleOccupate(DATA_1, 10:00, 12:00),
     *        gestore.getAuleOccupate(DATA_1, 11:00, 12:00),
     *        gestore.getAuleOccupate(DATA_1 + 1, 10:00, 12:00).
     * Oracolo: true su prenotazione presente, false su non presente,
     *          [base] per la fascia sovrapposta, vuota per fascia adiacente e
     *          per altra data,
     *          1 prenotazione per docente1, 0 per docente2,
     *          [base] per aula1, vuota per aula2,
     *          [aula1] == getAuleOccupate sulla fascia sovrapposta,
     *          lista vuota per fascia adiacente e per altra data.
     */
    @Test
    public void testRicerche() {
        assertTrue(gestore.addPrenotazione(base));

        assertTrue(gestore.searchPrenotazione(base));
        assertFalse(gestore.searchPrenotazione(new Prenotazione(docente2, aula2, TIPO_1,
                NOME_ATTIVITA_1, DATA_1, INIZIO_1, FINE_1)));

        List<Prenotazione> sovrapposte = gestore.searchPrenotazione(
                DATA_1, LocalTime.of(10, 0), LocalTime.of(12, 0));
        assertEquals(1, sovrapposte.size());
        assertTrue(sovrapposte.contains(base));
        assertTrue(gestore.searchPrenotazione(DATA_1, FINE_1, LocalTime.of(12, 0)).isEmpty());
        assertTrue(gestore.searchPrenotazione(
                DATA_1.plusDays(1), LocalTime.of(10, 0), LocalTime.of(12, 0)).isEmpty());

        assertEquals(1, gestore.getPrenotazioniConDocente(docente1).size());
        assertTrue(gestore.getPrenotazioniConDocente(docente2).isEmpty());

        assertEquals(Arrays.asList(base), gestore.getPrenotazioniConAula(aula1));
        assertTrue(gestore.getPrenotazioniConAula(aula2).isEmpty());

        assertEquals(Arrays.asList(aula1),
                gestore.getAuleOccupate(DATA_1, LocalTime.of(10, 0), LocalTime.of(12, 0)));
        assertTrue(gestore.getAuleOccupate(DATA_1, FINE_1, LocalTime.of(12, 0)).isEmpty());
        assertTrue(gestore.getAuleOccupate(
                DATA_1.plusDays(1), LocalTime.of(10, 0), LocalTime.of(12, 0)).isEmpty());
    }

    /**
     * @test
     * @brief Metodo che testa isRicorrente, inizioRicorrenza e fineRicorrenza,
     *        incluse le prenotazioni singole e le ricorrenze con una sola occorrenza.
     *
     * ID: TC-GPR-06
     * Test item: isRicorrente(Prenotazione),
     *            inizioRicorrenza(Prenotazione),
     *            fineRicorrenza(Prenotazione),
     *            getPrenotazioni().
     * Input: gestore.addPrenotazione(base, DATA_1 + 14 giorni),
     *        gestore.addPrenotazione(singola),
     *        gestore.isRicorrente(base),
     *        gestore.isRicorrente(centrale),
     *        gestore.isRicorrente(ultima),
     *        gestore.isRicorrente(singola),
     *        gestore.inizioRicorrenza(base),
     *        gestore.inizioRicorrenza(centrale),
     *        gestore.inizioRicorrenza(ultima),
     *        gestore.inizioRicorrenza(singola),
     *        gestore.fineRicorrenza(base),
     *        gestore.fineRicorrenza(centrale),
     *        gestore.fineRicorrenza(ultima),
     *        gestore.fineRicorrenza(singola),
     *        singolaRicorrenza.addPrenotazione(base, DATA_1).
     * Oracolo: 4 == gestore.getPrenotazioni().size(),
     *          true == isRicorrente per prima, centrale e ultima occorrenza,
     *          false == isRicorrente(singola),
     *          DATA_1 == inizioRicorrenza(base),
     *          DATA_1 == inizioRicorrenza(centrale),
     *          DATA_1 == inizioRicorrenza(ultima),
     *          data della singola == inizioRicorrenza(singola),
     *          DATA_1 + 14 == fineRicorrenza(base),
     *          DATA_1 + 14 == fineRicorrenza(centrale),
     *          DATA_1 + 14 == fineRicorrenza(ultima),
     *          data della singola == fineRicorrenza(singola),
     *          1 == singolaRicorrenza.getPrenotazioni().size() e
     *          DATA_1 == inizioRicorrenza(base) == fineRicorrenza(base) con dataDiFine == DATA_1.
     */
    @Test
    public void testRicorrenza() {
        LocalDate dataSingola = DATA_1.plusDays(3);
        Prenotazione centrale = new Prenotazione(docente1, aula1, TIPO_1, NOME_ATTIVITA_1,
                DATA_1.plusDays(7), INIZIO_1, FINE_1);
        Prenotazione ultima = new Prenotazione(docente1, aula1, TIPO_1, NOME_ATTIVITA_1,
                DATA_1.plusDays(14), INIZIO_1, FINE_1);
        Prenotazione singola = new Prenotazione(docente2, aula2, TipoAttivita.SEMINARIO,
                "Seminario", dataSingola, INIZIO_1, FINE_1);

        assertTrue(gestore.addPrenotazione(base, DATA_1.plusDays(14)));
        assertTrue(gestore.addPrenotazione(singola));
        assertEquals(4, gestore.getPrenotazioni().size());

        assertTrue(gestore.isRicorrente(base));
        assertTrue(gestore.isRicorrente(centrale));
        assertTrue(gestore.isRicorrente(ultima));
        assertFalse(gestore.isRicorrente(singola));

        assertEquals(DATA_1, gestore.inizioRicorrenza(base));
        assertEquals(DATA_1, gestore.inizioRicorrenza(centrale));
        assertEquals(DATA_1, gestore.inizioRicorrenza(ultima));
        assertEquals(dataSingola, gestore.inizioRicorrenza(singola));

        assertEquals(DATA_1.plusDays(14), gestore.fineRicorrenza(base));
        assertEquals(DATA_1.plusDays(14), gestore.fineRicorrenza(centrale));
        assertEquals(DATA_1.plusDays(14), gestore.fineRicorrenza(ultima));
        assertEquals(dataSingola, gestore.fineRicorrenza(singola));

        // Ricorrenza con una sola occorrenza (dataDiFine == data iniziale)
        GestorePrenotazioni singolaRicorrenza = new GestorePrenotazioni(file.getPath());
        singolaRicorrenza.setRisolutori(
                codice -> codice.equals("1") ? aula1 : codice.equals("2") ? aula2 : null,
                email -> email.equals(docente1.getEmail()) ? docente1
                        : email.equals(docente2.getEmail()) ? docente2 : null);
        assertTrue(singolaRicorrenza.addPrenotazione(base, DATA_1));
        assertEquals(1, singolaRicorrenza.getPrenotazioni().size());
        assertEquals(DATA_1, singolaRicorrenza.inizioRicorrenza(base));
        assertEquals(DATA_1, singolaRicorrenza.fineRicorrenza(base));
    }

    /**
     * @test
     * @brief Metodo che testa fromRow(String) su righe valide, con aula o docente
     *        sconosciuti, in conflitto e non valide
     *
     * ID: TC-GPR-07
     * Test item: fromRow(String),
     *            getPrenotazioni().
     * Input: gestore.fromRow(null),
     *        gestore.fromRow("riga;incompleta"),
     *        gestore.fromRow(riga con aula sconosciuta),
     *        gestore.fromRow(riga con docente sconosciuto),
     *        gestore.fromRow(base.toRow()),
     *        gestore.fromRow(base.toRow()) (stessa riga, in conflitto).
     * Oracolo: false su riga nulla, incompleta, con aula sconosciuta e con
     *          docente sconosciuto,
     *          true == gestore.fromRow(base.toRow()),
     *          false sulla stessa riga inserita due volte,
     *          1 == gestore.getPrenotazioni().size(),
     *          true == gestore.searchPrenotazione(base),
     *          false == file.exists() (fromRow non salva).
     */
    @Test
    public void testFromRow() {
        String riga = base.toRow();

        assertFalse(gestore.fromRow(null));
        assertFalse(gestore.fromRow("riga;incompleta"));
        assertFalse(gestore.fromRow(riga.replace(";1;", ";99;")));
        assertFalse(gestore.fromRow(riga.replace(docente1.getEmail(), "sconosciuto@unisa.it")));
        assertTrue(gestore.getPrenotazioni().isEmpty());

        assertTrue(gestore.fromRow(riga));
        assertFalse(gestore.fromRow(riga));

        assertEquals(1, gestore.getPrenotazioni().size());
        assertTrue(gestore.searchPrenotazione(base));
        assertFalse(file.exists());
    }

    /**
     * @test
     * @brief Metodo che testa il salvataggio su file tramite add, modifica e
     *        rimozione, anche su percorso non valido
     *
     * ID: TC-GPR-08
     * Test item: addPrenotazione(Prenotazione),
     *            modificaPrenotazione(...),
     *            removePrenotazione(Prenotazione),
     *            salva().
     * Input: gestore.addPrenotazione(base),
     *        gestore.modificaPrenotazione(base, ..., 14:00-16:00),
     *        gestore.removePrenotazione(modificata),
     *        gestoreNonScrivibile.addPrenotazione(base).
     * Oracolo: 2 == righeDopoAdd.size(),
     *          base.getIntestazione() == righeDopoAdd.get(0),
     *          base.toRow() == righeDopoAdd.get(1),
     *          modificata.toRow() == righeDopoModifica.get(1),
     *          0 == righe dopo la rimozione,
     *          false == gestoreNonScrivibile.addPrenotazione(base).
     */
    @Test
    public void testSalvataggio() throws IOException {
        assertTrue(gestore.addPrenotazione(base));
        List<String> righe = Files.readAllLines(file.toPath());
        assertEquals(2, righe.size());
        assertEquals(base.getIntestazione(), righe.get(0));
        assertEquals(base.toRow(), righe.get(1));

        Prenotazione modificata = new Prenotazione(docente1, aula1, TIPO_1, NOME_ATTIVITA_1,
                DATA_1, LocalTime.of(14, 0), LocalTime.of(16, 0));
        assertTrue(gestore.modificaPrenotazione(base, docente1, aula1, TIPO_1,
                NOME_ATTIVITA_1, DATA_1, LocalTime.of(14, 0), LocalTime.of(16, 0)));
        righe = Files.readAllLines(file.toPath());
        assertEquals(2, righe.size());
        assertEquals(modificata.toRow(), righe.get(1));

        assertTrue(gestore.removePrenotazione(modificata));
        assertEquals(0, Files.readAllLines(file.toPath()).size());

        File percorso = new File(new File(cartella, "cartella_inesistente"), "prenotazioni.csv");
        assertFalse(new GestorePrenotazioni(percorso.getPath()).addPrenotazione(base));
    }
    
    /**
     * @test
     * @brief Metodo che testa removePrenotazioneESuccessive(Prenotazione) partendo
     *        da un'occorrenza centrale, dalla prima e dall'ultima di una ricorrenza
     *
     * ID: TC-GPR-09
     * Test item: removePrenotazioneESuccessive(Prenotazione),
     *            getPrenotazioni().
     * Input: gestore.addPrenotazione(base, DATA_1 + 21 giorni),
     *        gestore.removePrenotazioneESuccessive(occorrenza a +14),
     *        gestore.removePrenotazioneESuccessive(occorrenza a +7),
     *        gestore.removePrenotazioneESuccessive(base).
     * Oracolo: 4 == gestore.getPrenotazioni().size() dopo l'inserimento,
     *          true e rimangono le occorrenze a DATA_1 e +7 (le precedenti non
     *          vengono toccate) partendo da +14,
     *          true e rimane solo base partendo da +7,
     *          true e 0 prenotazioni rimaste partendo dalla prima.
     */
    @Test
    public void testRemovePrenotazioneESuccessive() {
        Prenotazione seconda = new Prenotazione(docente1, aula1, TIPO_1, NOME_ATTIVITA_1,
                DATA_1.plusDays(7), INIZIO_1, FINE_1);
        Prenotazione terza = new Prenotazione(docente1, aula1, TIPO_1, NOME_ATTIVITA_1,
                DATA_1.plusDays(14), INIZIO_1, FINE_1);
        Prenotazione quarta = new Prenotazione(docente1, aula1, TIPO_1, NOME_ATTIVITA_1,
                DATA_1.plusDays(21), INIZIO_1, FINE_1);

        assertTrue(gestore.addPrenotazione(base, DATA_1.plusDays(21)));
        assertEquals(4, gestore.getPrenotazioni().size());

        // dalla terza occorrenza: rimuove terza e quarta, restano base e seconda
        assertTrue(gestore.removePrenotazioneESuccessive(terza));
        assertEquals(2, gestore.getPrenotazioni().size());
        assertTrue(gestore.searchPrenotazione(base));
        assertTrue(gestore.searchPrenotazione(seconda));
        assertFalse(gestore.searchPrenotazione(terza));
        assertFalse(gestore.searchPrenotazione(quarta));

        // dalla seconda occorrenza: resta solo base
        assertTrue(gestore.removePrenotazioneESuccessive(seconda));
        assertEquals(1, gestore.getPrenotazioni().size());
        assertTrue(gestore.searchPrenotazione(base));

        // dalla prima occorrenza: non resta nulla
        assertTrue(gestore.removePrenotazioneESuccessive(base));
        assertTrue(gestore.getPrenotazioni().isEmpty());
    }

    /**
     * @test
     * @brief Metodo che testa removePrenotazioneESuccessive(Prenotazione) su
     *        prenotazioni non registrate, singole, e su prenotazioni dello stesso
     *        gruppo che non fanno parte della catena settimanale
     *
     * ID: TC-GPR-10
     * Test item: removePrenotazioneESuccessive(Prenotazione),
     *            getPrenotazioni().
     * Input: gestore.removePrenotazioneESuccessive(nonPresente),
     *        gestore.removePrenotazioneESuccessive(nonPresenteStessoGruppo),
     *        gestore.removePrenotazioneESuccessive(singola),
     *        gestore.removePrenotazioneESuccessive(base) con base ricorrente e
     *        con una prenotazione estranea alla catena (stessi docente, aula,
     *        tipo e nome, ma altra fascia oraria e data non multipla di 7 giorni),
     *        gestore.removePrenotazioneESuccessive(base) già rimossa.
     * Oracolo: false su prenotazione non registrata e nessuna modifica,
     *          false su prenotazione non registrata con stesso gruppo di una registrata,
     *          true su prenotazione singola, che sparisce lasciando le altre,
     *          true su base, la prenotazione estranea alla catena resta registrata,
     *          false se si richiama il metodo sulla stessa prenotazione.
     */
    @Test
    public void testRemovePrenotazioneESuccessiveCasiParticolari() {
        Prenotazione nonPresente = new Prenotazione(docente2, aula2, TIPO_1, NOME_ATTIVITA_1,
                DATA_1, INIZIO_1, FINE_1);
        Prenotazione singola = new Prenotazione(docente2, aula2, TipoAttivita.SEMINARIO,
                "Seminario", DATA_1.plusDays(3), INIZIO_1, FINE_1);
        Prenotazione estranea = new Prenotazione(docente1, aula1, TIPO_1, NOME_ATTIVITA_1,
                DATA_1.plusDays(8), LocalTime.of(14, 0), LocalTime.of(16, 0));
        Prenotazione nonPresenteStessoGruppo = new Prenotazione(docente1, aula1, TIPO_1,
                NOME_ATTIVITA_1, DATA_1.plusDays(28), INIZIO_1, FINE_1);

        assertTrue(gestore.addPrenotazione(base, DATA_1.plusDays(14)));
        assertTrue(gestore.addPrenotazione(singola));
        assertTrue(gestore.addPrenotazione(estranea));
        assertEquals(5, gestore.getPrenotazioni().size());

        assertFalse(gestore.removePrenotazioneESuccessive(nonPresente));
        assertFalse(gestore.removePrenotazioneESuccessive(nonPresenteStessoGruppo));
        assertEquals(5, gestore.getPrenotazioni().size());

        // prenotazione singola: viene rimossa solo lei
        assertTrue(gestore.removePrenotazioneESuccessive(singola));
        assertFalse(gestore.searchPrenotazione(singola));
        assertEquals(4, gestore.getPrenotazioni().size());

        // ricorrenza: la prenotazione estranea alla catena non deve essere rimossa
        assertTrue(gestore.removePrenotazioneESuccessive(base));
        assertEquals(1, gestore.getPrenotazioni().size());
        assertTrue(gestore.searchPrenotazione(estranea));

        // seconda rimozione della stessa prenotazione
        assertFalse(gestore.removePrenotazioneESuccessive(base));
        assertEquals(1, gestore.getPrenotazioni().size());
    }

    /**
     * @test
     * @brief Metodo che testa la persistenza di removePrenotazioneESuccessive e
     *        il comportamento in caso di errore di scrittura
     *
     * ID: TC-GPR-11
     * Test item: removePrenotazioneESuccessive(Prenotazione),
     *            salva(),
     *            fromRow(String).
     * Input: gestore.addPrenotazione(base, DATA_1 + 14 giorni),
     *        gestore.addPrenotazione(singola),
     *        gestore.removePrenotazioneESuccessive(seconda),
     *        gestoreNonScrivibile.fromRow(riga) per tutte le occorrenze,
     *        gestoreNonScrivibile.removePrenotazioneESuccessive(base).
     * Oracolo: 2 == righe.size() dopo la rimozione (intestazione e base)...
     *          e righe che contengono base.toRow() e singola.toRow(),
     *          false == gestoreNonScrivibile.removePrenotazioneESuccessive(base),
     *          3 == gestoreNonScrivibile.getPrenotazioni().size() (ripristino
     *          dello stato in memoria quando il salvataggio fallisce).
     */
    @Test
    public void testRemovePrenotazioneESuccessiveSalvataggio() throws IOException {
        Prenotazione seconda = new Prenotazione(docente1, aula1, TIPO_1, NOME_ATTIVITA_1,
                DATA_1.plusDays(7), INIZIO_1, FINE_1);
        Prenotazione terza = new Prenotazione(docente1, aula1, TIPO_1, NOME_ATTIVITA_1,
                DATA_1.plusDays(14), INIZIO_1, FINE_1);
        Prenotazione singola = new Prenotazione(docente2, aula2, TipoAttivita.SEMINARIO,
                "Seminario", DATA_1.plusDays(3), INIZIO_1, FINE_1);

        assertTrue(gestore.addPrenotazione(base, DATA_1.plusDays(14)));
        assertTrue(gestore.addPrenotazione(singola));

        assertTrue(gestore.removePrenotazioneESuccessive(seconda));
        List<String> righe = Files.readAllLines(file.toPath());
        assertEquals(3, righe.size()); // intestazione, base e singola
        assertTrue(righe.contains(base.toRow()));
        assertTrue(righe.contains(singola.toRow()));
        assertFalse(righe.contains(seconda.toRow()));
        assertFalse(righe.contains(terza.toRow()));

        // errore di scrittura: lo stato in memoria deve restare invariato
        File percorso = new File(new File(cartella, "cartella_inesistente"), "prenotazioni.csv");
        GestorePrenotazioni nonScrivibile = new GestorePrenotazioni(percorso.getPath());
        nonScrivibile.setRisolutori(
                codice -> codice.equals("1") ? aula1 : codice.equals("2") ? aula2 : null,
                email -> email.equals(docente1.getEmail()) ? docente1
                        : email.equals(docente2.getEmail()) ? docente2 : null);
        assertTrue(nonScrivibile.fromRow(base.toRow()));
        assertTrue(nonScrivibile.fromRow(seconda.toRow()));
        assertTrue(nonScrivibile.fromRow(terza.toRow()));

        assertFalse(nonScrivibile.removePrenotazioneESuccessive(base));
        assertEquals(3, nonScrivibile.getPrenotazioni().size());
        assertTrue(nonScrivibile.searchPrenotazione(base));
        assertTrue(nonScrivibile.searchPrenotazione(seconda));
        assertTrue(nonScrivibile.searchPrenotazione(terza));
    }
}