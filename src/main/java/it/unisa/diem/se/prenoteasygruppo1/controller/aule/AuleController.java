/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unisa.diem.se.prenoteasygruppo1.controller.aule;

import it.unisa.diem.se.prenoteasygruppo1.controller.aule.AuleCardController;
import it.unisa.diem.se.prenoteasygruppo1.model.aule.Aula;
import it.unisa.diem.se.prenoteasygruppo1.model.aule.Edificio;
import it.unisa.diem.se.prenoteasygruppo1.model.aule.NodoAlberoAule;
import it.unisa.diem.se.prenoteasygruppo1.model.aule.Piano;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.control.TreeItem;
import javafx.scene.control.TreeView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.HBox;
import javafx.scene.layout.TilePane;
import javafx.scene.layout.VBox;
import it.unisa.diem.se.prenoteasygruppo1.controller.common.GestoreApplicazione;
import it.unisa.diem.se.prenoteasygruppo1.controller.common.IntControllerPrincipale;
import it.unisa.diem.se.prenoteasygruppo1.controller.common.ToolBarController;
import javafx.scene.shape.SVGPath;

/**
 * FXML Controller class
 *
 * @author Renyl
 */
public class AuleController implements Initializable, IntControllerPrincipale {
    private boolean modalitaModifica;
    private ToolBarController toolBarController;
    private GestoreApplicazione gestoreApplicazione;   
    private Aula aula=null;
    private TreeItem<NodoAlberoAule> ultimoSelezionato = null;
    private AuleCardController auleCardController;
    
    private boolean modalitaSelezione = false;
    private Aula aulaSelezionata = null;
    
    @FXML
    private Button aggiungiButton;
    @FXML
    private VBox separatoreLaterale;
    @FXML
    private VBox pannelloLaterale;
    @FXML
    private Button annullaButton;
    @FXML
    private Label titoloPannelloLaterale;
    @FXML
    private Button confermaButton;
    @FXML
    private TreeView<NodoAlberoAule> treeEdifici;  //String per il test. Non so se saranno String alla fine.
    @FXML
    private VBox codiceUnivocoBox;
    @FXML
    private ToggleGroup ricercaRadio;
    @FXML
    private RadioButton capienzaRadioButton;
    @FXML
    private TilePane tileAule;
    @FXML
    private Label edificioTitoloLabel;
    @FXML
    private Label pianoTitoloLabel;
    @FXML
    private RadioButton nomeRadioButton;
    @FXML
    private RadioButton codiceRadioButton;
    @FXML
    private TextField searchbar;
    @FXML
    private Label errorLabel;
    @FXML
    private TextField textInputCodice;
    @FXML
    private TextField textInputNome;
    @FXML
    private TextField textInputEdificio;
    @FXML
    private TextField textInputPiano;
    @FXML
    private TextField textInputCapienza;
    @FXML
    private HBox campoCodiceUnivoco;
    @FXML
    private SVGPath aggiungiModificaDocenteIcon;
    @FXML
    private HBox boxIconaAggiuntaModifica;


    

    /*INIZIALIZAZIONE E SET*/
    
