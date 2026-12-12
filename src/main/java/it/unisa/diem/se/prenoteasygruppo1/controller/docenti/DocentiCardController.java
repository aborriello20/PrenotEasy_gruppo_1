/**
 * @file DocentiCardController.java
 * @brief Questo file definisce il controller JavaFX associato alla card del singolo docente.
 *
 * @details La classe @c DocentiCardController è responsabile della gestione
 * delle interazioni utente relative a una singola scheda docente caricata
 * dinamicamente nella vista @c Docenti.fxml.
 */
package it.unisa.diem.se.prenoteasygruppo1.controller.docenti;

import it.unisa.diem.se.prenoteasygruppo1.model.docenti.Docente;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.HBox;
import javafx.stage.Modality;
import javafx.stage.Stage;
import it.unisa.diem.se.prenoteasygruppo1.controller.confermaEliminazione.ConfermaEliminazioneController;

/**
 * @class DocentiCardController
 * @brief Controller JavaFX per la gestione di una singola scheda docente.
 *
 * @details Implementa @c Initializable per gestire l'inizializzazione dei
 * controlli della card, l'associazione con l'istanza di @c Docente, la delega
 * delle azioni verso @c DocentiController (prenotazioni, modifica, selezione)
 * e l'apertura della finestra modale di conferma per l'eliminazione del docente.
 *
 * @see DocentiController
 * @see Docente
 * @see ConfermaEliminazioneController
 */
public class DocentiCardController implements Initializable {
    private boolean modalitaSelezione;
    private DocentiController docentiController;
    private Docente docente;

    @FXML
    private Button prenotazioniButton;
    @FXML
    private Button modificaDocenteButton;
    @FXML
    private Button eliminaDocenteButton;
    @FXML
    private HBox card;
    @FXML
    private Label inizialeLabel;
    @FXML
    private Label cognomeLabel;
    @FXML
    private Label nomeLabel;
    @FXML
    private Label emailLabel;
    @FXML
    private Button selezionatoButton;

    /**
     * @brief Inizializza il controller della card docente.
     *
     * @details Il metodo viene invocato automaticamente da JavaFX dopo il
     * caricamento del file @c DocentiCard.fxml. Imposta @c modalitaSelezione a
     * @c false, associa le proprietà @c managed alle rispettive proprietà
     * @c visible dei pulsanti della card e rende inizialmente invisibile
     * @c selezionatoButton.
     *
     * @param[in] url URL utilizzato per la risoluzione dei percorsi relativi
     *                alla classe radice, oppure @c null se non specificato.
     * @param[in] rb Risorse utilizzate per localizzare l'oggetto radice,
     *               oppure @c null se non specificate.
     *
     * @post @c modalitaSelezione è impostata a @c false e @c selezionatoButton
     *       risulta invisibile.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        modalitaSelezione=false;
        selezionatoButton.managedProperty().bind(selezionatoButton.visibleProperty());
        selezionatoButton.setVisible(false); 
        
        prenotazioniButton.managedProperty().bind(prenotazioniButton.visibleProperty());
        modificaDocenteButton.managedProperty().bind(modificaDocenteButton.visibleProperty());
        eliminaDocenteButton.managedProperty().bind(eliminaDocenteButton.visibleProperty());
        
    }  
    
    /**
     * @brief Restituisce il docente associato alla card.
     *
     * @return L'istanza di @c Docente assegnata a questo controller, oppure
     *         @c null se non ancora impostata.
     *
     * @post Lo stato interno del controller non viene modificato.
     *
     * @see Docente
     * @see setCardDocente(Docente)
     */
    public Docente getDocente(){
        return docente;
    }
    
