/**
 * @file AuleController.java
 * @brief Questo file definisce il controller JavaFX per la gestione delle aule.
 *
 * @details La classe @c AuleController coordina la vista @c Aule.fxml,
 * gestendo l'albero di edifici e piani, le schede delle aule, i filtri di
 * ricerca, la selezione di un'aula e il pannello laterale di aggiunta o modifica.
 */
package it.unisa.diem.se.prenoteasygruppo1.controller.aule;

import it.unisa.diem.se.prenoteasygruppo1.model.aule.Aula;
import it.unisa.diem.se.prenoteasygruppo1.model.aule.Edificio;
import it.unisa.diem.se.prenoteasygruppo1.model.aule.NodoAlberoAule;
import it.unisa.diem.se.prenoteasygruppo1.model.aule.Piano;
import java.io.IOException;
import java.net.URL;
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
 * @class AuleController
 * @brief Controller JavaFX principale per la vista di gestione delle aule.
 *
 * @details Implementa @c Initializable e @c IntControllerPrincipale per gestire
 * l'elenco e le schede delle aule, la gerarchia ad albero di edifici e piani,
 * la ricerca per nome, codice o capienza minima, l'apertura del pannello
 * laterale di aggiunta o modifica, l'eliminazione e la modalità di selezione.
 *
 * @invariant @c gestoreApplicazione è inizializzato e non @c null per le
 *            operazioni che accedono ai dati applicativi.
 *
 * @see IntControllerPrincipale
 * @see AuleCardController
 * @see GestoreApplicazione
 * @see ToolBarController
 * @see Aula
 * @see Edificio
 * @see Piano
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
     * @brief Inizializza il controller della gestione delle aule.
     *
     * @details Il metodo viene invocato automaticamente da JavaFX dopo aver
     * caricato il file FXML associato al controller. Seleziona il filtro di
     * ricerca per nome, associa le proprietà @c managed alle rispettive
     * proprietà @c visible dei controlli dinamici, nasconde le etichette titolo
     * e il pannello laterale, rende visibile @c campoCodiceUnivoco e imposta
     * @c modalitaModifica a @c false.
     *
     * @param[in] url URL utilizzato per la risoluzione dei percorsi relativi
     *                alla classe radice, oppure @c null se non specificato.
     * @param[in] rb Risorse utilizzate per localizzare l'oggetto radice,
     *               oppure @c null se non specificate.
     *
     * @post @c nomeRadioButton risulta selezionato.
     * @post @c edificioTitoloLabel, @c pianoTitoloLabel, @c separatoreLaterale e
     *       @c pannelloLaterale risultano invisibili.
     * @post @c campoCodiceUnivoco risulta visibile.
     * @post La modalità di modifica è disattivata (@c modalitaModifica = @c false).
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {  
        aggiungiButton.setVisible(true);
        
        nomeRadioButton.setSelected(true);
        
        edificioTitoloLabel.managedProperty().bind(edificioTitoloLabel.visibleProperty());
        edificioTitoloLabel.setVisible(false);
        
        pianoTitoloLabel.managedProperty().bind(pianoTitoloLabel.visibleProperty());
        pianoTitoloLabel.setVisible(false);
        
        campoCodiceUnivoco.managedProperty().bind(campoCodiceUnivoco.visibleProperty());
        campoCodiceUnivoco.setVisible(true);
       
        separatoreLaterale.managedProperty().bind(separatoreLaterale.visibleProperty());
        separatoreLaterale.setVisible(false);
        
        pannelloLaterale.managedProperty().bind(pannelloLaterale.visibleProperty());
        pannelloLaterale.setVisible(false);
        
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
     *
     * @details Invoca inoltre @ref aggiornaCards() per popolare immediatamente le
     * schede delle aule e l'albero degli edifici con i dati correnti.
     *
     * @pre @p gestoreApplicazione deve essere inizializzato (non @c null).
     *
     * @post L'albero degli edifici e dei piani risulta popolato e sincronizzato.
     *
     * @see aggiornaCards()
     */
    @Override
    public void setGestoreApplicazione(GestoreApplicazione gestoreApplicazione){
        this.gestoreApplicazione=gestoreApplicazione;
        aggiornaCards();
    }
    
    /**
     * @brief Restituisce l'ultimo controller di card aula caricato.
     *
     * @details Consente di accedere all'ultima istanza di @c AuleCardController
     * associata a una scheda aula caricata tramite @ref aggiungiCard(Object).
     *
     * @return L'istanza di @c AuleCardController più recente, oppure @c null
     *         se non è stata ancora caricata alcuna card.
     *
     * @post Lo stato interno del controller non viene modificato.
     *
     * @see AuleCardController
     * @see aggiungiCard(Object)
     */
    public AuleCardController getCardController(){
        return auleCardController;
    }
    
    /**
     * @brief Popola e aggiorna la struttura ad albero degli edifici e dei piani.
     *
     * @details Azzera la radice corrente di @c treeEdifici, costruisce una nuova
     * gerarchia di @c TreeItem a partire dagli oggetti @c Edificio e dai relativi
     * @c Piano recuperati da @c gestoreApplicazione, nasconde il nodo radice ed
     * espande tutti i nodi edificio.
     *
     * @pre @c gestoreApplicazione, il relativo gestore delle aule e @c treeEdifici
     *      devono essere inizializzati (non @c null).
     *
     * @post @c treeEdifici contiene la gerarchia aggiornata ed espansa di edifici
     *       e piani con nodo radice nascosto.
     *
     * @see aggiornaCards()
     * @see Edificio
     * @see Piano
     */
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

    /**
     * @copydoc IntControllerPrincipale::aggiornaCards()
     *
     * @details Svuota @c tileAule, ricrea le card delle aule tramite
     * @ref aggiungiCard(Object) e sincronizza @c treeEdifici invocando
     * @ref aggiornaAlbero().
     *
     * @pre @c gestoreApplicazione, il relativo gestore delle aule e @c tileAule
     *      devono essere inizializzati (non @c null).
     *
     * @post L'albero @c treeEdifici risulta sincronizzato con gli edifici e i
     *       piani presenti nel gestore applicativo.
     *
     * @see aggiornaAlbero()
     */
    @Override
    public void aggiornaCards(){
        tileAule.getChildren().clear();

        for(Aula a : gestoreApplicazione.getGestoreAule().getAule()){
           aggiungiCard(a); 
        }
        aggiornaAlbero();
    }
    
    /**
     * @copydoc IntControllerPrincipale::aggiungiCard(Object)
     *
     * @details Carica il layout @c AuleCard.fxml tramite @c FXMLLoader per un'istanza
     * di @c Aula, configura @c AuleCardController, abilita la modalità di
     * selezione tramite @ref AuleCardController::setSelectionMode() se
     * @c modalitaSelezione è @c true e aggiunge il nodo a @c tileAule.
     *
     * @pre @c tileAule deve essere inizializzato (non @c null) e la risorsa
     *      @c AuleCard.fxml deve essere presente nel classpath.
     *
     * @post @c auleCardController referenzia il controller dell'ultima card caricata.
     *
     * @see AuleCardController
     * @see AuleCardController::setSelectionMode()
     * @see Aula
     */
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
     * @brief Visualizza la schermata delle prenotazioni.
     *
     * @details In seguito alla pressione del pulsante delle prenotazioni, delega
     * l'apertura della vista richiamando @ref ToolBarController::apriPrenotazioni(ActionEvent)
     * se @c toolBarController non è @c null.
     *
     * @param[in] event Evento generato dall'attivazione del pulsante prenotazioni.
     *
     * @post Se @c toolBarController non è @c null, viene invocato
     *       @ref ToolBarController::apriPrenotazioni(ActionEvent).
     * @post Se @c toolBarController è @c null, non viene eseguita alcuna operazione.
     *
     * @see ToolBarController::apriPrenotazioni(ActionEvent)
     * @see setToolBarController(ToolBarController)
     */
    public void apriPrenotazioni(ActionEvent event){
     if(toolBarController !=null){
         toolBarController.apriPrenotazioni(event);
     }   
    }
    
    /**
     * @brief Richiede l'apertura della schermata delle prenotazioni filtrata sull'aula.
     *
     * @details Se il riferimento a @c toolBarController è impostato e diverso da @c null,
     * delega l'apertura della vista delle prenotazioni per l'aula specificata
     * invocando @ref ToolBarController::apriPrenotazioniAula(Aula).
     *
     * @param[in] aula Istanza di @c Aula per cui aprire la schermata delle prenotazioni.
     *
     * @post Se @c toolBarController non è @c null, viene invocato
     *       @ref ToolBarController::apriPrenotazioniAula(Aula).
     * @post Se @c toolBarController è @c null, non viene eseguita alcuna operazione.
     *
     * @see ToolBarController::apriPrenotazioniAula(Aula)
     * @see setToolBarController(ToolBarController)
     * @see Aula
     */
    public void apriPrenotazioniAula(Aula aula){
        if(toolBarController!=null){
            toolBarController.apriPrenotazioniAula(aula);
        }
    }
    
    /**
     * @brief Gestisce la pressione del pulsante Aggiungi.
     *
     * @details Richiama @ref mostraAggiunta() per predisporre e visualizzare il
     * pannello laterale per l'inserimento di una nuova aula.
     *
     * @param[in] event Evento generato dall'attivazione del pulsante di aggiunta.
     *
     * @post Viene richiesta la visualizzazione del pannello laterale in modalità inserimento.
     *
     * @see mostraAggiunta()
     */
    @FXML
    private void aggiungiButtonPressed(ActionEvent event) {
        mostraAggiunta();
    }

    /**
     * @copydoc IntControllerPrincipale::mostraAggiunta()
     *
     * @details Azzera @c aula, imposta lo stile verde su @c confermaButton,
     * @c aggiungiModificaDocenteIcon e @c boxIconaAggiuntaModifica, imposta il
     * titolo su @c "Aggiungi Aula" e il pulsante su @c "Aggiungi", rende visibili
     * @c separatoreLaterale e @c campoCodiceUnivoco e nasconde @c errorLabel.
     *
     * @pre I controlli FXML del pannello laterale (@c confermaButton,
     *      @c aggiungiModificaDocenteIcon, @c boxIconaAggiuntaModifica, i campi
     *      di input, @c titoloPannelloLaterale, @c campoCodiceUnivoco,
     *      @c errorLabel, @c pannelloLaterale e @c separatoreLaterale) devono
     *      essere inizializzati (non @c null).
     *
     * @post @c aula è @c null, @c campoCodiceUnivoco è visibile ed @c errorLabel
     *       è nascosta.
     *
     * @see confermaButtonPressed(ActionEvent)
     * @see Aula
     */
    @Override
    public void mostraAggiunta() {
        aula=null;
        aggiungiButton.setVisible(false);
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

        campoCodiceUnivoco.setVisible(true);
        errorLabel.setVisible(false);
    }

    /**
     * @copydoc IntControllerPrincipale::mostraModifica(Object)
     *
     * @details Salva l'istanza @c Aula in @c aula, imposta lo stile giallo su
     * @c confermaButton, @c aggiungiModificaDocenteIcon e
     * @c boxIconaAggiuntaModifica, imposta il titolo su @c "Modifica Aula" e il
     * pulsante su @c "Salva", nasconde @c campoCodiceUnivoco ed @c errorLabel e
     * rende visibile @c separatoreLaterale.
     *
     * @pre I controlli FXML del pannello laterale (@c confermaButton,
     *      @c aggiungiModificaDocenteIcon, @c boxIconaAggiuntaModifica, i campi
     *      di input, @c titoloPannelloLaterale, @c campoCodiceUnivoco,
     *      @c errorLabel, @c pannelloLaterale e @c separatoreLaterale) devono
     *      essere inizializzati (non @c null).
     *
     * @post Se @p obj è un'istanza di @c Aula, @c aula referenzia l'aula da
     *       modificare e @c campoCodiceUnivoco ed @c errorLabel risultano nascosti.
     *
     * @see confermaButtonPressed(ActionEvent)
     * @see Aula
     */
    @Override
    public void mostraModifica(Object obj) {
        if(!(obj instanceof Aula)) return;
        Aula daModificare = (Aula) obj;
        
        aggiungiButton.setVisible(false);
        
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
        
        campoCodiceUnivoco.setVisible(false);
        errorLabel.setVisible(false);
        
        pannelloLaterale.setVisible(true);
        separatoreLaterale.setVisible(true);
    }
     
    /**
     * @brief Gestisce la conferma dell'inserimento o della modifica di un'aula.
     *
     * @details Legge e valida i valori inseriti nei campi del pannello laterale
     * (inclusa la conversione intera di piano e capienza). In caso di errore di
     * formato o campi non validi, visualizza il messaggio su @c errorLabel e
     * interrompe l'operazione; altrimenti esegue la modifica o l'aggiunta tramite
     * @c gestoreApplicazione, azzera la selezione dell'albero, aggiorna le schede
     * e nasconde il pannello laterale.
     *
     * @param[in] event Evento generato dall'attivazione del tasto di conferma sul pannello laterale.
     *
     * @pre I controlli del pannello laterale, @c gestoreApplicazione,
     *      @c treeEdifici e @c tileAule sono inizializzati (non @c null).
     *
     * @post Se i dati inseriti non sono validi, @c errorLabel è visibile e il
     *       pannello laterale resta aperto.
     * @post Se i dati sono validi, l'aula viene aggiunta o modificata tramite
     *       @c gestoreApplicazione, le schede e l'albero sono aggiornati e
     *       @c pannelloLaterale e @c separatoreLaterale sono nascosti.
     *
     * @see mostraAggiunta()
     * @see mostraModifica(Object)
     * @see aggiornaCards()
     */
    @FXML
    private void confermaButtonPressed(ActionEvent event) {
        String codice = textInputCodice.getText();
        String nome = textInputNome.getText();
        String edificio = textInputEdificio.getText();
        
        int piano;
        int capienza;    
        
        boolean ok;
        String errorMessage = "";

        if (!modalitaModifica && codice.isEmpty()){
            errorMessage += " codice;";
        }

        if(nome.isEmpty()){
            errorMessage += " nome;";
        }

        if (edificio.isEmpty()){
            errorMessage += " edificio;";
        }

        if (textInputPiano.getText().isEmpty()){
            errorMessage += " piano;";
        }

        if (textInputCapienza.getText().isEmpty()){
            errorMessage += " capienza;";
        }

        if(!errorMessage.equals("")){
            errorLabel.setText("campi vuoti:" + errorMessage);
            errorLabel.setVisible(true);
            return;
        }

        try{
            piano = Integer.parseInt(textInputPiano.getText());
        } catch(NumberFormatException e){
            errorLabel.setText("il piano non è un intero");
            errorLabel.setVisible(true);
            return;
        }
        try{
            capienza = Integer.parseInt(textInputCapienza.getText());
        }catch(NumberFormatException e){
            errorLabel.setText("la capienza non è un intero");
            errorLabel.setVisible(true);
            return;
        }

        if(capienza<=0){
            errorLabel.setText("capienza non valida");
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
             errorLabel.setText("codice già esistente.");
             errorLabel.setVisible(true);
             return;
        }
            
        treeEdifici.getSelectionModel().clearSelection();
        ultimoSelezionato=null;
            
        edificioTitoloLabel.setVisible(false);
        pianoTitoloLabel.setVisible(false);
            
        tileAule.getChildren().clear();
        aggiornaCards();
        pannelloLaterale.setVisible(false);
        separatoreLaterale.setVisible(false);
        aggiungiButton.setVisible(true);
    }
    
    /**
     * @brief Annulla l'operazione corrente e chiude il pannello laterale.
     *
     * @details Gestisce la pressione del pulsante di annullamento rendendo non
     * visibili @c separatoreLaterale e @c pannelloLaterale, ripristinando la
     * visualizzazione principale della schermata senza alterare i dati.
     *
     * @param[in] event Evento generato dall'attivazione del pulsante di annullamento.
     *
     * @post @c pannelloLaterale e @c separatoreLaterale vengono resi invisibili.
     * @post Il contenuto dei campi del pannello non viene modificato né cancellato.
     *
     * @see mostraAggiunta()
     * @see mostraModifica(Object)
     */
    @FXML
    private void annullaButtonPressed(ActionEvent event) {
        separatoreLaterale.setVisible(false);
        pannelloLaterale.setVisible(false);
        aggiungiButton.setVisible(true);
    }
    
    /**
     * @copydoc IntControllerPrincipale::rimuovi(Object)
     *
     * @details Rimuove tutte le prenotazioni associate all'@c Aula
     * tramite @c gestoreApplicazione, azzera la selezione in @c treeEdifici e
     * @c ultimoSelezionato e nasconde @c edificioTitoloLabel e @c pianoTitoloLabel.
     *
     * @pre I controlli @c treeEdifici, @c edificioTitoloLabel,
     *      @c pianoTitoloLabel e @c tileAule devono essere inizializzati (non @c null).
     *
     * @post Se @p obj è un'istanza di @c Aula, le relative prenotazioni sono
     *       rimosse e la selezione sull'albero risulta azzerata.
     *
     * @see aggiornaAlbero()
     * @see Aula
     */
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
    
    /**
     * @brief Avvia la ricerca delle aule in base al criterio selezionato e a @c searchbar.
     *
     * @details Svuota @c tileAule, legge il testo da @c searchbar e delega il
     * filtro a @ref ricercaPerNome(String), @ref ricercaPerCodice(String) oppure
     * @ref ricercaPerCapienza(String) in base al radio button selezionato tra
     * @c nomeRadioButton, @c codiceRadioButton e @c capienzaRadioButton.
     *
     * @param[in] event Evento generato dall'attivazione della ricerca.
     *
     * @pre I controlli @c tileAule, @c searchbar, @c nomeRadioButton,
     *      @c codiceRadioButton e @c capienzaRadioButton sono inizializzati.
     *
     * @post @c tileAule viene svuotato e, se uno dei radio button
     *       (@c nomeRadioButton, @c codiceRadioButton o @c capienzaRadioButton)
     *       è selezionato, viene popolato con le schede restituite dal metodo di
     *       ricerca corrispondente.
     *
     * @see ricercaPerNome(String)
     * @see ricercaPerCodice(String)
     * @see ricercaPerCapienza(String)
     * @see Aula
     */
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

    /**
     * @brief Filtra le aule in base a @p nome e aggiorna le schede in @c tileAule.
     *
     * @details Svuota @c tileAule, recupera da @c gestoreApplicazione le aule
     * corrispondenti a @p nome e aggiunge ciascuna scheda tramite
     * @ref aggiungiCard(Object).
     *
     * @param[in] nome Criterio di ricerca sul nome dell'aula.
     *
     * @pre Il contenitore @c tileAule è inizializzato.
     *
     * @post @c tileAule contiene le schede delle aule corrispondenti a @p nome.
     *
     * @see cercaAula(ActionEvent)
     * @see aggiungiCard(Object)
     * @see Aula
     */
    private void ricercaPerNome(String nome){
        tileAule.getChildren().clear();
        for(Aula a : gestoreApplicazione.getGestoreAule().getAuleConNome(nome)){
            aggiungiCard(a);
        }
    }
    
    /**
     * @brief Filtra l'aula in base a @p codice e aggiorna le schede in @c tileAule.
     *
     * @details Svuota @c tileAule, recupera da @c gestoreApplicazione l'aula
     * associata a @p codice e tenta di aggiungerne la scheda tramite
     * @ref aggiungiCard(Object).
     *
     * @param[in] codice Codice univoco dell'aula da cercare.
     *
     * @pre Il contenitore @c tileAule è inizializzato.
     *
     * @post @c tileAule contiene la scheda dell'aula corrispondente a @p codice,
     *       se presente.
     *
     * @see ricercaPerNome(String)
     * @see cercaAula(ActionEvent)
     * @see aggiungiCard(Object)
     * @see Aula
     */
    private void ricercaPerCodice(String codice){
        tileAule.getChildren().clear();
                aggiungiCard(gestoreApplicazione.getGestoreAule().getAulaConCodice(codice));
    }
    
    /**
     * @brief Filtra le aule in base alla capienza minima indicata in @p capienza.
     *
     * @details Svuota @c tileAule, converte @p capienza in intero, recupera da
     * @c gestoreApplicazione le aule con capienza almeno pari al valore
     * indicato e aggiunge ciascuna scheda tramite @ref aggiungiCard(Object).
     *
     * @param[in] capienza Valore numerico testuale della capienza minima richiesta.
     *
     * @pre Il contenitore @c tileAule è inizializzato e @p capienza rappresenta
     *      un numero intero valido.
     *
     * @post @c tileAule contiene le schede delle aule che soddisfano la
     *       capienza minima indicata.
     *
     * @see cercaAula(ActionEvent)
     * @see ricercaPerNome(String)
     * @see ricercaPerCodice(String)
     * @see aggiungiCard(Object)
     * @see Aula
     */
    private void ricercaPerCapienza(String capienza){
        tileAule.getChildren().clear();
        String testo = capienza.trim();

        if (testo.isEmpty()) {
            aggiornaCards();
            return;
        }

        try {
            int minCapienza = Integer.parseInt(testo);
            for (Aula a : gestoreApplicazione.getGestoreAule().getAuleConCapienzaMinima(minCapienza)) {
                aggiungiCard(a);
            }
        } catch (NumberFormatException e) {
            
        }
    }
    
    /**
     * @brief Filtra le aule appartenenti a @p edificio e aggiorna @c tileAule.
     *
     * @details Svuota @c tileAule, recupera da @c gestoreApplicazione le aule
     * associate a @p edificio e aggiunge ciascuna scheda tramite
     * @ref aggiungiCard(Object).
     *
     * @param[in] edificio Nome dell'edificio di cui mostrare le aule.
     *
     * @pre Il contenitore @c tileAule è inizializzato.
     *
     * @post @c tileAule contiene le schede delle aule appartenenti a @p edificio.
     *
     * @see ricercaPerPiano(String, int)
     * @see gestisciSelezioneAlbero(MouseEvent)
     * @see aggiungiCard(Object)
     * @see Aula
     */
    private void ricercaPerEdificio(String edificio){
        tileAule.getChildren().clear();
        for(Aula a : gestoreApplicazione.getGestoreAule().getAuleIn(edificio)){
                aggiungiCard(a);
        }
    }
    
    /**
     * @brief Filtra le aule in base a edificio e numero di piano e aggiorna le schede.
     *
     * @details Svuota @c tileAule, recupera da @c gestoreApplicazione le aule
     * appartenenti a @p edificio e al @p piano indicato e aggiunge ciascuna
     * aula a @c tileAule tramite @ref aggiungiCard(Object).
     *
     * @param[in] edificio Nome dell'edificio di riferimento.
     * @param[in] piano Numero del piano all'interno di @p edificio.
     *
     * @pre Il contenitore @c tileAule è inizializzato (non @c null).
     *
     * @post @c tileAule contiene le schede delle aule presenti in @p edificio
     *       al @p piano specificato.
     *
     * @see ricercaPerEdificio(String)
     * @see aggiungiCard(Object)
     * @see Aula
     */
    private void ricercaPerPiano(String edificio, int piano){
        tileAule.getChildren().clear(); 
        for(Aula a : gestoreApplicazione.getGestoreAule().getAuleIn(edificio, piano)){
            aggiungiCard(a);
        }
    }

    /**
     * @brief Gestisce la selezione di un nodo in @c treeEdifici e aggiorna il filtro delle aule.
     *
     * @details Recupera l'elemento selezionato in @c treeEdifici; se coincide con
     * @c ultimoSelezionato, deseleziona l'albero, azzera @c ultimoSelezionato,
     * nasconde @c edificioTitoloLabel e @c pianoTitoloLabel e ripristina tutte le
     * schede tramite @ref aggiornaCards(). Se invece viene selezionato un nuovo
     * nodo @c Edificio o @c Piano, aggiorna le etichette titolo e filtra le
     * schede tramite @ref ricercaPerEdificio(String) o
     * @ref ricercaPerPiano(String, int).
     *
     * @param[in] event Evento del mouse generato sull'albero degli edifici.
     *
     * @pre I controlli @c treeEdifici, @c edificioTitoloLabel,
     *      @c pianoTitoloLabel e @c tileAule sono inizializzati (non @c null).
     *
     * @post @c ultimoSelezionato e la visibilità/testo di @c edificioTitoloLabel
     *       e @c pianoTitoloLabel riflettono la selezione corrente, e @c tileAule
     *       mostra le schede coerenti con il filtro o l'elenco completo.
     *
     * @see ricercaPerEdificio(String)
     * @see ricercaPerPiano(String, int)
     * @see aggiornaCards()
     * @see Edificio
     * @see Piano
     */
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
    
    /**
     * @brief Imposta la modalità di selezione delle schede aula.
     *
     * @details Aggiorna l'attributo @c modalitaSelezione per determinare se le
     * schede caricate devono abilitare la selezione di un'aula.
     *
     * @param[in] modalitaSelezione @c true per attivare la modalità di selezione,
     *                              @c false per disattivarla.
     *
     * @post @c modalitaSelezione assume il valore del parametro passato.
     *
     * @see aggiungiCard(Object)
     * @see getAulaSelezionata()
     * @see setAulaSelezionata(Aula)
     */
    public void setModalitaSelezione(boolean modalitaSelezione){
        this.modalitaSelezione=modalitaSelezione;
    }

    /**
     * @brief Restituisce l'aula attualmente selezionata.
     *
     * @details Fornisce l'istanza di @c Aula salvata in @c aulaSelezionata.
     *
     * @return L'istanza di @c Aula selezionata, oppure @c null se nessuna aula
     *         è selezionata.
     *
     * @post Lo stato interno del controller non viene modificato.
     *
     * @see setAulaSelezionata(Aula)
     * @see setModalitaSelezione(boolean)
     * @see Aula
     */
    public Aula getAulaSelezionata(){
        return aulaSelezionata;
    }

    /**
     * @brief Imposta l'aula attualmente selezionata.
     *
     * @details Aggiorna il riferimento @c aulaSelezionata con l'istanza di
     * @c Aula fornita.
     *
     * @param[in] a Istanza di @c Aula da impostare come selezionata, oppure
     *            @c null per azzerare la selezione.
     *
     * @post @c aulaSelezionata referenzia il parametro @p a.
     *
     * @see getAulaSelezionata()
     * @see setModalitaSelezione(boolean)
     * @see Aula
     */
    public void setAulaSelezionata(Aula a){
        this.aulaSelezionata=a;
    }

    
    /**
    * @brief Gestisce la pressione del pulsante per aggiornare la lista delle aule.
    *
    * @param event evento generato dalla pressione del pulsante.
    *
    * @pre Il controller della toolbar deve essere inizializzato.
    * @post Viene richiamato il metodo {@code apriAule} per visualizzare la schermata delle aule.
    */
    @FXML
    private void aggiornaListaButtonPressed(ActionEvent event) {
        toolBarController.apriAule(event);
    }
}