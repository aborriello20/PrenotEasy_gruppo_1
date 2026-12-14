/**
 * @file IntegrazioneDelModelloTest.java
 * @brief Questo file contiene i test di integrazione tra i moduli principali del package @c model.
 *
 * @details Verifica il funzionamento di @c GestoreDocenti, @c GestoreAule,
 * @c GestorePrenotazioni e @c GestoreCaricamenti su file CSV.
 */
package it.unisa.diem.se.prenoteasygruppo1.model;
import it.unisa.diem.se.prenoteasygruppo1.model.aule.Aula;
import it.unisa.diem.se.prenoteasygruppo1.model.aule.GestoreAule;
import it.unisa.diem.se.prenoteasygruppo1.model.docenti.Docente;
import it.unisa.diem.se.prenoteasygruppo1.model.docenti.GestoreDocenti;
import it.unisa.diem.se.prenoteasygruppo1.model.persistenza.GestoreCaricamenti;
import it.unisa.diem.se.prenoteasygruppo1.model.prenotazioni.GestorePrenotazioni;
import it.unisa.diem.se.prenoteasygruppo1.model.prenotazioni.Prenotazione;
import it.unisa.diem.se.prenoteasygruppo1.model.prenotazioni.TipoAttivita;
import java.io.File;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import static org.junit.jupiter.api.Assertions.*;

/**
 * @class IntegrazioneDelModelloTest
 * @brief Suite di test di integrazione JUnit 5 per i componenti del modello e della persistenza.
 *
 * @details A differenza degli unit test isolati tramite stub, questa classe collega
 * le implementazioni reali dei gestori di dominio e verifica le interazioni tra moduli
 * e il salvataggio/ricaricamento effettivo su file CSV temporanei.
 *
 * @see GestorePrenotazioni
 * @see GestoreAule
 * @see GestoreDocenti
 * @see GestoreCaricamenti
 */
public class IntegrazioneDelModelloTest {

    /** Cartella temporanea creata da JUnit per i file CSV di test. */
    @TempDir
    File cartella;

    private String fileDocenti;      
    private String fileAule;        
    private String filePrenotazioni; 

    private GestorePrenotazioni gestorePrenotazioni; 
    private GestoreAule gestoreAule;                 
    private GestoreDocenti gestoreDocenti;           

    private Docente docente;   
    private Docente docente2;  
    private Aula aula;         
    private LocalDate data;    
    private LocalTime inizio;  
    private LocalTime fine;

    /**
     * @brief Costruttore di default.
     */
    public IntegrazioneDelModelloTest() {
    }
    
    /**
     * @brief Inizializza i gestori e i file CSV temporanei prima di ogni test.
     *
     * @details Istanzia @c GestorePrenotazioni, @c GestoreAule e @c GestoreDocenti
     * collegandoli tra loro tramite le rispettive interfacce e imposta i risolutori
     * con @c setRisolutori(RisolutoreAule,RisolutoreDocenti) . Popola infine
     * l'anagrafica iniziale con due docenti e un'aula.
     */
    @BeforeEach
    public void setUp() {
        fileDocenti = new File(cartella, "docenti.csv").getAbsolutePath();
        fileAule = new File(cartella, "aule.csv").getAbsolutePath();
        filePrenotazioni = new File(cartella, "prenotazioni.csv").getAbsolutePath();

        gestorePrenotazioni = new GestorePrenotazioni(filePrenotazioni);
        gestoreAule = new GestoreAule(gestorePrenotazioni, fileAule);
        gestoreDocenti = new GestoreDocenti(gestorePrenotazioni, fileDocenti);
        gestorePrenotazioni.setRisolutori(gestoreAule, gestoreDocenti);

        docente = new Docente("Mario", "Rossi", "m.rossi@unisa.it");
        docente2 = new Docente("Anna", "Bianchi", "a.bianchi@unisa.it");
        aula = new Aula("A101", "Aula 101", "Edificio F", 1, 100);

        gestoreDocenti.addDocente(docente);
        gestoreDocenti.addDocente(docente2);
        gestoreAule.addAula(aula);

        data = LocalDate.of(2026, 12, 20);
        inizio = LocalTime.of(9, 0);
        fine = LocalTime.of(11, 0);
    }

