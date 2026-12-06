/**
 * @file IntGestoreAule.java
 * @brief L'Interfaccia per la gestione di una collezione di aule.
 */
package it.unisa.diem.se.prenoteasygruppo1.model.aule;


import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

/**
 * @brief Definisce le operazioni di consultazione, aggiunta, distruzione e modifica delle aule.
 *
 * Questa interfaccia estende RisolutoreAule, quindi permette anche 
 * di ottenere un'aula a partire dal
 * suo codice tramite RisolutoreAule::getAuleConCodice().
 *
 * Le aule sono identificate dal codice, univoco e non modificabile.
 * Le aule sono inoltre organizzate come le foglie di un albero
 * (edificio, piano, aula): le operazioni di modifica devono mantenere
 * coerenti l'albero e gli attributi delle aule.
 *
 * @see RisolutoreAule
 * @see Aula
 * @see Edificio
 */
public interface IntGestoreAule extends RisolutoreAule {

    // getter
    /**
     * @brief Restituisce tutte le aule registrate.
     * @return la lista di tutte le aule. La lista è vuota se non ce ne sono
     */
    List<Aula> getAule();
    
    /**
     * @brief Restituisce le aule con il nome indicato.
     *
     * @param[in] nome nome da cercare (non nullo)
     * @return la lista delle aule corrispondenti, vuota se non ce ne sono
     */
    List<Aula> getAuleConNome(String nome);
    
    /**
     * @brief Restituisce le aule con almeno la capienza indicata.
     *
     * @param[in] capienza capienza minima richiesta
     * @return la lista delle aule con capienza maggiore o uguale a
     *         @p capienza. La lista è vuota se nessun'aula è abbastanza capiente
     */
    List<Aula> getAuleConCapienzaMinima(int capienza);
    
    
    /**
     * @brief Restituisce le aule di un edificio.
     *
     * @param[in] edificio nome dell'edificio (non nullo)
     * @return la lista delle aule dell'edificio. La lista è vuota se non ce ne sono
     */
    List<Aula> getAuleIn(String edificio);
    
    /**
     * @brief Restituisce le aule di un piano di un edificio.
     *
     * @param[in] edificio nome dell'edificio (non nullo)
     * @param[in] piano    piano dell'edificio  (non nullo)
     * @return la lista delle aule di quel piano. La lista è vuota se non ce ne sono
     */
    List<Aula> getAuleIn(String edificio, int piano);

    /**
     * @brief Restituisce le aule libere in una fascia oraria.
     *
     * Il risultato è calcolato come getAule() meno le aule restituite da
     * IntPrenotazioniAule::getAuleOccupate().
     *
     * @param[in] data      giorno di interesse (non nullo)
     * @param[in] oraInizio ora di inizio della fascia (non nulla)
     * @param[in] oraFine   ora di fine della fascia (non nulla)
     * @return la lista delle aule disponibili. La lista è vuota se non ce ne sono
     *
     * @see IntPrenotazioniAule
     */
    List<Aula> getAuleDisponibili(LocalDate data, LocalTime oraInizio,LocalTime oraFine);

    
    /**
     * @brief Restituisce gli edifici che contengono le aule.
     * @return la lista degli edifici, vuota se non ce ne sono
     */
    List<Edificio> getEdifici();

    // adder
    /**
     * @brief Aggiunge una nuova aula.
     *
     * Si assicura non esiste già un'aula con lo stesso codice
     * 
     * @param[in] aula aula da aggiungere (non nulla)
     * @return @c true se l'aula è stata aggiunta, @c false altrimenti
     */
    boolean addAula(Aula aula);

    /**
     * Modifica (il codice non è modificabile).
     * L'aula è identificata dal codice, che non cambia mai.
     * Se cambiano edificio o piano, l'aula viene spostata nell'albero
     * (remove, set, add). Se il salvataggio fallisce, la modifica in
     * memoria viene annullata.
     */
    
    /**
     * @brief Modifica gli attributi di un'aula esistente.
     *
     * L'aula è identificata dal codice, che non cambia mai e quindi non è
     * tra i parametri modificabili. Se cambiano edificio o piano, l'aula
     * deve essere spostata nell'albero (rimozione, poi modifica, poi reinserimento).
     *
     * Se il salvataggio fallisce, la modifica in memoria viene annullata.
     *
     * @param[in] aula           aula da modificare (non nulla)
     * @param[in] nuovoNome      nuovo nome dell'aula
     * @param[in] nuovoEdificio  nuovo edificio dell'aula
     * @param[in] nuovoPiano     nuovo piano dell'aula
     * @param[in] nuovaCapienza  nuova capienza, deve essere maggiore di zero
     * @return @c true se la modifica è stata applicata e salvata,
     *         @c false altrimenti
     *
     * @see Aula#setNome(String)
     */
    boolean modificaAula(Aula aula, String nuovoNome, String nuovoEdificio,
                         int nuovoPiano, int nuovaCapienza);

    // remover
    /**
     * @brief Rimuove un'aula.
     *
     * @param[in] aula aula da rimuovere (non nulla)
     * @return @c true se l'aula è stata rimossa, @c false altrimenti
     */
    boolean removeAula(Aula aula);
}
