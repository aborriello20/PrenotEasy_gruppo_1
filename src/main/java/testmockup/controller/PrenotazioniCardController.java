/**
 * @file CardPrenotazioniController.java
 * @brief Questo file definisce il controller JavaFX associato alla card della singola prenotazione.
 *
 * @details La classe @c CardPrenotazioniController è responsabile
 * della gestione delle interazioni utente relative a una singola scheda
 * prenotazione caricata dinamicamente nella vista @c Prenotazioni.fxml.
 */
package testmockup.controller;

import it.unisa.diem.se.prenoteasygruppo1.model.prenotazioni.Prenotazione;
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
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;
import testmockup.controller.PrenotazioniController;


public class PrenotazioniCardController implements Initializable {

    private Prenotazione prenotazione;
    
    private PrenotazioniController controller;
    @FXML
    private Button modificaButton;
    @FXML
    private Button rimuoviButton;
    @FXML
    private VBox card;
    @FXML
    private Label nomeLabel;
    @FXML
    private Label tipoLabel;
    @FXML
    private Label docenteNomeCognomeLabel;
    @FXML
    private Label aulaNomeCodiceLabel;
    @FXML
    private Label dataLabel;
    @FXML
    private Label oraLabel;
    @FXML
    private Label ricorrenzaLabel;
    @FXML
    private Label infoRicorrenzaLabel;
    
    
    /**
     * @brief Inizializza il controller della card prenotazione.
     *
     * @details Il metodo viene invocato automaticamente da JavaFX dopo il
     * caricamento del file @c CardPrenotazioni.fxml. Non esegue
     * ulteriori operazioni di inizializzazione.
     *
     * @param[in] url URL utilizzato per la risoluzione dei percorsi relativi
     *                alla classe radice, oppure @c null se non specificato.
     * @param[in] rb Risorse utilizzate per localizzare l'oggetto radice,
     *               oppure @c null se non specificate.
     *
     * @post Il controller della card prenotazione risulta inizializzato.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    
    
    
    /**
     * @brief Imposta il riferimento al controller della schermata delle prenotazioni.
     *
     * @details Associa alla card l'istanza di @c PrenotazioniController che la
     * ospita, consentendo ai pulsanti della scheda di delegare l'apertura del
     * pannello laterale di modifica.
     *
     * @param[in] controller Istanza di @c PrenotazioniController da associare alla card.
     *
     * @post Il riferimento @p controller viene assegnato all'attributo omonimo
     *       della classe.
     *
     * @see PrenotazioniController
     */
    public void setController(PrenotazioniController controller){
        this.controller=controller;
    }

    /**
     * @brief Richiede l'apertura del pannello laterale per la modifica della prenotazione.
     *
     * @details Alla pressione del pulsante di modifica sulla card, invoca
     * @ref PrenotazioniController::mostraModificaPrenotazioni() sul controller
     * genitore per predisporre il pannello laterale in modalità modifica.
     *
     * @param[in] event Evento generato dall'attivazione del pulsante di modifica.
     *
     * @pre Il riferimento @c controller deve essere stato inizializzato tramite
     *      @ref setController(PrenotazioniController) e non essere @c null.
     *
     * @post Il pannello laterale della schermata prenotazioni viene aperto in
     *       modalità modifica.
     *
     * @see PrenotazioniController::mostraModificaPrenotazioni()
     * @see setController(PrenotazioniController)
     */
    @FXML
    private void modificaButtonPressed(ActionEvent event) {
        controller.mostraModifica(prenotazione);
    }

    
    /**
     * @brief Apre la finestra modale di conferma per l'eliminazione della prenotazione.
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
     *       di conferma configurata per la rimozione della prenotazione.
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
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/testmockup/view/ConfermaEliminazione.fxml"));
            Parent root = loader.load();
            
            ConfermaEliminazioneController controllerEliminazione = loader.getController();
            
            controllerEliminazione.setView("Rimuovi Prenotazione", "Sei sicuro di voler eliminare la prenotazione?","L'operazione è irreversibile e cancellerà tutti i dati associati a questa prenotazione.");
            
            controllerEliminazione.setPrenotazione(prenotazione);
            controllerEliminazione.setPrenotazioniController(controller);
            
            
            Stage stage = new Stage();
            stage.setTitle("Conferma Eliminazione");
            stage.setScene(new Scene(root));
        
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.show();
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }
    
    public VBox setCardPrenotazione(Prenotazione p){
        this.prenotazione=p;
        
        nomeLabel.setText(p.getNomeAttivita());
        tipoLabel.setText(String.valueOf(p.getTipoAttivita()));
        docenteNomeCognomeLabel.setText(p.getDocente().getNome()+ " "+p.getDocente().getCognome());
        aulaNomeCodiceLabel.setText(p.getAula().getEtichetta());
        
        dataLabel.setText(String.valueOf(p.getData()));
        oraLabel.setText(String.valueOf(p.getOraInizio())+" - "+String.valueOf(p.getOraFine()));
       
        if(controller.getGestoreApplicazione().getGestorePrenotazioni().isRicorrente(p)){
            ricorrenzaLabel.setText("Ricorrenza\nSettimanale");
        
            Prenotazione ultimaPrenotazione = null;
            for(Prenotazione prenotazione : controller.getGestoreApplicazione().getGestorePrenotazioni().getPrenotazioni()){
                if(prenotazione.getDocente().equals(p.getDocente())
                    && prenotazione.getAula().equals(p.getAula())
                    && prenotazione.getData().isAfter(p.getData())){
                        if(ultimaPrenotazione == null || prenotazione.getData().isAfter(ultimaPrenotazione.getData()))
                            ultimaPrenotazione = prenotazione;
                        }   
            }
            infoRicorrenzaLabel.setText("Dal "+p.getData()+"\nfino al "+ultimaPrenotazione.getData());
            //modifica icona
            return card;
        }
        
        
        ricorrenzaLabel.setText("Singola");
        //modifica icona
        return card;
    }
}
