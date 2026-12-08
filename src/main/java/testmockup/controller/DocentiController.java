

package testmockup.controller;

import it.unisa.diem.se.prenoteasygruppo1.model.docenti.Docente;
import java.io.IOException;
import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.HBox;
import javafx.scene.layout.TilePane;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;


public class DocentiController implements Initializable {
    
    private boolean modalitaModifica;    //indica se il pannello laterale è settato per la modifica o per l'aggiunta
    private ToolBarController toolBarController;
    private GestoreApplicazione gestoreApplicazione;
    private Docente docente=null;
    
    @FXML
    private VBox pannelloLaterale;
    @FXML
    private Button annullaButton;
    @FXML
    private Button aggiungiButton;
    @FXML
    private TilePane tileDocenti;
    @FXML
    private VBox separatoreLaterale;
    
    @FXML
    private Label titoloPannelloLaterale;
    @FXML
    private HBox campoEmail;
    @FXML
    private Button confermaButton;
    @FXML
    private RadioButton emailRadioButton;
    @FXML
    private ToggleGroup ricercaRadio;
    @FXML
    private RadioButton cognomeRadioButton;
    @FXML
    private RadioButton nomeRadioButton;
    @FXML
    private TextField searchbar;
    @FXML
    private Label errorLabel;
    @FXML
    private TextField textInputNome;
    @FXML
    private TextField textInputCognome;
    @FXML
    private TextField textInputEmail;

    
    
    /**
     * @brief Imposta il riferimento al controller della barra di navigazione.
     * 
     * Il metodo associa al controller dei docenti un oggetto @c ToolBarController,
     *  consentendo alla schermata docenti di accedere ai metodi di @c ToolBarController
     * 
     * @param[in] toolBarController Istanza del controller della barra di navigazione da associare.
     * 
     * @post Il riferimento @p toolBarController viene assegnato all'attributo omonimo della classe.
     * 
     * @see ToolBarController
     */
    public void setToolBarController(ToolBarController toolBarController){
        this.toolBarController=toolBarController;
    }
    
    public void setGestoreApplicazione(GestoreApplicazione gestoreApplicazione){
        this.gestoreApplicazione=gestoreApplicazione;
        aggiornaDocentiCard();
    }
    
    
    /**
     * @brief Richiede l'apertura della schermata dedicata alle prenotazioni.
     * 
     * Il metodo di navigazione chiama il metodo @ref ToolBarController::apriPrenotazioni(ActionEvent).
     * L'operazione viene eseguita solo se il riferimento al controller della toolbar è stato impostato
     * e non è @c null.
     * 
     * @param[in] event Evento generato dall'attivazione del pulsante delle prenotazioni.
     * 
     * @post Se @p toolBarController è @c null, non viene eseguita nessuna operazione.
     * 
     */
     public void apriPrenotazioni(ActionEvent event){
        if(toolBarController !=null){
             toolBarController.apriPrenotazioni(event);
        }
     }
    
     
     /**
      * @brief Inizializza il controller della gestione dei docenti.
      * 
      * Il metodo viene invocato automaticamente da JavaFX dopo il caricamento del file FXML associato al controller.
      * 
      * 
      * Associa le proprietà @c managed e @c visible del pannello laterale e del separatore verticali.
      * Rende il pannello laterale e il separatore verticale non visibili.
      * Associa le proprietà @c managed e @c visible del campo email.
      * Imposta la modalità di modifica a @c false.
      * Inizializza le card dei docenti nell'elenco.
      * Inizializza la Label di errore.
      * 
      * @param[in] url URL utilizzato per la risoluzione dei percorsi relativi
      *     alla classe radice, oppure @c null se non specificato.
      * 
      * @param[in] rb Risorse utilizzare per localizzare l'oggetto radice,
      *     oppure @c null se non specificate.
      * 
      * @post Le etichette degli errori risultano inizialmente invisibili.
      * @post Il pannello laterale e il relativo separatore risultano nascosti.
      * @post Il campo email viene inizializzato e la sua proprietà @c managed
      *     dipende dalla proprietà @c visible.
      * @post La modalità di modifica viene impostata a @c false.
      * @post Le schede dei docenti sono inizializzate.
      * 
      * @see initErrorLabels()
      * 
      * @see initCards()
      */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        
        
        errorLabel.setVisible(false);
        errorLabel.managedProperty().bind(errorLabel.visibleProperty());
        pannelloLaterale.managedProperty().bind(pannelloLaterale.visibleProperty());
        pannelloLaterale.setVisible(false);
        
        separatoreLaterale.managedProperty().bind(separatoreLaterale.visibleProperty());
        separatoreLaterale.setVisible(false);
        
        campoEmail.managedProperty().bind(campoEmail.visibleProperty());
        
