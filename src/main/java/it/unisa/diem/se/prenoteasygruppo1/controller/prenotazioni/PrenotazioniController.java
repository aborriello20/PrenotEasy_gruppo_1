package it.unisa.diem.se.prenoteasygruppo1.controller.prenotazioni;

import it.unisa.diem.se.prenoteasygruppo1.controller.prenotazioni.PrenotazioniCardController;
import it.unisa.diem.se.prenoteasygruppo1.controller.docenti.DocentiCardController;
import it.unisa.diem.se.prenoteasygruppo1.model.aule.Aula;
import it.unisa.diem.se.prenoteasygruppo1.model.docenti.Docente;
import it.unisa.diem.se.prenoteasygruppo1.model.docenti.GestoreDocenti;
import it.unisa.diem.se.prenoteasygruppo1.model.docenti.IntGestoreDocenti;
import it.unisa.diem.se.prenoteasygruppo1.model.prenotazioni.Prenotazione;
import it.unisa.diem.se.prenoteasygruppo1.model.prenotazioni.TipoAttivita;
import java.io.IOException;
import java.net.URL;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.ResourceBundle;
import javafx.beans.binding.Bindings;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.MenuButton;
import javafx.scene.control.MenuItem;
import javafx.scene.control.RadioButton;
import javafx.scene.control.Spinner;
import javafx.scene.control.SpinnerValueFactory;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.HBox;
import javafx.scene.layout.TilePane;
import javafx.scene.layout.VBox;
import it.unisa.diem.se.prenoteasygruppo1.controller.common.GestoreApplicazione;
import it.unisa.diem.se.prenoteasygruppo1.controller.common.IntControllerPrincipale;
import it.unisa.diem.se.prenoteasygruppo1.controller.common.ToolBarController;


public class PrenotazioniController implements Initializable, IntControllerPrincipale {

    private boolean modalitaModifica;
    
    private GestoreApplicazione gestoreApplicazione;
    private ToolBarController toolBarController;
    private DocentiCardController docentiCardController;
    
    private TipoAttivita tipoAttivitaSelezionato = null;
    private Prenotazione prenotazione = null;
    private Aula aulaSelezionata=null;
    private Docente docenteSelezionato=null;
    
    
    
    @FXML
    private Button aggiungiButton;
    @FXML
    private VBox separatoreLaterale;
    @FXML
    private VBox pannelloLaterale;
    @FXML
    private Label titoloPannelloLaterale;
    @FXML
    private Button annullaButton;
    @FXML
    private Button confermaButton;    
    @FXML
    private RadioButton docenteRadioButton;
    @FXML
    private RadioButton aulaRadioButton;
    @FXML
    private RadioButton dataRadioButton;
    @FXML
    private HBox ricercaPerDataBox;
    @FXML
    private ToggleGroup ricercaRadio;
    @FXML
    private Button searchButton;
    @FXML
    private TextField searchbar;
    @FXML
    private TilePane tilePrenotazioni;
    @FXML
    private DatePicker inputFineRicorrenza;
    @FXML
    private Spinner<Integer> inputOraInizio;
    @FXML
    private Spinner<Integer> inputMinutoInizio;
    @FXML
    private Spinner<Integer> inputOraFine;
    @FXML
    private Spinner<Integer> inputMinutoFine;
    @FXML
    private Label errorLabel;
    @FXML
    private DatePicker inputRicercaData;
    @FXML
    private Spinner<Integer> inputRicercaOraInizio;
    @FXML
    private Spinner<Integer> inputRicercaMinutoInizio;
    @FXML
    private Spinner<Integer> inputRicercaOraFine;
    @FXML
    private Spinner<Integer> inputRicercaMinutoFine;
    @FXML
    private TextField textInputNome;
    @FXML
    private MenuButton menuInputAttivita;
    @FXML
    private DatePicker dateInputDataInizio;
    @FXML
    private Label aulaSelezionataLabel;
    @FXML
    private Label docenteSelezionatoLabel;
    @FXML
    private Button selezionaAulaButton;
    @FXML
    private Button ricorrenzaButton;
    @FXML
    private VBox boxInputFineRicorrenza;
    
