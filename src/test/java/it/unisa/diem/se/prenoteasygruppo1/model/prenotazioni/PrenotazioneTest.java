/** @file PrenotazioneTest.java
 *  @brief Il file che contiene la classe che testa Prenotazione
 *
 */
package it.unisa.diem.se.prenoteasygruppo1.model.prenotazioni;

import it.unisa.diem.se.prenoteasygruppo1.model.aule.Aula;
import it.unisa.diem.se.prenoteasygruppo1.model.docenti.Docente;
import java.time.LocalDate;
import java.time.LocalTime;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/***
 * @brief la classe che testa Prenotazione
 *
 */
public class PrenotazioneTest {
    
    /**oggetto Prenotazione*/
    private Prenotazione prenotazione;
    /**docente di default*/
    private Docente DOCENTE;
    /**aula di default*/
    private Aula AULA;
    /**tipo attività di default*/
    private TipoAttivita TIPO;
    /**nome attività di default*/
    private final String NOME_ATTIVITA = "GAL";
    /**data di default*/
    private final LocalDate DATA = LocalDate.of(2026, 1, 9);
    /**ora di inizio di default*/
    private final LocalTime ORA_INIZIO = LocalTime.of(10, 30);
    /**ora di fine di default*/
    private final LocalTime ORA_FINE = LocalTime.of(12, 30);

    /** 
     * @brief Costruttore di default.
     */
    public PrenotazioneTest() {
    }
    
    /** 
     * @brief Crea docente, aula e prenotazione di default prima di ogni test. 
     */
    @BeforeEach
    public void setUp() {
        DOCENTE = new Docente("Giorgio", "Van Ni", "g.vanni@unisa.it");
        AULA = new Aula("123", "aula cues", "E",0, 100);
        TIPO = TipoAttivita.values()[0];
        prenotazione = new Prenotazione(DOCENTE, AULA, TIPO, NOME_ATTIVITA, DATA, ORA_INIZIO, ORA_FINE);
    }
    
    /**
     * @test
     * @brief Metodo che testa il costruttore e i getter
     *
     * ID: TC-PRE-01
     * Test item: Prenotazione(Docente, Aula, TipoAttivita, String, LocalDate, LocalTime, LocalTime),
     *            getDocente(), getAula(), getTipoAttivita(), getNomeAttivita(), getData(),
     *            getOraInizio(), getOraFine()
     * Input: new Prenotazione(DOCENTE, AULA, TIPO, NOME_ATTIVITA, DATA, ORA_INIZIO, ORA_FINE)
     * Oracolo: i campi della prenotazione sono inizializzati correttamente
     *
     */
    @Test
    void testCostruttoreEGetter() {
        assertEquals(DOCENTE, prenotazione.getDocente());
        assertEquals(AULA, prenotazione.getAula());
        assertEquals(TIPO, prenotazione.getTipoAttivita());
        assertEquals(NOME_ATTIVITA, prenotazione.getNomeAttivita());
        assertEquals(DATA, prenotazione.getData());
        assertEquals(ORA_INIZIO, prenotazione.getOraInizio());
        assertEquals(ORA_FINE, prenotazione.getOraFine());
    }

    /**
     * @test
     * @brief Metodo che testa il costruttore con ora di inizio successiva all'ora di fine
     *
     * ID: TC-PRE-02
     * Test item: Prenotazione(Docente, Aula, TipoAttivita, String, LocalDate, LocalTime, LocalTime)
     * Input: new Prenotazione(DOCENTE, AULA, TIPO, NOME_ATTIVITA, DATA, ORA_FINE, ORA_INIZIO)
     * Oracolo: viene lanciata una IllegalArgumentException
     *
     */
    @Test
    void testCostruttoreOrariInvertiti() {
        assertThrows(IllegalArgumentException.class,
            () -> new Prenotazione(DOCENTE, AULA, TIPO, NOME_ATTIVITA, DATA, ORA_FINE, ORA_INIZIO));
    }

    /**
     * @test
     * @brief Metodo che testa il costruttore con ora di inizio uguale all'ora di fine (caso limite)
     *
     * ID: TC-PRE-03
     * Test item: Prenotazione(Docente, Aula, TipoAttivita, String, LocalDate, LocalTime, LocalTime)
     * Input: new Prenotazione(DOCENTE, AULA, TIPO, NOME_ATTIVITA, DATA, ORA_INIZIO, ORA_INIZIO)
     * Oracolo: viene lanciata una IllegalArgumentException (precedenza stretta)
     *
     */
    @Test
    void testCostruttoreOrariUguali() {
        assertThrows(IllegalArgumentException.class,
            () -> new Prenotazione(DOCENTE, AULA, TIPO, NOME_ATTIVITA, DATA, ORA_INIZIO, ORA_INIZIO));
    }

