/**
 * @file DocentiController.java
 * @brief Questo file definisce il controller JavaFX per la gestione dei docenti.
 *
 * @details La classe @c DocentiController coordina la vista @c Docenti.fxml,
 * gestendo le schede dei docenti, i filtri di ricerca per nome, cognome ed
 * email, la selezione di un docente e il pannello laterale di aggiunta o modifica.
 */
package it.unisa.diem.se.prenoteasygruppo1.controller.docenti;

import it.unisa.diem.se.prenoteasygruppo1.model.docenti.Docente;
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
import javafx.scene.layout.HBox;
import javafx.scene.layout.TilePane;
import javafx.scene.layout.VBox;
import it.unisa.diem.se.prenoteasygruppo1.controller.common.GestoreApplicazione;
import it.unisa.diem.se.prenoteasygruppo1.controller.common.IntControllerPrincipale;
import it.unisa.diem.se.prenoteasygruppo1.controller.common.ToolBarController;
import javafx.scene.shape.SVGPath;

/**
 * @class DocentiController
 * @brief Controller JavaFX principale per la vista di gestione dei docenti.
 *
 * @details Implementa @c Initializable e @c IntControllerPrincipale per gestire
 * l'elenco e le schede dei docenti, la ricerca per nome, cognome o indirizzo
 * email, l'apertura del pannello laterale di aggiunta o modifica, l'eliminazione
 * e la modalità di selezione.
 *
 * @invariant @c gestoreApplicazione è inizializzato e non @c null per le
 *            operazioni che accedono ai dati applicativi.
 *
 * @see IntControllerPrincipale
 * @see DocentiCardController
 * @see GestoreApplicazione
 * @see ToolBarController
 * @see Docente
 */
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
     * @details Il metodo viene invocato automaticamente da JavaFX dopo il
     * caricamento del file FXML associato al controller. Seleziona il filtro di
     * ricerca per nome, nasconde @c errorLabel, associa le proprietà @c managed
     * alle rispettive proprietà @c visible di @c errorLabel,
     * @c pannelloLaterale, @c separatoreLaterale e @c campoEmail, rende non
     * visibili @c pannelloLaterale e @c separatoreLaterale e imposta
     * @c modalitaModifica a @c false.
     *
     * @param[in] url URL utilizzato per la risoluzione dei percorsi relativi
     *                alla classe radice, oppure @c null se non specificato.
     * @param[in] rb Risorse utilizzate per localizzare l'oggetto radice,
     *               oppure @c null se non specificate.
     *
     * @post @c nomeRadioButton risulta selezionato.
     * @post @c errorLabel, @c pannelloLaterale e @c separatoreLaterale risultano invisibili.
     * @post La modalità di modifica viene impostata a @c false.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        aggiungiButton.setVisible(true);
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
     *
     * @details Invoca inoltre @ref aggiornaCards() per popolare immediatamente le
     * schede dei docenti nella vista con i dati correnti.
     *
     * @pre @p gestoreApplicazione deve essere inizializzato (non @c null).
     *
     * @post Le schede dei docenti risultano popolate.
     *
     * @see aggiornaCards()
     */
    @Override
    public void setGestoreApplicazione(GestoreApplicazione gestoreApplicazione){
        this.gestoreApplicazione=gestoreApplicazione;
        aggiornaCards();
    }
    
    /**
     * @brief Restituisce l'ultimo controller di card docente caricato.
     *
     * @details Consente di accedere all'ultima istanza di @c DocentiCardController
     * associata a una scheda docente caricata tramite @ref aggiungiCard(Object).
     *
     * @return L'istanza di @c DocentiCardController più recente, oppure @c null
     *         se non è stata ancora caricata alcuna card.
     *
     * @post Lo stato interno del controller non viene modificato.
     *
     * @see DocentiCardController
     * @see aggiungiCard(Object)
     */
    public DocentiCardController getCardController(){
        return docentiCardController;
    }
    
    /**
     * @copydoc IntControllerPrincipale::aggiornaCards()
     *
     * @details Svuota @c tileDocenti e ricrea una card per ciascun @c Docente
     * presente in @c gestoreApplicazione tramite @ref aggiungiCard(Object).
     *
     * @pre @c gestoreApplicazione, il relativo gestore dei docenti e
     *      @c tileDocenti devono essere inizializzati (non @c null).
     *
     * @post @c tileDocenti contiene le schede aggiornate di tutti i docenti.
     */
    @Override
    public void aggiornaCards(){
        tileDocenti.getChildren().clear();
        for(Docente d : gestoreApplicazione.getGestoreDocenti().getDocenti()){
            aggiungiCard(d);
        }
    }
    
    /**
     * @copydoc IntControllerPrincipale::aggiungiCard(Object)
     *
     * @details Carica il layout @c DocentiCard.fxml tramite @c FXMLLoader per
     * un'istanza di @c Docente, configura @c DocentiCardController, abilita la
     * modalità di selezione tramite @ref DocentiCardController::setSelectionMode()
     * se @c modalitaSelezione è @c true e aggiunge il nodo a @c tileDocenti.
     *
     * @pre @c tileDocenti deve essere inizializzato (non @c null) e la risorsa
     *      @c DocentiCard.fxml deve essere presente nel classpath.
     *
     * @post @c docentiCardController referenzia il controller dell'ultima card caricata.
     *
     * @see DocentiCardController
     * @see DocentiCardController::setSelectionMode()
     * @see Docente
     */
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
     * @details Delega l'apertura della vista delle prenotazioni chiamando
     * @ref ToolBarController::apriPrenotazioni(ActionEvent) se
     * @c toolBarController non è @c null.
     *
     * @param[in] event Evento generato dall'attivazione del pulsante delle prenotazioni.
     *
     * @post Se @c toolBarController non è @c null, viene invocato
     *       @ref ToolBarController::apriPrenotazioni(ActionEvent).
     * @post Se @c toolBarController è @c null, non viene eseguita nessuna operazione.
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
      * @brief Richiede l'apertura della schermata delle prenotazioni filtrata sul docente.
      *
      * @details Se @c toolBarController non è @c null, delega l'apertura della
      * vista delle prenotazioni per il docente specificato invocando
      * @ref ToolBarController::apriPrenotazioniDocente(Docente).
      *
      * @param[in] docente Istanza di @c Docente per cui filtrare le prenotazioni.
      *
      * @post Se @c toolBarController non è @c null, viene invocato
      *       @ref ToolBarController::apriPrenotazioniDocente(Docente).
      * @post Se @c toolBarController è @c null, non viene eseguita alcuna operazione.
      *
      * @see ToolBarController::apriPrenotazioniDocente(Docente)
      * @see setToolBarController(ToolBarController)
      * @see Docente
      */
     public void apriPrenotazioniDocente(Docente docente){
         if(toolBarController!=null){
             toolBarController.apriPrenotazioniDocente(docente);
         }
     }
    
    /**
     * @brief Gestisce la pressione del pulsante per l'aggiunta di un nuovo docente.
     *
     * @details Richiama @ref mostraAggiunta() per predisporre e visualizzare il
     * pannello laterale in modalità di inserimento di un nuovo docente.
     *
     * @param[in] event Evento generato dall'attivazione del pulsante di aggiunta.
     *
     * @post Viene richiesta la visualizzazione del pannello laterale nella
     *       modalità di aggiunta di un nuovo docente.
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
     * @details Azzera @c docente, imposta lo stile verde su
     * @c aggiungiModificaDocenteIcon, @c boxIconaAggiuntaModifica e
     * @c confermaButton, imposta il titolo su @c "Aggiungi docente" e il
     * pulsante su @c "Aggiungi", rende visibili @c separatoreLaterale e
     * @c campoEmail e nasconde @c errorLabel.
     *
     * @pre I controlli FXML del pannello laterale (@c aggiungiModificaDocenteIcon,
     *      @c boxIconaAggiuntaModifica, @c confermaButton, i campi di input,
     *      @c titoloPannelloLaterale, @c campoEmail, @c errorLabel,
     *      @c pannelloLaterale e @c separatoreLaterale) devono essere
     *      inizializzati (non @c null).
     *
     * @post @c docente è @c null, @c campoEmail è visibile ed @c errorLabel è nascosta.
     *
     * @see confermaButtonPressed(ActionEvent)
     * @see Docente
     */
    @Override
    public void mostraAggiunta() {
        docente=null;
        
        aggiungiButton.setVisible(false);
        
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
     *
     * @details Salva l'istanza @c Docente in @c docente, imposta lo stile giallo
     * su @c aggiungiModificaDocenteIcon, @c boxIconaAggiuntaModifica e
     * @c confermaButton, imposta il titolo su @c "Modifica docente" e il
     * pulsante su @c "Salva", nasconde @c campoEmail ed @c errorLabel e rende
     * visibile @c separatoreLaterale.
     *
     * @pre I controlli FXML del pannello laterale (@c aggiungiModificaDocenteIcon,
     *      @c boxIconaAggiuntaModifica, @c confermaButton, i campi di input,
     *      @c titoloPannelloLaterale, @c campoEmail, @c errorLabel,
     *      @c pannelloLaterale e @c separatoreLaterale) devono essere
     *      inizializzati (non @c null).
     *
     * @post Se @p obj è un'istanza di @c Docente, @c docente referenzia il
     *       docente da modificare e @c campoEmail ed @c errorLabel risultano nascosti.
     *
     * @see confermaButtonPressed(ActionEvent)
     * @see Docente
     */
    @Override
    public void mostraModifica(Object obj) {
        if(!(obj instanceof Docente)) return;
        Docente daModificare = (Docente) obj;
        
        aggiungiButton.setVisible(false);
        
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
     * @details Il metodo gestisce la pressione del pulsante di annullamento,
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
     * @see mostraAggiunta()
     * @see mostraModifica(Object)
     */
    @FXML
    private void annullaButtonPressed(ActionEvent event) {
        pannelloLaterale.setVisible(false);
        separatoreLaterale.setVisible(false);
        aggiungiButton.setVisible(true);
    }

    /** 
     * @brief Gestisce la conferma dell'inserimento o della modifica di un docente.
     *
     * @details Valida i campi @c textInputNome, @c textInputCognome e (in
     * modalità inserimento) @c textInputEmail. Se uno o più campi risultano
     * vuoti, rende visibile @c errorLabel e interrompe l'operazione; altrimenti
     * esegue la modifica o l'aggiunta tramite @c gestoreApplicazione, aggiorna
     * le schede dei docenti tramite @ref aggiornaCards() e chiude il pannello
     * laterale e il relativo separatore.
     *
     * @param[in] event Evento generato dall'attivazione del tasto di conferma sul pannello laterale.
     *
     * @pre I controlli del pannello laterale, @c gestoreApplicazione e
     *      @c tileDocenti devono essere inizializzati (non @c null).
     *
     * @post Se i campi non sono validi, @c errorLabel è visibile e il pannello
     *       laterale resta aperto.
     * @post Se i campi sono validi, il docente viene aggiunto o modificato,
     *       le schede vengono aggiornate e @c pannelloLaterale e
     *       @c separatoreLaterale vengono nascosti.
     *
     * @see mostraAggiunta()
     * @see mostraModifica(Object)
     * @see aggiornaCards()
     */
    @FXML
    private void confermaButtonPressed(ActionEvent event) {
        String nome = textInputNome.getText();
        String cognome = textInputCognome.getText();
        String email = textInputEmail.getText();

        String errorMessage = "";
        if (nome.isEmpty()){
            errorMessage += " nome;";
        }

        if (cognome.isEmpty()){
            errorMessage += " cognome;";
        }

        if (!modalitaModifica && email.isEmpty()){
            errorMessage += " email;";
        }

        if (!errorMessage.equals("")){
            errorLabel.setVisible(true);
            errorLabel.setText("campi vuoti:" + errorMessage);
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
            errorLabel.setText("email già esistente.");
            errorLabel.setVisible(true);
            
            return;
        }
        
        aggiornaCards();
        pannelloLaterale.setVisible(false);
        separatoreLaterale.setVisible(false);
        aggiungiButton.setVisible(true);
    }
    
    /**
     * @copydoc IntControllerPrincipale::rimuovi(Object)
     *
     * @details Rimuove inoltre tutte le prenotazioni associate al @c Docente
     * tramite @c gestoreApplicazione prima di eliminare il docente stesso.
     *
     * @pre @c gestoreApplicazione e i relativi gestori di docenti e prenotazioni
     *      devono essere inizializzati (non @c null).
     *
     * @post Se @p obj è un'istanza di @c Docente, le prenotazioni associate al
     *       docente risultano rimosse.
     *
     * @see Docente
     */
    @Override
    public void rimuovi(Object obj){
        if(!(obj instanceof Docente)) return;
        Docente d = (Docente) obj;
        gestoreApplicazione.getGestorePrenotazioni().removePrenotazioni(d);
        gestoreApplicazione.getGestoreDocenti().removeDocente(d); 
        aggiornaCards();     
    }
    
    
    /*RICERCA*/
    
    /**
     * @brief Avvia la ricerca dei docenti in base al criterio selezionato e a @c searchbar.
     *
     * @details Svuota @c tileDocenti e delega il filtro a
     * @ref ricercaPerNome(String), @ref ricercaPerCognome(String) oppure
     * @ref ricercaPerEmail(String) in base al radio button selezionato tra
     * @c nomeRadioButton, @c cognomeRadioButton ed @c emailRadioButton.
     *
     * @param[in] event Evento generato dall'attivazione della ricerca.
     *
     * @pre I controlli @c tileDocenti, @c searchbar, @c nomeRadioButton,
     *      @c cognomeRadioButton ed @c emailRadioButton devono essere
     *      inizializzati (non @c null).
     *
     * @post @c tileDocenti viene svuotato e, se uno dei radio button di filtro è
     *       selezionato, viene popolato con le schede corrispondenti al criterio.
     *
     * @see ricercaPerNome(String)
     * @see ricercaPerCognome(String)
     * @see ricercaPerEmail(String)
     * @see Docente
     */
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
    
    /**
     * @brief Filtra i docenti in base a @p nome e aggiorna le schede in @c tileDocenti.
     *
     * @details Svuota @c tileDocenti, recupera da @c gestoreApplicazione i
     * docenti corrispondenti a @p nome e aggiunge ciascuna scheda tramite
     * @ref aggiungiCard(Object).
     *
     * @param[in] nome Criterio di ricerca sul nome del docente.
     *
     * @pre Il contenitore @c tileDocenti e @c gestoreApplicazione devono essere
     *      inizializzati (non @c null).
     *
     * @post @c tileDocenti contiene le schede dei docenti corrispondenti a @p nome.
     *
     * @see cercaDocente(ActionEvent)
     * @see aggiungiCard(Object)
     * @see Docente
     */
    private void ricercaPerNome(String nome){
        tileDocenti.getChildren().clear();
        
        for(Docente d : gestoreApplicazione.getGestoreDocenti().getDocentiConNome(nome)){
                aggiungiCard(d);
        }
    }
    
    /**
     * @brief Filtra i docenti in base a @p cognome e aggiorna le schede in @c tileDocenti.
     *
     * @details Svuota @c tileDocenti, recupera da @c gestoreApplicazione i
     * docenti corrispondenti a @p cognome e aggiunge ciascuna scheda tramite
     * @ref aggiungiCard(Object).
     *
     * @param[in] cognome Criterio di ricerca sul cognome del docente.
     *
     * @pre Il contenitore @c tileDocenti e @c gestoreApplicazione devono essere
     *      inizializzati (non @c null).
     *
     * @post @c tileDocenti contiene le schede dei docenti corrispondenti a @p cognome.
     *
     * @see cercaDocente(ActionEvent)
     * @see aggiungiCard(Object)
     * @see Docente
     */
    private void ricercaPerCognome(String cognome){
        tileDocenti.getChildren().clear();
        
        for(Docente d : gestoreApplicazione.getGestoreDocenti().getDocentiConCognome(cognome)){
 
                aggiungiCard(d);
        }
    }
   
    /**
     * @brief Filtra il docente in base a @p email e aggiorna le schede in @c tileDocenti.
     *
     * @details Svuota @c tileDocenti, recupera da @c gestoreApplicazione il
     * docente associato a @p email e tenta di aggiungerne la scheda tramite
     * @ref aggiungiCard(Object).
     *
     * @param[in] email Indirizzo email del docente da cercare.
     *
     * @pre Il contenitore @c tileDocenti e @c gestoreApplicazione devono essere
     *      inizializzati (non @c null).
     *
     * @post @c tileDocenti contiene la scheda del docente corrispondente a
     *       @p email, se presente.
     *
     * @see cercaDocente(ActionEvent)
     * @see aggiungiCard(Object)
     * @see Docente
     */
     private void ricercaPerEmail(String email){
        tileDocenti.getChildren().clear();
                aggiungiCard(gestoreApplicazione.getGestoreDocenti().getDocentiConEmail(email));
    }
     
    /**
     * @brief Imposta la modalità di selezione delle schede docente.
     *
     * @details Aggiorna l'attributo @c modalitaSelezione per determinare se le
     * schede caricate devono abilitare la selezione di un docente.
     *
     * @param[in] modalitaSelezione @c true per attivare la modalità di selezione,
     *                              @c false per disattivarla.
     *
     * @post @c modalitaSelezione assume il valore del parametro passato.
     *
     * @see aggiungiCard(Object)
     * @see getDocenteSelezionato()
     * @see setDocenteSelezionato(Docente)
     */
    public void setModalitaSelezione(boolean modalitaSelezione){
        this.modalitaSelezione=modalitaSelezione;
    }
     
    /**
     * @brief Restituisce il docente attualmente selezionato.
     *
     * @details Fornisce l'istanza di @c Docente salvata in @c docenteSelezionato.
     *
     * @return L'istanza di @c Docente selezionata, oppure @c null se nessun
     *         docente è selezionato.
     *
     * @post Lo stato interno del controller non viene modificato.
     *
     * @see setDocenteSelezionato(Docente)
     * @see setModalitaSelezione(boolean)
     * @see Docente
     */
    public Docente getDocenteSelezionato(){
        return docenteSelezionato;
    } 
    
    /**
     * @brief Imposta il docente attualmente selezionato.
     *
     * @details Aggiorna il riferimento @c docenteSelezionato con l'istanza di
     * @c Docente fornita.
     *
     * @param[in] d Istanza di @c Docente da impostare come selezionata, oppure
     *              @c null per azzerare la selezione.
     *
     * @post @c docenteSelezionato referenzia il parametro @p d.
     *
     * @see getDocenteSelezionato()
     * @see setModalitaSelezione(boolean)
     * @see Docente
     */
    public void setDocenteSelezionato(Docente d){
        this.docenteSelezionato=d;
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
        toolBarController.apriDocenti(event);
    }
     
}
