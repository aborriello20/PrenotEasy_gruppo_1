/**
 * @file AuleController.java
 * @brief Questo file definisce il controller JavaFX per la gestione delle aule.
 *
 * @details La classe @c AuleController coordina la vista @c Aule.fxml,
 * gestendo l'albero di edifici e piani, le schede delle aule, i filtri di
 * ricerca, la selezione di un'aula e il pannello laterale di aggiunta o modifica.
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
     * e il pannello laterale, rende visibile @c codiceUnivocoBox e imposta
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
     * @post @c codiceUnivocoBox risulta visibile.
     * @post La modalità di modifica è disattivata (@c modalitaModifica = @c false).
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
    
    /**
     * @brief Imposta il riferimento al controller della barra di navigazione.
     *
     * @details Associa al controller un'istanza di @c ToolBarController,
     * consentendo alla schermata attuale di delegare la navigazione verso le
     * altre viste applicative.
     *
     * @param[in] toolBarController Istanza del controller della barra di navigazione da associare.
     *
     * @post Il riferimento @p toolBarController viene assegnato all'attributo
     *       @c toolBarController della classe.
     *
     * @see ToolBarController
     */
    @Override
    public void setToolBarController(ToolBarController toolBarController){
        this.toolBarController=toolBarController;
    }
    
    /**
     * @brief Imposta il gestore dell'applicazione per l'accesso ai dati e ai servizi.
     *
     * @details Assegna il riferimento a @c GestoreApplicazione e invoca
     * @ref aggiornaCards() per popolare le schede delle aule e l'albero degli
     * edifici con i dati aggiornati.
     *
     * @param[in] gestoreApplicazione Istanza di @c GestoreApplicazione da associare.
     *
     * @pre Il parametro @p gestoreApplicazione deve essere inizializzato (non @c null)
     *      prima dell'aggiornamento delle schede.
     *
     * @post Il riferimento al gestore dell'applicazione è impostato sull'istanza e
     *       le schede e l'albero risultano aggiornati.
     *
     * @see GestoreApplicazione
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
     * @brief Aggiorna le schede visualizzate nella vista corrente e l'albero degli edifici.
     *
     * @details Svuota il contenitore @c tileAule, ricrea una scheda per ciascuna
     * aula presente in @c gestoreApplicazione tramite @ref aggiungiCard(Object)
     * e aggiorna la struttura ad albero richiamando @ref aggiornaAlbero().
     *
     * @pre @c gestoreApplicazione e il relativo gestore delle aule devono essere
     *      inizializzati (non @c null), così come @c tileAule.
     *
     * @post Le schede presenti nella vista riflettono i dati aggiornati del
     *       gestore dell'applicazione e l'albero degli edifici e dei piani
     *       risulta sincronizzato.
     *
     * @see aggiungiCard(Object)
     * @see aggiornaAlbero()
     * @see GestoreApplicazione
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
     * @brief Crea e aggiunge alla vista la scheda relativa all'oggetto indicato.
     *
     * @details Verifica che @p obj sia un'istanza di @c Aula, carica il layout
     * @c AuleCard.fxml tramite @c FXMLLoader, imposta controller e modello
     * (@c AuleCardController e @c Aula), applica la modalità di selezione tramite
     * @ref AuleCardController::setSelectionMode() se attiva e aggiunge il nodo
     * caricato a @c tileAule.
     *
     * @param[in] obj Oggetto da cui ricavare i dati per costruire la scheda.
     *
     * @pre @c tileAule deve essere inizializzato (non @c null) e il file FXML
     *      @c AuleCard.fxml deve essere disponibile sul classpath.
     *
     * @post Se @p obj è del tipo atteso (@c Aula) e il caricamento FXML va a buon
     *       fine, la relativa scheda viene aggiunta al contenitore della vista e
     *       @c auleCardController referenzia il controller dell'ultima card caricata.
     *
     * @see AuleCardController
     * @see AuleCardController::setSelectionMode()
     * @see Aula
     * @see aggiornaCards()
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
     * @brief Predispone il pannello laterale per l'inserimento di un nuovo elemento.
     *
     * @details Azzera @c aula, svuota i campi di testo (@c textInputCodice,
     * @c textInputNome, @c textInputEdificio, @c textInputPiano,
     * @c textInputCapienza), imposta @c modalitaModifica a @c false, aggiorna
     * stile e testo di @c confermaButton e rende visibili @c pannelloLaterale,
     * @c separatoreLaterale e @c codiceUnivocoBox.
     *
     * @pre I controlli @c confermaButton, i campi @c textInputCodice,
     *      @c textInputNome, @c textInputEdificio, @c textInputPiano,
     *      @c textInputCapienza, @c pannelloLaterale, @c separatoreLaterale,
     *      @c titoloPannelloLaterale, @c codiceUnivocoBox ed @c errorLabel
     *      sono inizializzati.
     *
     * @post La modalità di modifica è disattivata (@c modalitaModifica = @c false),
     *       i campi del pannello sono pronti per l'inserimento e il pannello
     *       laterale è visibile.
     *
     * @see confermaButtonPressed(ActionEvent)
     * @see mostraModifica(Object)
     * @see Aula
     */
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

    /**
     * @brief Predispone il pannello laterale per la modifica di un elemento esistente.
     *
     * @details Se @p obj è un'istanza di @c Aula, assegna il riferimento a
     * @c aula, imposta @c modalitaModifica a @c true, aggiorna stile e testo di
     * @c confermaButton e @c titoloPannelloLaterale, popola @c textInputNome,
     * @c textInputEdificio, @c textInputPiano e @c textInputCapienza con i dati
     * dell'aula, nasconde @c codiceUnivocoBox ed @c errorLabel e rende visibili
     * @c pannelloLaterale e @c separatoreLaterale.
     *
     * @param[in] obj Oggetto da modificare, se compatibile con il tipo @c Aula
     *                gestito dal controller.
     *
     * @pre I controlli @c confermaButton, @c titoloPannelloLaterale, i campi
     *      @c textInputNome, @c textInputEdificio, @c textInputPiano,
     *      @c textInputCapienza, @c codiceUnivocoBox, @c errorLabel,
     *      @c pannelloLaterale e @c separatoreLaterale sono inizializzati.
     *
     * @post Se @p obj è valido per il controller (@c Aula), la modalità di
     *       modifica è attivata, i campi sono popolati con i dati dell'elemento e
     *       il pannello laterale è visibile.
     *
     * @see confermaButtonPressed(ActionEvent)
     * @see mostraAggiunta()
     * @see Aula
     */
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
    }
    
    /**
     * @brief Rimuove l'elemento associato all'oggetto indicato e aggiorna la vista.
     *
     * @details Se @p obj è un'istanza di @c Aula, rimuove le prenotazioni
     * associate e l'aula tramite @c gestoreApplicazione, azzera la selezione in
     * @c treeEdifici e @c ultimoSelezionato, nasconde @c edificioTitoloLabel e
     * @c pianoTitoloLabel, svuota @c tileAule e richiama @ref aggiornaCards().
     *
     * @param[in] obj Oggetto da rimuovere, se compatibile con il tipo @c Aula
     *                gestito dal controller.
     *
     * @pre I controlli @c treeEdifici, @c edificioTitoloLabel,
     *      @c pianoTitoloLabel e @c tileAule sono inizializzati.
     *
     * @post Se @p obj è valido per il controller (@c Aula), l'elemento e le
     *       relative prenotazioni vengono rimossi e la vista risulta aggiornata.
     *
     * @see aggiornaCards()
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
        for(Aula a : gestoreApplicazione.getGestoreAule().getAuleConCapienzaMinima(Integer.parseInt(capienza))){
                aggiungiCard(a);   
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
}