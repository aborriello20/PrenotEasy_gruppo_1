/**
 * @file IntControllerPrincipale.java
 * @brief Questo file definisce l'interfaccia comune per i controller principali delle viste.
 *
 * @details L'interfaccia @c IntControllerPrincipale stabilisce il contratto
 * condiviso dai controller delle schermate operative dell'applicazione (aule,
 * docenti e prenotazioni) per il collegamento alla toolbar e al gestore
 * applicativo e per la gestione uniforme delle operazioni CRUD e delle card.
 */

package it.unisa.diem.se.prenoteasygruppo1.controller.common;

/**
 * @interface IntControllerPrincipale
 * @brief Interfaccia comune per i controller principali delle schermate applicative.
 *
 * @details Definisce le operazioni standard condivise dai controller principali
 * per il collegamento alla toolbar e al gestore applicativo, la gestione del
 * pannello laterale di aggiunta o modifica e l'aggiornamento o rimozione delle
 * schede nella vista.
 *
 * @see ToolBarController
 * @see GestoreApplicazione
 */
public interface IntControllerPrincipale {

    /**
     * @brief Imposta il riferimento al controller della barra di navigazione.
     * 
     * Il metodo associa al controller in cui viene invocato un aggetto di @c ToolBarController,
     * consentendo alla schermata attuale di utilizzare i metodi della classe @c ToolBarController
     * 
     * @param[in] toolBarController Istanza del controller della barra di navigazione da associare
     * 
     * @post Il riferimento @p toolBarController viene assegnato all'attributo toolBarController della classe
     * 
     * @see ToolBarController
     */
    public void setToolBarController(ToolBarController toolBarController);

    /**
     * @brief Imposta il gestore dell'applicazione per l'accesso ai dati e ai servizi.
     *
     * @param[in] gestoreApplicazione Istanza di @c GestoreApplicazione da associare.
     *
     * @post Il riferimento al gestore dell'applicazione è impostato sull'istanza.
     *
     * @see GestoreApplicazione
     */
    public void setGestoreApplicazione(GestoreApplicazione gestoreApplicazione);

    /**
     * @brief Predispone il pannello laterale per l'inserimento di un nuovo elemento.
     *
     * @post La modalità di modifica è disattivata, i campi del pannello sono
     *       pronti per l'inserimento e il pannello laterale è visibile.
     *
     * @see mostraModifica(Object)
     */
    public void mostraAggiunta();

    /**
     * @brief Predispone il pannello laterale per la modifica di un elemento esistente.
     *
     * @param[in] obj Oggetto da modificare, se compatibile con il tipo gestito
     *            dal controller.
     *
     * @post Se @p obj è valido per il controller, la modalità di modifica è
     *       attivata, i campi sono popolati con i dati dell'elemento e il
     *       pannello laterale è visibile.
     *
     * @see mostraAggiunta()
     */
    public void mostraModifica(Object obj);

    /**
     * @brief Aggiorna le schede visualizzate nella vista corrente.
     *
     * @post Le schede presenti nella vista riflettono i dati aggiornati del
     *       gestore dell'applicazione.
     *
     * @see aggiungiCard(Object)
     */
    public void aggiornaCards();

    /**
     * @brief Crea e aggiunge alla vista la scheda relativa all'oggetto indicato.
     *
     * @param[in] obj Oggetto da cui ricavare i dati per costruire la scheda.
     *
     * @post Se @p obj è del tipo atteso, la relativa scheda viene aggiunta
     *       al contenitore della vista.
     *
     * @see aggiornaCards()
     */
    public void aggiungiCard(Object obj);

    /**
     * @brief Rimuove l'elemento associato all'oggetto indicato e aggiorna la vista.
     *
     * @param[in] obj Oggetto da rimuovere, se compatibile con il tipo gestito
     *            dal controller.
     *
     * @post Se @p obj è valido per il controller, l'elemento viene rimosso e la
     *       vista risulta aggiornata.
     *
     * @see aggiornaCards()
     */
    public void rimuovi(Object obj);

}