    /**
     * @brief Imposta il riferimento al controller della schermata dei docenti.
     *
     * @details Associa alla card l'istanza di @c DocentiController che la ospita,
     * consentendo ai pulsanti della scheda di delegare la navigazione, la
     * selezione e l'apertura del pannello laterale di modifica.
     *
     * @param[in] controller Istanza di @c DocentiController da associare alla card.
     *
     * @post Il riferimento @p controller viene assegnato all'attributo
     *       @c docentiController della classe.
     *
     * @see DocentiController
     */
    public void setController(DocentiController controller){
        docentiController=controller;
    }

    /**
     * @brief Richiede l'apertura della schermata delle prenotazioni per il docente.
     *
     * @details In seguito alla pressione del pulsante delle prenotazioni sulla
     * card, delega l'apertura della vista delle prenotazioni filtrata sul docente
     * richiamando @ref DocentiController::apriPrenotazioniDocente(Docente) se
     * @c docentiController non è @c null.
     *
     * @param[in] event Evento generato dall'attivazione del pulsante delle prenotazioni.
     *
     * @post Se @c docentiController non è @c null, viene invocato
     *       @ref DocentiController::apriPrenotazioniDocente(Docente).
     * @post Se @c docentiController è @c null, non viene eseguita alcuna operazione.
     *
     * @see DocentiController::apriPrenotazioniDocente(Docente)
     * @see setController(DocentiController)
     */
    @FXML
    private void cercaPrenotazionePerDocente(ActionEvent event) {
        System.out.println("Premuto");
        if(docentiController !=null){
            docentiController.apriPrenotazioniDocente(docente);
        }
    }

    /**
     * @brief Richiede l'apertura del pannello laterale per la modifica del docente.
     *
     * @details Alla pressione del pulsante di modifica sulla card, invoca
     * @ref DocentiController::mostraModifica(Object) sul controller genitore
     * passando l'istanza @c docente corrente.
     *
     * @param[in] event Evento generato dall'attivazione del pulsante di modifica.
     *
     * @pre Il riferimento @c docentiController deve essere stato inizializzato
     *      tramite @ref setController(DocentiController) e non essere @c null.
     *
     * @post Il pannello laterale della schermata docenti viene aperto in
     *       modalità modifica con i dati di @c docente.
     *
     * @see DocentiController::mostraModifica(Object)
     * @see setController(DocentiController)
     */
    @FXML
    private void modificaDocenteButtonPressed(ActionEvent event) {
        docentiController.mostraModifica(docente);
    }