    /**
     * @brief Ripulisce i riferimenti al termine di ogni test.
     */
    @AfterEach
    public void tearDown() {
        gestorePrenotazioni = null;
        gestoreAule = null;
        gestoreDocenti = null;
        docente = null;
        docente2 = null;
        aula = null;
    }

    /**
     * @brief Verifica l'aggiornamento della disponibilità di un'aula dopo una prenotazione.
     *
     * @details
     * ID: TC-IT-01
     * Test item: GestoreAule::getAuleDisponibili(LocalDate, LocalTime, LocalTime),
     *            GestorePrenotazioni::addPrenotazione(Prenotazione).
     * Input: Inserimento di una prenotazione su @p aula nella fascia @p inizio-@p fine in @p data.
     * Oracolo: @p aula è presente in @c getAuleDisponibili prima dell'inserimento e
     *          assente dopo l'inserimento.
     */
    @Test
    public void testDisponibilitaAulaDopoPrenotazione() {
        assertTrue(gestoreAule.getAuleDisponibili(data, inizio, fine).contains(aula));

        Prenotazione p = new Prenotazione(
                docente, aula, TipoAttivita.LEZIONE, "Ingegneria del Software", data, inizio, fine);
        assertTrue(gestorePrenotazioni.addPrenotazione(p));

        assertFalse(gestoreAule.getAuleDisponibili(data, inizio, fine).contains(aula));
    }

    /**
     * @brief Verifica la cancellazione delle prenotazioni associate a un'aula alla rimozione di quest'ultima.
     *
     * @details
     * ID: TC-IT-02
     * Test item: GestoreAule::removeAula(Aula), IntPrenotazioniAule::removePrenotazioni(Aula).
     * Input: Inserimento di una prenotazione su @p aula seguito da @c gestoreAule.removeAula(aula).
     * Oracolo: @c removeAula ritorna @c true, @c getAulaConCodice("A101") ritorna @c null
     *          e @c gestorePrenotazioni.getPrenotazioni() risulta vuoto.
     */
    @Test
    public void testRimozioneAulaEliminaPrenotazioniAssociate() {
        Prenotazione p = new Prenotazione(
                docente, aula, TipoAttivita.ESAME, "Appello IS", data, inizio, fine);
        assertTrue(gestorePrenotazioni.addPrenotazione(p));

        assertTrue(gestoreAule.removeAula(aula));
        assertNull(gestoreAule.getAulaConCodice("A101"));
        assertTrue(gestorePrenotazioni.getPrenotazioni().isEmpty());
    }
    
    /**
     * @brief Verifica la cancellazione delle prenotazioni di un docente alla rimozione di quel docente.
     *
     * @details
     * ID: TC-IT-03
     * Test item: GestoreDocenti::removeDocente(Docente), IntPrenotazioniDocenti::removePrenotazioni(Docente).
     * Input: Inserimento di una prenotazione per @p docente seguito da @c gestoreDocenti.removeDocente(docente).
     * Oracolo: @c removeDocente ritorna @c true, @c getDocentiConEmail("m.rossi@unisa.it") ritorna @c null
     *          e @c gestorePrenotazioni.getPrenotazioni() risulta vuoto.
     */
    @Test
    public void testRimozioneDocenteEliminaPrenotazioniAssociate() {
        Prenotazione p = new Prenotazione(
                docente, aula, TipoAttivita.SEMINARIO, "Seminario", data, inizio, fine);
        assertTrue(gestorePrenotazioni.addPrenotazione(p));

        assertTrue(gestoreDocenti.removeDocente(docente));
        assertNull(gestoreDocenti.getDocentiConEmail("m.rossi@unisa.it"));
        assertTrue(gestorePrenotazioni.getPrenotazioni().isEmpty());
    }