    /**
     * @brief Inizializza il controller della gestione delle aule
     * 
     * Il metodo viene invocato automaticamente da JavaFX dopo aver caricato 
     *  il file FXML associato al controller
     * 
     * Associa le proprietà @c managed del pannello laterale e del separatore verticale 
     *  alle rispettive proprietà @visible
     * Rende inizialmente invisibili il separatore verticale e il pannello laterale
     * Rende inizialmente visibile il contenitore del codice univoco
     * Imposta la modialita di modifica @c fasle
     * Popola l'albero degli edifici.
     * Inizializza le schede delle aule.
     * 
     * @param[in] url URL utilizzato per la risoluzione dei percorsi relativi alla classe radice,
     *  oppure @c null se non specificato
     * 
     * @param[in] rb Risorse utilizzate per localizzare l'oggetto radice, 
     *  oppure @c null se non specificate
     * 
     * @post Le etichette degli errori risultano invisibili.
     * @post Il contenitore del codice univoco risulta visibile.
     * @post Il separatore verticale e il pannello laterale risultano invisibili.
     * @post L'albero degli edifici è popolato.
     * @post L'elenco delle card è popolato.
     * @post La modalità di modifica è disattivata.
     *  
     * @see initErrorLabels()
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {  
        nomeRadioButton.setSelected(true);
        
        edificioTitoloLabel.managedProperty().bind(edificioTitoloLabel.visibleProperty());
        edificioTitoloLabel.setVisible(false);
        
        pianoTitoloLabel.managedProperty().bind(pianoTitoloLabel.visibleProperty());
        pianoTitoloLabel.setVisible(false);
        
        codiceUnivocoBox.managedProperty().bind(codiceUnivocoBox.visibleProperty());
        codiceUnivocoBox.setVisible(true);
       
        separatoreLaterale.managedProperty().bind(separatoreLaterale.visibleProperty());
        separatoreLaterale.setVisible(false);
        
        pannelloLaterale.managedProperty().bind(pannelloLaterale.visibleProperty());
        pannelloLaterale.setVisible(false);
        
        modalitaModifica=false;
    }   
    
    
    @Override
    public void setToolBarController(ToolBarController toolBarController){
        this.toolBarController=toolBarController;
    }
    
    @Override
    public void setGestoreApplicazione(GestoreApplicazione gestoreApplicazione){
        this.gestoreApplicazione=gestoreApplicazione;
        aggiornaCards();
    }
    
    public AuleCardController getCardController(){
        return auleCardController;
    }
    
    private void aggiornaAlbero() {

        treeEdifici.setRoot(null);
        
        TreeItem<NodoAlberoAule> root = new TreeItem<>();

        List<Edificio> edifici = gestoreApplicazione.getGestoreAule().getEdifici();

        for(Edificio e : edifici) {
            TreeItem<NodoAlberoAule> edificio = new TreeItem<>(e);
        
            for(Piano p : e.getPiani()) {
                TreeItem<NodoAlberoAule> piano = new TreeItem<>(p);
                edificio.getChildren().add(piano);
            }

            root.getChildren().add(edificio);
        }

        treeEdifici.setRoot(root);
        treeEdifici.setShowRoot(false);
    
        root.getChildren().forEach(edificio -> edificio.setExpanded(true));
    }

    
    @Override
    public void aggiornaCards(){
        tileAule.getChildren().clear();

        for(Aula a : gestoreApplicazione.getGestoreAule().getAule()){
           aggiungiCard(a); 
        }
        aggiornaAlbero();
    }
    
    @Override
    public void aggiungiCard(Object obj){
        if(!(obj instanceof Aula)) return;
        Aula a = (Aula) obj;
        
        try{
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/it/unisa/diem/se/prenoteasygruppo1/view/aule/AuleCard.fxml"));
            Parent card = loader.load();
                
            auleCardController = loader.getController();
            auleCardController.setController(this);
            auleCardController.setCardAula(a);
            if(modalitaSelezione)
                auleCardController.setSelectionMode();
            
              
            tileAule.getChildren().add(card);
        }catch(IOException ex){
            ex.printStackTrace();
        }
    }
 

    
    /*NAVIGAZIONE*/
        
    /**
     * @brief Visualizza la schermata delle prenotazioni
     * 
     * In seguito alla pressione del pulsante prenotazioni, il metodo richiama
     *  il metodo @ref ToolBarController::apriPrenotazioni(ActionEvent).
     * L'operazione viene eseguita solo se il riferimento al controller della
     *  toolbar è stato impostato e non è @c null.
     * 
     * @param[in] event Evento generato dall'attivazione del pulsante prenotazioni
     * 
     * @post Se @p toolBarController non è @c null, viene invocato il metodo @ref ToolBarController::apriPrenotazioni(ActionEvent).
     * 
     * @post Se @p toolBarController è @c null, non viene eseguita nessuna operazione.
     * 
     * @see ToolBarController:apriPrenotazioni(ActionEvent)
     * @see setToolBarController(ToolBarController)
     */
    public void apriPrenotazioni(ActionEvent event){
     if(toolBarController !=null){
         toolBarController.apriPrenotazioni(event);
     }   
    }
    
