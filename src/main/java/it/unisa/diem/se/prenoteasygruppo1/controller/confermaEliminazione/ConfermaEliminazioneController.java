/**
 * @file ConfermaEliminazioneController.java
 * @brief Questo file definisce il controller JavaFX associato alla finestra modale di conferma eliminazione.
 *
 * @details La classe @c ConfermaEliminazioneController è responsabile
 * della configurazione dei testi e della gestione delle azioni di
 * conferma, eliminazione delle ricorrenze o annullamento nella finestra di
 * dialogo condivisa @c ConfermaEliminazione.fxml.
 */
package it.unisa.diem.se.prenoteasygruppo1.controller.confermaEliminazione;

import it.unisa.diem.se.prenoteasygruppo1.controller.prenotazioni.PrenotazioniController;
import it.unisa.diem.se.prenoteasygruppo1.controller.docenti.DocentiController;
import it.unisa.diem.se.prenoteasygruppo1.controller.aule.AuleController;
import it.unisa.diem.se.prenoteasygruppo1.controller.common.ToolBarController;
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
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.application.Platform;

/**
 * @class ConfermaEliminazioneController
 * @brief Controller JavaFX per la finestra modale di conferma dell'eliminazione.
 *
 * @details Implementa @c Initializable per gestire la finestra di dialogo
 * riutilizzabile destinata alla conferma della rimozione di un @c Docente,
 * di un'@c Aula o di una @c Prenotazione (inclusa l'eventuale eliminazione
 * delle ricorrenze), delegando l'operazione al rispettivo controller principale.
 *
 * @see DocentiController
 * @see AuleController
 * @see PrenotazioniController
 * @see Docente
 * @see Aula
 * @see Prenotazione
 */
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
    private Button eliminaRicorrenzeButton;

    /**
     * @brief Inizializza il controller della finestra di conferma eliminazione.
     *
     * @details Il metodo viene invocato automaticamente da JavaFX dopo il
     * caricamento del file @c ConfermaEliminazione.fxml. Associa la proprietà
     * @c managed di @c eliminaRicorrenzeButton alla proprietà
     * @c visible e rende @c eliminaRicorrenzeButton inizialmente invisibile.
     *
     * @param[in] url URL utilizzato per la risoluzione dei percorsi relativi
     *                alla classe radice, oppure @c null se non specificato.
     * @param[in] rb Risorse utilizzate per localizzare l'oggetto radice,
     *               oppure @c null se non specificate.
     *
     * @post @c eliminaRicorrenzeButton  e descrizione label risultano invisibile e non occupano spazio
     *       nel layout.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        eliminaRicorrenzeButton.managedProperty().bind(eliminaRicorrenzeButton.visibleProperty());
        eliminaRicorrenzeButton.setVisible(false);
    }   
    
    /**
     * @brief Imposta il docente candidato all'eliminazione.
     *
     * @param[in] docente Istanza di @c Docente da eliminare in caso di conferma.
     *
     * @post L'attributo @c docente referenzia il parametro passato.
     *
     * @see Docente
     * @see setDocentiController(DocentiController)
     */
    public void setDocente(Docente docente){
        this.docente=docente;
    }

    /**
     * @brief Imposta il riferimento al controller della gestione dei docenti.
     *
     * @param[in] controller Istanza di @c DocentiController a cui delegare la
     *                       rimozione del docente.
     *
     * @post L'attributo @c docentiController referenzia il parametro passato.
     *
     * @see DocentiController
     * @see setDocente(Docente)
     */
    public void setDocentiController(DocentiController controller){
        docentiController=controller;
    }
    
    /**
     * @brief Imposta l'aula candidata all'eliminazione.
     *
     * @param[in] aula Istanza di @c Aula da eliminare in caso di conferma.
     *
     * @post L'attributo @c aula referenzia il parametro passato.
     *
     * @see Aula
     * @see setAuleController(AuleController)
     */
    public void setAula(Aula aula){
        this.aula=aula;
    }

    /**
     * @brief Imposta il riferimento al controller della gestione delle aule.
     *
     * @param[in] controller Istanza di @c AuleController a cui delegare la
     *                       rimozione dell'aula.
     *
     * @post L'attributo @c auleController referenzia il parametro passato.
     *
     * @see AuleController
     * @see setAula(Aula)
     */
    public void setAuleController(AuleController controller){
        auleController=controller;
    }
    
    /**
     * @brief Imposta la prenotazione candidata all'eliminazione.
     *
     * @param[in] prenotazione Istanza di @c Prenotazione da eliminare in caso
     *                         di conferma.
     *
     * @post L'attributo @c prenotazione referenzia il parametro passato.
     *
     * @see Prenotazione
     * @see setPrenotazioniController(PrenotazioniController)
     */
    public void setPrenotazione(Prenotazione prenotazione){
        this.prenotazione=prenotazione;
    }

    /**
     * @brief Imposta il riferimento al controller della gestione delle prenotazioni.
     *
     * @param[in] controller Istanza di @c PrenotazioniController a cui delegare
     *                       la rimozione della prenotazione o delle sue ricorrenze.
     *
     * @post L'attributo @c prenotazioniController referenzia il parametro passato.
     *
     * @see PrenotazioniController
     * @see setPrenotazione(Prenotazione)
     */
    public void setPrenotazioniController(PrenotazioniController controller){
        this.prenotazioniController=controller;
    }
    
    /**
     * @brief Configura i testi e i controlli visualizzati nella finestra di conferma.
     *
     * @details Imposta dinamicamente il titolo, la domanda principale e il testo
     * descrittivo della finestra modale, consentendo il riutilizzo della vista
     * @c ConfermaEliminazione.fxml per le diverse entità del dominio (docenti,
     * aule e prenotazioni). Se @p controller è un'istanza di
     * @c PrenotazioniCardController e la prenotazione impostata è ricorrente,
     * rende visibile il pulsante @c eliminaRicorrenzeButton.
     *
     * @param[in] titolo Testo da assegnare all'intestazione della finestra di conferma.
     * @param[in] domanda Domanda di conferma da mostrare all'utente.
     * @param[in] descrizione Messaggio esplicativo sugli effetti dell'eliminazione.
     * @param[in] controller Controller della card chiamante, utilizzato per
     *                       verificare se abilitare l'eliminazione delle ricorrenze.
     *
     * @pre I componenti FXML @c titoloLabel, @c domandaLabel, @c descrizioneLabel
     *      e @c eliminaRicorrenzeButton devono essere inizializzati (non @c null);
     *      se @p controller è un'istanza di @c PrenotazioniCardController,
     *      @c prenotazioniController e i relativi gestori devono essere inizializzati.
     *
     * @post Il testo di @c titoloLabel, @c domandaLabel e @c descrizioneLabel viene
     *       aggiornato con i valori passati, @c eliminaRicorrenzeButton è visibile
     *       solo se la prenotazione associata risulta ricorrente e il pulsante di conferma è "Esci" solo se il metodo è chiamato da ToolBarController.
     *
     * @see PrenotazioniCardController
     * @see PrenotazioniController
     */
    public void setView(String titolo, String domanda, String descrizione, Object controller){
        eliminaButton.setText("Elimina");
        eliminaRicorrenzeButton.setVisible(false);
        
        if(controller instanceof PrenotazioniCardController){
            if(prenotazioniController.getGestoreApplicazione().getGestorePrenotazioni().isRicorrente(prenotazione)){
                eliminaRicorrenzeButton.setVisible(true);
            }
        }
        if(controller instanceof ToolBarController){
            eliminaButton.setText("Esci");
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
     * @brief Conferma l'operazione di eliminazione dell'entità selezionata e chiude la finestra.
     *
     * @details Verifica quale entità tra @c docente, @c aula e @c prenotazione
     * è valorizzata (diversa da @c null), delega la rimozione al rispettivo
     * controller (@ref DocentiController::rimuovi(Object),
     * @ref AuleController::rimuovi(Object) o
     * @ref PrenotazioniController::rimuovi(Object)) e infine chiude la finestra
     * modale tramite @ref chiudiFinestra(ActionEvent).
     *
     * @param[in] event Evento generato dall'attivazione del pulsante di conferma.
     *
     * @pre Per ogni riferimento di entità non @c null (@c docente, @c aula o
     *      @c prenotazione), il corrispondente controller deve essere stato
     *      inizializzato (non @c null).
     *
     * @post L'entità impostata viene rimossa tramite il relativo controller e la
     *       finestra modale viene chiusa. Se non sono stati passati né un docente, né un'aula, né una prenotazione, chiude l'applicazione.
     *
     * @see DocentiController::rimuovi(Object)
     * @see AuleController::rimuovi(Object)
     * @see PrenotazioniController::rimuovi(Object)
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
        
        if(docente==null && aula == null && prenotazione==null){
            Platform.exit();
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
     * @see eliminaButtonPressed(ActionEvent)
     * @see eliminaRicorrenzeButtonPressed(ActionEvent)
     */
    private void chiudiFinestra(ActionEvent event){
      Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
      stage.close();  
    }

    /**
     * @brief Conferma l'eliminazione dell'intera serie di prenotazioni ricorrenti e chiude la finestra.
     *
     * @details Se @c prenotazione non è @c null, delega la rimozione di tutte
     * le ricorrenze associate invocando
     * @ref PrenotazioniController::rimuoviRicorrenze(Prenotazione) e chiude
     * infine la finestra modale tramite @ref chiudiFinestra(ActionEvent).
     *
     * @param[in] event Evento generato dall'attivazione del pulsante di
     *                  eliminazione delle ricorrenze.
     *
     * @pre Se @c prenotazione non è @c null, @c prenotazioniController deve
     *      essere stato inizializzato (non @c null).
     *
     * @post Se @c prenotazione non è @c null, vengono rimosse tutte le sue
     *       ricorrenze e la finestra modale viene chiusa.
     *
     * @see PrenotazioniController::rimuoviRicorrenze(Prenotazione)
     * @see chiudiFinestra(ActionEvent)
     */
    @FXML
    private void eliminaRicorrenzeButtonPressed(ActionEvent event) {
        if(prenotazione !=null){
            prenotazioniController.rimuoviRicorrenze(prenotazione);
        }
        chiudiFinestra(event);
    }
    
}