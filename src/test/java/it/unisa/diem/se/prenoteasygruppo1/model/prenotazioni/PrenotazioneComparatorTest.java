/**
 * @file PrenotazioneComparatorTest.java
 * @brief Il file contiene la classe che testa la classe PrenotazioneComparator.
 */
package it.unisa.diem.se.prenoteasygruppo1.model.prenotazioni;

import it.unisa.diem.se.prenoteasygruppo1.model.aule.Aula;
import it.unisa.diem.se.prenoteasygruppo1.model.docenti.Docente;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Random;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * @brief Test della classe PrenotazioneComparator.
 *
 * Verifica la copertura completa dei cammini di esecuzione della cascata di confronto
 * (data, ora di inizio, tipo di attività, nome dell'attività, aula e docente),
 * le proprietà formali del contratto di Comparator, l'immutabilità degli oggetti
 * confrontati e il determinismo dell'ordinamento su una programmazione accademica
 * multi-criterio.
 *
 * @see PrenotazioneComparator
 * @see Prenotazione
 * @see TipoAttivita
 */
public class PrenotazioneComparatorTest {

    private PrenotazioneComparator comparatore;

    private Docente turing;
    private Docente lovelace;
    private Docente hopper;

    private Aula aulaF3;
    private Aula aulaF3Piano1;
    private Aula aulaE;

    private Prenotazione base;

    private final LocalDate DATA_BASE = LocalDate.of(2026, 12, 15);
    private final LocalTime INIZIO_BASE = LocalTime.of(9, 0);
    private final LocalTime FINE_BASE = LocalTime.of(11, 0);
    private final TipoAttivita TIPO_BASE = TipoAttivita.LEZIONE;
    private final String NOME_ATTIVITA_BASE = "Macchine Universali e Computabilità";

    /** 
     * @brief Costruttore di default.
     */
    public PrenotazioneComparatorTest() {
    }

    /** 
     * @brief Prepara il comparatore, i docenti, le aule e la prenotazione base. 
     */
    @BeforeEach
    public void setUp() {
        comparatore = new PrenotazioneComparator();

        turing = new Docente("Alan", "Turing", "a.turing@unisa.it");
        lovelace = new Docente("Ada", "Lovelace", "a.lovelace@unisa.it");
        hopper = new Docente("Grace", "Hopper", "g.hopper@unisa.it");

        aulaE = new Aula("E-01", "Galileo Galilei", "E", 0, 150);
        aulaF3 = new Aula("F3-01", "Claude Shannon", "F3", 0, 120);
        aulaF3Piano1 = new Aula("F3-10", "John von Neumann", "F3", 1, 80);

        base = new Prenotazione(
                turing,
                aulaF3,
                TIPO_BASE,
                NOME_ATTIVITA_BASE,
                DATA_BASE,
                INIZIO_BASE,
                FINE_BASE
        );
    }

    /**
     * @test
     * @brief Metodo che testa il confronto tra prenotazioni identiche o con campi equivalenti
     *        (Path 6: tutti i criteri pari, inclusa differenza di oraFine e case del nome)
     *
     * ID: TC-PCO-01
     * Test item: compare(Prenotazione p1, Prenotazione p2)
     * Input: comparatore.compare(base, base),
     *        comparatore.compare(base, cloneConOraFineDiversa)
     * Oracolo: 0 == comparatore.compare(base, base),
     *          0 == comparatore.compare(base, cloneConOraFineDiversa)
     */
    @Test
    public void testComparePrenotazioniEquivalentiERiflessivita() {
        Prenotazione cloneEquivalente = new Prenotazione(
                new Docente("alan", "turing", "a.turing@unisa.it"),
                new Aula("F3-01", "Claude Shannon", "F3", 0, 120),
                TIPO_BASE,
                NOME_ATTIVITA_BASE.toLowerCase(),
                DATA_BASE,
                INIZIO_BASE,
                LocalTime.of(13, 0)
        );

        assertEquals(0, comparatore.compare(base, base));
        assertEquals(0, comparatore.compare(base, cloneEquivalente));
        assertEquals(0, comparatore.compare(cloneEquivalente, base));
    }

    /**
     * @test
     * @brief Metodo che testa il criterio primario di confronto per data (Path 1: C1=true),
     *        verificando che la data prevalga su ora, tipo, nome, aula e docente
     *
     * ID: TC-PCO-02
     * Test item: compare(Prenotazione p1, Prenotazione p2)
     * Input: giornoSuccessivo = prenotazione in DATA_BASE.plusDays(1) alle 08:00 con Docente/Aula precedenti
     * Oracolo: comparatore.compare(base, giornoSuccessivo) < 0,
     *          comparatore.compare(giornoSuccessivo, base) > 0
     */
    @Test
    public void testCompareDataDiversa() {
        Prenotazione giornoSuccessivo = new Prenotazione(
                hopper,
                aulaE,
                TipoAttivita.LEZIONE,
                "Algoritmi Avanzati",
                DATA_BASE.plusDays(1),
                LocalTime.of(8, 0),
                LocalTime.of(10, 0)
        );

        assertTrue(comparatore.compare(base, giornoSuccessivo) < 0);
        assertTrue(comparatore.compare(giornoSuccessivo, base) > 0);
    }

    /**
     * @test
     * @brief Metodo che testa il confronto per ora di inizio a parità di data (Path 2: C1=false, C2=true),
     *        verificando anche il caso limite di fasce orarie adiacenti (09:00-11:00 vs 11:00-13:00)
     *
     * ID: TC-PCO-03
     * Test item: compare(Prenotazione p1, Prenotazione p2)
     * Input: fasciaSuccessiva = prenotazione in DATA_BASE alle 11:00
     * Oracolo: comparatore.compare(base, fasciaSuccessiva) < 0,
     *          comparatore.compare(fasciaSuccessiva, base) > 0
     */
    @Test
    public void testCompareOraInizioDiversa() {
        Prenotazione fasciaSuccessiva = new Prenotazione(
                hopper,
                aulaE,
                TipoAttivita.LEZIONE,
                "Aritmetica Binaria",
                DATA_BASE,
                LocalTime.of(11, 0),
                LocalTime.of(13, 0)
        );

        assertTrue(comparatore.compare(base, fasciaSuccessiva) < 0);
        assertTrue(comparatore.compare(fasciaSuccessiva, base) > 0);
    }

    /**
     * @test
     * @brief Metodo che testa il confronto per tipo di attività a parità di data e ora di inizio
     *        (Path 3: C1=false, C2=false, C3=true)
     *
     * ID: TC-PCO-04
     * Test item: compare(Prenotazione p1, Prenotazione p2)
     * Input: attivitaAltro = prenotazione con TipoAttivita.ALTRO nella stessa data e ora
     * Oracolo: comparatore.compare(base, attivitaAltro) < 0,
     *          comparatore.compare(attivitaAltro, base) > 0
     */
    @Test
    public void testCompareTipoAttivitaDiverso() {
        Prenotazione attivitaAltro = new Prenotazione(
                hopper,
                aulaE,
                TipoAttivita.ALTRO,
                "Assemblea Studentesca",
                DATA_BASE,
                INIZIO_BASE,
                FINE_BASE
        );

        assertTrue(comparatore.compare(base, attivitaAltro) < 0);
        assertTrue(comparatore.compare(attivitaAltro, base) > 0);
    }

    /**
     * @test
     * @brief Metodo che testa il confronto alfabetico case-insensitive sul nome dell'attività
     *        a parità di data, ora di inizio e tipo di attività (Path 4: C1..C3=false, C4=true)
     *
     * ID: TC-PCO-05
     * Test item: compare(Prenotazione p1, Prenotazione p2)
     * Input: attivitaSuccessiva = prenotazione con nome "crittografia di enigma"
     * Oracolo: comparatore.compare(attivitaSuccessiva, base) < 0,
     *          comparatore.compare(base, attivitaSuccessiva) > 0
     */
    @Test
    public void testCompareNomeAttivitaDiversoCaseInsensitive() {
        Prenotazione attivitaSuccessiva = new Prenotazione(
                hopper,
                aulaE,
                TIPO_BASE,
                "crittografia di enigma",
                DATA_BASE,
                INIZIO_BASE,
                FINE_BASE
        );

        assertTrue(comparatore.compare(attivitaSuccessiva, base) < 0);
        assertTrue(comparatore.compare(base, attivitaSuccessiva) > 0);
    }

    /**
     * @test
     * @brief Metodo che testa la delega ad AulaComparator a parità di data, ora, tipo e nome
     *        (Path 5: C1..C4=false, C5=true)
     *
     * ID: TC-PCO-06
     * Test item: compare(Prenotazione p1, Prenotazione p2), AulaComparator.compare(Aula, Aula)
     * Input: inAulaPianoSuperiore = stessa prenotazione nell'aula F3-10 (piano 1 > piano 0 di F3-01)
     * Oracolo: comparatore.compare(base, inAulaPianoSuperiore) < 0,
     *          comparatore.compare(inAulaPianoSuperiore, base) > 0
     */
    @Test
    public void testCompareAulaDiversa() {
        Prenotazione inAulaPianoSuperiore = new Prenotazione(
                hopper,
                aulaF3Piano1,
                TIPO_BASE,
                NOME_ATTIVITA_BASE.toLowerCase(),
                DATA_BASE,
                INIZIO_BASE,
                FINE_BASE
        );

        assertTrue(comparatore.compare(base, inAulaPianoSuperiore) < 0);
        assertTrue(comparatore.compare(inAulaPianoSuperiore, base) > 0);
    }

    /**
     * @test
     * @brief Metodo che testa lo spareggio finale tramite DocenteComparator a parità di tutti
     *        i criteri precedenti (Path 6: C1..C5=false, spareggio su Docente)
     *
     * ID: TC-PCO-07
     * Test item: compare(Prenotazione p1, Prenotazione p2), DocenteComparator.compare(Docente, Docente)
     * Input: stessoSlotConHopper = prenotazione identica assegnata a Grace Hopper ("Hopper" < "Turing")
     * Oracolo: comparatore.compare(stessoSlotConHopper, base) < 0,
     *          comparatore.compare(base, stessoSlotConHopper) > 0
     */
    @Test
    public void testCompareSpareggioDocente() {
        Prenotazione stessoSlotConHopper = new Prenotazione(
                hopper,
                aulaF3,
                TIPO_BASE,
                NOME_ATTIVITA_BASE,
                DATA_BASE,
                INIZIO_BASE,
                FINE_BASE
        );

        assertTrue(comparatore.compare(stessoSlotConHopper, base) < 0);
        assertTrue(comparatore.compare(base, stessoSlotConHopper) > 0);
    }

    /**
     * @test
     * @brief Metodo che testa antisimmetria, transitività, immutabilità dello stato degli oggetti
     *        confrontati e gestione della classe di equivalenza di input nulli
     *
     * ID: TC-PCO-08
     * Test item: compare(Prenotazione p1, Prenotazione p2)
     * Input: p1 (ora 08:00), base (ora 09:00), p3 (ora 14:00) e parametri null
     * Oracolo: antisimmetria e transitività soddisfatte, campi di base inalterati,
     *          NullPointerException sollevata su compare(null, base) e compare(base, null)
     */
    @Test
    public void testContrattoPostcondizioniEInputNull() {
        Prenotazione p1 = new Prenotazione(
                lovelace, aulaE, TIPO_BASE, "Introduzione ai Calcolatori",
                DATA_BASE, LocalTime.of(8, 0), LocalTime.of(9, 0)
        );
        Prenotazione p3 = new Prenotazione(
                hopper, aulaF3Piano1, TIPO_BASE, "Compilatori",
                DATA_BASE, LocalTime.of(14, 0), LocalTime.of(16, 0)
        );

        int cmp12 = comparatore.compare(p1, base);
        int cmp21 = comparatore.compare(base, p1);
        int cmp23 = comparatore.compare(base, p3);
        int cmp13 = comparatore.compare(p1, p3);

        // Antisimmetria e transitività
        assertEquals(Integer.signum(cmp12), -Integer.signum(cmp21));
        assertTrue(cmp12 < 0 && cmp23 < 0 && cmp13 < 0);

        // Postcondizione: lo stato interno della prenotazione resta inalterato
        assertEquals(turing, base.getDocente());
        assertEquals(aulaF3, base.getAula());
        assertEquals(TIPO_BASE, base.getTipoAttivita());
        assertEquals(NOME_ATTIVITA_BASE, base.getNomeAttivita());
        assertEquals(DATA_BASE, base.getData());
        assertEquals(INIZIO_BASE, base.getOraInizio());
        assertEquals(FINE_BASE, base.getOraFine());

        // Classe di equivalenza non valida: parametri null
        assertThrows(NullPointerException.class, () -> comparatore.compare(null, base));
        assertThrows(NullPointerException.class, () -> comparatore.compare(base, null));
    }

    /**
     * @test
     * @brief Scenario di integrazione: riordino deterministico del palinsesto del
     *        "Simposio dell'Informatica" dopo mescolamento casuale, esercitando
     *        simultaneamente tutti e 6 i livelli della cascata
     *
     * ID: TC-PCO-09
     * Test item: compare(Prenotazione p1, Prenotazione p2)
     * Input: 7 prenotazioni disordinate su tutti e 6 i criteri, mescolate con Collections.shuffle
     * Oracolo: lista riordinata esattamente nell'ordine cronologico-accademico atteso
     */
    @Test
    public void testRiordinoPalinsestoSimposioCompleto() {
        // 1. Giorno 1, ore 09:00, LEZIONE, "Algoritmi", Aula E, Lovelace (spareggio docente < Turing)
        Prenotazione slot1 = new Prenotazione(
                lovelace, aulaE, TipoAttivita.LEZIONE, "Algoritmi",
                DATA_BASE, LocalTime.of(9, 0), LocalTime.of(11, 0)
        );
        // 2. Giorno 1, ore 09:00, LEZIONE, "algoritmi", Aula E, Turing (spareggio docente > Lovelace)
        Prenotazione slot2 = new Prenotazione(
                turing, aulaE, TipoAttivita.LEZIONE, "algoritmi",
                DATA_BASE, LocalTime.of(9, 0), LocalTime.of(11, 0)
        );
        // 3. Giorno 1, ore 09:00, LEZIONE, "Algoritmi", Aula F3 (spareggio aula: edificio F3 > E)
        Prenotazione slot3 = new Prenotazione(
                hopper, aulaF3, TipoAttivita.LEZIONE, "Algoritmi",
                DATA_BASE, LocalTime.of(9, 0), LocalTime.of(11, 0)
        );
        // 4. Giorno 1, ore 09:00, LEZIONE, "Basi di Dati" (spareggio nome attività > "Algoritmi")
        Prenotazione slot4 = new Prenotazione(
                hopper, aulaE, TipoAttivita.LEZIONE, "Basi di Dati",
                DATA_BASE, LocalTime.of(9, 0), LocalTime.of(11, 0)
        );
        // 5. Giorno 1, ore 09:00, ALTRO, "Aaaa" (spareggio tipo attività > LEZIONE)
        Prenotazione slot5 = new Prenotazione(
                hopper, aulaE, TipoAttivita.ALTRO, "Aaaa",
                DATA_BASE, LocalTime.of(9, 0), LocalTime.of(11, 0)
        );
        // 6. Giorno 1, ore 14:30, LEZIONE (spareggio ora inizio > 09:00)
        Prenotazione slot6 = new Prenotazione(
                hopper, aulaE, TipoAttivita.LEZIONE, "Aaaa",
                DATA_BASE, LocalTime.of(14, 30), LocalTime.of(16, 30)
        );
        // 7. Giorno 2, ore 08:00, LEZIONE (criterio primario data > Giorno 1)
        Prenotazione slot7 = new Prenotazione(
                hopper, aulaE, TipoAttivita.LEZIONE, "Aaaa",
                DATA_BASE.plusDays(1), LocalTime.of(8, 0), LocalTime.of(10, 0)
        );

        List<Prenotazione> atteso = Arrays.asList(slot1, slot2, slot3, slot4, slot5, slot6, slot7);
        List<Prenotazione> palinsestoDisordinato = new ArrayList<>(atteso);
        Collections.shuffle(palinsestoDisordinato, new Random(42));

        palinsestoDisordinato.sort(comparatore);

        assertEquals(atteso, palinsestoDisordinato);
    }
}