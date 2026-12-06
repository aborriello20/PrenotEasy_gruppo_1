/**
 * @file IntPrenotazioniAule.java
 * @brief L'interfaccia con cui la gestione delle aule interagisce con le prenotazioni.
 */
package it.unisa.diem.se.prenoteasygruppo1.model.prenotazioni;

/**
 * @brief Interfaccia per le operazioni sulle prenotazioni di cui ha bisogno il gestore delle aule.
 *
 * Espone soltanto la parte delle prenotazioni che riguarda le aule, in modo
 * che il gestore delle aule (@ref it.unisa.diem.se.prenoteasygruppo1.model.aule.IntGestoreAule
 * "IntGestoreAule") non dipenda dall'interfaccia completa
 * @ref IntGestorePrenotazioni.
 *
 * Viene usata per:
 * - conoscere le aule occupate in una fascia oraria, da cui si ricavano le
 *   aule disponibili;
 * - eliminare le prenotazioni di un'aula quando questa viene rimossa.
 *
 * @see Aula
 * @see IntGestorePrenotazioni
 */
import it.unisa.diem.se.prenoteasygruppo1.model.aule.Aula;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public interface IntPrenotazioniAule {
    /**
     * @brief Restituisce le aule occupate in una data fascia oraria.
     *
     * Metodo di appoggio per @ref it.unisa.diem.se.prenoteasygruppo1.model.aule.IntGestoreAule::getAuleDisponibili
     * "getAuleDisponibili()".
     * 
     * @pre @p data != null
     * @pre @p oraInizio != null
     * @pre @p oraFine != null
     *
     * @param[in] data      giorno di interesse
     * @param[in] oraInizio ora di inizio della fascia
     * @param[in] oraFine   ora di fine della fascia
     * @return la lista delle aule occupate in quella fascia, vuota se
     *         nessuna lo è
     */
    List<Aula> getAuleOccupate(LocalDate data, LocalTime oraInizio,LocalTime oraFine);
    
    /**
     * @brief Rimuove tutte le prenotazioni di un'aula.
     *
     * Viene chiamato prima di eliminare l'aula, in modo che non restino
     * prenotazioni riferite a un'aula che non esiste più.
     *
     * @pre @p aula != null
     * @post se il risultato è @c true, nessuna prenotazione registrata
     *       riguarda l'aula e lo stato è salvato su file
     *
     * @param aula aula di cui rimuovere le prenotazioni
     * @return @c true se le prenotazioni sono state rimosse e lo stato
     *         salvato, @c false altrimenti
     */
    boolean removePrenotazioni(Aula aula);
}