    public void apriPrenotazioniAula(Aula aula){
        if(toolBarController!=null){
            toolBarController.apriPrenotazioniAula(aula);
        }
    }
    
    /**
     * @brief Gestisce la pressionne del pulsante Aggiungi
     * 
     * Il metodo richiama @ref mostraAggiunta(), che 
     *  mostra il pannello per l'aggiunta di una nuova aula.
     * 
     * @param[in] event Evento generato dall'attivazione del pulsante di aggiunta
     * 
     * @post Viene richiesta la visualizzazione del pannello laterale.
     * 
     * @see mostraAggiunta()
     * 
     */
    @FXML
    private void aggiungiButtonPressed(ActionEvent event) {
        mostraAggiunta();
    }


    @Override
    public void mostraAggiunta() {
        aula=null;
        
        confermaButton.getStyleClass().remove("yellowButton");
        confermaButton.getStyleClass().add("greenButton");
        
        aggiungiModificaDocenteIcon.setContent("M 28,12 L 20,12 L 20,4 C 20,1.79 18.209,0 16,0 C 13.791,0 12,1.79 12,4 L 12,12 L 4,12 C 1.791,12 0,13.79 0,16 C 0,18.21 1.791,20 4,20 L 12,20 L 12,28 C 12,30.21 13.791,32 16,32 C 18.209,32 20,30.21 20,28 L 20,20 L 28,20 C 30.209,20 32,18.21 32,16 C 32,13.79 30.209,12 28,12");
        boxIconaAggiuntaModifica.setStyle("-fx-background-color: -verde");
        
        textInputCodice.clear();
        textInputNome.clear();
        textInputEdificio.clear();
        textInputPiano.clear();
        textInputCapienza.clear();
        
        modalitaModifica=false;
        pannelloLaterale.setVisible(true);
        separatoreLaterale.setVisible(true);

        titoloPannelloLaterale.setText("Aggiungi Aula");
        confermaButton.setText("Aggiungi");

        codiceUnivocoBox.setVisible(true);
        errorLabel.setVisible(false);
    }

    @Override
    public void mostraModifica(Object obj) {
        if(!(obj instanceof Aula)) return;
        Aula daModificare = (Aula) obj;
        
        aggiungiModificaDocenteIcon.setContent("M 27.6,4.4 A 5.02,5.02 0 0 0 20.52,4.4 L 6.72,18.22 L 3.2,25.46 A 2.52,2.52 0 0 0 5.44,29.06 A 2.46,2.46 0 0 0 6.54,28.8 L 13.78,25.28 L 25.78,13.28 L 27.44,11.64 L 27.56,11.52 A 5.04,5.04 0 0 0 27.6,4.4 Z M 25.82,6.18 A 2.5,2.5 0 0 1 25.82,9.72 L 22.28,6.18 A 2.48,2.48 0 0 1 24,5.44 A 2.44,2.44 0 0 1 25.82,6.18 Z M 5.46,26.54 L 8.58,20 L 12,23.42 Z M 13.78,21.74 L 10.26,18.22 L 20.52,8 L 24,11.48 Z");
        boxIconaAggiuntaModifica.setStyle("-fx-background-color: -giallo");
        
        confermaButton.getStyleClass().remove("greenButton");
        confermaButton.getStyleClass().add("yellowButton");
        
        this.aula=daModificare;
        modalitaModifica=true;
        
        titoloPannelloLaterale.setText("Modifica Aula");
        confermaButton.setText("Salva");
        
        textInputNome.setText(daModificare.getNome());
        textInputEdificio.setText(daModificare.getEdificio());
        textInputPiano.setText(String.valueOf(daModificare.getPiano()));
        textInputCapienza.setText(String.valueOf(daModificare.getCapienza()));
        
        codiceUnivocoBox.setVisible(false);
        errorLabel.setVisible(false);
        
        pannelloLaterale.setVisible(true);
        separatoreLaterale.setVisible(true);
    }
     