    /**
     * @brief Verifica il ciclo completo di salvataggio e ricaricamento da CSV tra i tre gestori (utile per il Main).
     *
     * @details
     * ID: TC-IT-04
     * Test item: GestoreCaricamenti::carica(String, Caricabile),
     *            GestorePrenotazioni::setRisolutori(RisolutoreAule, RisolutoreDocenti).
     * Input: Salvataggio tramite @c addPrenotazione(p) e ricaricamento in nuovi gestori
     *        nell'ordine docenti, aule, prenotazioni.
     * Oracolo: Tutti i caricamenti ritornano @c true e la prenotazione caricata
     *          referenzia le nuove istanze di @c Aula e @c Docente risolte in memoria.
     */
    @Test
    public void testPersistenzaERicaricamentoCompleto() {
        Prenotazione p = new Prenotazione(
                docente, aula, TipoAttivita.LABORATORIO, "Lab Java", data, inizio, fine);
        assertTrue(gestorePrenotazioni.addPrenotazione(p));

        GestorePrenotazioni nuovePrenotazioni = new GestorePrenotazioni(filePrenotazioni);
        GestoreAule nuoveAule = new GestoreAule(nuovePrenotazioni, fileAule);
        GestoreDocenti nuoviDocenti = new GestoreDocenti(nuovePrenotazioni, fileDocenti);
        nuovePrenotazioni.setRisolutori(nuoveAule, nuoviDocenti);

        assertTrue(GestoreCaricamenti.carica(fileDocenti, nuoviDocenti));
        assertTrue(GestoreCaricamenti.carica(fileAule, nuoveAule));
        assertTrue(GestoreCaricamenti.carica(filePrenotazioni, nuovePrenotazioni));

        assertEquals(2, nuoviDocenti.getDocenti().size());
        assertEquals(1, nuoveAule.getAule().size());
        assertEquals(1, nuovePrenotazioni.getPrenotazioni().size());

        Prenotazione caricata = nuovePrenotazioni.getPrenotazioni().get(0);
        assertTrue(nuoveAule.getAulaConCodice("A101")== caricata.getAula());
        assertTrue(nuoviDocenti.getDocentiConEmail("m.rossi@unisa.it")== caricata.getDocente());
    }

    /**
     * @brief Verifica l'inserimento di una prenotazione ricorrente e la disponibilità dell'aula più volte (per più settimane).
     *
     * @details
     * ID: TC-IT-05
     * Test item: GestorePrenotazioni::addPrenotazione(Prenotazione, LocalDate),
     *            GestorePrenotazioni::isRicorrente(Prenotazione),
     *            GestorePrenotazioni::inizioRicorrenza(Prenotazione),
     *            GestorePrenotazioni::fineRicorrenza(Prenotazione),
     *            GestoreAule::getAuleDisponibili(LocalDate, LocalTime, LocalTime).
     * Input: Inserimento ricorrente settimanale di 3 occorrenze (dalla @p data a @p data + 14 giorni).
     * Oracolo: @c addPrenotazione ritorna @c true, risultano 3 prenotazioni, @c isRicorrente è @c true,
     *          inizio/fine ricorrenza coincidono con gli estremi e @p aula non è disponibile in nessuna delle 3 date.
     */
    @Test
    public void testPrenotazioneRicorrenteEAulaOccupataSuPiuSettimane() {
        LocalDate dataFine = data.plusWeeks(2);
        Prenotazione base = new Prenotazione(
                docente, aula, TipoAttivita.LEZIONE, "Corso IS", data, inizio, fine);

        assertTrue(gestorePrenotazioni.addPrenotazione(base, dataFine));

        List<Prenotazione> tutte = gestorePrenotazioni.getPrenotazioni();
        assertEquals(3, tutte.size());
        assertTrue(gestorePrenotazioni.isRicorrente(base));
        assertEquals(data, gestorePrenotazioni.inizioRicorrenza(base));
        assertEquals(dataFine, gestorePrenotazioni.fineRicorrenza(base));

        assertFalse(gestoreAule.getAuleDisponibili(data, inizio, fine).contains(aula));
        assertFalse(gestoreAule.getAuleDisponibili(data.plusWeeks(1), inizio, fine).contains(aula));
        assertFalse(gestoreAule.getAuleDisponibili(dataFine, inizio, fine).contains(aula));
    }

