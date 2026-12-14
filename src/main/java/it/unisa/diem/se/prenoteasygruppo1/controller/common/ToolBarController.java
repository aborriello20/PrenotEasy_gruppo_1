/**
 * @file ToolBarController.java
 * @brief Questo file definisce il controller JavaFX per la barra di navigazione principale.
 *
 * @details La classe @c ToolBarController gestisce il contenitore principale
 * @c mainBorderPane dell'applicazione, coordinando il caricamento delle viste
 * nella regione centrale, il passaggio dei riferimenti a @c ToolBarController e
 * @c GestoreApplicazione ai rispettivi controller e l'apertura delle finestre
 * modali di selezione di aule e docenti.
 */
package it.unisa.diem.se.prenoteasygruppo1.controller.common;

import it.unisa.diem.se.prenoteasygruppo1.controller.prenotazioni.PrenotazioniController;
import it.unisa.diem.se.prenoteasygruppo1.controller.docenti.DocentiController;
import it.unisa.diem.se.prenoteasygruppo1.controller.aule.AuleController;
import it.unisa.diem.se.prenoteasygruppo1.controller.confermaEliminazione.ConfermaEliminazioneController;
import it.unisa.diem.se.prenoteasygruppo1.model.aule.Aula;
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
import javafx.scene.layout.BorderPane;
import javafx.scene.shape.SVGPath;
import javafx.stage.Modality;
import javafx.stage.Stage;

/**
 * @class ToolBarController
 * @brief Controller JavaFX della barra di navigazione e del contenitore principale.
 *
 * @details Implementa @c Initializable per gestire la navigazione tra le
 * schermate principali (@c Menu.fxml, @c Prenotazioni.fxml, @c Docenti.fxml,
 * @c Aule.fxml), la visualizzazione delle prenotazioni filtrate per docente o
 * aula e la selezione modale di un'istanza di @c Aula o @c Docente.
 *
 * @see GestoreApplicazione
 * @see MenuController
 * @see AuleController
 * @see DocentiController
 * @see PrenotazioniController
 */
public class ToolBarController implements Initializable {

    private GestoreApplicazione gestoreApplicazione;
    
    @FXML
    private BorderPane mainBorderPane;
    @FXML
    private Button homeButton;
    @FXML
    private Button prenotazioniButton;
    @FXML
    private Button docentiButton;
    @FXML
    private Button auleButton;
    @FXML
    private SVGPath prenotazioniIconToolBar;
    @FXML
    private SVGPath docentiIconToolBar;
    @FXML
    private SVGPath auleIconToolBar;

    /**
     * @brief Inizializza il controller della barra di navigazione e carica la schermata iniziale.
     *
     * @details Il metodo viene invocato automaticamente da JavaFX dopo che il file
     * FXML associato al controller è stato caricato. Inizializza la vista
     * principale dell'applicazione caricando la schermata del menu attraverso
     * il metodo @ref caricaVista(String).
     *
     * @param[in] url URL utilizzato per la risoluzione dei percorsi relativi
     *                alla classe radice, oppure @c null se non specificato.
     * @param[in] rb Risorse utilizzate per localizzare l'oggetto radice,
     *               oppure @c null se non specificate.
     *
     * @post La schermata principale dell'applicazione viene impostata sulla vista
     *       del menu (@c common/Menu.fxml), se il caricamento avviene correttamente.
     * @post Il contenuto centrale di @c mainBorderPane viene aggiornato con la
     *       nuova vista.
     *
     * @see caricaVista(String)
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        caricaVista("common/Menu.fxml");
    }
    
    /**
     * @brief Restituisce il contenitore principale dell'interfaccia grafica.
     *
     * @return Il riferimento al @c BorderPane principale (@c mainBorderPane),
     *         oppure @c null se non inizializzato.
     *
     * @post Lo stato interno del controller non viene modificato.
     */
    public BorderPane getMainBorderPane(){
        return mainBorderPane;
    }
    
    /**
     * @brief Apre la schermata dedicata alla gestione delle prenotazioni.
     *
     * @details In seguito all'attivazione del pulsante associato, il metodo
     * richiede il caricamento della vista delle prenotazioni tramite il metodo
     * @ref caricaVista(String), che provvede a sostituire il contenuto centrale
     * del contenitore principale.
     *
     * @param[in] event Evento generato dall'attivazione del pulsante
     *                  delle prenotazioni.
     *
     * @post Se il caricamento avviene correttamente, la schermata delle
     *       prenotazioni (@c prenotazioni/Prenotazioni.fxml) viene visualizzata
     *       nell'area centrale di @c mainBorderPane.
     * @post La barra di navigazione principale rimane invariata.
     *
     * @see caricaVista(String)
     */
    @FXML
    public void apriPrenotazioni(ActionEvent event) {
        caricaVista("prenotazioni/Prenotazioni.fxml");
    }
    