        modalitaModifica=false;
        
        
    }    

    
    /**
     * @brief Gestisce la pressione del pulsante per l'aggiunta di un nuovo docente.
     * 
     * Il metodo richiama @ref mostraAggiuntaDocente(), che predisponde
     * l'interfaccia grafica alla modalità di inserimento di un nuovo docente,
     * mostrando il pannello laterale e i relativi campi.
     * 
     * @param[in] event Evento generato dall'attivazione del pulsante di aggiunta.
     * 
     * @post Viene richiesta la visualizzazione del pannello laterale 
     *  nella modalità di aggiunta di un nuovo docente.
     * 
     * @see mostraAggiuntaDocente()
     */
    @FXML
    private void aggiungiButtonPressed(ActionEvent event) {
        mostraAggiuntaDocente();   
    }
    
    
    /**
     * @brief Predispone il pannello laterale per lìazione di modfiica di un docente.
     * 
     * Il metodo attiva la modalità di aggiunta impostando @c modalitaModifica a @false.
     * Rende visibili il pannello laterale e il separatore verticale.
     * Aggiorna il titolo del pannello laterale e il testo sul pulsante di conferma.
     * Rene visibile il campo per l'inserimento della mail.
     * 
     * 
     * @post @c modalitaModifica è impostato a @c false
     * @post Il pannello laterale e il separatore verticale risultano visibili.
     * @post Il titolo del pannello laterale è impostato a @c "Aggiungi Docente".
     * @post Il testo del pulsante di confemra è impostato a @c "Aggiungi".
     * @post Il campo email risulta visibile.
     * 
     * @see mostraModificaDocente()
     * @see confermaButtonPressed(ActionEvent)
     */
    private void mostraAggiuntaDocente() {
        docente=null;
        
        textInputNome.clear();
        textInputCognome.clear();
        textInputEmail.clear();
        
        modalitaModifica=false;
        pannelloLaterale.setVisible(true);
        separatoreLaterale.setVisible(true);

        titoloPannelloLaterale.setText("Aggiungi docente");
        confermaButton.setText("Aggiungi");

        campoEmail.setVisible(true);
        errorLabel.setVisible(false);
    }
    
    
    /**
     * @biref Predispone il pannello laterale per l'azione di modifica di un docente
     * 
     * Il metodo attiva la modalità di modifica impostando @c modalitaModifica a @c true.
     * Rende visibili il pannello laterale e il separatore verticale.
     * Aggiorna il titolo del pannello laterale e il testo nel pulsante di conferma.
     * Renede invisibile il campo email.
     * 
     * @post @c modalitaModifica è impostato a @c true.
     * @post Il pannello laterale e il separatore verticale sono resi visibili.
     * @post Il testo del titolo del pannello è impostato a @c "Modifica Docente".
     * @post Il testo del pulsante di conferma è impostato a @c "Salva".
     * @post Il campo email è reso invisibile.
     * 
     * @note Il metodo è pubblico perché viene richiamato dal pulsante di modfica delle card docenti.
     * 
     * @see mostraAggiuntaDocente()
     * @see confermaButtonPressed(ActionEvent)
     */
    public void mostraModificaDocente(Docente daModificare) {
        this.docente=daModificare;
        modalitaModifica=true;
        
        titoloPannelloLaterale.setText("Modifica docente");
        confermaButton.setText("Salva");
        
        textInputNome.setText(daModificare.getNome());
        textInputCognome.setText(daModificare.getCognome());

        campoEmail.setVisible(false);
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
     *  alla modifica del docente.
     * 
     * @post Se @c modalitaModifica è @c false, viene selezionato il ramo destinato
     *  all'aggiunta di un nuovo docente.
     * 
     * @note Le operazioni effettive di aggiunta e modifica devono ancora essere implementate.
     * 
     * @see mostraAggiuntaDocente()
     * @see mostraModificaDocente()
     */
    @FXML
    private void confermaButtonPressed(ActionEvent event) {
        String nome = textInputNome.getText();
        String cognome = textInputCognome.getText();
        String email = textInputEmail.getText();

        if (nome.isEmpty() || cognome.isEmpty() || (!modalitaModifica && email.isEmpty())) {
            errorLabel.setText("Uno o più campi errati");
            errorLabel.setVisible(true);
            return;
        }

        errorLabel.setVisible(false);
        
        
        if(modalitaModifica){
            //logica per salvare le modifiche sull'elemento della list
            if(gestoreApplicazione.getGestoreDocenti().modificaDocente(docente, nome, cognome)){
            
            }else{}
        
        
        }else{
            //logica per aggiungere un elemento alla list
            if(gestoreApplicazione.getGestoreDocenti().addDocente(new Docente(nome,cognome,email))){
        
            }else{}
        }
        
        aggiornaDocentiCard();
        pannelloLaterale.setVisible(false);
        separatoreLaterale.setVisible(false);
    }
    
    
    /**
    * @brief Annulla l'operazione corrente nascondendo il pannello laterale.
    *
    * Il metodo gestisce la pressione del pulsante di annullamento,
    * nascondendo il pannello laterale e il relativo separatore,
    * ripristinando la visualizzazione principale della schermata dei docenti.
    *
    * @param[in] event Evento generato dall'attivazione del pulsante di annullamento.
    *
    * @post Il pannello laterale risulta nascosto.
    * @post Il separatore laterale risulta nascosto.
    * @post Il contenuto dei campi del pannello non viene modificato
    *       né cancellato dal metodo.
    *
    * @see mostraAggiuntaDocente()
    * @see mostraModificaDocente()
    */
    @FXML
    private void annullaButtonPressed(ActionEvent event) {
        pannelloLaterale.setVisible(false);
        separatoreLaterale.setVisible(false);
    }

    
    /**
    * @brief Gestisce la selezione del criterio di ricerca tramite email.
    *
    * Il metodo viene associato all'attivazione del RadioButton relativo
    * alla ricerca dei docenti attraverso il loro indirizzo email.
    *
    * Attualmente non contiene istruzioni operative.
    *
    * @param[in] event Evento generato dalla selezione del RadioButton.
    *
    * @note La gestione effettiva della ricerca tramite email deve ancora
    *       essere implementata.
    *
    * @see cognomeRadioButtonPressed(ActionEvent)
    * @see nomeRadioButtonPressed(ActionEvent)
    */
    @FXML
    private void emailRadioButtonPressed(ActionEvent event) {
    }

    
    /**
    * @brief Gestisce la selezione del criterio di ricerca tramite cognome.
    *
    * Il metodo viene associato all'attivazione del RadioButton relativo
    * alla ricerca dei docenti attraverso il loro cognome.
    *
    * Attualmente non contiene istruzioni operative.
    *
    * @param[in] event Evento generato dalla selezione del RadioButton.
    *
    * @note La gestione effettiva della ricerca tramite cognome deve ancora
    *       essere implementata.
    *
    * @see emailRadioButtonPressed(ActionEvent)
    * @see nomeRadioButtonPressed(ActionEvent)
    */
    @FXML
    private void cognomeRadioButtonPressed(ActionEvent event) {
    }
    
    
/**
    * @brief Gestisce la selezione del criterio di ricerca tramite nome.
    *
    * Il metodo viene associato all'attivazione del RadioButton relativo
    * alla ricerca dei docenti attraverso il loro nome.
    *
    * Attualmente non contiene istruzioni operative.
    *
    * @param[in] event Evento generato dalla selezione del RadioButton.
    *
    * @note La gestione effettiva della ricerca tramite nome deve ancora
    *       essere implementata.
    *
    * @see cognomeRadioButtonPressed(ActionEvent)
    * @see emailRadioButtonPressed(ActionEvent)
    */
    @FXML
    private void nomeRadioButtonPressed(ActionEvent event) {
    }
    
    public void aggiornaDocentiCard(){
        tileDocenti.getChildren().clear();
        
        for(Docente d : gestoreApplicazione.getGestoreDocenti().getDocenti()){
            aggiungiDocenteCard(d);
        }
    }
    
    
    private void aggiungiDocenteCard(Docente d) {
        try{
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/testmockup/view/DocentiCard.fxml"));
                Parent card = loader.load();
                
                DocentiCardController controller = loader.getController();
                
                controller.setController(this);
                controller.setCardDocente(d);
                
                tileDocenti.getChildren().add(card);
                
            }catch(IOException e){
                
            }
    }
    
    public void rimuoviDocente(Docente docente){
        gestoreApplicazione.getGestoreDocenti().removeDocente(docente);     //booleano, sfrutta il tipo di ritorno
        aggiornaDocentiCard();     
    }

    @FXML
    private void cercaDocente(ActionEvent event) {
        tileDocenti.getChildren().clear();
        
        if(nomeRadioButton.isSelected()){
            ricercaPerNome(searchbar.getText());
            return;
        }
        if(cognomeRadioButton.isSelected()){
            ricercaPerCognome(searchbar.getText());
            return;
        }
        if(emailRadioButton.isSelected()){
            ricercaPerEmail(searchbar.getText());
            return;
        }
        
    }
    
    private void ricercaGenerica(String input){
        tileDocenti.getChildren().clear();
        
        for(Docente d : gestoreApplicazione.getGestoreDocenti().getDocenti()){
            if(d.getNome().equalsIgnoreCase(input) || d.getCognome().equalsIgnoreCase(input) || d.getEmail().equalsIgnoreCase(input)){
                aggiungiDocenteCard(d);
            }
        }
    }
    
    private void ricercaPerNome(String nome){
        tileDocenti.getChildren().clear();
        
        for(Docente d : gestoreApplicazione.getGestoreDocenti().getDocenti()){
            if(d.getNome().equalsIgnoreCase(nome)){
                aggiungiDocenteCard(d);
            }
        }
    }
    
    private void ricercaPerCognome(String cognome){
        tileDocenti.getChildren().clear();
        
        for(Docente d : gestoreApplicazione.getGestoreDocenti().getDocenti()){
            if(d.getCognome().equalsIgnoreCase(cognome)){
                aggiungiDocenteCard(d);
            }
        }
    }
   
     private void ricercaPerEmail(String email){
        tileDocenti.getChildren().clear();
        
        for(Docente d : gestoreApplicazione.getGestoreDocenti().getDocenti()){
            if(d.getEmail().equalsIgnoreCase(email)){
                aggiungiDocenteCard(d);
            }
        }
    }
}