    /*INIZIALIZZAZIONE E SET*/

   /**DA MODIFICARE: AGGIUNTO METODO INITSPINNERS PER INIZIALIZZARE GLI SPINNER PER SELEZIONE ORARIO
    * @brief Inizializza il controller della gestione delle prenotazioni.
    * 
    * Il metodo viene invocato automaticamente da JavaFX dopo il caricamente del file FXML associato al controller.
    * Associa le proprietà @c managed e @c visible della sezione di ricerca per data e la nasconde.
    * Associa le proprietà @c managed e @c visible del separatore verticale e lo nasconde. 
    * Associa le proprietà @c managed e @c visible del pannello laterale e lo nasconde. 
    * Associa le proprietà @c managed e @c visible della barra di ricerca e la rende visibile. 
    * Imposta la modalità di modifica a @c false.
    * Inizializza le card delle Prenotazioni per popolare l'elenco.
    * 
    * @param[in] url URL utilizzato per la risoluzione dei percorsi relativi 
    *   alla classe radice, oppure @c null se non specificato.
    * 
    * @param[in] rb Risorse utilizzate per localizzare l'oggetto radice,   
    *   oppure @c null se non specificato.
    * 
    * @post Il campo per la ricerca per data è invisibile.
    * @post Il separatore verticale e il pannello laterale sono invisibili.
    * @post La barra di ricerca è resa visibile.
    * @post La modalità di modfica è disattivata.
    * @post Le schede delle prenotazioni vengono inizializzate.
    * 
    * @see initErrorLabels()
    * @see initCards()
    */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        ricorrenzaButton.managedProperty().bind(ricorrenzaButton.visibleProperty());
        ricorrenzaButton.setVisible(true);
        
        boxInputFineRicorrenza.managedProperty().bind(boxInputFineRicorrenza.visibleProperty());
        boxInputFineRicorrenza.setVisible(false);
        
        docenteSelezionatoLabel.setText("Nessun Docente");
        aulaSelezionataLabel.setText("Nessuna Aula");
        
        ricercaPerDataBox.managedProperty().bind(ricercaPerDataBox.visibleProperty());
        ricercaPerDataBox.setVisible(false);
        
        separatoreLaterale.managedProperty().bind(separatoreLaterale.visibleProperty());
        separatoreLaterale.setVisible(false);
                
        pannelloLaterale.managedProperty().bind(pannelloLaterale.visibleProperty());
        pannelloLaterale.setVisible(false);
        
        searchbar.managedProperty().bind(searchbar.visibleProperty());
        searchbar.setVisible(true);
        
        modalitaModifica=false;
        
        initSpinners();
        initMenuAttivita();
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
    
    public GestoreApplicazione getGestoreApplicazione(){
        return gestoreApplicazione;
    }
    private void initSpinners(){
        //INPUT
        SpinnerValueFactory<Integer> valueFactoryOraInizio = new SpinnerValueFactory.IntegerSpinnerValueFactory(0,23,12,1);
        inputOraInizio.setValueFactory(valueFactoryOraInizio);
        
        SpinnerValueFactory<Integer> valueFactoryOraFine = new SpinnerValueFactory.IntegerSpinnerValueFactory(0,23,12,1);
        inputOraFine.setValueFactory(valueFactoryOraFine);
        
        SpinnerValueFactory<Integer> valueFactoryMinutiInizio = new SpinnerValueFactory.IntegerSpinnerValueFactory(0,45,0,15);
        inputMinutoInizio.setValueFactory(valueFactoryMinutiInizio);
        
        SpinnerValueFactory<Integer> valueFactoryMinutiFine = new SpinnerValueFactory.IntegerSpinnerValueFactory(0,45,0,15);
        inputMinutoFine.setValueFactory(valueFactoryMinutiFine);
        
        //RICERCA
        SpinnerValueFactory<Integer> valueFactoryRicercaOraInizio = new SpinnerValueFactory.IntegerSpinnerValueFactory(0,23,12,1);
        inputRicercaOraInizio.setValueFactory(valueFactoryRicercaOraInizio);
        
        SpinnerValueFactory<Integer> valueFactoryRicercaOraFine = new SpinnerValueFactory.IntegerSpinnerValueFactory(0,23,12,1);
        inputRicercaOraFine.setValueFactory(valueFactoryRicercaOraFine);
        
        SpinnerValueFactory<Integer> valueFactoryRicercaMinutiInizio = new SpinnerValueFactory.IntegerSpinnerValueFactory(0,45,0,15);
        inputRicercaMinutoInizio.setValueFactory(valueFactoryRicercaMinutiInizio);
        
        SpinnerValueFactory<Integer> valueFactoryRicercaMinutiFine = new SpinnerValueFactory.IntegerSpinnerValueFactory(0,45,0,15);
        inputRicercaMinutoFine.setValueFactory(valueFactoryRicercaMinutiFine);
    }
    