    /**
     * @brief Apre la finestra modale di conferma per l'eliminazione del docente.
     *
     * @details Carica la vista @c ConfermaEliminazione.fxml tramite @c FXMLLoader,
     * configura i testi e i riferimenti del controller di conferma
     * (@c ConfermaEliminazioneController) e visualizza un nuovo @c Stage con
     * modalità @c Modality.APPLICATION_MODAL. In caso di errore di I/O durante il
     * caricamento della risorsa FXML, l'eccezione @c IOException viene catturata
     * e ne viene stampato lo stack trace.
     *
     * @param[in] event Evento generato dall'attivazione del pulsante di eliminazione.
     *
     * @pre La risorsa
     *      @c /it/unisa/diem/se/prenoteasygruppo1/view/confermaEliminazione/ConfermaEliminazione.fxml
     *      deve essere presente e accessibile nel classpath.
     *
     * @post Se il caricamento riesce, viene creata e mostrata la finestra modale
     *       di conferma configurata per la rimozione del docente.
     * @post Se si verifica una @c IOException, nessuna finestra viene aperta e
     *       la traccia dell'errore viene stampata su standard error.
     *
     * @see ConfermaEliminazioneController
     * @see ConfermaEliminazioneController::setView(String, String, String, Object)
     * @see DocentiController::rimuovi(Object)
     */
    @FXML
    private void eliminaDocenteButtonPressed(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/it/unisa/diem/se/prenoteasygruppo1/view/confermaEliminazione/ConfermaEliminazione.fxml"));
            Parent root = loader.load();
            
            ConfermaEliminazioneController eliminazioneController = loader.getController();
            
            eliminazioneController.setView("Rimuovi Docente", "Sei sicuro di voler eliminare il docente?","L'operazione è irreversibile e cancellerà tutti i dati e le prenotazioni associati a questo docente.",this);
            
            eliminazioneController.setDocente(docente);
            eliminazioneController.setDocentiController(docentiController);
            
            Stage stage = new Stage();
            Stage owner = (Stage) ((Node) event.getSource()).getScene().getWindow(); 
            stage.initOwner(owner); 
            stage.getIcons().addAll(owner.getIcons());
            
            stage.setTitle("Conferma Eliminazione");
            stage.setScene(new Scene(root));
        
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.show();
            
        } catch (IOException ex) {
            ex.printStackTrace();
        }
        
    }
    
    /**
     * @brief Popola i campi della card con i dati del docente specificato.
     *
     * @details Associa l'istanza di @c Docente al controller e aggiorna le
     * etichette grafiche (cognome, nome, indirizzo email e iniziale del nome)
     * prima di restituire il contenitore radice della card.
     *
     * @param[in] docente Istanza di @c Docente da visualizzare sulla card.
     *
     * @pre Il parametro @p docente (con nome non vuoto) e i controlli @c FXML
     *      associati alle etichette e al contenitore @c card non devono essere @c null.
     *
     * @post L'attributo @c docente viene impostato al valore passato, le etichette
     *       riflettono i dati del docente e viene restituito il nodo @c HBox
     *       della card.
     *
     * @return Il contenitore grafico @c HBox rappresentante la card del docente.
     *
     * @see Docente
     * @see getDocente()
     */
    public HBox setCardDocente(Docente docente){
        this.docente=docente;
        
        cognomeLabel.setText(docente.getCognome());
        nomeLabel.setText(docente.getNome());
        emailLabel.setText(docente.getEmail());
        inizialeLabel.setText(String.valueOf(docente.getNome().charAt(0)));
        return card;
    }

    /**
     * @brief Gestisce la conferma della selezione del docente e chiude la finestra.
     *
     * @details Comunica il docente corrente al controller genitore tramite
     * @ref DocentiController::setDocenteSelezionato(Docente) e chiude lo
     * @c Stage associato all'evento che ha attivato il pulsante.
     *
     * @param[in] event Evento generato dalla pressione del pulsante di selezione.
     *
     * @pre @c docentiController deve essere inizializzato (non @c null).
     *
     * @post Il docente viene impostato su @c docentiController e la finestra
     *       corrente viene chiusa.
     *
     * @note Il pulsante di selezione è visibile solo quando la card è in
     *       modalità selezione (@ref setSelectionMode()).
     *
     * @see DocentiController::setDocenteSelezionato(Docente)
     * @see setSelectionMode()
     */
    @FXML
    private void selezionatoButtonPressed(ActionEvent event) {
        docentiController.setDocenteSelezionato(docente);
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.close();
        
    }
    
    /**
     * @brief Abilita la modalità di selezione della card nascondendo i pulsanti di gestione.
     *
     * @details Rende visibile il pulsante di conferma selezione (@c selezionatoButton)
     * e nasconde i pulsanti per prenotazioni, modifica ed eliminazione del docente.
     *
     * @pre I pulsanti @c selezionatoButton, @c prenotazioniButton,
     *      @c modificaDocenteButton ed @c eliminaDocenteButton devono essere
     *      stati inizializzati (non @c null).
     *
     * @post @c selezionatoButton è visibile, mentre @c prenotazioniButton,
     *       @c modificaDocenteButton ed @c eliminaDocenteButton non sono visibili.
     *
     * @see selezionatoButtonPressed(ActionEvent)
     * @see DocentiController::setModalitaSelezione(boolean)
     */
    public void setSelectionMode(){
     selezionatoButton.setVisible(true);
     prenotazioniButton.setVisible(false);
     modificaDocenteButton.setVisible(false);
     eliminaDocenteButton.setVisible(false);
    }
    
}