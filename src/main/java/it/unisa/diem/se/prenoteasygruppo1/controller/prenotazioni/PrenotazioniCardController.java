/**
 * @file PrenotazioniCardController.java
 * @brief Questo file definisce il controller JavaFX associato alla card della singola prenotazione.
 *
 * @details La classe @c PrenotazioniCardController è responsabile della gestione
 * delle interazioni utente relative a una singola scheda prenotazione caricata
 * dinamicamente nella vista @c Prenotazioni.fxml.
 */
package it.unisa.diem.se.prenoteasygruppo1.controller.prenotazioni;

import it.unisa.diem.se.prenoteasygruppo1.model.prenotazioni.Prenotazione;
import java.io.IOException;
import java.net.URL;
import java.time.format.TextStyle;
import java.util.Locale;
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
import it.unisa.diem.se.prenoteasygruppo1.controller.confermaEliminazione.ConfermaEliminazioneController;
import javafx.scene.shape.SVGPath;
import javafx.scene.Node;

/**
 * @class PrenotazioniCardController
 * @brief Controller JavaFX per la gestione di una singola scheda prenotazione.
 *
 * @details Implementa @c Initializable per gestire il popolamento grafico
 * della card con i dati di una @c Prenotazione (incluso lo stato di ricorrenza
 * settimanale o singola), la richiesta di modifica verso @c PrenotazioniController
 * e l'apertura della finestra modale di conferma per l'eliminazione.
 *
 * @see PrenotazioniController
 * @see Prenotazione
 * @see ConfermaEliminazioneController
 */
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
    @FXML
    private SVGPath docenteIcon;
    @FXML
    private SVGPath aulaIcon;
    @FXML
    private SVGPath dataIcon;
    @FXML
    private SVGPath oraIcon;
    @FXML
    private SVGPath ricorrenzaIcon;
    @FXML
    private Label giornoDellaSettimanaLabel;
    
    
    /**
     * @brief Inizializza il controller della card prenotazione.
     *
     * @details Il metodo viene invocato automaticamente da JavaFX dopo il
     * caricamento del file @c PrenotazioniCard.fxml. Non esegue ulteriori
     * operazioni di inizializzazione.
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
     * pannello laterale di modifica, l'eliminazione e l'accesso al gestore
     * applicativo.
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
     * @ref PrenotazioniController::mostraModifica(Object) sul controller
     * genitore passando l'istanza @c prenotazione corrente.
     *
     * @param[in] event Evento generato dall'attivazione del pulsante di modifica.
     *
     * @pre Il riferimento @c controller deve essere stato inizializzato tramite
     *      @ref setController(PrenotazioniController) e non essere @c null.
     *
     * @post Il pannello laterale della schermata prenotazioni viene aperto in
     *       modalità modifica con i dati di @c prenotazione.
     *
     * @see PrenotazioniController::mostraModifica(Object)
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
     * configura i riferimenti e i testi della finestra tramite
     * @ref ConfermaEliminazioneController::setView(String, String, String, Object)
     * e visualizza un nuovo @c Stage con modalità @c Modality.APPLICATION_MODAL.
     * In caso di errore di I/O durante il caricamento della risorsa FXML,
     * l'eccezione @c IOException viene catturata e ne viene stampato lo stack trace.
     *
     * @param[in] event Evento generato dall'attivazione del pulsante di rimozione.
     *
     * @pre La risorsa
     *      @c /it/unisa/diem/se/prenoteasygruppo1/view/confermaEliminazione/ConfermaEliminazione.fxml
     *      deve essere presente e accessibile nel classpath.
     *
     * @post Se il caricamento riesce, viene creata e mostrata la finestra modale
     *       di conferma configurata per la rimozione della prenotazione.
     * @post Se si verifica una @c IOException, nessuna finestra viene aperta e
     *       la traccia dell'errore viene stampata su standard error.
     *
     * @see ConfermaEliminazioneController
     * @see ConfermaEliminazioneController::setView(String, String, String, Object)
     * @see PrenotazioniController::rimuovi(Object)
     * @see PrenotazioniController::rimuoviRicorrenze(Prenotazione)
     */
    @FXML
    private void rimuoviButtonPressed(ActionEvent event) {
        System.out.println("Tasto premuto");
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/it/unisa/diem/se/prenoteasygruppo1/view/confermaEliminazione/ConfermaEliminazione.fxml"));
            Parent root = loader.load();
            
            ConfermaEliminazioneController controllerEliminazione = loader.getController();
            
            
            
            controllerEliminazione.setPrenotazione(prenotazione);
            controllerEliminazione.setPrenotazioniController(controller);
            
            controllerEliminazione.setView("Rimuovi Prenotazione", "Sei sicuro di voler eliminare la prenotazione?","L'operazione è irreversibile e cancellerà tutti i dati associati a questa prenotazione.", this);
            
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
     * @brief Popola i campi della card con i dati della prenotazione specificata.
     *
     * @details Associa l'istanza di @c Prenotazione al controller e aggiorna le
     * etichette grafiche con nome attività, tipologia, docente, aula, data,
     * fascia oraria e informazioni sulla ricorrenza settimanale o singola,
     * restituendo infine il contenitore radice della card.
     *
     * @param[in] p Istanza di @c Prenotazione da visualizzare sulla card.
     *
     * @pre Il parametro @p p, il riferimento @c controller con il relativo
     *      @c GestoreApplicazione e i controlli FXML della card non devono
     *      essere @c null.
     *
     * @post L'attributo @c prenotazione viene impostato su @p p, le etichette
     *       riflettono i dati della prenotazione e viene restituito @c card.
     *
     * @return Il contenitore grafico @c VBox rappresentante la card della prenotazione.
     *
     * @see Prenotazione
     * @see PrenotazioniController::getGestoreApplicazione()
     */
    public VBox setCardPrenotazione(Prenotazione p){
        this.prenotazione=p;
        
        nomeLabel.setText(p.getNomeAttivita());
        tipoLabel.setText(String.valueOf(p.getTipoAttivita()));
        docenteNomeCognomeLabel.setText(p.getDocente().getNome()+ " "+p.getDocente().getCognome());
        aulaNomeCodiceLabel.setText(p.getAula().getEtichetta());
        
        String giorno = p.getData().getDayOfWeek().getDisplayName(TextStyle.FULL, Locale.ITALIAN); // prendo il giorno della settimana 
        giorno = giorno.substring(0, 1).toUpperCase() + giorno.substring(1); // lo scrivo con la prima lettera maiuscola, il resto minuscolo
        giornoDellaSettimanaLabel.setText(giorno); // imposta la label
       
        dataLabel.setText(String.valueOf(p.getData()));
        oraLabel.setText(String.valueOf(p.getOraInizio())+" - "+String.valueOf(p.getOraFine()));
       
        if(controller.getGestoreApplicazione().getGestorePrenotazioni().isRicorrente(p)){
            
            giorno = p.getData().getDayOfWeek().getDisplayName(TextStyle.FULL, Locale.ITALIAN); // prendo il giorno della settimana 
            giorno = giorno.substring(0, 1).toUpperCase() + giorno.substring(1); // lo scrivo con la prima lettera maiuscola, il resto minuscolo
            giornoDellaSettimanaLabel.setText(giorno); // imposta la label
            
            ricorrenzaLabel.setText("Ricorrenza\nSettimanale");
            infoRicorrenzaLabel.setText("Dal "+p.getData()+"\nfino al "+controller.getGestoreApplicazione().getGestorePrenotazioni().fineRicorrenza(p));
            ricorrenzaIcon.setContent("M3.1 12V9a3.9 3.9 0 0 1 3.9-3.9h10.83l-1.46-1.46a.9.9 0 1 1 1.27-1.27l3 3a.9.9 0 0 1 0 1.27l-3 3a.9.9 0 1 1-1.27-1.27l1.46-1.46H7a2.1 2.1 0 0 0-2.1 2.1v3a.9.9 0 1 1-1.8 0zM6.52 14.36a.9.9 0 1 1 1.27 1.27l-1.46 1.46h10.83a2.1 2.1 0 0 0 2.1-2.1v-3a.9.9 0 0 1 1.8 0v3a3.9 3.9 0 0 1-3.9 3.9H6.33l1.46 1.46a.9.9 0 1 1-1.27 1.27l-3-3a.9.9 0 0 1 0-1.27z");
            return card;
        }
        
        
        ricorrenzaLabel.setText("Singola");
        infoRicorrenzaLabel.setText("");
        ricorrenzaIcon.setContent("M12.73,17.27Q12,16.55 12,15.5t0.73-1.78T14.5,13t1.78,0.72T17,15.5t-0.72,1.77T14.5,18t-1.77-0.73ZM5,22q-0.83,0-1.41-0.59T3,20V6Q3,5.18 3.59,4.59T5,4H6V2H8V4h8V2h2V4h1q0.83,0 1.41,0.59Q21,5.18 21,6V20q0,0.82-0.59,1.41T19,22H5Zm0-2H19V10H5V20ZM5,8H19V6H5V8ZM5,8V6V8Z");
        return card;
    }
}