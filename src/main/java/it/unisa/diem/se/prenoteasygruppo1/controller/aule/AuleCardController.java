/**
 * @file CardAuleController.java
 * @brief Questo file definisce il controller JavaFX associato alla card della singola aula.
 *
 * @details La classe @c CardAuleController è responsabile della
 * gestione delle interazioni utente relative a una singola scheda aula
 * caricata dinamicamente nella vista @c Aule.fxml.
 */
package it.unisa.diem.se.prenoteasygruppo1.controller.aule;

import it.unisa.diem.se.prenoteasygruppo1.model.aule.Aula;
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
import javafx.scene.shape.SVGPath;

public class AuleCardController implements Initializable {
    private boolean modalitaSelezione = false;
    private Aula aula;
    private AuleController auleController;
    
    @FXML
    private Label nomeLabel;
    @FXML
    private Label codiceUnivocoLabel;
    @FXML
    private Label edificioLabel;
    @FXML
    private Label pianoLabel;
    @FXML
    private Label capienzaLabel;
    @FXML
    private HBox card;
    @FXML
    private Button prenotazioniButton;
    @FXML
    private Button modificaButton;
    @FXML
    private Button rimuoviButton;
    @FXML
    private Button selezionatoButton;


    /**
     * @brief Inizializza il controller della card aula.
     *
     * @details Il metodo viene invocato automaticamente da JavaFX dopo il
     * caricamento del file @c CardAule.fxml. Non esegue ulteriori
     * operazioni di inizializzazione.
     *
     * @param[in] url URL utilizzato per la risoluzione dei percorsi relativi
     *                alla classe radice, oppure @c null se non specificato.
     * @param[in] rb Risorse utilizzate per localizzare l'oggetto radice,
     *               oppure @c null se non specificate.
     *
     * @post Il controller della card aula risulta inizializzato.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        modalitaSelezione=false;
        selezionatoButton.managedProperty().bind(selezionatoButton.visibleProperty());
        selezionatoButton.setVisible(false); 
        
        prenotazioniButton.managedProperty().bind(prenotazioniButton.visibleProperty());
        modificaButton.managedProperty().bind(modificaButton.visibleProperty());
        rimuoviButton.managedProperty().bind(rimuoviButton.visibleProperty());
    } 
    
    /**
     * @brief Restituisce l'aula associata alla card.
     *
     * @return L'istanza di @c Aula assegnata a questo controller, oppure
     *         @c null se non ancora impostata.
     */
    public Aula getAula(){
        return aula;
    }
    
    /**
     * @brief Imposta il riferimento al controller della schermata delle aule.
     *
     * @details Associa alla card l'istanza di @c AuleController che la ospita,
     * consentendo ai pulsanti della scheda di delegare la navigazione e
     * l'apertura del pannello laterale di modifica.
     *
     * @param[in] controller Istanza di @c AuleController da associare alla card.
     *
     * @post Il riferimento @p controller viene assegnato all'attributo
     *       @c auleController della classe.
     *
     * @see AuleController
     */
    public void setController(AuleController controller){
        this.auleController=controller;
    }
    
    /**
     * @brief Richiede l'apertura della schermata delle prenotazioni per l'aula.
     *
     * @details In seguito alla pressione del pulsante delle prenotazioni sulla
     * card, il metodo delega l'apertura della vista delle prenotazioni
     * richiamando @ref AuleController::apriPrenotazioni(ActionEvent).
     * L'operazione viene eseguita solo se il riferimento al controller genitore
     * è stato impostato e non è @c null.
     *
     * @param[in] event Evento generato dall'attivazione del pulsante delle prenotazioni.
     *
     * @post Se @c auleController non è @c null, viene invocato
     *       @ref AuleController::apriPrenotazioni(ActionEvent).
     * @post Se @c auleController è @c null, non viene eseguita alcuna operazione.
     *
     * @note Il filtraggio automatico delle prenotazioni sulla specifica aula
     *       rappresentata dalla card sarà completato in fase di implementazione.
     *
     * @see AuleController::apriPrenotazioni(ActionEvent)
     * @see setAuleController(AuleController)
     */
    @FXML
    private void prenotazioniButtonPressed(ActionEvent event) {
        System.out.println("Premuto");
        if(auleController !=null){
            auleController.apriPrenotazioniAula(aula);
            
        }
    }

