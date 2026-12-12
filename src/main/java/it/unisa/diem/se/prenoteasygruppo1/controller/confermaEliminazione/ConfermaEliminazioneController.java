/**
 * @file ConfermaEliminazioneController.java
 * @brief Questo file definisce il controller JavaFX associato alla finestra modale di conferma eliminazione.
 *
 * @details La classe @c ConfermaEliminazioneController, è responsabile
 * della configurazione dei testi e della gestione delle azioni di
 * conferma o annullamento nella finestra di dialogo condivisa
 * @c ConfermaEliminazione.fxml.
 */
package it.unisa.diem.se.prenoteasygruppo1.controller.confermaEliminazione;

import it.unisa.diem.se.prenoteasygruppo1.controller.prenotazioni.PrenotazioniController;
import it.unisa.diem.se.prenoteasygruppo1.controller.docenti.DocentiController;
import it.unisa.diem.se.prenoteasygruppo1.controller.aule.AuleController;
import it.unisa.diem.se.prenoteasygruppo1.controller.prenotazioni.PrenotazioniCardController;
import it.unisa.diem.se.prenoteasygruppo1.model.aule.Aula;
import it.unisa.diem.se.prenoteasygruppo1.model.docenti.Docente;
import it.unisa.diem.se.prenoteasygruppo1.model.prenotazioni.Prenotazione;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.shape.SVGPath;
import javafx.scene.text.Text;
import javafx.stage.Stage;


public class ConfermaEliminazioneController implements Initializable {
    
    private Docente docente=null;
    private DocentiController docentiController;
    
    private Aula aula=null;
    private AuleController auleController;
    
    private Prenotazione prenotazione=null;
    private PrenotazioniController prenotazioniController;
     

