/** 
 * @file Prenotazione.java
 * 
 * @brief Questo file contiene la definizione della classe Prenotazione. 
 * 
 * @details Modella una prenotazione nel sistema PrenotEasy associando un docente, un'aula,
 * un tipo di attività, una data e una fascia oraria. 
 *  Implementa l'interfaccia @ref Scrivibile per consentire la persistenza dei dati. 
*/
package it.unisa.diem.se.prenoteasygruppo1.model.prenotazioni;

import it.unisa.diem.se.prenoteasygruppo1.model.aule.Aula;
import it.unisa.diem.se.prenoteasygruppo1.model.docenti.Docente;
import it.unisa.diem.se.prenoteasygruppo1.model.persistenza.Scrivibile;
import java.time.LocalDate;
import java.time.LocalTime;
 
/**
 * @brief Classe che rappresenta la prenotazione di un'aula da parte di un docente.
 * @invariant L'ora di inizio deve essere strettamente precedente all'ora di fine (@c oraInizio < @c oraFine).
 * 
 * @note Ai fini della persistenza tramite @ref Scrivibile, nel file vengono salvati unicamente
 * il codice dell'aula e l'email del docente in quanto identificatori univoci. 
 */
public class Prenotazione implements Scrivibile {

    private Docente docente;                ///< Il docente titolare della prenotazione.
    private Aula aula;                      ///< L'aula in cui si svolge la prenotazione.
    private TipoAttivita tipoAttivita;      ///< La tipologia di attività (es. Lezione, Esame).

    private String nomeAttivita;            ///< Il nome o descrizione dell'attività svolta.
    private LocalDate data;                 ///< La data in cui è programmata la prenotazione.
    private LocalTime oraInizio;            ///< L'orario di inizio della prenotazione.
    private LocalTime oraFine;              ///< L'orario di fine della prenotazione.

    /**
     * @brief Costruisce ed inizializza un nuovo oggetto Prenotazione. 
     *  
     *  @param[in] docente L'istanza del @ref Docente che effettua la prenotazione. 
     *  @param[in] aula L'istanza dell'@ref Aula prenotata. 
     *  @param[in] tipoAttivita La tipologia di attività (@ref TipoAttivita). 
     *  @param[in] nomeAttivita Il nome o titolo dell'attività. 
     *  @param[in] data La data del giorno di prenotazione. 
     *  @param[in] oraInizio L'orario di inizio dell'attività. 
     *  @param[in] oraFine L'orario di fine dell'attività. 
     *  
     *  @pre I parametri @p docente, @p aula, @p tipoAttivita, @p nomeAttivita, @p data, @p oraInizio e @p oraFine non devono essere @c null. 
     *  @pre @p oraInizio deve essere antecedente a @p oraFine (@c oraInizio.isBefore(oraFine)). 
     *  
     *  @post Viene creata una nuova istanza di @ref Prenotazione con tutti i campi avvalorati. 
     */
    public Prenotazione(Docente docente, Aula aula, TipoAttivita tipoAttivita,
                        String nomeAttivita, LocalDate data,
                        LocalTime oraInizio, LocalTime oraFine) {
        // TODO: verificare l'invariante oraInizio < oraFine
        this.docente = docente;
        this.aula = aula;
        this.tipoAttivita = tipoAttivita;
        this.nomeAttivita = nomeAttivita;
        this.data = data;
        this.oraInizio = oraInizio;
        this.oraFine = oraFine;
    }

    /** 
     * @brief Restituisce il docente associato alla prenotazione. 
     *  @return L'istanza di @ref Docente titolare della prenotazione. 
     */
    public Docente getDocente() {
        // TODO
        return null;
    }

    /** 
     * @brief Restituisce l'aula riservata dalla prenotazione. 
     * @return L'istanza di @ref Aula associata alla prenotazione. 
     */
    public Aula getAula() {
        // TODO
        return null;
    }