    /**
     * @brief Richiede l'apertura del pannello laterale per la modifica dell'aula.
     *
     * @details Alla pressione del pulsante di modifica sulla card, invoca
     * @ref AuleController::mostraModifica() sul controller genitore
     * per predisporre il pannello laterale in modalità modifica.
     *
     * @param[in] event Evento generato dall'attivazione del pulsante di modifica.
     *
     * @pre Il riferimento @c auleController deve essere stato inizializzato
     *      tramite @ref setAuleController(AuleController) e non essere @c null.
     *
     * @post Il pannello laterale della schermata aule viene aperto in
     *       modalità modifica.
     *
     * @see AuleController::mostraModifica()
     * @see setAuleController(AuleController)
     */
    @FXML
    private void modificaButtonPressed(ActionEvent event) {
        auleController.mostraModifica(aula);
    }
    

/**
     * @brief Apre la finestra modale di conferma per l'eliminazione dell'aula.
     *
     * @details Carica la vista @c ConfermaEliminazione.fxml tramite @c FXMLLoader,
     * configura i testi della finestra invocando
     * @ref ConfermaEliminazioneController::setView(String, String, String)
     * e visualizza un nuovo @c Stage con modalità @c Modality.APPLICATION_MODAL.
     * In caso di errore di I/O durante il caricamento della risorsa FXML,
     * l'eccezione @c IOException viene catturata e ne viene stampato lo stack trace.
     *
     * @param[in] event Evento generato dall'attivazione del pulsante di rimozione.
     *
     * @pre La risorsa @c /testmockup/view/ConfermaEliminazione.fxml deve essere
     *      presente e accessibile nel classpath.
     *
     * @post Se il caricamento riesce, viene creata e mostrata la finestra modale
     *       di conferma configurata per la rimozione dell'aula.
     * @post Se si verifica una @c IOException, nessuna finestra viene aperta e
     *       la traccia dell'errore viene stampata su standard error.
     *
     * @see ConfermaEliminazioneController
     * @see ConfermaEliminazioneController::setView(String, String, String)
     */
    @FXML
    private void rimuoviButtonPressed(ActionEvent event) {
        System.out.println("Tasto premuto");
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/it/unisa/diem/se/prenoteasygruppo1/view/confermaEliminazione/ConfermaEliminazione.fxml"));
            Parent root = loader.load();
            
            ConfermaEliminazioneController controllerEliminazione = loader.getController();
            
            controllerEliminazione.setView("Rimuovi Aula", "Sei sicuro di voler eliminare l'aula?","L'operazione è irreversibile e cancellerà tutti i dati e le prenotazioni associati a questa aula.", this);
            
            controllerEliminazione.setAula(aula);
            controllerEliminazione.setAuleController(auleController);
            
            Stage stage = new Stage();
            stage.setTitle("Conferma Eliminazione");
            stage.setScene(new Scene(root));
        
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.show();
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }

    /**
     * @brief Popola i campi della card con i dati dell'aula specificata.
     *
     * @details Associa l'istanza di @c Aula al controller e aggiorna le
     *          etichette grafiche (nome, codice univoco, edificio, piano e
     *          capienza) prima di restituire il contenitore radice della card.
     *
     * @param[in] aula Istanza di @c Aula da visualizzare sulla card.
     *
     * @pre Il parametro @p aula e i controlli @c FXML associati alle
     *      etichette e al contenitore @c card non devono essere @c null.
     *
     * @post L'attributo @c aula viene impostato al valore passato, le
     *       etichette riflettono i dati dell'aula e viene restituito il
     *       nodo @c HBox della card.
     *
     * @return Il contenitore grafico @c HBox rappresentante la card dell'aula.
     *
     * @see Aula
     */
    public HBox setCardAula(Aula aula){
        this.aula=aula;
        
        nomeLabel.setText(aula.getNome());
        codiceUnivocoLabel.setText(aula.getCodice());
        edificioLabel.setText("Edificio: "+aula.getEdificio());
        pianoLabel.setText("Piano: "+aula.getPiano());
        capienzaLabel.setText(String.valueOf(aula.getCapienza()));

        return card;
    }

    /**
     * @brief Gestisce la conferma della selezione dell'aula e chiude la finestra.
     *
     * @details Comunica l'aula corrente al controller genitore tramite
     *          @c auleController.setAulaSelezionata(aula) e chiude lo
     *          @c Stage associato all'evento che ha attivato il pulsante.
     *
     * @param[in] event Evento generato dalla pressione del pulsante di selezione.
     *
     * @pre Il riferimento @c auleController e il controllo sorgente dell'evento
     *      con relativa @c Scene e @c Window devono essere validi e non @c null.
     *
     * @post L'aula viene impostata su @c auleController e la finestra
     *       corrente viene chiusa.
     */
    @FXML
    private void selezionatoButtonPressed(ActionEvent event) {
        auleController.setAulaSelezionata(aula);
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.close();
    }
    
    public void setSelectionMode(){
     selezionatoButton.setVisible(true);
     prenotazioniButton.setVisible(false);
     modificaButton.setVisible(false);
     rimuoviButton.setVisible(false);
    }
       
}