/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package testmockup.controller;

import java.io.IOException;
import java.net.URL;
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
import javafx.scene.layout.HBox;
import javafx.scene.layout.TilePane;
import javafx.scene.layout.VBox;

/**
 * FXML Controller class
 *
 * @author Renyl
 */
public class AuleController implements Initializable {
    private boolean modalitaModifica;
    private ToolBarController toolBarController;
    private GestoreApplicazione gestoreApplicazione;   
    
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
    private HBox campoCodiceUnivoco;
    @FXML
    private HBox campoPianoEdificio;
    @FXML
    private Button confermaButton;
    @FXML
    private TreeView<String> treeEdifici;  //String per il test. Non so se saranno String alla fine.
    @FXML
    private VBox codiceUnivocoBox;
    @FXML
    private ToggleGroup ricercaRadio;
    @FXML
    private RadioButton capienzaRadioButton;
    

    
    @FXML
    private Label errorLabelCodiceUnivoco;
    @FXML
    private Label errorLabelNome;
    @FXML
    private Label errorLabelEdificio;
    @FXML
    private Label errorLabelPiano;
    @FXML
    private Label errorLabelCapienza;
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
    


    /**
     * @brief Imposta il riferimento al controller della barra di navigazione.
     * 
     * Il metodo associa al controller delle aule un aggetto di @c ToolBarController,
     *  consentendo alla schermata delle aule di utilizzare i metodi della classe @c ToolBarController
     * 
     * 
     * @param[in] toolBarController Istanza del controller della barra di navigazione da associare
     * 
     * @post Il riferimento @p toolBarController viene assegnato all'attributo toolBarController della classe
     * 
     * @see ToolBarController
     */
    public void setToolBarController(ToolBarController toolBarController){
        this.toolBarController=toolBarController;
    }
    
    public void setGestoreApplicazione(GestoreApplicazione gestoreApplicazione){
        this.gestoreApplicazione=gestoreApplicazione;
    }
    
    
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
    
    
    /**
     * @brief Inizializza il controller della gestione delle aule
     * 
     * Il metodo viene invocato automaticamente da JavaFX dopo aver caricato 
     *  il file FXML associato al controller
     * 
     * Inizializza le Label per la visualizzazione degli errori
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
        codiceUnivocoBox.managedProperty().bind(codiceUnivocoBox.visibleProperty());
        codiceUnivocoBox.setVisible(true);
       
        separatoreLaterale.managedProperty().bind(separatoreLaterale.visibleProperty());
        separatoreLaterale.setVisible(false);
        
        pannelloLaterale.managedProperty().bind(pannelloLaterale.visibleProperty());
        pannelloLaterale.setVisible(false);
        
        modalitaModifica=false;
        
        popolaAlberoTest();
        
        initCards();
        initErrorLabels();
    }    

    /**
     * @brief Gestisce la pressionne del pulsante Aggiungi
     * 
     * Il metodo richiama @ref mostraAggiuntaAule(), che 
     *  mostra il pannello per l'aggiunta di una nuova aula.
     * 
     * @param[in] event Evento generato dall'attivazione del pulsante di aggiunta
     * 
     * @post Viene richiesta la visualizzazione del pannello laterale.
     * 
     * @see mostraAggiuntaAule()
     * 
     */
    @FXML
    private void aggiungiButtonPressed(ActionEvent event) {
        mostraAggiuntaAule();
    }