    /**
     * @test
     * @brief Metodo che testa setter e il getter del docente
     *
     * ID: TC-PRE-04
     * Test item: Prenotazione(...), getDocente(), setDocente(Docente)
     * Input: new Prenotazione(...)
     *      setDocente(nuovo)
     * Oracolo: il campo docente della prenotazione è modificato correttamente
     *
     */
    @Test
    void testSetDocente() {
        Docente nuovo = new Docente("Carletto", "Sandrini", "c.sandrini@unisa.it");
        prenotazione.setDocente(nuovo);
        assertEquals(nuovo, prenotazione.getDocente());
    }
    
    /**
     * @test
     * @brief Metodo che testa setter e il getter dell'aula
     *
     * ID: TC-PRE-05
     * Test item: Prenotazione(...), getAula(), setAula(Aula)
     * Input: new Prenotazione(...)
     *      setAula(nuova)
     * Oracolo: il campo aula della prenotazione è modificato correttamente
     *
     */
    @Test
    void testSetAula() {
        Aula nuova = new Aula("456", "aula nuova", "F", 1, 50);
        prenotazione.setAula(nuova);
        assertEquals(nuova, prenotazione.getAula());
    }
    
    /**
     * @test
     * @brief Metodo che testa setter e il getter del tipo di attività
     *
     * ID: TC-PRE-06
     * Test item: Prenotazione(...), getTipoAttivita(), setTipoAttivita(TipoAttivita)
     * Input: new Prenotazione(...)
     *      setTipoAttivita(nuovo)
     * Oracolo: il campo tipoAttivita della prenotazione è modificato correttamente
     *
     */
    @Test
    void testSetTipoAttivita() {
        TipoAttivita[] valori = TipoAttivita.values();
        TipoAttivita nuovo = valori[valori.length - 1];
        prenotazione.setTipoAttivita(nuovo);
        assertEquals(nuovo, prenotazione.getTipoAttivita());
    }
    
    /**
     * @test
     * @brief Metodo che testa setter e il getter del nome dell'attività
     *
     * ID: TC-PRE-07
     * Test item: Prenotazione(...), getNomeAttivita(), setNomeAttivita(String)
     * Input: new Prenotazione(...)
     *      setNomeAttivita(nuovo)
     * Oracolo: il campo nomeAttivita della prenotazione è modificato correttamente
     *
     */
    @Test
    void testSetNomeAttivita() {
        String nuovo = "TISC";
        prenotazione.setNomeAttivita(nuovo);
        assertEquals(nuovo, prenotazione.getNomeAttivita());
    }
    
    /**
     * @test
     * @brief Metodo che testa setter e il getter della data
     *
     * ID: TC-PRE-08
     * Test item: Prenotazione(...), getData(), setData(LocalDate)
     * Input: new Prenotazione(...)
     *      setData(nuova)
     * Oracolo: il campo data della prenotazione è modificato correttamente
     *
     */
    @Test
    void testSetData() {
        LocalDate nuova = LocalDate.of(2026, 2, 20);
        prenotazione.setData(nuova);
        assertEquals(nuova, prenotazione.getData());
    }
    
    /**
     * @test
     * @brief Metodo che testa setter e il getter dell'ora di inizio con valore valido
     *
     * ID: TC-PRE-09
     * Test item: Prenotazione(...), getOraInizio(), setOraInizio(LocalTime)
     * Input: new Prenotazione(...)
     *      setOraInizio(nuova) con nuova precedente a ORA_FINE
     * Oracolo: il campo oraInizio della prenotazione è modificato correttamente
     *
     */
    @Test
    void testSetOraInizio() {
        LocalTime nuova = LocalTime.of(8, 0);
        prenotazione.setOraInizio(nuova);
        assertEquals(nuova, prenotazione.getOraInizio());
    }
    
    /**
     * @test
     * @brief Metodo che testa il setter dell'ora di inizio con valore non precedente all'ora di fine
     *
     * ID: TC-PRE-10
     * Test item: Prenotazione(...), setOraInizio(LocalTime)
     * Input: new Prenotazione(...)
     *      setOraInizio(ORA_FINE)
     * Oracolo: viene lanciata una IllegalArgumentException e oraInizio resta invariata
     *
     */
    @Test
    void testSetOraInizioNonValida() {
        assertThrows(IllegalArgumentException.class, () -> prenotazione.setOraInizio(ORA_FINE));
        assertEquals(ORA_INIZIO, prenotazione.getOraInizio());
    }
    
    /**
     * @test
     * @brief Metodo che testa setter e il getter dell'ora di fine con valore valido
     *
     * ID: TC-PRE-11
     * Test item: Prenotazione(...), getOraFine(), setOraFine(LocalTime)
     * Input: new Prenotazione(...)
     *      setOraFine(nuova) con nuova successiva a ORA_INIZIO
     * Oracolo: il campo oraFine della prenotazione è modificato correttamente
     *
     */
    @Test
    void testSetOraFine() {
        LocalTime nuova = LocalTime.of(13, 0);
        prenotazione.setOraFine(nuova);
        assertEquals(nuova, prenotazione.getOraFine());
    }
    
