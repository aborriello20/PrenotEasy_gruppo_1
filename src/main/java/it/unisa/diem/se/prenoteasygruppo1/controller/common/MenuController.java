/**
 * @file MenuController.java
 * @brief Questo file definisce il controller JavaFX della schermata principale (menu).
 *
 * @details La classe @c MenuController gestisce le interazioni utente relative
 * alla vista @c Menu.fxml, coordinando la navigazione verso le sezioni di
 * gestione delle prenotazioni, dei docenti e delle aule tramite @c ToolBarController
 * e l'apertura della finestra modale dei crediti.
 */
package it.unisa.diem.se.prenoteasygruppo1.controller.common;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.shape.SVGPath;
import javafx.stage.Modality;
import javafx.stage.Stage;

/**
 * @class MenuController
 * @brief Controller JavaFX per la vista principale del menu dell'applicazione.
 *
 * @details Implementa @c Initializable per gestire i pulsanti di accesso rapido
 * alle schermate principali (@c Prenotazioni.fxml, @c Docenti.fxml, @c Aule.fxml)
 * delegando il cambio vista a @c ToolBarController, oltre alla visualizzazione
 * della finestra modale @c Crediti.fxml.
 *
 * @see ToolBarController
 */
public class MenuController implements Initializable {

    private ToolBarController toolBarController;

    @FXML
    private Button prenotazioniButton;
    @FXML
    private Button docentiButton;
    @FXML
    private Button auleButton;
    @FXML
    private Button creditiButton;
    @FXML
    private SVGPath homeIcon;
    @FXML
    private SVGPath creditiIcon;
    @FXML
    private SVGPath prenotazioniIcon;
    @FXML
    private SVGPath prenotazioniGrandeIcon;
    @FXML
    private SVGPath docentiIcon;
    @FXML
    private SVGPath docentiGrandeIcon;
    @FXML
    private SVGPath auleGrandeIcon;

    /**
    * @brief Imposta il riferimento al controller della barra di navigazione.
    *
    * Il metodo associa al controller del menu un'istanza di
    *   @c ToolBarController, consentendo ai pulsanti presenti nella schermata
    *   principale di richiamare i metodi di navigazione definiti nella toolbar.
    *
    * @param[in] toolBarController Istanza del controller della barra di
    *   navigazione da associare al menu.
    *
    * @post Il riferimento @p toolBarController viene assegnato all'attributo
    *   omonimo della classe.
    * @post I metodi di navigazione del menu possono delegare le operazioni
    *   al controller della toolbar, se il riferimento è valido.
    *
    * @see ToolBarController
    */
    public void setToolBarController(ToolBarController toolBarController) {
        this.toolBarController = toolBarController;
    }
    
