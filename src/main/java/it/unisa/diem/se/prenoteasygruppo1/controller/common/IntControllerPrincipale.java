/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unisa.diem.se.prenoteasygruppo1.controller.common;

import it.unisa.diem.se.prenoteasygruppo1.controller.common.ToolBarController;
import it.unisa.diem.se.prenoteasygruppo1.controller.common.GestoreApplicazione;

/**
 *
 * @author Renyl
 */
public interface IntControllerPrincipale {
    
    
    
    
    
    /**
     * @brief Imposta il riferimento al controller della barra di navigazione.
     * 
     * Il metodo associa al controller in cui viene invocato un aggetto di @c ToolBarController,
     *  consentendo alla schermata attuale di utilizzare i metodi della classe @c ToolBarController
     * 
     * 
     * @param[in] toolBarController Istanza del controller della barra di navigazione da associare
     * 
     * @post Il riferimento @p toolBarController viene assegnato all'attributo toolBarController della classe
     * 
     * @see ToolBarController
     */
    public void setToolBarController(ToolBarController toolBarController);
    
    public void setGestoreApplicazione(GestoreApplicazione gesotreApplicazione);
    
    
    
    
        
    
    /**
     * @brief Predispone il pannello laterale per l'aggiunta di un docente, un aula o una prenotazione.
     * 
     * Il metodo attiva la modalità di aggiunta impostando @c modalitaModifica a @false.
     * Rende visibili il pannello laterale e il separatore verticale.
     * Aggiorna il titolo del pannello laterale e il testo sul pulsante di conferma.
     * Rendse visibile il campo per l'inserimento della mail.
     * 
     * 
     * @post @c modalitaModifica è impostato a @c false
     * @post Il pannello laterale e il separatore verticale risultano visibili.
     * @post Il titolo del pannello laterale è impostato a @c "Aggiungi Docente", "Aggiungi Aula" o "Aggiungi Prenotazione".
     * @post Il testo del pulsante di confemra è impostato a @c "Aggiungi".
     * @post Il campo email risulta visibile.
     * 
     * @see mostraModifica()
     * @see confermaButtonPressed(ActionEvent)
     */
    public void mostraAggiunta();
    
    
    
        /**
     * @biref Predispone il pannello laterale per l'azione di modifica di un docente, un'aula o una prenotazione.
     * 
     * Il metodo attiva la modalità di modifica impostando @c modalitaModifica a @c true.
     * Rende visibili il pannello laterale e il separatore verticale.
     * Aggiorna il titolo del pannello laterale e il testo nel pulsante di conferma.
     * Rende invisibile il campo email.
     * 
     * @post @c modalitaModifica è impostato a @c true.
     * @post Il pannello laterale e il separatore verticale sono resi visibili.
     * @post Il testo del titolo del pannello è impostato a @c "Modifica Docente", "Modifica Aula" o "Modifica Prenotazione".
     * @post Il testo del pulsante di conferma è impostato a @c "Salva".
     * @post Il campo email è reso invisibile.
     * 
     * 
     * @see mostraAggiunta()
     * @see confermaButtonPressed(ActionEvent)
     */
    public void mostraModifica(Object obj);
    
    public void aggiornaCards();
    
    public void aggiungiCard(Object obj);
    
    public void rimuovi(Object obj);
    
    
}