    /**
     * @brief Gestisce la pressione del pulsante di conferma del pannello laterale
     * 
     * Il metodo verifica il valore dell'attributo @c modalitaModifica per distinguere
     *  il flusso di operazioni nel caso della modifica e nel caso dell'aggiunta.
     * 
     * I rami condizionali vanno completati nel momento dell'implementazione.
     * 
     * @param[in] event Evento generato dall'attivazione del tasto di conferma sul pannello laterale
     *  
     * @post Se @c modalitaModifica è @c true, viene selezionato il ramo destinato
     *  alla modifica dell'aula
     * 
     * @post Se @c modalitaModifica è @c false, viene selezionato il ramo destinato
     *  all'aggiunta di una nuova aula.
     * 
     * @note Le operazioni effettive di aggiunta e modifica devono ancora essere implementate.
     * 
     * @see mostraAggiunta()
     * @see mostraModifica()
     * 
     */
    @FXML
    private void confermaButtonPressed(ActionEvent event) {
        String codice = textInputCodice.getText();
        String nome = textInputNome.getText();
        String edificio = textInputEdificio.getText();
        
        int piano;
        int capienza;    
        try{
            piano = Integer.parseInt(textInputPiano.getText());
            capienza = Integer.parseInt(textInputCapienza.getText());
        } catch(NumberFormatException e){
            errorLabel.setText("Uno o più campi errati");
            errorLabel.setVisible(true);
            return;
        }
        
        boolean ok;
        if(nome.isEmpty() || edificio.isEmpty() || capienza <=0 || (!modalitaModifica && codice.isEmpty())){
            errorLabel.setText("Uno o più campi errati");
            errorLabel.setVisible(true);
            return;
        }
        errorLabel.setVisible(false);
           
        if(modalitaModifica){
            ok = gestoreApplicazione.getGestoreAule().modificaAula(aula, nome, edificio, piano, capienza);
        } else {
            ok = gestoreApplicazione.getGestoreAule().addAula(new Aula(codice,nome,edificio,piano,capienza));
        }
            
        if(!ok){
             errorLabel.setText("Uno o più campi errati");
             errorLabel.setVisible(true);
        }
            
        treeEdifici.getSelectionModel().clearSelection();
        ultimoSelezionato=null;
            
        edificioTitoloLabel.setVisible(false);
        pianoTitoloLabel.setVisible(false);
            
        tileAule.getChildren().clear();
        aggiornaCards();
        pannelloLaterale.setVisible(false);
        separatoreLaterale.setVisible(false);
    }
    
    
    /**
     * @brief Annulla l'operazione corrente.
     * 
     * Il metodo gestisce la pressione del pulsante di annullamento.
     * Rende non visibili il separatore verticale e il pannello laterale,
     *  ripristinando la visualizzazione principale della schermata.
     * 
     * @param[in] event Evento generato dall'attivazione del pulsante di annullamento.
     * 
     * @post Il pannello laterale viene reso invisibile.
     * @post Il separatore verticale viene reso invisibile.
     * @post Il contenuto dei campi del pannello non viene modificato né cancellato.
     * 
     * @see mostraAggiunta()
     * @see mostraModifica();
     */
    
    @FXML
    private void annullaButtonPressed(ActionEvent event) {
        separatoreLaterale.setVisible(false);
        pannelloLaterale.setVisible(false);
    }
    