    private void initMenuAttivita() {
        menuInputAttivita.getItems().clear();               // toglie "Lezione" e "Action 2"
        for (TipoAttivita t : TipoAttivita.values()) {
            String etichetta = t.name().charAt(0) + t.name().substring(1).toLowerCase();
            MenuItem item = new MenuItem(etichetta);
            item.setOnAction(e -> {
            tipoAttivitaSelezionato = t;
            menuInputAttivita.setText(etichetta);
        });
        menuInputAttivita.getItems().add(item);
    }
}
    
    @Override
    public void aggiornaCards(){
        tilePrenotazioni.getChildren().clear();
        
        for(Prenotazione p : gestoreApplicazione.getGestorePrenotazioni().getPrenotazioni()){
            aggiungiCard(p);
        }
    }
        
    @Override
    public void aggiungiCard(Object obj){
            if(!(obj instanceof Prenotazione)) return;
            Prenotazione p = (Prenotazione) obj;

            try{
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/it/unisa/diem/se/prenoteasygruppo1/view/prenotazioni/PrenotazioniCard.fxml"));
                Parent card = loader.load();
                
                PrenotazioniCardController controller = loader.getController();
                
                controller.setController(this);
                controller.setCardPrenotazione(p);
                
                tilePrenotazioni.getChildren().add(card);
                
            }catch(IOException e){
                e.printStackTrace();
            }
        }
    
    
    
    
    /*NAVIGAZIONE*/
    
    
    /**
     * @brief Gestisce la pressione del pulsante per l'aggiunta di una prenotazione.
     * 
     * Il metodo richiama @ref mostraAggiuntaPrenotazioni(), che predisponde l'interfaccia 
     *  alla modalità di inserimento di una nuova prenotazione, mostrando il pannello laterale.
     * 
     * @param[in] event Evento generato dall'attivazione del pulsante di aggiunta.
     * 
     * @post Viene richiesta la visualizzazione del pannello laterale nella modalità di aggiunta.
     * 
     * @see mostraAggiuntaPrenotazioni()
     * 
     */
    @FXML
    private void aggiungiButtonPressed(ActionEvent event) {
        mostraAggiunta();
    }
    
    
    