    /**
     * @brief Apre la schermata principale.
     *
     * @details In seguito all'attivazione del pulsante associato, il metodo
     * richiede il caricamento della vista della schermata principale tramite il
     * metodo @ref caricaVista(String), che provvede a sostituire il contenuto
     * centrale del contenitore principale.
     *
     * @param[in] event Evento generato dall'attivazione del pulsante
     *                  della home.
     *
     * @post Se il caricamento avviene correttamente, la schermata principale
     *       (@c common/Menu.fxml) viene visualizzata nell'area centrale di
     *       @c mainBorderPane.
     * @post La barra di navigazione principale rimane invariata.
     *
     * @see caricaVista(String)
     */
    @FXML
    public void apriHome(ActionEvent event) {
        caricaVista("common/Menu.fxml");
    }
    
    /**
     * @brief Carica una vista FXML e la inserisce nel centro del contenitore principale.
     *
     * @details Recupera la risorsa FXML dal percorso
     * @c /it/unisa/diem/se/prenoteasygruppo1/view/ concatenato a @p fxml, ne
     * carica la gerarchia grafica e ottiene il relativo controller. In base al
     * tipo del controller (@c MenuController, @c AuleController,
     * @c DocentiController o @c PrenotazioniController), imposta il riferimento
     * a questo @c ToolBarController e, ove previsto, a @c gestoreApplicazione.
     * Inserisce infine la vista caricata al centro di @c mainBorderPane e
     * restituisce il controller istanziato.
     *
     * @param[in] fxml Percorso relativo del file FXML da caricare rispetto a
     *                 @c /it/unisa/diem/se/prenoteasygruppo1/view/.
     *
     * @return L'istanza del controller associato alla vista caricata, oppure
     *         @c null in caso di errore di I/O durante il caricamento.
     *
     * @pre @p fxml deve identificare una risorsa FXML valida nel package delle viste.
     * @pre @c mainBorderPane deve essere stato inizializzato e non essere @c null.
     *
     * @post Se il caricamento avviene correttamente, la vista corrispondente
     *       al file FXML specificato viene inserita nella regione centrale
     *       di @c mainBorderPane e il suo controller viene configurato.
     * @post Se si verifica una @c IOException durante il caricamento, la vista
     *       non viene aggiornata, lo stack trace viene stampato e viene
     *       restituito @c null.
     *
     * @see MenuController
     * @see AuleController
     * @see DocentiController
     * @see PrenotazioniController
     */
    private Object caricaVista(String fxml) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/it/unisa/diem/se/prenoteasygruppo1/view/" + fxml));
            Parent vista = loader.load();

            Object controller = loader.getController();
            if (controller instanceof MenuController) {
                
                ((MenuController) controller).setToolBarController(this);
                
            } else if (controller instanceof AuleController){
                
                AuleController c = (AuleController) controller;
                c.setToolBarController(this);
                c.setGestoreApplicazione(gestoreApplicazione);
                
            } else if (controller instanceof DocentiController){
                
                DocentiController c = (DocentiController) controller;
                c.setToolBarController(this);
                c.setGestoreApplicazione(gestoreApplicazione);
                
            } else if (controller instanceof PrenotazioniController) {
                PrenotazioniController c = (PrenotazioniController) controller;
                c.setToolBarController(this);
                c.setGestoreApplicazione(gestoreApplicazione);
            }

