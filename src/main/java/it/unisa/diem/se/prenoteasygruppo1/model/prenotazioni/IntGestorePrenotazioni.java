/**
 * @file IntGestorePrenotazioni.java
 * @brief Interfaccia per la gestione delle prenotazioni delle aule.
 *
 */
package it.unisa.diem.se.prenoteasygruppo1.model.prenotazioni;

import it.unisa.diem.se.prenoteasygruppo1.model.aule.Aula;
import it.unisa.diem.se.prenoteasygruppo1.model.docenti.Docente;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

/**
 * @brief Definisce le operazioni di inserimento, modifica, rimozione e ricerca delle prenotazioni.
 *
 * Il gestore mantiene una collezione di prenotazioni e impedisce i conflitti, cioè
 * prenotazioni sovrapposte per la stessa aula, e può gestire prenotazioni
 * ripetute nel tempo (ricorrenze).
 * 
 * Tutte le operazioni che modificano la collezione delle prenotazioni
 * (inserimento, modifica e rimozione) salvano lo stato su file.
 *
 * @invariant nessun docente è associato a due prenotazioni le cui date coincidono e gli intervalli si sovrappongono
 * @invariant nessun'aula è associata a due prenotazioni le cui date coincidono e gli intervalli si sovrappongono
 * 
 * @see Prenotazione
 * @see Aula
 * @see Docente
 */
public interface IntGestorePrenotazioni {

    // adder
    /**
     * @brief Aggiunge una singola prenotazione.
     *
     * @pre @p prenotazione != null
     * @post se il risultato è @c true, la prenotazione è registrata e
     *       lo stato è salvato su file
     * @post se il risultato è @c false, lo stato del gestore non è cambiato
     *
     * @param[in] prenotazione prenotazione da aggiungere
     * @return @c true se la prenotazione è stata aggiunta e salvata,
     *         @c false altrimenti (ad esempio per un conflitto con
     *         un'altra prenotazione o per un salvataggio non riuscito)
     */
    boolean addPrenotazione(Prenotazione prenotazione);

    /**
     * @brief Aggiunge prenotazioni ripetute fino a una data di fine.
     *
     * Crea le prenotazioni a partire dalla data della prenotazione indicata
     * fino a @p dataDiFine, a distanza di una settimana l'una dall'altra.
     * Per semplicità ed efficienza, questo metodo
     * non usa l'inserimento della singola prenotazione: costruisce tutte le occorrenze, verifica i conflitti di
     * ciascuna e le inserisce solo se sono tutte libere,
     * poi salva una volta sola.
     *
     * @pre @p prenotazione != null
     * @pre @p dataDiFine non è precedente alla data della prenotazione
     * @post se il risultato è @c true, tutte le occorrenze sono registrate
     *       e lo stato è salvato su file (con un solo salvataggio)
     * @post se il risultato è @c false, nessuna occorrenza è stata
     *       registrata e lo stato del gestore non è cambiato
     *
     * @param[in] prenotazione prenotazione da cui parte la ricorrenza
     * @param[in] dataDiFine   data dell'ultima occorrenza
     * @return @c true se tutte le occorrenze sono state aggiunte, @c false
     *         se almeno una è in conflitto o il salvataggio non è riuscito
     */
    boolean addPrenotazione(Prenotazione prenotazione, LocalDate dataDiFine);

    /**
     * @brief Modifica una prenotazione esistente.
     *
     * Il controllo dei conflitti ignora la prenotazione stessa, quindi
     * lasciare invariata la fascia oraria non genera un falso conflitto.
     *
     * @pre @p prenotazione != null e la prenotazione è registrata
     * @post se il risultato è @c true, al posto della vechcia prenotazione
     *       ne è presente una con i nuovi valori e lo stato è salvato su file
     * @post se il risultato è @c false, la prenotazione e lo stato del
     *       gestore sono identici a quelli precedenti alla chiamata
     *
     * @param[in] prenotazione        prenotazione da modificare
     * @param[in] nuovoDocente        nuovo docente
     * @param[in] nuovaAula           nuova aula
     * @param[in] nuovoTipoAttivita   nuovo tipo di attività
     * @param[in] nuovoNomeAttivita   nuovo nome dell'attività
     * @param[in] nuovaData           nuova data
     * @param[in] nuovaOraInizio      nuova ora di inizio
     * @param[in] nuovaOraFine        nuova ora di fine
     * @return @c true se la modifica è stata applicata, @c false altrimenti
     *         (ad esempio per un conflitto con un'altra prenotazione)
     */
    boolean modificaPrenotazione(Prenotazione prenotazione, Docente nuovoDocente,Aula nuovaAula, TipoAttivita nuovoTipoAttivita,String nuovoNomeAttivita, LocalDate nuovaData,LocalTime nuovaOraInizio, LocalTime nuovaOraFine);

