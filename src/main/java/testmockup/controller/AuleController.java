/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package testmockup.controller;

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

/**
 * FXML Controller class
 *
 * @author Renyl
 */
public class AuleController implements Initializable {
    private boolean modalitaModifica;
    private ToolBarController toolBarController;
    private GestoreApplicazione gestoreApplicazione;   
    private Aula aula=null;
    private TreeItem<NodoAlberoAule> ultimoSelezionato = null;
    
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
    private HBox campoPianoEdificio;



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
        aggiornaAlbero();
        aggiornaAuleCard();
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
    
    public void apriPrenotazioniAula(Aula aula){
        if(toolBarController!=null){
            toolBarController.apriPrenotazioniAula(aula);
        }
    }
    
    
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
        aula=null;
        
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
    public void mostraModificaAule(Aula daModificare) {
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
     * @see mostraAggiuntaAule()
     * @see mostraModificaAule()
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
        
        
        if(nome.isEmpty() || edificio.isEmpty() || capienza <=0 || (!modalitaModifica && codice.isEmpty())){
            errorLabel.setText("Uno o più campi errati");
            errorLabel.setVisible(true);
            return;
        }
            errorLabel.setVisible(false);
           
            if(modalitaModifica){
                gestoreApplicazione.getGestoreAule().modificaAula(aula, nome, edificio, piano, capienza);
            } else {
                gestoreApplicazione.getGestoreAule().addAula(new Aula(codice,nome,edificio,piano,capienza));
            }
            
            aggiornaAuleCard();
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
     * @see mostraAggiuntaAule()
     * @see mostraModificaAule();
     */
    
    @FXML
    private void annullaButtonPressed(ActionEvent event) {
        separatoreLaterale.setVisible(false);
        pannelloLaterale.setVisible(false);
    }
    
    
    public void rimuoviAula(Aula aula){
        gestoreApplicazione.getGestoreAule().removeAula(aula);     //booleano, sfrutta il tipo di ritorno
        aggiornaAuleCard();    
    }
    
    
    /*METODI PER POPOLARE*/
    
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

    
    public void aggiornaAuleCard(){
        tileAule.getChildren().clear();

        for(Aula a : gestoreApplicazione.getGestoreAule().getAule()){
           aggiungiAulaCard(a); 
        }
        aggiornaAlbero();
    }
    
    private void aggiungiAulaCard(Aula a){
        try{
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/testmockup/view/CardAule.fxml"));
            Parent card = loader.load();
                
            CardAuleController controller = loader.getController();
            controller.setController(this);
            controller.setCardAula(a);
              
            tileAule.getChildren().add(card);
        }catch(IOException ex){
            ex.printStackTrace();
        }
    }
 
    /*FUNZIONALITA DI RICERCA*/
    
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
            return;
        }
        ricercaGenerica(input);
    }
    
    private void ricercaGenerica(String input){
        tileAule.getChildren().clear();
        
        for(Aula a : gestoreApplicazione.getGestoreAule().getAule()){
            if(a.getNome().equalsIgnoreCase(input)||a.getCodice().equalsIgnoreCase(input)||a.getCapienza() == Integer.parseInt(input)){
                aggiungiAulaCard(a);
            }
        }
    }
    
    private void ricercaPerNome(String nome){
        tileAule.getChildren().clear();
        
        for(Aula a : gestoreApplicazione.getGestoreAule().getAuleConNome(nome)){
            aggiungiAulaCard(a);
        }
    }
    
    private void ricercaPerCodice(String codice){
        tileAule.getChildren().clear();
                aggiungiAulaCard(gestoreApplicazione.getGestoreAule().getAuleConCodice(codice));
    }
    
    private void ricercaPerCapienza(String capienza){
        tileAule.getChildren().clear();
        
        for(Aula a : gestoreApplicazione.getGestoreAule().getAuleConCapienzaMinima(Integer.parseInt(capienza))){
                aggiungiAulaCard(a);   
        }
    }
    
    private void ricercaPerEdificio(String edificio){
        tileAule.getChildren().clear();
        
        for(Aula a : gestoreApplicazione.getGestoreAule().getAuleIn(edificio)){
                aggiungiAulaCard(a);
        }
    }
    
    private void ricercaPerPiano(String edificio, int piano){
        tileAule.getChildren().clear();
        
        for(Aula a : gestoreApplicazione.getGestoreAule().getAuleIn(edificio, piano)){
            aggiungiAulaCard(a);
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
            aggiornaAuleCard();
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
}