    /**
    * @brief Inizializza il controller della schermata principale.
    *
    * Il metodo viene invocato automaticamente da JavaFX dopo il caricamento
    *   del file FXML associato al controller. Non esegue ulteriori operazioni
    *   di inizializzazione.
    *
    * @param[in] url URL utilizzato per la risoluzione dei percorsi relativi
    *   alla classe radice, oppure @c null se non specificato.
    * @param[in] rb Risorse utilizzate per localizzare l'oggetto radice,
    *   oppure @c null se non specificate.
    *
    * @post Il controller della schermata principale risulta inizializzato
    *   da JavaFX.
    */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
    }    

    /**
     * @brief Apre la schermata di gestione delle prenotazioni
     * 
     * In seguito all'attivazione del pulsante associato il metodo
     *  chiama il metodo @ref ToolBarController::apriPrenotazioni(ActionEvent)
     *  definito nel controller della toolbar
     *  e carica la vista Prenotazioni.fxml nel centro del contenitore.
     * L'operazione viene eseguita esclusivamente se il riferimento al controller
     *  della toolbar è stato precedentemente impostato.
     * 
     * @param[in] event Evento generato dalla pressione del bottone Prenotazioni nel Menu.
     * 
     * @pre @p toolBarController deve essere stato inizializzato tramite
     *  @ref setToolBarController(ToolBarController).
     *
     * @post Se @p toolBarController non è @c null, viene richiesta l'apertura
     *   della schermata delle prenotazioni.
     * @post Se @p toolBarController è @c null, non viene eseguita alcuna operazione.
     *
     * @see ToolBarController::apriPrenotazioni(ActionEvent)
     * @see setToolBarController(ToolBarController)
    */
    @FXML
    private void apriPrenotazioni(ActionEvent event) {
        if (toolBarController != null) {
            toolBarController.apriPrenotazioni(event);     //chiama il metodo definito nel controller della toolbar
        }
    }

    /**
     * @brief Apre la schermata di gestione dei docenti
     * 
     * In seguito all'attivazione del pulsante associato il metodo
     *  chiama il metodo @ref ToolBarController::apriDocenti(ActionEvent)
     *  definito nel controller della toolbar
     *  e carica la vista Docenti.fxml nel centro del contenitore.
     * L'operazione viene eseguita esclusivamente se il riferimento al controller
     *  della toolbar è stato precedentemente impostato.
     * 
     * @param[in] event Evento generato dalla pressione del bottone Docenti nel Menu.
     * 
     * @pre @p toolBarController deve essere stato inizializzato tramite
     *  @ref setToolBarController(ToolBarController).
     *
     * @post Se @p toolBarController non è @c null, viene richiesta l'apertura
     *   della schermata dei docenti.
     * @post Se @p toolBarController è @c null, non viene eseguita alcuna operazione.
     *
     * @see ToolBarController::apriDocenti(ActionEvent)
     * @see setToolBarController(ToolBarController)
    */
    @FXML
    private void apriDocenti(ActionEvent event) {
        if(toolBarController!=null){
            toolBarController.apriDocenti(event);
        }
    }

    /**
     * @brief Apre la schermata di gestione delle aule
     * 
     * In seguito all'attivazione del pulsante associato il metodo
     *  chiama il metodo @ref ToolBarController::apriAule(ActionEvent)
     *  definito nel controller della toolbar
     *  e carica la vista Aule.fxml nel centro del contenitore.
     * L'operazione viene eseguita esclusivamente se il riferimento al controller
     *  della toolbar è stato precedentemente impostato.
     * 
     * @param[in] event Evento generato dalla pressione del bottone Aule nel Menu.
     * 
     * @pre @p toolBarController deve essere stato inizializzato tramite
     *  @ref setToolBarController(ToolBarController).
     *
     * @post Se @p toolBarController non è @c null, viene richiesta l'apertura
     *   della schermata delle aule.
     * @post Se @p toolBarController è @c null, non viene eseguita alcuna operazione.
     *
     * @see ToolBarController::apriAule(ActionEvent)
     * @see setToolBarController(ToolBarController)
    */
    @FXML
    private void apriAule(ActionEvent event) {
        if(toolBarController!=null){
            toolBarController.apriAule(event);
        }
    }

    /**
     * @brief Apre una finestra modale per la visualizzazione dei crediti.
     * 
     * In seguito all'attivazione del pulsante associato,
     *  il metodo carica tramite un oggetto @c FXMLLoader la vista  definita nel file @c Crediti.fxml
     *  Successivamente crea una nuova finestra
     * (@c Stage), ne imposta il titolo, associa la scena contenente la vista
     * caricata e configura la finestra come modale rispetto alla finestra
     * principale tramite @c Modality.APPLICATION_MODAL.
     * 
     * La finestra viene infine visualizzata attraverso il metodo @c show().
     *
     * In caso di errore durante il caricamento della risorsa FXML, viene
     * intercettata l'eccezione @c IOException e ne viene stampata la traccia
     * dello stack
     * 
     * @param[in] event Evento generato dalla pressione del tasto Credit nel Menu.
     * 
     * @post Se il caricamento avviene correttamente, viene creata e visualizzata una 
     *  nuova finestra modale contenente la schermata dei crediti.
     * 
     * @post Se il caricamente non va a buon fine viene lanciata una IOException e viene stampata.
     * 
     * @see Crediti.fxml 
     */
    @FXML
    private void apriCrediti(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/it/unisa/diem/se/prenoteasygruppo1/view/common/Crediti.fxml"));
            Parent root = loader.load();

            Scene scene = new Scene(root);
            Stage owner = (Stage) toolBarController.getMainBorderPane().getScene().getWindow();

            scene.getStylesheets().addAll(toolBarController.getMainBorderPane().getStylesheets());

            Stage stage = new Stage();
            stage.initOwner(owner); 
            stage.getIcons().addAll(owner.getIcons());
            stage.setTitle("Crediti");
            stage.setScene(scene);

            stage.initModality(Modality.APPLICATION_MODAL);
            stage.show();
        } catch (IOException ex) {
        ex.printStackTrace();
        }   
    }
    
}
