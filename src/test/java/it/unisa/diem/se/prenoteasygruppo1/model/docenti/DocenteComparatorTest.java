/**
 * @file DocenteComparatorTest.java
 * @brief Il file contiene la classe che testa la classe DocenteComparator.
 */
package it.unisa.diem.se.prenoteasygruppo1.model.docenti;

import java.util.Arrays;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * @brief Test della classe DocenteComparator.
 *
 * Verifica la copertura completa dei cammini di esecuzione (statement, branch e path
 * coverage), delle classi di equivalenza valide e non valide, delle proprietà del
 * contratto di Comparator e delle postcondizioni di immutabilità.
 *
 * @see DocenteComparator
 * @see Docente
 */
public class DocenteComparatorTest {

    private DocenteComparator comparatore;
    private Docente base;

    private final String NOME = "Giosuè";
    private final String COGNOME = "Carducci";
    private final String EMAIL = "g22.carducci@unisa.it";

    /**
    * @brief Costruttore di default per la classe di test DocenteComparatorTest.
    */
    public DocenteComparatorTest() {
    }

    /**
     * @brief Prepara il comparatore e il docente base prima di ogni test. 
     */
    @BeforeEach
    public void setUp() {
        comparatore = new DocenteComparator();
        base = new Docente(NOME, COGNOME, EMAIL);
    }

    /**
     * @test
     * @brief Metodo che testa il confronto di docenti identici o con tutti i campi uguali
     *        (Path 4: C1=false, C2=false, C3=false con esito 0 e proprietà riflessiva)
     *
     * ID: TC-DCO-01
     * Test item: compare(Docente d1, Docente d2)
     * Input: comparatore.compare(base, base),
     *        comparatore.compare(base, new Docente(NOME, COGNOME, EMAIL))
     * Oracolo: 0 == comparatore.compare(base, base),
     *          0 == comparatore.compare(base, copia)
     */
    @Test
    public void testCompareDocentiUgualiERiflessivita() {
        Docente copia = new Docente(NOME, COGNOME, EMAIL);

        assertEquals(0, comparatore.compare(base, base));
        assertEquals(0, comparatore.compare(base, copia));
        assertEquals(0, comparatore.compare(copia, base));
    }

    /**
     * @test
     * @brief Metodo che testa il confronto per cognome (Path 1: C1=true),
     *        verificando che nome ed email non influiscano quando i cognomi differiscono
     *
     * ID: TC-DCO-02
     * Test item: compare(Docente d1, Docente d2)
     * Input: altro = new Docente("Anna", "Verdi", "a.verdi@unisa.it"),
     *        conSpazio = new Docente(NOME, "De Luca", EMAIL),
     *        senzaSpazio = new Docente(NOME, "Deluca", EMAIL)
     * Oracolo: comparatore.compare(base, altro) < 0,
     *          comparatore.compare(altro, base) > 0,
     *          comparatore.compare(conSpazio, senzaSpazio) < 0
     */
    @Test
    public void testCompareCognomeDiverso() {
        Docente altro = new Docente("Anna", "Verdi", "a4.verdi@unisa.it");
        Docente conSpazio = new Docente(NOME, "De Luca", EMAIL);
        Docente senzaSpazio = new Docente(NOME, "Deluca", EMAIL);

        assertTrue(comparatore.compare(base, altro) < 0);
        assertTrue(comparatore.compare(altro, base) > 0);
        assertTrue(comparatore.compare(conSpazio, senzaSpazio) < 0);
    }

    /**
     * @test
     * @brief Metodo che testa il confronto per nome a parità di cognome anche con case diverso
     *        (Path 2: C1=false, C2=true), verificando la priorità del nome sull'email
     *
     * ID: TC-DCO-03
     * Test item: compare(Docente d1, Docente d2)
     * Input: altro = new Docente("Zeno", "carducci", "a.carducci@unisa.it")
     * Oracolo: comparatore.compare(base, altro) < 0,
     *          comparatore.compare(altro, base) > 0
     */
    @Test
    public void testCompareNomeDiverso() {
        Docente altro = new Docente("Zeno", "carducci", "a.carducci@unisa.it");

        assertTrue(comparatore.compare(base, altro) < 0);
        assertTrue(comparatore.compare(altro, base) > 0);
    }

    /**
     * @test
     * @brief Metodo che testa il confronto per email case-insensitive a parità di cognome e nome
     *        (Path 3: C1=false, C2=false, C3=true)
     *
     * ID: TC-DCO-04
     * Test item: compare(Docente d1, Docente d2)
     * Input: altro = new Docente("giosuè", "CARDUCCI", "z.carducci@unisa.it")
     * Oracolo: comparatore.compare(base, altro) < 0,
     *          comparatore.compare(altro, base) > 0
     */
    @Test
    public void testCompareEmailDiversaCaseInsensitive() {
        Docente altro = new Docente("giosuè", "CARDUCCI", "z.carducci@unisa.it");

        assertTrue(comparatore.compare(base, altro) < 0);
        assertTrue(comparatore.compare(altro, base) > 0);
    }