    /**
     * @test
     * @brief Metodo che testa il setter dell'ora di fine con valore non successivo all'ora di inizio
     *
     * ID: TC-PRE-12
     * Test item: Prenotazione(...), setOraFine(LocalTime)
     * Input: new Prenotazione(...)
     *      setOraFine(ORA_INIZIO)
     * Oracolo: viene lanciata una IllegalArgumentException e oraFine resta invariata
     *
     */
    @Test
    void testSetOraFineNonValida() {
        assertThrows(IllegalArgumentException.class, () -> prenotazione.setOraFine(ORA_INIZIO));
        assertEquals(ORA_FINE, prenotazione.getOraFine());
    }
    
    /**
     * @test
     * @brief Metodo che testa il formato dell'intestazione
     *
     * ID: TC-PRE-13
     * Test item: Prenotazione(...), getIntestazione()
     * Input: new Prenotazione(...)
     *      getIntestazione()
     * Oracolo: Il metodo restituisce una stringa rappresentativa dei nomi dei campi delle prenotazioni
     *
     */
    @Test
    void testGetIntestazione() {
        assertEquals("DOCENTE;AULA;TIPOATTIVITA;NOMEATTIVITA;DATA;ORAINIZIO;ORAFINE",
                     prenotazione.getIntestazione());
    }
    
    /**
     * @test
     * @brief Metodo che testa il formato di una riga per il salvataggio di una prenotazione
     *
     * ID: TC-PRE-14
     * Test item: Prenotazione(...), toRow()
     * Input: new Prenotazione(...)
     *      toRow()
     * Oracolo: Il metodo restituisce una stringa con email del docente, codice dell'aula
     *          e gli altri campi separati da ';'
     *
     */
    @Test
    void testToRow() {
        String atteso = DOCENTE.getEmail() + ";" + AULA.getCodice() + ";" + TIPO + ";"
                      + NOME_ATTIVITA + ";" + DATA + ";" + ORA_INIZIO + ";" + ORA_FINE;
        assertEquals(atteso, prenotazione.toRow());
    }

    /**
     * @test
     * @brief Metodo che testa equals e hashCode
     *
     * ID: TC-PRE-15
     * Test item:   equals(Object),
     *              hashcode()
     * Input:   new Prenotazione(...),
     *          prenotazione.equals(DOCENTE),
     *          prenotazione.equals(prenotazione),
     *          prenotazione.equals(null),
     *          prenotazione.equals(new Prenotazione(DOCENTE, AULA, TIPO, NOME_ATTIVITA, DATA, ORA_INIZIO, ORA_FINE)),
     *          prenotazione.equals(new Prenotazione(DOCENTE, AULA, TIPO, "diverso", DATA, ORA_INIZIO, ORA_FINE)),
     *          
     *          prenotazione.hashCode(),
     *          new Prenotazione(DOCENTE, AULA, TIPO, NOME_ATTIVITA, DATA, ORA_INIZIO, ORA_FINE).hashCode(),
     *          prenotazione.hashCode(),
     *          new Prenotazione(DOCENTE, AULA, TIPO, "diverso", DATA, ORA_INIZIO, ORA_FINE).hashCode());
     *          
     * Oracolo: false == prenotazione.equals(DOCENTE),
     *          true == prenotazione.equals(prenotazione),
     *          false == prenotazione.equals(null),
     *          true == prenotazione.equals(new Prenotazione(DOCENTE, AULA, TIPO, NOME_ATTIVITA, DATA, ORA_INIZIO, ORA_FINE)),
     *          false == prenotazione.equals(new Prenotazione(DOCENTE, AULA, TIPO, "diverso", DATA, ORA_INIZIO, ORA_FINE)),
     * 
     *          prenotazione.hashCode() != new Prenotazione(DOCENTE, AULA, TIPO, NOME_ATTIVITA, DATA, ORA_INIZIO, ORA_FINE).hashCode(),
     *          prenotazione.hashCode() != new Prenotazione(DOCENTE, AULA, TIPO, "diverso", DATA, ORA_INIZIO, ORA_FINE).hashCode().
     */
    @Test
    void testEqual(){
        assertFalse(prenotazione.equals(DOCENTE));
        assertTrue(prenotazione.equals(prenotazione));
        assertFalse(prenotazione.equals(null));
        assertTrue(prenotazione.equals(new Prenotazione(DOCENTE, AULA, TIPO, NOME_ATTIVITA, DATA, ORA_INIZIO, ORA_FINE)));
        assertFalse(prenotazione.equals(new Prenotazione(DOCENTE, AULA, TIPO, "diverso", DATA, ORA_INIZIO, ORA_FINE)));
        
        assertEquals(prenotazione.hashCode(), new Prenotazione(DOCENTE, AULA, TIPO, NOME_ATTIVITA, DATA, ORA_INIZIO, ORA_FINE).hashCode());
        assertNotEquals(prenotazione.hashCode(), new Prenotazione(DOCENTE, AULA, TIPO, "diverso", DATA, ORA_INIZIO, ORA_FINE).hashCode());
    }

}