    /** 
     * @brief Predispone il pannello laterale per l'inserimento di una prenotazione.
     * 
     * Il metodo attiva la modalità di aggiunta, impostando @c modalitaModifica a @c false.
     * Rende visibili il pannello laterale e il separatore verticale.
     * Aggiorna il titolo del pannello laterale e il testo del pulsante di conferma 
     * 
     * @post @c modalitaModifica impostato a @c false.
     * @post Il pannello laterale e il separatore verticale resi visibili.
     * @post Il titolo del pannello laterale impostato a @c "Aggiungi Prenotazione".
     * @post Il testo del pulsante di conferma impostato a @c "Aggiungi".
     * 
     * @see mostraModificaPrenotazioni()
     * @see confermaButtonPressed(ActionEvent)
     */
     @Override
     public void mostraAggiunta() {
        prenotazione = null;
         
        
        textInputNome.clear();
        docenteSelezionatoLabel.setText("Nessun Docente");
        docenteSelezionato=null;
        
        aulaSelezionataLabel.setText("Nessuna Aula");
        aulaSelezionata=null;
        
        dateInputDataInizio.setValue(null);
        
        modalitaModifica=false;
        pannelloLaterale.setVisible(true);
        separatoreLaterale.setVisible(true);
        
        boxInputFineRicorrenza.setVisible(false);
        ricorrenzaButton.setVisible(true);

        titoloPannelloLaterale.setText("Aggiungi Prenotazione");
        confermaButton.setText("Aggiungi");    
    }
    
     
         /** 
     * @brief Predispone il pannello laterale per la modifica di una prenotazione.
     * 
     * Il metodo attiva la modalità di modifica, impostando @c modalitaModifica a @c true.
     * Rende visibili il pannello laterale e il separatore verticale.
     * Aggiorna il titolo del pannello laterale e il testo del pulsante di conferma 
     * 
     * @post @c modalitaModifica impostato a @c true.
     * @post Il pannello laterale e il separatore verticale resi isibili.
     * @post Il titolo del pannello laterale impostato a @c "Modifica Prenotazione".
     * @post Il testo del pulsante di conferma impostato a @c "Salva".
     * 
     * @see mostraAggiuntaPrenotazioni()
     * @see confermaButtonPressed(ActionEvent)
     */
    @Override
    public void mostraModifica(Object obj) {
        if(!(obj instanceof Prenotazione)) return;
        
        Prenotazione daModificare = (Prenotazione) obj;
        this.prenotazione=daModificare;
        
        modalitaModifica=true;
        pannelloLaterale.setVisible(true);
        separatoreLaterale.setVisible(true);

        textInputNome.setText(prenotazione.getNomeAttivita());
        docenteSelezionato = prenotazione.getDocente();
        docenteSelezionatoLabel.setText(docenteSelezionato.getCognome() + " "+ docenteSelezionato.getNome());
        
        
        aulaSelezionata = prenotazione.getAula();
        aulaSelezionataLabel.setText(aulaSelezionata.getNome()+" - "+aulaSelezionata.getCodice());
        
        dateInputDataInizio.setValue(prenotazione.getData());
        
        
        
        
        boxInputFineRicorrenza.setVisible(false);
        ricorrenzaButton.setVisible(false);
        titoloPannelloLaterale.setText("Modifica Prenotazione");
        confermaButton.setText("Salva");   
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
     *  alla modifica della prenotazione.
     * 
     * @post Se @c modalitaModifica è @c false, viene selezionato il ramo destinato
     *  all'aggiunta di una nuova prenotazione.
     * 
     * @note Le operazioni effettive di aggiunta e modifica devono ancora essere implementate.
     * 
     * @see mostraAggiuntaPrenotazioni()
     * @see mostraModificaPrenotazioni()
     */
    @FXML
    private void confermaButtonPressed(ActionEvent event) {
        LocalDate fineRicorrenza=null;
        
        String nomeAttivita = textInputNome.getText().trim();
        TipoAttivita tipoAttivita=tipoAttivitaSelezionato;
        Docente d = docenteSelezionato;
        Aula a = aulaSelezionata;
        LocalDate giorno = dateInputDataInizio.getValue();
        fineRicorrenza = inputFineRicorrenza.getValue();
        
        LocalTime orarioInizio = LocalTime.of(inputOraInizio.getValue(),inputMinutoInizio.getValue());
        LocalTime orarioFine = LocalTime.of(inputOraFine.getValue(), inputMinutoFine.getValue());
        
        if(nomeAttivita.isEmpty() || tipoAttivita==null || d==null || a==null || (fineRicorrenza != null && fineRicorrenza.isBefore(giorno) ) || !orarioFine.isAfter(orarioInizio)){
            errorLabel.setText("Errore input");
            errorLabel.setVisible(true);
            return;
        }
        
        errorLabel.setVisible(false);
        
        boolean ok;
        if(modalitaModifica){
            ok = gestoreApplicazione.getGestorePrenotazioni().modificaPrenotazione(prenotazione, d, a, tipoAttivita, nomeAttivita, giorno, orarioInizio, orarioFine);
  
        }else{
            if(fineRicorrenza!=null){
                ok = gestoreApplicazione.getGestorePrenotazioni().addPrenotazione(new Prenotazione(d, a, tipoAttivita,nomeAttivita,giorno,orarioInizio,orarioFine),fineRicorrenza);
            } else{
                ok = gestoreApplicazione.getGestorePrenotazioni().addPrenotazione(new Prenotazione(d,a,tipoAttivita,nomeAttivita,giorno,orarioInizio,orarioFine));
            }
        }
        
        if(!ok){
            errorLabel.setText("Errore aggiunta/modifica");
            errorLabel.setVisible(true);
        }
        
        aggiornaCards();
    }
    
    
    
    /**
    * @brief Annulla l'operazione corrente nascondendo il pannello laterale.
    *
    * Il metodo gestisce la pressione del pulsante di annullamento,
    * nascondendo il pannello laterale e il relativo separatore,
    * ripristinando la visualizzazione principale della schermata
    * delle prenotazioni.
    *
    * @param[in] event Evento generato dall'attivazione del pulsante di annullamento.
    *
    * @post Il pannello laterale risulta nascosto.
    * @post Il separatore laterale risulta nascosto.
    * @post Il contenuto dei campi del pannello non viene modificato
    *       né cancellato dal metodo.
    *
    * @see mostraAggiuntaPrenotazioni()
    * @see mostraModificaPrenotazioni()
    */
    @FXML
    private void annullaButtonPressed(ActionEvent event) {
        separatoreLaterale.setVisible(false);
        pannelloLaterale.setVisible(false);
    }
    
    @Override
    public void rimuovi(Object obj){
        if(!(obj instanceof Prenotazione)) return;
        Prenotazione prenotazione = (Prenotazione) obj;
        gestoreApplicazione.getGestorePrenotazioni().removePrenotazione(prenotazione);     //booleano, sfrutta il tipo di ritorno
        aggiornaCards();     
    }
        
    /*RICERCA*/

    @FXML
    private void cercaPrenotazione(ActionEvent event) {
        tilePrenotazioni.getChildren().clear();
        
        if(docenteRadioButton.isSelected()){
            ricercaPerDocente(searchbar.getText());
            return;
        }
        
        if(aulaRadioButton.isSelected()){
            ricercaPerAula(searchbar.getText());
        }
    }
    
    public void ricercaPerDocente(String docente){
        tilePrenotazioni.getChildren().clear();
        IntGestoreDocenti gd = gestoreApplicazione.getGestoreDocenti();
                
        for(Prenotazione p : gestoreApplicazione.getGestorePrenotazioni().getPrenotazioni()){
            if(gd.getDocentiConNome(docente).contains(p.getDocente()) ||
                    gd.getDocentiConCognome(docente).contains(p.getDocente()) ||
                    gd.getDocentiConEmail(docente).equals(p.getDocente())){
                aggiungiCard(p);
            }
        }
    }
    
    public void ricercaPerAula(String aula){
        tilePrenotazioni.getChildren().clear();
        
        for(Prenotazione p : gestoreApplicazione.getGestorePrenotazioni().getPrenotazioni()){
            if(gestoreApplicazione.getGestoreAule().getAuleConNome(aula).contains(p.getAula()) ||
                gestoreApplicazione.getGestoreAule().getAulaConCodice(aula).equals(p.getAula())){
                aggiungiCard(p);
            }
        }
    }
    

    @FXML
    private void cercaPerData(ActionEvent event) {
        tilePrenotazioni.getChildren().clear();

        LocalDate data = inputRicercaData.getValue();
        if (data == null) {
            return; 
        }

        LocalTime inizio = LocalTime.of(inputRicercaOraInizio.getValue(), inputRicercaMinutoInizio.getValue());
        LocalTime fine   = LocalTime.of(inputRicercaOraFine.getValue(),   inputRicercaMinutoFine.getValue());

        for (Prenotazione p : gestoreApplicazione.getGestorePrenotazioni().getPrenotazioni()){
            if (p.getData().equals(data) && p.getOraInizio().isBefore(fine) && p.getOraFine().isAfter(inizio)) {
                aggiungiCard(p);
            }
        } 
    }
    
        
    /**
    * @brief Attiva la modalità di ricerca delle prenotazioni per data.
    *
    * Il metodo gestisce la selezione del RadioButton relativo alla ricerca
    * per data, nascondendo la barra di ricerca testuale e rendendo visibile
    * l'apposita sezione contenente i campi per l'inserimento della data.
    *
    * @param[in] event Evento generato dalla selezione del RadioButton.
    *
    * @post La barra di ricerca testuale risulta nascosta.
    * @post La sezione dedicata alla ricerca per data risulta visibile.
    *
    * @see docenteRadioButtonPressed(ActionEvent)
    * @see aulaRadioButtonPressed(ActionEvent)
    */
    @FXML
    private void dataRadioButtonPressed(ActionEvent event) {
        searchbar.setVisible(false);
        ricercaPerDataBox.setVisible(true);
    }

    
    /**
    * @brief Attiva la modalità di ricerca delle prenotazioni per docente.
    *
    * Il metodo gestisce la selezione del RadioButton relativo alla ricerca
    * per docente, rendendo visibile la barra di ricerca testuale e rendendo invisibile
    * la sezione contenente i campi per l'inserimento della data.
    *
    * @param[in] event Evento generato dalla selezione del RadioButton.
    *
    * @post La barra di ricerca testuale risulta visibile.
    * @post La sezione dedicata alla ricerca per data risulta nascosta.
    *
    * @see dataRadioButtonPressed(ActionEvent)
    * @see aulaRadioButtonPressed(ActionEvent)
    */
    @FXML
    private void docenteRadioButtonPressed(ActionEvent event) {
        searchbar.setVisible(true);
        ricercaPerDataBox.setVisible(false);
    }

    
    /**
    * @brief Attiva la modalità di ricerca delle prenotazioni per aula.
    *
    * Il metodo gestisce la selezione del RadioButton relativo alla ricerca
    * per aula, rendendo visibile la barra di ricerca testuale e rendendo invisibile
    * la sezione contenente i campi per l'inserimento della data.
    *
    * @param[in] event Evento generato dalla selezione del RadioButton.
    *
    * @post La barra di ricerca testuale risulta visibile.
    * @post La sezione dedicata alla ricerca per data risulta nascosta.
    *
    * @see dataRadioButtonPressed(ActionEvent)
    * @see docenteRadioButtonPressed(ActionEvent)
    */
    @FXML
    private void aulaRadioButtonPressed(ActionEvent event) {
        searchbar.setVisible(true);
        ricercaPerDataBox.setVisible(false);
    }

    @FXML
    private void selezionaAulaButtonPressed(ActionEvent event) {     
        Aula a =toolBarController.selezionaAula();
        if(a!=null){
            aulaSelezionata=a;
            aulaSelezionataLabel.setText(aulaSelezionata.getNome()+" - "+aulaSelezionata.getCodice());
        }
    }

    @FXML
    private void selezionaDocenteButtonPressed(ActionEvent event) {
        Docente d =toolBarController.selezionaDocente();
        if(d!=null){
            docenteSelezionato=d;
            docenteSelezionatoLabel.setText(docenteSelezionato.getCognome()+" "+docenteSelezionato.getNome());
        }
    }

    @FXML
    private void ricorrenzaButtonPressed(ActionEvent event) {
        ricorrenzaButton.setVisible(false);
        boxInputFineRicorrenza.setVisible(true);
    }

}