    /**
     * @test
     * @brief Metodo che testa lo spareggio case-sensitive sull'email a parità case-insensitive
     *        di tutti i campi (Path 4: C1=false, C2=false, C3=false) e la coerenza con equals()
     *
     * ID: TC-DCO-05
     * Test item: compare(Docente d1, Docente d2)
     * Input: emailMaiuscola = new Docente("giosuè", "carducci", "G.carducci@unisa.it")
     * Oracolo: comparatore.compare(emailMaiuscola, base) < 0,
     *          comparatore.compare(base, emailMaiuscola) > 0,
     *          false == base.equals(emailMaiuscola)
     */
    @Test
    public void testCompareSpareggioEmailCaseSensitive() {
        Docente emailMaiuscola = new Docente("giosuè", "carducci", "G.carducci@unisa.it");

        assertTrue(comparatore.compare(emailMaiuscola, base) < 0);
        assertTrue(comparatore.compare(base, emailMaiuscola) > 0);
        assertFalse(base.equals(emailMaiuscola));
    }

    /**
     * @test
     * @brief Metodo che testa le proprietà di antisimmetria e transitività del comparatore
     *        e la postcondizione di immutabilità dello stato degli oggetti confrontati
     *
     * ID: TC-DCO-06
     * Test item: compare(Docente d1, Docente d2)
     * Input: d1 = new Docente("Anna", "Bianchi", "a.bianchi@unisa.it"),
     *        d2 = base,
     *        d3 = new Docente("Luigi", "Verdi", "l.verdi@unisa.it")
     * Oracolo: Integer.signum(compare(d1, d2)) == -Integer.signum(compare(d2, d1)),
     *          compare(d1, d2) < 0 && compare(d2, d3) < 0 => compare(d1, d3) < 0,
     *          stato interno di d1 e d2 invariato
     */
    @Test
    public void testProprietaContrattoEPostcondizioni() {
        Docente d1 = new Docente("Anna", "Bianchi", "a.bianchi@unisa.it");
        Docente d3 = new Docente("Luigi", "Verdi", "l.verdi@unisa.it");

        int cmp12 = comparatore.compare(d1, base);
        int cmp21 = comparatore.compare(base, d1);
        int cmp23 = comparatore.compare(base, d3);
        int cmp13 = comparatore.compare(d1, d3);

        // Antisimmetria
        assertEquals(Integer.signum(cmp12), -Integer.signum(cmp21));

        // Transitività
        assertTrue(cmp12 < 0);
        assertTrue(cmp23 < 0);
        assertTrue(cmp13 < 0);

        // Postcondizione: stato interno inalterato
        assertEquals(NOME, base.getNome());
        assertEquals(COGNOME, base.getCognome());
        assertEquals(EMAIL, base.getEmail());
        assertEquals("Anna", d1.getNome());
        assertEquals("Bianchi", d1.getCognome());
        assertEquals("a.bianchi@unisa.it", d1.getEmail());
    }

    /**
     * @test
     * @brief Metodo che testa la classe di equivalenza di input non validi (parametri null)
     *
     * ID: TC-DCO-07
     * Test item: compare(Docente d1, Docente d2)
     * Input: comparatore.compare(null, base),
     *        comparatore.compare(base, null)
     * Oracolo: NullPointerException sollevata in entrambi i casi
     */
    @Test
    public void testCompareInputNull() {
        assertThrows(NullPointerException.class, () -> comparatore.compare(null, base));
        assertThrows(NullPointerException.class, () -> comparatore.compare(base, null));
    }

    /**
     * @test
     * @brief Metodo che testa l'ordinamento completo di una collezione di docenti tramite List.sort
     *
     * ID: TC-DCO-08
     * Test item: compare(Docente d1, Docente d2)
     * Input: lista non ordinata di 4 docenti che esercita cognome, nome ed email
     * Oracolo: lista ordinata secondo [dBianchi, dRossiAnna, dRossiMario1, dRossiMario2]
     */
    @Test
    public void testOrdinamentoCollezione() {
        Docente dBianchi = new Docente("Zenone", "Bianchi", "z.bianchi@unisa.it");
        Docente dRossiAnna = new Docente("Annamaria", "Rossi", "a.rossi@unisa.it");
        Docente dRossiMario1 = new Docente("Mario", "Rossi", "m.rossi1@unisa.it");
        Docente dRossiMario2 = new Docente("mario", "rossi", "m.rossi2@unisa.it");

        List<Docente> lista = Arrays.asList(dRossiMario2, dBianchi, dRossiMario1, dRossiAnna);
        lista.sort(comparatore);

        assertEquals(Arrays.asList(dBianchi, dRossiAnna, dRossiMario1, dRossiMario2), lista);
    }
}