    @FXML
    private Button annullaEliminazioneButton;
    @FXML
    private Label titoloLabel;
    @FXML
    private Label domandaLabel;
    @FXML
    private Text descrizioneLabel;
    @FXML
    private Button eliminaButton;
    @FXML
    private SVGPath rimuoviIcon;
    @FXML
    private Button eliminaRicorrenzeButton;

/**
     * @brief Inizializza il controller della finestra di conferma eliminazione.
     *
     * @details Il metodo viene invocato automaticamente da JavaFX dopo il
     * caricamento del file @c ConfermaEliminazione.fxml. Non esegue
     * ulteriori operazioni di inizializzazione.
     *
     * @param[in] url URL utilizzato per la risoluzione dei percorsi relativi
     *                alla classe radice, oppure @c null se non specificato.
     * @param[in] rb Risorse utilizzate per localizzare l'oggetto radice,
     *               oppure @c null se non specificate.
     *
     * @post Il controller della finestra di conferma risulta inizializzato.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        eliminaRicorrenzeButton.managedProperty().bind(eliminaRicorrenzeButton.visibleProperty());
        eliminaRicorrenzeButton.setVisible(false);
    }   
    
    public void setDocente(Docente docente){
        this.docente=docente;
    }
    public void setDocentiController(DocentiController controller){
        docentiController=controller;
    }
    
    public void setAula(Aula aula){
        this.aula=aula;
    }
    public void setAuleController(AuleController controller){
        auleController=controller;
    }
    
    public void setPrenotazione(Prenotazione prenotazione){
        this.prenotazione=prenotazione;
    }
    public void setPrenotazioniController(PrenotazioniController controller){
        this.prenotazioniController=controller;
    }
    
    /**
     * @brief Configura i testi visualizzati nella finestra di conferma.
     *
     * @details Imposta dinamicamente il titolo, la domanda principale e il testo
     * descrittivo della finestra modale, consentendo il riutilizzo della vista
     * @c ConfermaEliminazione.fxml per le diverse entità del dominio (docenti,
     * aule e prenotazioni).
     *
     * @param[in] titolo Testo da assegnare all'intestazione della finestra di conferma.
     * @param[in] domanda Domanda di conferma da mostrare all'utente.
     * @param[in] descrizione Messaggio esplicativo sugli effetti dell'eliminazione.
     *
     * @pre I componenti FXML @c titoloLabel, @c domandaLabel e @c descrizioneLabel
     *      devono essere stati inizializzati da JavaFX e non essere @c null.
     *
     * @post Il testo di @c titoloLabel viene impostato a @p titolo.
     * @post Il testo di @c domandaLabel viene impostato a @p domanda.
     * @post Il testo di @c descrizioneLabel viene impostato a @p descrizione.
     */
    public void setView(String titolo, String domanda, String descrizione, Object controller){
        eliminaRicorrenzeButton.setVisible(false);
        if(controller instanceof PrenotazioniCardController){
            PrenotazioniCardController pcc = (PrenotazioniCardController) controller;
            if(prenotazioniController.getGestoreApplicazione().getGestorePrenotazioni().isRicorrente(prenotazione)){
                eliminaRicorrenzeButton.setVisible(true);
            }
        }
        titoloLabel.setText(titolo);
        domandaLabel.setText(domanda);
        descrizioneLabel.setText(descrizione);
    };

/**
     * @brief Annulla l'operazione di eliminazione e chiude la finestra modale.
     *
     * @details Gestisce la pressione del pulsante di annullamento invocando
     * @ref chiudiFinestra(ActionEvent), senza apportare alcuna modifica ai dati.
     *
     * @param[in] event Evento generato dall'attivazione del pulsante di annullamento.
     *
     * @post La finestra modale di conferma viene chiusa senza eseguire alcuna
     *       eliminazione.
     *
     * @see chiudiFinestra(ActionEvent)
     */
    @FXML
    private void annullaEliminazioneButtonPressed(ActionEvent event) {
        chiudiFinestra(event);
    }

    
    /**
     * @brief Conferma l'operazione di eliminazione e chiude la finestra modale.
     *
     * @details Gestisce la pressione del pulsante di conferma dell'eliminazione.
     * Dopo l'esecuzione della logica di rimozione, richiama
     * @ref chiudiFinestra(ActionEvent) per chiudere la finestra di dialogo.
     *
     * @param[in] event Evento generato dall'attivazione del pulsante di conferma.
     *
     * @post Viene avviata l'operazione di eliminazione prevista e la finestra
     *       modale viene chiusa.
     *
     * @note La logica effettiva di eliminazione dell'entità selezionata deve
     *       ancora essere implementata. Nonostante l'identificatore del metodo
     *       richiami il docente, l'handler è condiviso per tutte le richieste
     *       di rimozione gestite dalla modale.
     *
     * @see chiudiFinestra(ActionEvent)
     */
    @FXML
    private void eliminaButtonPressed(ActionEvent event) {
        
        if(docente!=null){
            docentiController.rimuovi(docente);
        }
        if(aula != null){
            auleController.rimuovi(aula);
        }
        
        if(prenotazione != null){
            prenotazioniController.rimuovi(prenotazione);
            
        }
        chiudiFinestra(event);
        
        
    }
    
    
    /**
     * @brief Chiude lo @c Stage associato all'evento fornito.
     *
     * @details Ricava la finestra (@c Stage) a partire dal nodo sorgente
     * dell'evento @p event e ne invoca il metodo @c close().
     *
     * @param[in] event Evento generato da un controllo appartenente alla
     *                  finestra da chiudere.
     *
     * @pre @p event non deve essere @c null e la sua sorgente
     *      (@c event.getSource()) deve essere un @c Node associato a una
     *      @c Scene e a uno @c Stage validi.
     *
     * @post La finestra modale corrente viene chiusa.
     *
     * @see annullaEliminazioneButtonPressed(ActionEvent)
     * @see eliminaDocenteButtonPressed(ActionEvent)
     */
    private void chiudiFinestra(ActionEvent event){
      Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
      stage.close();  
    }

    @FXML
    private void eliminaRicorrenzeButtonPressed(ActionEvent event) {
        if(prenotazione !=null){
            prenotazioniController.rimuoviRicorrenze(prenotazione);
        }
        chiudiFinestra(event);
    }
    
}
