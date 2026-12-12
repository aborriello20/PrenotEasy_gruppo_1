

package it.unisa.diem.se.prenoteasygruppo1.controller.docenti;

import it.unisa.diem.se.prenoteasygruppo1.controller.docenti.DocentiCardController;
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
import it.unisa.diem.se.prenoteasygruppo1.controller.common.GestoreApplicazione;
import it.unisa.diem.se.prenoteasygruppo1.controller.common.IntControllerPrincipale;
import it.unisa.diem.se.prenoteasygruppo1.controller.common.ToolBarController;
import javafx.scene.shape.SVGPath;


public class DocentiController implements Initializable, IntControllerPrincipale{
    
    private boolean modalitaModifica;    //indica se il pannello laterale è settato per la modifica o per l'aggiunta
    private ToolBarController toolBarController;
    private GestoreApplicazione gestoreApplicazione;
    private Docente docente=null;
    private DocentiCardController docentiCardController;
    
    private boolean modalitaSelezione = false;
    private Docente docenteSelezionato=null;
    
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

    /*INIZIALIZAZIONE E SET*/
    @FXML
    private SVGPath aggiungiModificaDocenteIcon;
    @FXML
    private HBox boxIconaAggiuntaModifica;
    
     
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
        nomeRadioButton.setSelected(true);
        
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
     * @copydoc IntControllerPrincipale::setToolBarController(ToolBarController)
     */
    @Override
    public void setToolBarController(ToolBarController toolBarController){
        this.toolBarController=toolBarController;
    }
    
    /**
     * @copydoc IntControllerPrincipale::setGestoreApplicazione(GestoreApplicazione)
     */
    @Override
    public void setGestoreApplicazione(GestoreApplicazione gestoreApplicazione){
        this.gestoreApplicazione=gestoreApplicazione;
        aggiornaCards();
    }
    
    public DocentiCardController getCardController(){
        return docentiCardController;
    }
    
    @Override
    public void aggiornaCards(){
        tileDocenti.getChildren().clear();
        for(Docente d : gestoreApplicazione.getGestoreDocenti().getDocenti()){
            aggiungiCard(d);
        }
    }
    
    @Override
    public void aggiungiCard(Object obj) {
        if(!(obj instanceof Docente)) return;
        Docente d = (Docente) obj;   
        try{
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/it/unisa/diem/se/prenoteasygruppo1/view/docenti/DocentiCard.fxml"));
                Parent card = loader.load();
                
                docentiCardController = loader.getController();
                
                docentiCardController.setController(this);
                docentiCardController.setCardDocente(d);
                
                if(modalitaSelezione){
                    docentiCardController.setSelectionMode();
                }
                
                tileDocenti.getChildren().add(card);
                
            }catch(IOException e){
                e.printStackTrace();
            }
    }
    
    
    /*NAVIGAZIONE*/ 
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
    
     
     public void apriPrenotazioniDocente(Docente docente){
         if(toolBarController!=null){
             toolBarController.apriPrenotazioniDocente(docente);
         }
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
        mostraAggiunta();   
    }

    /**
     * @copydoc IntControllerPrincipale::mostraAggiunta()
     */
    @Override
    public void mostraAggiunta() {
        docente=null;
        
        aggiungiModificaDocenteIcon.setContent("M 28,12 L 20,12 L 20,4 C 20,1.79 18.209,0 16,0 C 13.791,0 12,1.79 12,4 L 12,12 L 4,12 C 1.791,12 0,13.79 0,16 C 0,18.21 1.791,20 4,20 L 12,20 L 12,28 C 12,30.21 13.791,32 16,32 C 18.209,32 20,30.21 20,28 L 20,20 L 28,20 C 30.209,20 32,18.21 32,16 C 32,13.79 30.209,12 28,12");
        boxIconaAggiuntaModifica.setStyle("-fx-background-color: -verde");
        
        confermaButton.getStyleClass().remove("yellowButton");
        confermaButton.getStyleClass().add("greenButton");
        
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
     * @copydoc IntControllerPrincipale::mostraModifica(Object)
     */
    @Override
    public void mostraModifica(Object obj) {
        if(!(obj instanceof Docente)) return;
        Docente daModificare = (Docente) obj; 
        
        aggiungiModificaDocenteIcon.setContent("M 27.6,4.4 A 5.02,5.02 0 0 0 20.52,4.4 L 6.72,18.22 L 3.2,25.46 A 2.52,2.52 0 0 0 5.44,29.06 A 2.46,2.46 0 0 0 6.54,28.8 L 13.78,25.28 L 25.78,13.28 L 27.44,11.64 L 27.56,11.52 A 5.04,5.04 0 0 0 27.6,4.4 Z M 25.82,6.18 A 2.5,2.5 0 0 1 25.82,9.72 L 22.28,6.18 A 2.48,2.48 0 0 1 24,5.44 A 2.44,2.44 0 0 1 25.82,6.18 Z M 5.46,26.54 L 8.58,20 L 12,23.42 Z M 13.78,21.74 L 10.26,18.22 L 20.52,8 L 24,11.48 Z");
        boxIconaAggiuntaModifica.setStyle("-fx-background-color: -giallo");
        
        confermaButton.getStyleClass().remove("greenButton");
        confermaButton.getStyleClass().add("yellowButton");
        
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
        
        boolean ok;
        if(modalitaModifica){
            //logica per salvare le modifiche sull'elemento della list
            ok = gestoreApplicazione.getGestoreDocenti().modificaDocente(docente, nome, cognome);
           
        }else{
            //logica per aggiungere un elemento alla list
            ok = gestoreApplicazione.getGestoreDocenti().addDocente(new Docente(nome,cognome,email));
        }
        
        if(!ok){
            errorLabel.setText("Uno o più campi errati");
            errorLabel.setVisible(true);
        }
        
        aggiornaCards();
        pannelloLaterale.setVisible(false);
        separatoreLaterale.setVisible(false);
    }
    
    @Override
    public void rimuovi(Object obj){
        if(!(obj instanceof Docente)) return;
        Docente d = (Docente) obj;
        gestoreApplicazione.getGestorePrenotazioni().removePrenotazioni(d);
        gestoreApplicazione.getGestoreDocenti().removeDocente(d); 
        aggiornaCards();     
    }
    
    
    /*RICERCA*/
    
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
    
    private void ricercaPerNome(String nome){
        tileDocenti.getChildren().clear();
        
        for(Docente d : gestoreApplicazione.getGestoreDocenti().getDocentiConNome(nome)){
                aggiungiCard(d);
        }
    }
    
    private void ricercaPerCognome(String cognome){
        tileDocenti.getChildren().clear();
        
        for(Docente d : gestoreApplicazione.getGestoreDocenti().getDocentiConCognome(cognome)){
 
                aggiungiCard(d);
        }
    }
   
     private void ricercaPerEmail(String email){
        tileDocenti.getChildren().clear();
                aggiungiCard(gestoreApplicazione.getGestoreDocenti().getDocentiConEmail(email));
    }
     
     
    public void setModalitaSelezione(boolean modalitaSelezione){
        this.modalitaSelezione=modalitaSelezione;
    }
     
    public Docente getDocenteSelezionato(){
        return docenteSelezionato;
    } 
    
    public void setDocenteSelezionato(Docente d){
        this.docenteSelezionato=d;
    }
     
}

    