    @Override
    public void rimuovi(Object obj){
        if(!(obj instanceof Aula)) return;
        Aula a = (Aula) obj;
        gestoreApplicazione.getGestorePrenotazioni().removePrenotazioni(a);
        gestoreApplicazione.getGestoreAule().removeAula(a);     
        
        treeEdifici.getSelectionModel().clearSelection();
        ultimoSelezionato=null;
            
        edificioTitoloLabel.setVisible(false);
        pianoTitoloLabel.setVisible(false);
            
        tileAule.getChildren().clear();
        aggiornaCards();
           
    }    
    
    
    
    /*RICERCA*/
    
    @FXML
    private void cercaAula(ActionEvent event) {
        tileAule.getChildren().clear();
        String input = searchbar.getText();
        
        if(nomeRadioButton.isSelected()){
            ricercaPerNome(input);
            return;
        }
        
        if(codiceRadioButton.isSelected()){
            ricercaPerCodice(input);
            return;
        }
        
        if(capienzaRadioButton.isSelected()){
            ricercaPerCapienza(input);
        }
    }

    
    private void ricercaPerNome(String nome){
        tileAule.getChildren().clear();
        for(Aula a : gestoreApplicazione.getGestoreAule().getAuleConNome(nome)){
            aggiungiCard(a);
        }
    }
    
    private void ricercaPerCodice(String codice){
        tileAule.getChildren().clear();
                aggiungiCard(gestoreApplicazione.getGestoreAule().getAulaConCodice(codice));
    }
    
    private void ricercaPerCapienza(String capienza){
        tileAule.getChildren().clear();
        for(Aula a : gestoreApplicazione.getGestoreAule().getAuleConCapienzaMinima(Integer.parseInt(capienza))){
                aggiungiCard(a);   
        }
    }
    
    private void ricercaPerEdificio(String edificio){
        tileAule.getChildren().clear();
        for(Aula a : gestoreApplicazione.getGestoreAule().getAuleIn(edificio)){
                aggiungiCard(a);
        }
    }
    
    private void ricercaPerPiano(String edificio, int piano){
        tileAule.getChildren().clear(); 
        for(Aula a : gestoreApplicazione.getGestoreAule().getAuleIn(edificio, piano)){
            aggiungiCard(a);
        }
    }

    @FXML
    private void gestisciSelezioneAlbero(MouseEvent event) {
        TreeItem<NodoAlberoAule> selezionato = treeEdifici.getSelectionModel().getSelectedItem();  
        if(selezionato==null) return;
        
        if(selezionato==ultimoSelezionato){
            treeEdifici.getSelectionModel().clearSelection();
            ultimoSelezionato=null;
            
            edificioTitoloLabel.setVisible(false);
            pianoTitoloLabel.setVisible(false);
            
            tileAule.getChildren().clear();
            aggiornaCards();
            return;
        }
        ultimoSelezionato=selezionato;
        
        NodoAlberoAule nodo = selezionato.getValue();
            
        if(nodo instanceof Edificio){
            Edificio e = (Edificio) nodo;
            edificioTitoloLabel.setVisible(true);
            pianoTitoloLabel.setVisible(false);
            edificioTitoloLabel.setText(nodo.getEtichetta());
            ricercaPerEdificio(e.getNome());
        }
       else if(nodo instanceof Piano){
            Piano p = (Piano) nodo;
                
            TreeItem<NodoAlberoAule> padre = selezionato.getParent();
            Edificio e = (Edificio) padre.getValue();
                
            edificioTitoloLabel.setVisible(true);
            pianoTitoloLabel.setVisible(true);
                
            edificioTitoloLabel.setText(e.getEtichetta());
            pianoTitoloLabel.setText(" > "+p.getEtichetta());
            ricercaPerPiano(e.getNome(), p.getNumero());
            }
        
    }
    
    public void setModalitaSelezione(boolean modalitaSelezione){
        this.modalitaSelezione=modalitaSelezione;
    }
    
    public Aula getAulaSelezionata(){
        return aulaSelezionata;
    }
    
    public void setAulaSelezionata(Aula a){
        this.aulaSelezionata=a;
    }
}