    /**
     * @brief Restituisce la tipologia dell'attività prenotata. 
     * @return Il valore dell'enum @ref TipoAttivita. 
     */
    public TipoAttivita getTipoAttivita() {
        // TODO
        return null;
    }

    /**  
     * @brief Restituisce il nome dell'attività. 
     * @return Una @c String contenente il nome o descrizione dell'attività. 
     */
    public String getNomeAttivita() {
        // TODO
        return null;
    }

    /**
     * @brief Restituisce la data della prenotazione. 
     * @return L'oggetto @c LocalDate corrispondente al giorno della prenotazione. 
     */
    public LocalDate getData() {
        // TODO
        return null;
    }


    /**   
     * @brief Restituisce l'orario di inizio della prenotazione. 
     * @return L'oggetto @c LocalTime relativo all'ora di inizio. 
     */
    public LocalTime getOraInizio() {
        // TODO
        return null;
    }

    /**  
     * @brief Restituisce l'orario di fine della prenotazione. 
     * @return L'oggetto @c LocalTime relativo all'ora di fine. 
     */
    public LocalTime getOraFine() {
        // TODO
        return null;
    }

    /** 
     * @brief Imposta o aggiorna il docente associato alla prenotazione.
     * @param[in] docente Il nuovo @ref Docente da associare.
     * @pre @p docente non deve essere @c null.
     */ 
    void setDocente(Docente docente) {
        // TODO
    }

    /** 
     * @brief Imposta o aggiorna l'aula associata alla prenotazione.
     * @param[in] aula Il nuovo @ref Aula da associare.
     * @pre @p aula non deve essere @c null.
     */ 
    void setAula(Aula aula) {
        // TODO
    }

    /** 
     * @brief Imposta o aggiorna il tipo di attività associato alla prenotazione.
     * @param[in] tipoAttivita Il nuovo @ref tipoAttività da associare.
     * @pre @p tipoAttivita non deve essere @c null.
     */ 
    void setTipoAttivita(TipoAttivita tipoAttivita) {
        // TODO
    }

    /** 
     * @brief Imposta o aggiorna il nome dell'attività associata alla prenotazione.
     * @param[in] nomeattività Il nuovo nome dell'attività da associare.
     * @pre @p nomeAttivita non deve essere @c null.
     */ 
    void setNomeAttivita(String nomeAttivita) {
        // TODO
    }

    /** 
     * @brief Imposta o aggiorna la data associata alla prenotazione.
     * @param[in] data La nuova data (@c LocalDate) da associare.
     * @pre @p data non deve essere @c null.
     */ 
    void setData(LocalDate data) {
        // TODO
    }

    /**
     * @brief Imposta o aggiorna l'ora di inizio associata alla prenotazione.
     * @param[in] oraInizio Il nuovo orario di inizio (@c LocalTime) da associare.
     * @pre @p oraInizio non deve essere @c null.
     * @pre L'ora di inizio deve essere strettamente precedente all'ora di fine (@p oraInizio < @c oraFine).
     */
    void setOraInizio(LocalTime oraInizio) {
        // TODO: rispettare oraInizio < oraFine
    }

    /**
     * @brief Imposta o aggiorna l'ora di fine associata alla prenotazione.
     * @param[in] oraInizio Il nuovo orario di fine (@c LocalTime) da associare.
     * @pre @p oraFine non deve essere @c null.
     * @pre L'ora di inizio deve essere strettamente precedente all'ora di fine (@c oraInizio < @p oraFine).
     */
    
    void setOraFine(LocalTime oraFine) {
        // TODO: rispettare oraInizio < oraFine
    }

    /**  
     * @copydoc Scrivibile::getIntestazione
     */
    @Override
    public String getIntestazione() {
        // TODO
        return null;
    }

    /** 
     * @copydoc Scrivibile::getIntestazione
     */
    @Override
    public String toRow() {
        // TODO: salvare solo codice aula ed email docente
        return null;
    }
}