    /**
     * @brief Verifica se l'inserimento ricorrente lascia dati parziali se c'è un conflitto.
     *
     * @details
     * ID: TC-IT-06
     * Test item: GestorePrenotazioni::addPrenotazione(Prenotazione, LocalDate),
     *            GestoreAule::getAuleDisponibili(LocalDate, LocalTime, LocalTime).
     * Input: Prenotazione singola di @p docente2 su @p aula alla seconda settimana, seguita dal
     *        tentativo di inserimento ricorrente su 3 settimane di @p docente sulla stessa @p aula.
     * Oracolo: @c addPrenotazione ricorrente ritorna @c false, resta solo la prenotazione di @p docente2
     *          e @p aula resta disponibile nella prima e nella terza settimana.
     */
    @Test
    public void testPrenotazioneRicorrenteFallisceSenzaInserimentiParziali() {
        Prenotazione conflitto = new Prenotazione(
                docente2, aula, TipoAttivita.ESAME, "Esame Analisi", data.plusWeeks(1), inizio, fine);
        assertTrue(gestorePrenotazioni.addPrenotazione(conflitto));

        Prenotazione ricorrente = new Prenotazione(
                docente, aula, TipoAttivita.LEZIONE, "Corso IS", data, inizio, fine);
        assertFalse(gestorePrenotazioni.addPrenotazione(ricorrente, data.plusWeeks(2)));

        assertEquals(1, gestorePrenotazioni.getPrenotazioni().size());
        assertTrue(gestoreAule.getAuleDisponibili(data, inizio, fine).contains(aula));
        assertFalse(gestoreAule.getAuleDisponibili(data.plusWeeks(1), inizio, fine).contains(aula));
        assertTrue(gestoreAule.getAuleDisponibili(data.plusWeeks(2), inizio, fine).contains(aula));
    }

    /**
     * @brief Verifica la rimozione di una prenotazione e delle sue ricorrenze successive.
     *
     * @details
     * ID: TC-IT-07
     * Test item: GestorePrenotazioni::removePrenotazioneESuccessive(Prenotazione),
     *            GestoreAule::getAuleDisponibili(LocalDate, LocalTime, LocalTime),
     *            GestoreCaricamenti::carica(String, Caricabile).
     * Input: Inserimento di una serie ricorrente di 3 settimane e rimozione dalla seconda occorrenza in poi.
     * Oracolo: @c removePrenotazioneESuccessive ritorna @c true, resta solo la prima occorrenza,
     *          @p aula torna disponibile nella seconda e terza settimana e il ricaricamento da CSV
     *          conferma la persistenza della sola prima occorrenza.
     */
    @Test
    public void testRimozioneRicorrenzaESuccessiveLiberaAuleESalvaSuCsv() {
        LocalDate dataFine = data.plusWeeks(2);
        Prenotazione prima = new Prenotazione(
                docente, aula, TipoAttivita.LEZIONE, "Corso IS", data, inizio, fine);
        assertTrue(gestorePrenotazioni.addPrenotazione(prima, dataFine));

        Prenotazione seconda = gestorePrenotazioni.getPrenotazioni().get(1);
        assertTrue(gestorePrenotazioni.removePrenotazioneESuccessive(seconda));

        assertEquals(1, gestorePrenotazioni.getPrenotazioni().size());
        assertFalse(gestoreAule.getAuleDisponibili(data, inizio, fine).contains(aula));
        assertTrue(gestoreAule.getAuleDisponibili(data.plusWeeks(1), inizio, fine).contains(aula));
        assertTrue(gestoreAule.getAuleDisponibili(dataFine, inizio, fine).contains(aula));
        
        GestorePrenotazioni ricaricate = new GestorePrenotazioni(filePrenotazioni);
        GestoreAule auleRicaricate = new GestoreAule(ricaricate, fileAule);
        GestoreDocenti docentiRicaricati = new GestoreDocenti(ricaricate, fileDocenti);
        ricaricate.setRisolutori(auleRicaricate, docentiRicaricati);

        assertTrue(GestoreCaricamenti.carica(fileDocenti, docentiRicaricati));
        assertTrue(GestoreCaricamenti.carica(fileAule, auleRicaricate));
        assertTrue(GestoreCaricamenti.carica(filePrenotazioni, ricaricate));

        assertEquals(1, ricaricate.getPrenotazioni().size());
        assertEquals(data, ricaricate.getPrenotazioni().get(0).getData());
    }
}