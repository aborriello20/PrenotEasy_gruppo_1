package it.unisa.diem.se.prenoteasygruppo1.model.docenti;

import java.util.List;

import it.unisa.diem.se.prenoteasygruppo1.model.aule.Aula;
import it.unisa.diem.se.prenoteasygruppo1.model.aule.Edificio;
import it.unisa.diem.se.prenoteasygruppo1.model.aule.RisolutoreAule;

/**
 * @file IntGestoreDocenti.java
 * @brief Questo file contiene la dichiarazione dell'interfaccia IntGestoreDocenti.
 * 
 * @details L'interfaccia IntGestoreDocenti estende @ref RisolutoreDocenti e definisce il contratto 
 * per le operazioni di gestione della collezione dei docenti, quali l'inserimento, la modifica, 
 * la rimozione, la ricerca per nome, cognome ed il recupero dell'elenco completo.
 * 
 * @see RisolutoreDocenti
 * @see Docenti
 */
public interface IntGestoreDocenti extends RisolutoreDocenti {

    /**
     * @brief Aggiunge un nuovo docente al sistema.
     * 
     * @param[in] docente L'istanza di @ref Docente da inserire.
     * 
     * @pre @p docente non deve essere @c null.
     * 
     * @post Se l'operazione ha successo, il docente viene aggiunto alla collezione.
     *
     *  @return @c true se l'inserimento è avvenuto con successo; 
     *          @c false se il docente è già presente, se già esiste un docente con quella mail o se si verifica un errore.
     */
    boolean addDocente(Docente docente);

    /**
     * @brief Modifica le informazioni anagrafiche (nome e cognome) di un docente esistente nel sistema.
     * 
     * @param[in] docenteVecchio L'istanza di @ref Docente da aggiornare.
     * @param[in] nuovoNome Il nuovo nome da assegnare al docente.
     * @param[in] nuovoCognome Il nuovo cognome da assegnare al docente.
     * 
     * @pre @p docenteVecchio non deve essere @c null e deve essere presente nel sistema.
     * @pre @p nuovoNome non deve essere @c null né una stringa vuota.
     * @pre @p nuovoCognome non deve essere @c null né una stringa vuota.
     * 
     * @post Il nome ed il cognome dell'oggetto docente vengono aggiornati.
     * 
     * @return @c true se la modifica è avvenuta con successo; @c false altrimenti.
     */
    boolean modificaDocente(Docente docenteVecchio, String nuovoNome, String nuovoCognome);

    /**
     * @brief Rimuove un docente dal sistema.
     * 
     * @param[in] docente L'istanza di @ref Docente da rimuovere.
     * 
     * @pre @p docente non deve essere @c null e deve essere presente nel sistema.
     * 
     * @post Se restituisce @c true, l'oggetto docente viene rimosso dal sistema.
     * 
     * @return @c true se la rimozione è avvenuta con successo; @c false altrimenti.
     */
    boolean removeDocente(Docente docente);

    /**
     * @brief Ricerca i docenti il cui nome contiene la sequenza di caratteri specificata.
     * 
     * @details La ricerca è case-insensitive e verifica la corrispondenza parziale della sottostringa.
     * 
     * @param[in] nome La sequenza di caratteri da cercare all'interno del nome del docente.
     * 
     * @pre @p nome non deve essere @c null.
     * 
     * @post Lo stato interno del sistema e della collezione dei dati rimane del tutto inalterato.
     * 
     * @return Una @c List di @ref Docente contenente tutti i docenti il cui nome soddisfa il criterio di ricerca; 
     *         una lista vuota se nessun docente corrisponde.
     */
    List<Docente> getDocentiConNome(String nome);

    /**
     * @brief Ricerca i docenti il cui cognome contiene la sequenza di caratteri specificata.
     * 
     * @details La ricerca è case-insensitive e verifica la corrispondenza parziale della sottostringa.
     * 
     * @param[in] cognome La sequenza di caratteri da cercare all'interno del cognome del docente.
     * 
     * @pre @p cognome non deve essere @c null.
     * 
     * @post Lo stato interno del sistema e della collezione dei dati rimane del tutto inalterato.
     * 
     * @return Una @c List di @ref Docente contenente tutti i docenti il cui cognome soddisfa il criterio di ricerca; 
     *         una lista vuota se nessun docente corrisponde.
     */
    List<Docente> getDocentiConCognome(String cognome);

    /**
     * @brief Restituisce l'elenco completo di tutti i docenti registrati nel sistema.
     * 
     * @post Lo stato interno del sistema e della collezione dei dati rimane del tutto inalterato.
     * 
     * @return Una @c List di @ref Docente contenente tutti i docenti registrati nel sistema.
     */
    List<Docente> getDocenti();
}