            mainBorderPane.setCenter(vista);
            return controller;
        } catch (IOException ex) {
            ex.printStackTrace();
            return null;
        }
    }
    
    /**
     * @brief Apre la schermata delle prenotazioni filtrata per un docente specifico.
     *
     * @details Carica la vista @c prenotazioni/Prenotazioni.fxml tramite
     * @ref caricaVista(String) e, se il controller restituito è un'istanza di
     * @c PrenotazioniController, avvia il filtro delle prenotazioni associato
     * a @p docente tramite @ref PrenotazioniController::ricercaPerDocente(Docente).
     *
     * @param[in] docente Istanza di @c Docente per cui filtrare le prenotazioni.
     *
     * @post La vista delle prenotazioni viene caricata al centro di
     *       @c mainBorderPane e filtrata in base a @p docente.
     *
     * @see caricaVista(String)
     * @see PrenotazioniController::ricercaPerDocente(Docente)
     * @see Docente
     */
    public void apriPrenotazioniDocente(Docente docente){
        Object controller = caricaVista("prenotazioni/Prenotazioni.fxml");
        
        if(controller instanceof PrenotazioniController){
            ((PrenotazioniController) controller).ricercaPerDocente(docente);
        }
    }
    
    /**
     * @brief Apre la schermata delle prenotazioni filtrata per un'aula specifica.
     *
     * @details Carica la vista @c prenotazioni/Prenotazioni.fxml tramite
     * @ref caricaVista(String) e, se il controller restituito è un'istanza di
     * @c PrenotazioniController, avvia il filtro delle prenotazioni associato
     * a @p aula tramite @ref PrenotazioniController::ricercaPerAula(Aula).
     *
     * @param[in] aula Istanza di @c Aula per cui filtrare le prenotazioni.
     *
     * @post La vista delle prenotazioni viene caricata al centro di
     *       @c mainBorderPane e filtrata in base a @p aula.
     *
     * @see caricaVista(String)
     * @see PrenotazioniController::ricercaPerAula(Aula)
     * @see Aula
     */
    public void apriPrenotazioniAula(Aula aula){
        Object controller = caricaVista("prenotazioni/Prenotazioni.fxml");
        
        if(controller instanceof PrenotazioniController){
            ((PrenotazioniController) controller).ricercaPerAula(aula);
        }
    }
    
    /**
     * @brief Apre una finestra modale per consentire la selezione di un'aula.
     *
     * @details Carica la vista @c aule/Aule.fxml, configura @c AuleController in
     * modalità selezione impostando anche i riferimenti a @c ToolBarController e
     * @c GestoreApplicazione, applica i fogli di stile di @c mainBorderPane e
     * visualizza una finestra modale (@c Modality.WINDOW_MODAL) attendendone la
     * chiusura con @c showAndWait().
     *
     * @return L'istanza di @c Aula selezionata dall'utente, oppure @c null se
     *         la finestra viene chiusa senza selezione o in caso di @c IOException.
     *
     * @pre @c mainBorderPane deve essere inizializzato e collegato a una @c Scene
     *      e a una @c Window valide.
     *
     * @post Viene mostrata una finestra modale per la selezione dell'aula e,
     *       alla chiusura, viene restituita l'aula scelta tramite
     *       @ref AuleController::getAulaSelezionata().
     *
     * @see AuleController
     * @see AuleController::setModalitaSelezione(boolean)
     * @see AuleController::getAulaSelezionata()
     * @see Aula
     */
    public Aula selezionaAula(){
        try{
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/it/unisa/diem/se/prenoteasygruppo1/view/aule/Aule.fxml"));
            Parent root = loader.load();
            AuleController c = loader.getController();
            
            c.setModalitaSelezione(true);                 
            c.setToolBarController(this);
            c.setGestoreApplicazione(gestoreApplicazione); 

            Scene scene = new Scene(root);
            scene.getStylesheets().addAll(mainBorderPane.getStylesheets());

            Stage dialog = new Stage();
            Stage owner = (Stage) mainBorderPane.getScene().getWindow();
            dialog.initOwner(owner);
            dialog.getIcons().addAll(owner.getIcons());
            dialog.initModality(Modality.WINDOW_MODAL);
            dialog.setTitle("Seleziona aula");
            dialog.setScene(scene);
            dialog.setMaximized(true);
            dialog.showAndWait();    
            
            return c.getAulaSelezionata();
            
        } catch (IOException ex) {
            ex.printStackTrace();
            return null;
        }
        
    }
    
    
    /**
     * @brief Apre una finestra modale per consentire la selezione di un docente.
     *
     * @details Carica la vista @c docenti/Docenti.fxml, configura
     * @c DocentiController in modalità selezione impostando anche i riferimenti a
     * @c ToolBarController e @c GestoreApplicazione, applica i fogli di stile di
     * @c mainBorderPane e visualizza una finestra modale (@c Modality.WINDOW_MODAL)
     * attendendone la chiusura con @c showAndWait().
     *
     * @return L'istanza di @c Docente selezionata dall'utente, oppure @c null se
     *         la finestra viene chiusa senza selezione o in caso di @c IOException.
     *
     * @pre @c mainBorderPane deve essere inizializzato e collegato a una @c Scene
     *      e a una @c Window valide.
     *
     * @post Viene mostrata una finestra modale per la selezione del docente e,
     *       alla chiusura, viene restituito il docente scelto tramite
     *       @ref DocentiController::getDocenteSelezionato().
     *
     * @see DocentiController
     * @see DocentiController::setModalitaSelezione(boolean)
     * @see DocentiController::getDocenteSelezionato()
     * @see Docente
     */
    public Docente selezionaDocente() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/it/unisa/diem/se/prenoteasygruppo1/view/docenti/Docenti.fxml"));
            Parent root = loader.load();
            DocentiController c = loader.getController();

            c.setModalitaSelezione(true);                 
            c.setToolBarController(this);
            c.setGestoreApplicazione(gestoreApplicazione); 

            Scene scene = new Scene(root);
            scene.getStylesheets().addAll(mainBorderPane.getStylesheets());

            Stage dialog = new Stage();
            Stage owner = (Stage) mainBorderPane.getScene().getWindow();
            dialog.initOwner(owner);
            dialog.getIcons().addAll(owner.getIcons());
            dialog.initModality(Modality.WINDOW_MODAL);
            dialog.setTitle("Seleziona docente");
            dialog.setScene(scene);
            dialog.setMaximized(true);
            dialog.showAndWait();                          // si ferma qui finché la finestra non si chiude

            return c.getDocenteSelezionato();              // null se l'utente ha chiuso senza scegliere
        } catch (IOException ex) {
            ex.printStackTrace();
            return null;
        }
    }

    /**
     * @brief Apre la schermata dedicata alla gestione dei docenti.
     *
     * @details In seguito all'attivazione del pulsante associato, il metodo
     * richiede il caricamento della vista dei docenti tramite il metodo
     * @ref caricaVista(String), che provvede a sostituire il contenuto centrale
     * del contenitore principale.
     *
     * @param[in] event Evento generato dall'attivazione del pulsante
     *                  dei docenti.
     *
     * @post Se il caricamento avviene correttamente, la schermata dei
     *       docenti (@c docenti/Docenti.fxml) viene visualizzata nell'area
     *       centrale di @c mainBorderPane.
     * @post La barra di navigazione principale rimane invariata.
     *
     * @see caricaVista(String)
     */
    @FXML
    public void apriDocenti(ActionEvent event) {
        caricaVista("docenti/Docenti.fxml");
    }

    /**
     * @brief Apre la schermata dedicata alla gestione delle aule.
     *
     * @details In seguito all'attivazione del pulsante associato, il metodo
     * richiede il caricamento della vista delle aule tramite il metodo
     * @ref caricaVista(String), che provvede a sostituire il contenuto centrale
     * del contenitore principale.
     *
     * @param[in] event Evento generato dall'attivazione del pulsante
     *                  delle aule.
     *
     * @post Se il caricamento avviene correttamente, la schermata delle
     *       aule (@c aule/Aule.fxml) viene visualizzata nell'area
     *       centrale di @c mainBorderPane.
     * @post La barra di navigazione principale rimane invariata.
     *
     * @see caricaVista(String)
     */
    @FXML
    public void apriAule(ActionEvent event) {
        caricaVista("aule/Aule.fxml");
    }
    
    /**
     * @brief Imposta il gestore dell'applicazione per la propagazione ai controller.
     *
     * @details Salva il riferimento a @c GestoreApplicazione affinché possa essere
     * assegnato ai controller principali caricati tramite @ref caricaVista(String)
     * e alle finestre modali di selezione.
     *
     * @param[in] gestoreApplicazione Istanza di @c GestoreApplicazione da associare.
     *
     * @post L'attributo @c gestoreApplicazione referenzia il parametro passato.
     *
     * @see GestoreApplicazione
     * @see caricaVista(String)
     */
    public void setGestoreApplicazione(GestoreApplicazione gestoreApplicazione){
        this.gestoreApplicazione=gestoreApplicazione;
    }

    
    /**
    * @brief Gestisce l'uscita dall'applicazione.
    *
    * @details Carica la finestra modale di conferma (@c ConfermaEliminazione.fxml),
    * la configura con i testi di conferma uscita dall'applicazione e la mostra
    * bloccando la finestra principale.
    *
    * @param[in] event Evento di azione generato dal clic sul pulsante di uscita.
    */
    @FXML
    private void esciButtonPressed(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/it/unisa/diem/se/prenoteasygruppo1/view/confermaEliminazione/ConfermaEliminazione.fxml"));
            Parent root = loader.load();
            
            ConfermaEliminazioneController controllerEliminazione = loader.getController();
            
            controllerEliminazione.setView("Esci dall'app", "Sei sicuro di voler uscire dall'app?","Stai per chiudere PrenotEasy. Vuoi procedere con l'uscita dall'applicazione?", this);
            
            controllerEliminazione.setAula(null);
            controllerEliminazione.setDocente(null);
            controllerEliminazione.setPrenotazione(null);
            
            Stage stage = new Stage();
            Stage owner = (Stage) ((Node) event.getSource()).getScene().getWindow(); 
            stage.initOwner(owner); 
            stage.getIcons().addAll(owner.getIcons());
            stage.setTitle("Conferma uscita");
            stage.setScene(new Scene(root));
        
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.show();
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }
}