    /**
     * @brief Mostra il pannello per l'aggiunta di una nuova aula.
     * 
     * Il metodo imposta @c modalitaModifica a @c false.
     * Rende visibili il pannello laterale e il separatore verticale.
     * Aggionra il titolo del pannello laterale e il testo del pulsante di conferma.
     * Rende visibile il box per l'input del codice univoco.
     * 
     * @post @c Modalità modifica viene impostato a @c false
     * @post Il pannello laterale e il separatore verticale vengono rei visibili.
     * @post Il titolo del pannello laterale e il testo del pulsante di conferma vengono
     *  impostati rispettivamente a @c "Aggiungi Aula" e @c "Aggiungi"
     * @post Il campo relativo al codice univoco viene reso visibile
     * 
     * @see mostraModificaAule
     * @see confermaButtonPressed(ActionEvent)
     */
    private void mostraAggiuntaAule() {
        modalitaModifica=false;
        pannelloLaterale.setVisible(true);
        separatoreLaterale.setVisible(true);

        titoloPannelloLaterale.setText("Aggiungi Aula");
        confermaButton.setText("Aggiungi");

        codiceUnivocoBox.setVisible(true);
    }
    
    
    /**
     * @brief Apre il pannello laterale per la modifica delle aule.
     * 
     * Il metodo imposta @c modalitaModifica a @c true.
     * Rende visibili il pannello laterale e il separatore verticale.
     * Aggiorna il titolo del pannello e il testo sul pulsante di conferma di modifica.
     * Nasconte il campo per l'input del codice univoco.
     * 
     * @post @c modalitaModifica viene impostato a @c true
     * @post Il pannello laterale e il separatore verticale vengono resi visibili.
     * @post Il titolo del pannello viene impostato a @c "Modifica Aula"
     * @post Il testo del pulsante viene impostato a @c "Salva"
     * @post Il campo di input del codice univoco viene rese invisibile.
     * 
     * 
     * @see mostraAggiuntaAule()
     * @see confermaButtonPressed(ActionEvent)
     */
    public void mostraModificaAule() {
        modalitaModifica=true;
        pannelloLaterale.setVisible(true);
        separatoreLaterale.setVisible(true);

        titoloPannelloLaterale.setText("Modifica Aula");
        confermaButton.setText("Salva");
        codiceUnivocoBox.setVisible(false);
        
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
     * @see mostraAggiuntaAule()
     * @see mostraModificaAule()
     * 
     */
    @FXML
    private void confermaButtonPressed(ActionEvent event) {
        if(modalitaModifica){
        //Implementazione per la modifica
        }else{
        //Implementazione per l'aggiunta
        }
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
     * @see mostraAggiuntaAule()
     * @see mostraModificaAule();
     */
    
    @FXML
    private void annullaButtonPressed(ActionEvent event) {
        separatoreLaterale.setVisible(false);
        pannelloLaterale.setVisible(false);
    }

    
    
    /**
     * @brief Gestisce la selezione del criterio di ricerca per nome dell'aula.
     * 
     * Il metodo viene associato all'attivazione del RadioButton
     *  relativo alla ricerca per nome.
     * 
     * Attualmente non contiene istruzioni.
     * 
     * @param[in] event Evento generato dalla selezione del RadioButton.
     * 
     * @note La gestione effettiva della ricerca per nome deve ancora essere implementata.
     * 
     * @see codiceRadioButtonPressed(ActionEvent)
     * @see capienzaRadioButtonPressed(ActionEvent)
     * 
     */
    @FXML
    private void nomeRadioButtonPressed(ActionEvent event) {
    }

        /**
     * @brief Gestisce la selezione del criterio di ricerca per codice dell'aula.
     * 
     * Il metodo viene associato all'attivazione del RadioButton
     *  relativo alla ricerca per codice.
     * 
     * Attualmente non contiene istruzioni.
     * 
     * @param[in] event Evento generato dalla selezione del RadioButton.
     * 
     * @note La gestione effettiva della ricerca per codice deve ancora essere implementata.
     * 
     * @see nomeRadioButtonPressed(ActionEvent)
     * @see capienzaRadioButtonPressed(ActionEvent)
     * 
     */
    @FXML
    private void codiceRadioButtonPressed(ActionEvent event) {
    }
    
    
        /**
     * @brief Gestisce la selezione del criterio di ricerca per capienza dell'aula.
     * 
     * Il metodo viene associato all'attivazione del RadioButton
     *  relativo alla ricerca per capienza.
     * 
     * Attualmente non contiene istruzioni.
     * 
     * @param[in] event Evento generato dalla selezione del RadioButton.
     * 
     * @note La gestione effettiva della ricerca per capienza deve ancora essere implementata.
     * 
     * @see codiceRadioButtonPressed(ActionEvent)
     * @see nomeRadioButtonPressed(ActionEvent)
     * 
     */
    @FXML
    private void capienzaRadioButtonPressed(ActionEvent event) {
    }

    



    /**
     * @brief Inizializza le etichette destinate alla visualizzazione degli errori.
     * 
     * Il metodo imposta inizialmente come invisibili tutte le Label per la segnalazione degli errori
     *  nei campi di input per la modifica e l'aggiunta di aule.
     * 
     * @post Tutte le etichette di errore risultano invisibili.
     * 
     * @see initialize(URL, ResourceBundle);
     */
    private void initErrorLabels(){
        
        errorLabelCodiceUnivoco.setVisible(false);
        errorLabelNome.setVisible(false);
        errorLabelEdificio.setVisible(false);
        errorLabelPiano.setVisible(false);
        errorLabelCapienza.setVisible(false);
    }

        /*METODI TEMPORANEI DI TEST*/
    
    
    private void popolaAlberoTest() {        

    // Nodo principale (non visibile)
    TreeItem<String> root = new TreeItem<>("Edifici");

    // Edificio A
    TreeItem<String> edificioA = new TreeItem<>("Edificio A");

    TreeItem<String> piano0A = new TreeItem<>("Piano 0");
    TreeItem<String> piano1A = new TreeItem<>("Piano 1");
    TreeItem<String> piano2A = new TreeItem<>("Piano 2");

    edificioA.getChildren().addAll(
        piano0A, piano1A, piano2A
    );

    // Edificio B
    TreeItem<String> edificioB = new TreeItem<>("Edificio B");

    TreeItem<String> piano0B = new TreeItem<>("Piano 0");
    TreeItem<String> piano1B = new TreeItem<>("Piano 1");

    edificioB.getChildren().addAll(
        piano0B, piano1B
    );

    // Inserimento degli edifici nel nodo principale
    root.getChildren().addAll(edificioA, edificioB);

    // Assegnazione al TreeView
    treeEdifici.setRoot(root);

    // Nasconde il nodo principale
    treeEdifici.setShowRoot(false);

    // Espande automaticamente gli edifici
    root.getChildren().forEach(edificio -> edificio.setExpanded(true));
}

    private void initCards(){
        for(int i=0;i<30;i++){
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/testmockup/view/CardAule.fxml"));
                Parent vista = loader.load();
            
                CardAuleController cardController = loader.getController();
                cardController.setAuleController(this);   
                tileAule.getChildren().addAll(vista);
            } catch (IOException ex) {
                ex.printStackTrace();
            }
        }
    }


    
}
