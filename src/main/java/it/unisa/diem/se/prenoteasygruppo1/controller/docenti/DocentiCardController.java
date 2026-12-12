/**
 *@file DocentiCardController.java
 *@brief Questo file definisce il controller JavaFX associato alla card del singolo docente
 * 
 * @details La classe @c DocentiCardController è responsabile della gestione
 * delle interazioni utente relative a una singola scheda docente caricata 
 * dinamicamente nella vista @c Docenti.fxml 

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
     * caricamento del file @c DocentiCard.fxml. Non esegue ulteriori operazioni
     * di inizializzazione.
     *
     * @param[in] url URL utilizzato per la risoluzione dei percorsi relativi
     *                alla classe radice, oppure @c null se non specificato.
     * @param[in] rb Risorse utilizzate per localizzare l'oggetto radice,
     *               oppure @c null se non specificate.
     *
     * @post Il controller della card docente risulta inizializzato.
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
    
    public Docente getDocente(){
        return docente;
    }
    
    /**
     * @brief Imposta il riferimento al controller della schermata dei docenti.
     *
     * @details Associa alla card l'istanza di @c DocentiController che la ospita,
     * consentendo ai pulsanti della scheda di delegare la navigazione e
     * l'apertura del pannello laterale di modifica.
     *
     * @param[in] controller Istanza di @c DocentiController da associare alla card.
     *
     * @post Il riferimento @p controller viene assegnato all'attributo omonimo
     *       della classe.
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
     * card, il metodo delega l'apertura della vista delle prenotazioni
     * richiamando @ref DocentiController::apriPrenotazioni(ActionEvent).
     * L'operazione viene eseguita solo se il riferimento al controller genitore
     * è stato impostato e non è @c null.
     *
     * @param[in] event Evento generato dall'attivazione del pulsante delle prenotazioni.
     *
     * @post Se @c controller non è @c null, viene invocato
     *       @ref DocentiController::apriPrenotazioni(ActionEvent).
     * @post Se @c controller è @c null, non viene eseguita alcuna operazione.
     *
     * @note Il filtraggio automatico delle prenotazioni sullo specifico docente
     *       rappresentato dalla card sarà completato in fase di implementazione.
     *
     * @see DocentiController::apriPrenotazioni(ActionEvent)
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
     * @ref DocentiController::mostraModificaDocente() sul controller genitore
     * per predisporre il pannello laterale in modalità modifica.
     *
     * @param[in] event Evento generato dall'attivazione del pulsante di modifica.
     *
     * @pre Il riferimento @c controller deve essere stato inizializzato tramite
     *      @ref setController(DocentiController) e non essere @c null.
     *
     * @post Il pannello laterale della schermata docenti viene aperto in
     *       modalità modifica.
     *
     * @see DocentiController::mostraModificaDocente()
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
     * configura i testi della finestra invocando
     * @ref ConfermaEliminazioneController::setView(String, String, String)
     * e visualizza un nuovo @c Stage con modalità @c Modality.APPLICATION_MODAL.
     * In caso di errore di I/O durante il caricamento della risorsa FXML,
     * l'eccezione @c IOException viene catturata e ne viene stampato lo stack trace.
     *
     * @param[in] event Evento generato dall'attivazione del pulsante di eliminazione.
     *
     * @pre La risorsa @c /testmockup/view/ConfermaEliminazione.fxml deve essere
     *      presente e accessibile nel classpath.
     *
     * @post Se il caricamento riesce, viene creata e mostrata la finestra modale
     *       di conferma configurata per la rimozione del docente.
     * @post Se si verifica una @c IOException, nessuna finestra viene aperta e
     *       la traccia dell'errore viene stampata su standard error.
     *
     * @see ConfermaEliminazioneController
     * @see ConfermaEliminazioneController::setView(String, String, String)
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
            stage.setTitle("Conferma Eliminazione");
            stage.setScene(new Scene(root));
        
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.show();
            
        } catch (IOException ex) {
            ex.printStackTrace();
        }
        
    }
    
    
    public HBox setCardDocente(Docente docente){
        this.docente=docente;
        
        cognomeLabel.setText(docente.getCognome());
        nomeLabel.setText(docente.getNome());
        emailLabel.setText(docente.getEmail());
        inizialeLabel.setText(String.valueOf(docente.getNome().charAt(0)));
        return card;
    }

    @FXML
    private void selezionatoButtonPressed(ActionEvent event) {
        docentiController.setDocenteSelezionato(docente);
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.close();
        
    }
    
    public void setSelectionMode(){
     selezionatoButton.setVisible(true);
     prenotazioniButton.setVisible(false);
     modificaDocenteButton.setVisible(false);
     eliminaDocenteButton.setVisible(false);
    }
    
}