    // remover
    /**
     * @brief Rimuove una prenotazione.
     *
     * @pre @p prenotazione != null
     * @post se il risultato è @c true, la prenotazione non è più registrata
     *       e la collezione è salvata sul file
     * @param[in] prenotazione prenotazione da rimuovere
     * @return @c true se la prenotazione è stata rimossa, @c false se non
     *         era registrata
     */
    boolean removePrenotazione(Prenotazione prenotazione);
    
    /**
     * @brief Rimuove una prenotazione e tutte le sue successive.
     *
     * @pre @p prenotazione != null
     * @post se il risultato è @c true, la prenotazione e le sue successive non sono più 
     * registrate e la nuova collezione è salvata sul file
     * @param[in] prenotazione prenotazione da rimuovere
     * @return @c true se la prenotazione e le successive sono state rimosse, @c false se non
     *         era registrata
     */
    boolean removePrenotazioneESuccessive(Prenotazione prenotazione);
    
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
    
    /**
     * @brief Rimuove tutte le prenotazioni di un'aula.
     *
     * @pre @p aula != null
     * @post se il risultato è @c true, non ci son più prenotazioni associate all'aula
     * @post se il risultato è @c true, la collezione viene salvata
     *
     * @param[in] aula aula di cui rimuovere le prenotazioni
     * @return @c true se l'operazione è riuscita, @c false altrimenti
     */
    boolean removePrenotazioni(Aula aula);

    // ricerca 
    /**
     * @brief Verifica se una prenotazione è registrata.
     *
     * @param prenotazione prenotazione da cercare
     * @return @c true se la prenotazione è registrata, @c false altrimenti
     */
    boolean searchPrenotazione(Prenotazione prenotazione);
    
    /**
     * @brief Cerca le prenotazioni di una data in una fascia oraria.
     *
     * Sono incluse tutte le prenotazioni che ricadono anche solo parzialmente nella fascia oraria
     * 
     * @param[in] data      giorno di interesse
     * @param[in] oraInizio ora di inizio della fascia
     * @param[in] oraFine   ora di fine della fascia
     * @return la lista delle prenotazioni trovate, vuota se non ce ne sono
     */
    List<Prenotazione> searchPrenotazione(LocalDate data, LocalTime oraInizio,LocalTime oraFine);

    // getter
    /**
     * @brief Restituisce la copia di tutte le prenotazioni registrate.
     * @return la lista delle prenotazioni, vuota se non ce ne sono
     */
    List<Prenotazione> getPrenotazioni();
    
    /**
     * @brief Restituisce le prenotazioni di un docente.
     *
     * @pre @p docente != null.
     *
     * @param[in] docente docente di cui cercare le prenotazioni.
     * @return la lista delle prenotazioni del docente, vuota se non ne ha.
     */
    List<Prenotazione> getPrenotazioniConDocente(Docente docente);

    /**
     * @brief Restituisce le prenotazioni di una aula.
     *
     * @pre @p aula != null.
     *
     * @param[in] aula aula di cui cercare le prenotazioni.
     * @return la lista delle prenotazioni dell'aula, vuota se non ne ha.
     */
    List<Prenotazione> getPrenotazioniConAula(Aula aula);

    /**
     * @brief Indica se una prenotazione fa parte di una ricorrenza.
     *
     * @param[in] p prenotazione da controllare
     * @return @c true se la prenotazione appartiene a una serie di
     *         prenotazioni ripetute, @c false altrimenti
     */
    boolean isRicorrente(Prenotazione p);
    
    /**
     * @brief Restituisce l'inizio della ricorrenza di una prenotazione.
     *
     * @param[in] p prenotazione appartenente a una ricorrenza
     * @return l'inizio della ricorrenza
     */
    LocalDate inizioRicorrenza(Prenotazione p);
    
    /**
     * @brief Restituisce la fine della ricorrenza di una prenotazione.
     *
     * @param[in] p prenotazione appartenente a una ricorrenza
     * @return la fine della ricorrenza
     */
    LocalDate fineRicorrenza(Prenotazione p);
}
