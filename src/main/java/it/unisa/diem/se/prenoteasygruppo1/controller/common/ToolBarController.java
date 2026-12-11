/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unisa.diem.se.prenoteasygruppo1.controller.common;

import it.unisa.diem.se.prenoteasygruppo1.controller.common.GestoreApplicazione;
import it.unisa.diem.se.prenoteasygruppo1.controller.prenotazioni.PrenotazioniController;
import it.unisa.diem.se.prenoteasygruppo1.controller.docenti.DocentiController;
import it.unisa.diem.se.prenoteasygruppo1.controller.aule.AuleController;
import it.unisa.diem.se.prenoteasygruppo1.model.aule.Aula;
import it.unisa.diem.se.prenoteasygruppo1.model.docenti.Docente;
import it.unisa.diem.se.prenoteasygruppo1.controller.common.MenuController;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import java.util.Set;
import java.util.logging.Level;
import java.util.logging.Logger;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.shape.SVGPath;
import javafx.stage.Modality;
import javafx.stage.Stage;

/**
 * FXML Controller class
 *
 * @author Renyl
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
    private SVGPath logoIconToolBar;
    @FXML
    private SVGPath prenotazioniIconToolBar;
    @FXML
    private SVGPath docentiIconToolBar;
    @FXML
    private SVGPath auleIconToolBar;

    /**
    * @brief Inizializza il controller della barra di navigazione e carica la schermata iniziale.
    *
    * Il metodo viene invocato automaticamente da JavaFX dopo che il file FXML
    * associato al controller è stato caricato. Inizializza la vista
    * principale dell'applicazione caricando la schermata del menu attraverso
    * il metodo @ref caricaVista(String).
    *
    * @param[in] url URL utilizzato per la risoluzione dei percorsi relativi
    *                alla classe radice, oppure @c null se non specificato.
    * @param[in] rb Risorse utilizzate per localizzare l'oggetto radice,
    *               oppure @c null se non specificate.
    *
    * @post La schermata principale dell'applicazione viene impostata sulla vista
    * del menu (@c Menu.fxml), se il caricamento avviene correttamente.
    * @post Il contenuto centrale di @p mainBorderPane viene aggiornato con la
    * nuova vista.
    *
    * @see caricaVista(String)
    */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        caricaVista("common/Menu.fxml");
    }
    
    public BorderPane getMainBorderPane(){
        return mainBorderPane;
    }
    
    
    
    
    /**
    * @brief Apre la schermata dedicata alla gestione delle prenotazioni.
    *
    * In seguito all'attivazione del pulsante associato, il metodo richiede
    * il caricamento della vista delle prenotazioni tramite il metodo
    * @ref caricaVista(String), che provvede a sostituire il contenuto centrale
    * del contenitore principale.
    *
    * @param[in] event Evento generato dall'attivazione del pulsante
    *                  delle prenotazioni.
    *
    * @post Se il caricamento avviene correttamente, la schermata delle
    *       prenotazioni (@c Prenotazioni.fxml) viene visualizzata nell'area
    *       centrale di @p mainBorderPane.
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
    * In seguito all'attivazione del pulsante associato, il metodo richiede
    * il caricamento della vista della schermata principale tramite il metodo
    * @ref caricaVista(String), che provvede a sostituire il contenuto centrale
    * del contenitore principale.
    *
    * @param[in] event Evento generato dall'attivazione del pulsante
    *                  della home.
    *
    * @post Se il caricamento avviene correttamente, la schermata principale
    * (@c Menu.fxml) viene visualizzata nell'area
    *       centrale di @p mainBorderPane.
    * @post La barra di navigazione principale rimane invariata.
    *
    * @see caricaVista(String)
    */

    @FXML
    public void apriHome(ActionEvent event) {
        caricaVista("common/Menu.fxml");
    }
    
    
    /** DA MODIFICARE, ANCHE PRENOTAZIONI PRENDE IL CONTROLLER DI TOOLBAR E TUTTI PRENDONO RIFERIMENTO AL GESTORE
    * @brief Carica una vista FXML e la inserisce nel centro del contenitore.
    * 
    * Il metodo recupera una risorsa FXML, ne carica la vista e il controller associato.
    *
    * Se il controller appartiene a una delle classi che necessitano di un
    *   riferimento al controller della barra di navigazione (@c MenuController,
    *   @c AuleController o @c DocentiController), provvede a impostare tale
    *   riferimento tramite il rispettivo metodo @c setToolBarController().
    *
    * La vista caricata viene inserita nella regione centrale di
    *   @p mainBorderPane, sostituendo il contenuto precedentemente visualizzato.
    *
    * In caso di errore durante il caricamento della risorsa FXML, viene
    *   intercettata l'eccezione @c IOException e ne viene stampata la traccia
    *   dello stack.
    * 
    * @param[in] fxml Nome del file fxml da caricare
    * 
    * @pre @p fxml deve identificare una risorsa FXML presente nel percorso
    *   @c /testmockup/view/.
    * @pre @p mainBorderPane deve essere stato inizializzato e non deve essere @c null.
    *
    * @post Se il caricamento avviene correttamente, la vista corrispondente
    *       al file FXML specificato viene inserita nella regione centrale
    *       di @p mainBorderPane.
    * @post Se il controller della vista caricata è di tipo @c MenuController,
    *       @c AuleController oppure @c DocentiController, gli viene assegnato
    *       un riferimento a questo controller tramite @c setToolBarController().
    * @post Se si verifica un errore di I/O durante il caricamento, la vista
    *       non viene aggiornata e l'eccezione viene stampata.
    *
    * @warning Se il file FXML specificato non esiste o non è accessibile,
    *          il caricamento non viene completato e la schermata precedentemente
    *          visualizzata rimane invariata.
    *
    * @see MenuController
    * @see AuleController
    * @see DocentiController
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
    
    public void apriPrenotazioniDocente(Docente docente){
        Object controller = caricaVista("prenotazioni/Prenotazioni.fxml");
        
        if(controller instanceof PrenotazioniController){
            ((PrenotazioniController) controller).ricercaPerDocente(docente);
        }
    }
    
    public void apriPrenotazioniAula(Aula aula){
        Object controller = caricaVista("prenotazioni/Prenotazioni.fxml");
        
        if(controller instanceof PrenotazioniController){
            ((PrenotazioniController) controller).ricercaPerAula(aula);
        }
    }
    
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
            dialog.initOwner(mainBorderPane.getScene().getWindow());
            dialog.initModality(Modality.WINDOW_MODAL);
            dialog.setTitle("Seleziona docente");
            dialog.setScene(scene);
            dialog.showAndWait();    
            
            return c.getAulaSelezionata();
            
            
        } catch (IOException ex) {
            ex.printStackTrace();
            return null;
        }
        
        
        
    }
    
    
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
        dialog.initOwner(mainBorderPane.getScene().getWindow());
        dialog.initModality(Modality.WINDOW_MODAL);
        dialog.setTitle("Seleziona docente");
        dialog.setScene(scene);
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
    * In seguito all'attivazione del pulsante associato, il metodo richiede
    * il caricamento della vista dei docenti tramite il metodo
    * @ref caricaVista(String), che provvede a sostituire il contenuto centrale
    * del contenitore principale.
    *
    * @param[in] event Evento generato dall'attivazione del pulsante
    *                  dei docenti.
    *
    * @post Se il caricamento avviene correttamente, la schermata dei
    *       docenti (@c Docenti.fxml) viene visualizzata nell'area
    *       centrale di @p mainBorderPane.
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
    * In seguito all'attivazione del pulsante associato, il metodo richiede
    * il caricamento della vista delle aule tramite il metodo
    * @ref caricaVista(String), che provvede a sostituire il contenuto centrale
    * del contenitore principale.
    *
    * @param[in] event Evento generato dall'attivazione del pulsante
    *                  delle aula.
    *
    * @post Se il caricamento avviene correttamente, la schermata delle
    *       aule (@c Aule.fxml) viene visualizzata nell'area
    *       centrale di @p mainBorderPane.
    * @post La barra di navigazione principale rimane invariata.
    *
    * @see caricaVista(String)
    */
    @FXML
    public void apriAule(ActionEvent event) {
        caricaVista("aule/Aule.fxml");
    }
    
    
    public void setGestoreApplicazione(GestoreApplicazione gestoreApplicazione){
        this.gestoreApplicazione=gestoreApplicazione;
    }
}
