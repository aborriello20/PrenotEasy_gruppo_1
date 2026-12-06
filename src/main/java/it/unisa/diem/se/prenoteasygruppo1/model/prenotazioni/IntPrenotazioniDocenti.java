/**
 * @file IntPrenotazioniDocenti.java
 * @brief L'interfaccia con cui la classe che gestisce i docenti accede alla gestione delle prenotazioni prenotazioni.
 *
 */
package it.unisa.diem.se.prenoteasygruppo1.model.prenotazioni;

/**
 * @brief Operazioni sulle prenotazioni di cui ha bisogno il gestore dei docenti.
 *
 * Espone soltanto la parte delle prenotazioni che deve essere usata nella gestione dei docenti.
 * @ref IntGestorePrenotazioni. È l'analogo, lato docenti, di
 * @ref IntPrenotazioniAule.
 *
 * Viene usata per:
 * - ottenere le prenotazioni di un docente;
 * - eliminare le prenotazioni di un docente quando questo viene rimosso.
 *
 * @see Docente
 * @see Prenotazione
 * @see IntGestorePrenotazioni
 * @see IntPrenotazioniAule
 */
import it.unisa.diem.se.prenoteasygruppo1.model.docenti.Docente;
import java.util.List;


/**
 * @brief Operazioni sulle prenotazioni di cui ha bisogno il gestore dei docenti.
 *
 * Espone soltanto la parte delle prenotazioni che riguarda i docenti, in
 * modo che il gestore dei docenti non dipenda dall'interfaccia completa
 * @ref IntGestorePrenotazioni. È l'analogo, lato docenti, di
 * @ref IntPrenotazioniAule.
 *
 * Viene usata per:
 * - ottenere le prenotazioni di un docente;
 * - eliminare le prenotazioni di un docente quando questo viene rimosso.
 *
 * @see Docente
 * @see Prenotazione
 * @see IntGestorePrenotazioni
 * @see IntPrenotazioniAule
 */
public interface IntPrenotazioniDocenti {
    /**
     * @brief Restituisce le prenotazioni di un docente.
     *
     * @pre @p docente != null
     *
     * @param[in] docente docente di cui cercare le prenotazioni
     * @return la lista delle prenotazioni del docente, vuota se non ne ha
     */
    List<Prenotazione> getPrenotazioniConDocente(Docente docente);
    /**
     * @brief Rimuove tutte le prenotazioni di un docente.
     *
     * @pre @p docente != null
     * @post se il risultato è @c true, non ci son più prenotazioni associate al docente
     * @post se il risultato è @c true, la collezione viene salvata
     *
     * @param[in] docente docente di cui rimuovere le prenotazioni
     * @return @c true se l'operazione è riuscita, @c false altrimenti
     */
    boolean removePrenotazioni(Docente docente);
}
