/**
 * @file PrenotazioniController.java
 * @brief Questo file definisce il controller JavaFX per la gestione delle prenotazioni.
 *
 * @details La classe @c PrenotazioniController coordina la vista @c Prenotazioni.fxml,
 * gestendo le schede delle prenotazioni, i filtri di ricerca per docente, aula o
 * data e fascia oraria, e il pannello laterale di inserimento (singolo o
 * ricorrente) e modifica.
 */
package it.unisa.diem.se.prenoteasygruppo1.controller.prenotazioni;

import it.unisa.diem.se.prenoteasygruppo1.controller.common.GestoreApplicazione;
import it.unisa.diem.se.prenoteasygruppo1.controller.common.IntControllerPrincipale;
import it.unisa.diem.se.prenoteasygruppo1.controller.common.ToolBarController;
import it.unisa.diem.se.prenoteasygruppo1.model.aule.Aula;
import it.unisa.diem.se.prenoteasygruppo1.model.docenti.Docente;
import it.unisa.diem.se.prenoteasygruppo1.model.prenotazioni.Prenotazione;
import it.unisa.diem.se.prenoteasygruppo1.model.prenotazioni.TipoAttivita;
import java.io.IOException;
import java.net.URL;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ResourceBundle;
import javafx.beans.binding.*;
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
import javafx.scene.shape.SVGPath;

/**
 * @class PrenotazioniController
 * @brief Controller JavaFX principale per la vista di gestione delle prenotazioni.
 *
 * @details Implementa @c Initializable e @c IntControllerPrincipale per gestire
 * la visualizzazione delle schede delle prenotazioni, la ricerca per docente,
 * aula o intervallo orario giornaliero, l'inserimento di prenotazioni singole o
 * ricorrenti, la modifica e l'eliminazione singola o delle ricorrenze.
 *
 * @invariant @c gestoreApplicazione è inizializzato e non @c null per le
 *            operazioni che accedono ai dati applicativi.
 *
 * @see IntControllerPrincipale
 * @see PrenotazioniCardController
 * @see GestoreApplicazione
 * @see ToolBarController
 * @see Prenotazione
 */
public class PrenotazioniController implements Initializable, IntControllerPrincipale {

    private boolean modalitaModifica;

    private GestoreApplicazione gestoreApplicazione;
    private ToolBarController toolBarController;

    // Dati del pannello laterale
    private TipoAttivita tipoAttivitaSelezionato = null;
    private Prenotazione prenotazione = null;
    private Aula aulaSelezionata = null;
    private Docente docenteSelezionato = null;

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
    private HBox boxInputFineRicorrenza;
    @FXML
    private Label docenteCercatoLabel;
    @FXML
    private Label aulaCercataLabel;
    @FXML
    private Button bottoneCercaDocenti;
    @FXML
    private Button bottoneCercaAule;
    @FXML
    private SVGPath prenotazioniIcon;
    @FXML
    private SVGPath nomeAttivitaIcon;
    @FXML
    private SVGPath giornoIcon;
    @FXML
    private SVGPath fineRicorrenzaIcon;
    @FXML
    private SVGPath oraInizioIcon;
    @FXML
    private SVGPath oraFineIcon;
    @FXML
    private HBox boxIconaAggiuntaModifica;
    @FXML
    private SVGPath aggiungiModificaDocenteIcon;


    /*INIZIALIZZAZIONE E SET*/

    /**
     * @brief Inizializza il controller della gestione delle prenotazioni.
     *
     * @details Il metodo viene invocato automaticamente da JavaFX dopo il
     * caricamento del file FXML. Associa le proprietà @c managed e @c visible
     * degli elementi dinamici, nasconde il pannello laterale e il campo di fine
     * ricorrenza, attiva la ricerca per docente e inizializza gli spinner
     * orari e il menu delle attività. Il tasto per la ricerca per data è ora 
     * viene reso utilizzabile solo se i valori nei relativi campi sono valiti.
     *
     * @param[in] url URL per la risoluzione dei percorsi relativi, oppure @c null.
     * @param[in] rb Risorse di localizzazione, oppure @c null.
     *
     * @post Il pannello laterale, il separatore e @c boxInputFineRicorrenza sono invisibili.
     * @post È visibile solo la sezione di ricerca per docente.
     * @post La modalità di modifica è disattivata (@c modalitaModifica = @c false).
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        aggiungiButton.setVisible(true);
        
        ricorrenzaButton.managedProperty().bind(ricorrenzaButton.visibleProperty());
        ricorrenzaButton.setVisible(true);

        boxInputFineRicorrenza.managedProperty().bind(boxInputFineRicorrenza.visibleProperty());
        boxInputFineRicorrenza.setVisible(false);

        docenteSelezionatoLabel.setText("Nessun Docente");
        aulaSelezionataLabel.setText("Nessuna Aula");

        separatoreLaterale.managedProperty().bind(separatoreLaterale.visibleProperty());
        separatoreLaterale.setVisible(false);

        pannelloLaterale.managedProperty().bind(pannelloLaterale.visibleProperty());
        pannelloLaterale.setVisible(false);

        ricercaPerDataBox.managedProperty().bind(ricercaPerDataBox.visibleProperty());
        bottoneCercaDocenti.managedProperty().bind(bottoneCercaDocenti.visibleProperty());
        docenteCercatoLabel.managedProperty().bind(docenteCercatoLabel.visibleProperty());
        bottoneCercaAule.managedProperty().bind(bottoneCercaAule.visibleProperty());
        aulaCercataLabel.managedProperty().bind(aulaCercataLabel.visibleProperty());

        docenteCercatoLabel.setText("Nessun Docente");
        aulaCercataLabel.setText("Nessuna Aula");
        docenteRadioButton.setSelected(true);
        mostraRicerca(true, false, false);

        modalitaModifica = false;

        initSpinners();
        initMenuAttivita();
        
        //binding per la ricerca per data e ora
        NumberBinding inizio = IntegerExpression
                .integerExpression(inputRicercaOraInizio.valueProperty())
                .multiply(60)
                .add(IntegerExpression.integerExpression(inputRicercaMinutoInizio.valueProperty()));

        NumberBinding fine = IntegerExpression
                .integerExpression(inputRicercaOraFine.valueProperty())
                .multiply(60)
                .add(IntegerExpression.integerExpression(inputRicercaMinutoFine.valueProperty()));

        BooleanBinding dataSelezionata = inputRicercaData.valueProperty().isNotNull();
        BooleanBinding orarioValido = inizio.lessThanOrEqualTo(fine);

        //il bottone è disabilitato se la data non è selezionata o l'orario non è valido
        searchButton.disableProperty().bind((dataSelezionata.and(orarioValido)).not());

    }

    /**
     * @copydoc IntControllerPrincipale::setToolBarController(ToolBarController)
     */
    @Override
    public void setToolBarController(ToolBarController toolBarController) {
        this.toolBarController = toolBarController;
    }

    /**
     * @copydoc IntControllerPrincipale::setGestoreApplicazione(GestoreApplicazione)
     *
     * @details Invoca inoltre @ref aggiornaCards() per popolare immediatamente le
     * schede delle prenotazioni nella vista con i dati correnti.
     *
     * @pre @p gestoreApplicazione deve essere inizializzato (non @c null).
     *
     * @post Le schede delle prenotazioni risultano popolate.
     *
     * @see aggiornaCards()
     */
    @Override
    public void setGestoreApplicazione(GestoreApplicazione gestoreApplicazione) {
        this.gestoreApplicazione = gestoreApplicazione;
        aggiornaCards();
    }

    /**
     * @brief Restituisce il gestore dell'applicazione associato al controller.
     *
     * @return L'istanza di @c GestoreApplicazione assegnata, oppure @c null se
     *         non ancora impostata.
     *
     * @post Lo stato interno del controller non viene modificato.
     *
     * @see GestoreApplicazione
     * @see setGestoreApplicazione(GestoreApplicazione)
     */
    public GestoreApplicazione getGestoreApplicazione() {
        return gestoreApplicazione;
    }

    /**
     * @brief Configura gli spinner per la selezione di ore e minuti.
     *
     * @details Imposta i @c SpinnerValueFactory interi (ore 0–23 con valore
     * iniziale 12, minuti 0–45 a passi di 15 con valore iniziale 0) sia per i
     * controlli del pannello laterale sia per quelli della barra di ricerca.
     *
     * @pre Gli spinner @c inputOraInizio, @c inputOraFine, @c inputMinutoInizio,
     *      @c inputMinutoFine, @c inputRicercaOraInizio, @c inputRicercaOraFine,
     *      @c inputRicercaMinutoInizio e @c inputRicercaMinutoFine devono essere
     *      inizializzati (non @c null).
     *
     * @post Tutti gli spinner orari sono configurati e inizializzati alle 12:00.
     */
    private void initSpinners() {
        //INPUT
        inputOraInizio.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 23, 12, 1));
        inputOraFine.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 23, 12, 1));
        inputMinutoInizio.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 45, 0, 15));
        inputMinutoFine.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 45, 0, 15));

        //RICERCA
        inputRicercaOraInizio.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 23, 12, 1));
        inputRicercaOraFine.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 23, 12, 1));
        inputRicercaMinutoInizio.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 45, 0, 15));
        inputRicercaMinutoFine.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 45, 0, 15));
    }

    /**
     * @brief Popola il menu a tendina delle tipologie di attività.
     *
     * @details Svuota @c menuInputAttivita e aggiunge una voce @c MenuItem per
     * ciascun valore dell'enumerazione @c TipoAttivita, associando l'azione di
     * aggiornamento di @c tipoAttivitaSelezionato e del testo del pulsante.
     *
     * @pre @c menuInputAttivita deve essere inizializzato (non @c null).
     *
     * @post @c menuInputAttivita contiene tutte le voci corrispondenti a
     *       @c TipoAttivita.
     *
     * @see TipoAttivita
     * @see etichettaAttivita(TipoAttivita)
     */
    private void initMenuAttivita() {
        menuInputAttivita.getItems().clear();
        for (TipoAttivita t : TipoAttivita.values()) {
            String etichetta = etichettaAttivita(t);
            MenuItem item = new MenuItem(etichetta);
            item.setOnAction(e -> {
                tipoAttivitaSelezionato = t;
                menuInputAttivita.setText(etichetta);
            });
            menuInputAttivita.getItems().add(item);
        }
    }

    /**
     * @brief Formatta il nome di una tipologia di attività con iniziale maiuscola.
     *
     * @param[in] t Valore di @c TipoAttivita da formattare.
     *
     * @pre Il parametro @p t non deve essere @c null.
     *
     * @return La stringa formattata con la prima lettera maiuscola e le
     *         restanti minuscole.
     *
     * @see TipoAttivita
     */
    private String etichettaAttivita(TipoAttivita t) {
        return t.name().charAt(0) + t.name().substring(1).toLowerCase();
    }

    /**
     * @copydoc IntControllerPrincipale::aggiornaCards()
     *
     * @details Svuota @c tilePrenotazioni e ricrea una card per ciascuna
     * @c Prenotazione presente in @c gestoreApplicazione tramite
     * @ref aggiungiCard(Object).
     *
     * @pre @c gestoreApplicazione, il relativo gestore delle prenotazioni e
     *      @c tilePrenotazioni devono essere inizializzati (non @c null).
     *
     * @post @c tilePrenotazioni contiene le schede aggiornate di tutte le prenotazioni.
     */
    @Override
    public void aggiornaCards() {
        tilePrenotazioni.getChildren().clear();

        for (Prenotazione p : gestoreApplicazione.getGestorePrenotazioni().getPrenotazioni()) {
            aggiungiCard(p);
        }
    }

    /**
     * @copydoc IntControllerPrincipale::aggiungiCard(Object)
     *
     * @details Carica il layout @c PrenotazioniCard.fxml tramite @c FXMLLoader
     * per un'istanza di @c Prenotazione, configura @c PrenotazioniCardController
     * e aggiunge il nodo caricato a @c tilePrenotazioni.
     *
     * @pre @c tilePrenotazioni deve essere inizializzato (non @c null) e la
     *      risorsa @c PrenotazioniCard.fxml deve essere presente nel classpath.
     *
     * @see PrenotazioniCardController
     * @see Prenotazione
     */
    @Override
    public void aggiungiCard(Object obj) {
        if (!(obj instanceof Prenotazione)) return;
        Prenotazione p = (Prenotazione) obj;

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/it/unisa/diem/se/prenoteasygruppo1/view/prenotazioni/PrenotazioniCard.fxml"));
            Parent card = loader.load();

            PrenotazioniCardController controller = loader.getController();
            controller.setController(this);
            controller.setCardPrenotazione(p);

            tilePrenotazioni.getChildren().add(card);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /*NAVIGAZIONE*/

    /**
     * @brief Gestisce la pressione del pulsante per l'aggiunta di una prenotazione.
     *
     * @details Richiama @ref mostraAggiunta() per predisporre e visualizzare il
     * pannello laterale in modalità inserimento.
     *
     * @param[in] event Evento generato dall'attivazione del pulsante di aggiunta.
     *
     * @post Viene richiesta la visualizzazione del pannello laterale in modalità
     *       inserimento.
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
     * @details Azzera @c prenotazione, @c tipoAttivitaSelezionato,
     * @c docenteSelezionato, @c aulaSelezionata e le date, imposta lo stile
     * verde su @c confermaButton, riporta gli orari alle 12:00, nasconde
     * @c errorLabel e @c boxInputFineRicorrenza e rende visibili
     * @c ricorrenzaButton e @c separatoreLaterale.
     *
     * @pre I controlli FXML del pannello laterale devono essere inizializzati
     *      (non @c null).
     *
     * @post @c prenotazione è @c null, gli orari sono impostati alle 12:00 e
     *       @c ricorrenzaButton è visibile.
     *
     * @see confermaButtonPressed(ActionEvent)
     * @see Prenotazione
     */
    @Override
    public void mostraAggiunta() {
        prenotazione = null;
        modalitaModifica = false;
        
        aggiungiButton.setVisible(false);

        textInputNome.clear();
        
        confermaButton.getStyleClass().remove("yellowButton");
        confermaButton.getStyleClass().add("greenButton");
        
        aggiungiModificaDocenteIcon.setContent("M 28,12 L 20,12 L 20,4 C 20,1.79 18.209,0 16,0 C 13.791,0 12,1.79 12,4 L 12,12 L 4,12 C 1.791,12 0,13.79 0,16 C 0,18.21 1.791,20 4,20 L 12,20 L 12,28 C 12,30.21 13.791,32 16,32 C 18.209,32 20,30.21 20,28 L 20,20 L 28,20 C 30.209,20 32,18.21 32,16 C 32,13.79 30.209,12 28,12");
        boxIconaAggiuntaModifica.setStyle("-fx-background-color: -verde");

        tipoAttivitaSelezionato = null;
        menuInputAttivita.setText("Attività");

        docenteSelezionato = null;
        docenteSelezionatoLabel.setText("Nessun Docente");

        aulaSelezionata = null;
        aulaSelezionataLabel.setText("Nessuna Aula");

        dateInputDataInizio.setValue(null);
        inputFineRicorrenza.setValue(null);
        impostaOrari(LocalTime.of(12, 0), LocalTime.of(12, 0));

        errorLabel.setVisible(false);
        boxInputFineRicorrenza.setVisible(false);
        ricorrenzaButton.setVisible(true);

        pannelloLaterale.setVisible(true);
        separatoreLaterale.setVisible(true);

        titoloPannelloLaterale.setText("Aggiungi Prenotazione");
        confermaButton.setText("Aggiungi");
    }

    /**
     * @copydoc IntControllerPrincipale::mostraModifica(Object)
     *
     * @details Salva l'istanza @c Prenotazione in @c prenotazione, imposta lo
     * stile giallo su @c confermaButton, nasconde @c errorLabel,
     * @c boxInputFineRicorrenza e @c ricorrenzaButton e rende visibile
     * @c separatoreLaterale.
     *
     * @pre I controlli FXML del pannello laterale devono essere inizializzati
     *      (non @c null).
     *
     * @post Se @p obj è un'istanza di @c Prenotazione, @c prenotazione
     *       referenzia la prenotazione da modificare e @c ricorrenzaButton
     *       risulta nascosto.
     *
     * @see confermaButtonPressed(ActionEvent)
     * @see Prenotazione
     */
    @Override
    public void mostraModifica(Object obj) {
        if (!(obj instanceof Prenotazione)) return;

        prenotazione = (Prenotazione) obj;
        modalitaModifica = true;
        
        aggiungiButton.setVisible(false);
        
        confermaButton.getStyleClass().remove("greenButton");
        confermaButton.getStyleClass().add("yellowButton");
        
        aggiungiModificaDocenteIcon.setContent("M 27.6,4.4 A 5.02,5.02 0 0 0 20.52,4.4 L 6.72,18.22 L 3.2,25.46 A 2.52,2.52 0 0 0 5.44,29.06 A 2.46,2.46 0 0 0 6.54,28.8 L 13.78,25.28 L 25.78,13.28 L 27.44,11.64 L 27.56,11.52 A 5.04,5.04 0 0 0 27.6,4.4 Z M 25.82,6.18 A 2.5,2.5 0 0 1 25.82,9.72 L 22.28,6.18 A 2.48,2.48 0 0 1 24,5.44 A 2.44,2.44 0 0 1 25.82,6.18 Z M 5.46,26.54 L 8.58,20 L 12,23.42 Z M 13.78,21.74 L 10.26,18.22 L 20.52,8 L 24,11.48 Z");
        boxIconaAggiuntaModifica.setStyle("-fx-background-color: -giallo");

        textInputNome.setText(prenotazione.getNomeAttivita());

        tipoAttivitaSelezionato = prenotazione.getTipoAttivita();
        menuInputAttivita.setText(etichettaAttivita(tipoAttivitaSelezionato));

        docenteSelezionato = prenotazione.getDocente();
        docenteSelezionatoLabel.setText(docenteSelezionato.getCognome() + " " + docenteSelezionato.getNome());

        aulaSelezionata = prenotazione.getAula();
        aulaSelezionataLabel.setText(aulaSelezionata.getNome() + " - " + aulaSelezionata.getCodice());

        dateInputDataInizio.setValue(prenotazione.getData());
        inputFineRicorrenza.setValue(null);
        impostaOrari(prenotazione.getOraInizio(), prenotazione.getOraFine());

        errorLabel.setVisible(false);
        boxInputFineRicorrenza.setVisible(false);
        ricorrenzaButton.setVisible(false);

        pannelloLaterale.setVisible(true);
        separatoreLaterale.setVisible(true);

        titoloPannelloLaterale.setText("Modifica Prenotazione");
        confermaButton.setText("Salva");
    }

    /**
     * @brief Imposta gli spinner orari del pannello laterale sugli orari forniti.
     *
     * @param[in] inizio Orario di inizio da impostare negli spinner.
     * @param[in] fine Orario di fine da impostare negli spinner.
     *
     * @pre I parametri @p inizio e @p fine e gli spinner orari del pannello
     *      laterale non devono essere @c null.
     *
     * @post Gli spinner di inizio e fine riflettono ore e minuti di @p inizio e @p fine.
     */
    private void impostaOrari(LocalTime inizio, LocalTime fine) {
        inputOraInizio.getValueFactory().setValue(inizio.getHour());
        inputMinutoInizio.getValueFactory().setValue(inizio.getMinute());
        inputOraFine.getValueFactory().setValue(fine.getHour());
        inputMinutoFine.getValueFactory().setValue(fine.getMinute());
    }

    /**
     * @brief Gestisce la pressione del pulsante di conferma del pannello laterale.
     *
     * @details Valida i dati inseriti (nome attività, tipo, docente, aula, data,
     * eventuale data di fine ricorrenza non precedente alla data di inizio e
     * orario di fine successivo a quello di inizio) e, in base a
     * @c modalitaModifica, modifica la prenotazione corrente oppure ne aggiunge
     * una nuova (singola o ricorrente) aggiornando infine le schede.
     *
     * @param[in] event Evento generato dall'attivazione del tasto di conferma.
     *
     * @pre I controlli del pannello laterale, @c gestoreApplicazione e
     *      @c tilePrenotazioni devono essere inizializzati (non @c null).
     *
     * @post In caso di dati non validi o di operazione fallita viene mostrato un
     *       messaggio su @c errorLabel.
     * @post Se l'operazione ha successo, la prenotazione viene aggiunta o
     *       modificata e le schede vengono aggiornate.
     *
     * @see mostraAggiunta()
     * @see mostraModifica(Object)
     * @see aggiornaCards()
     */
    @FXML
    private void confermaButtonPressed(ActionEvent event) {
        String nomeAttivita = textInputNome.getText().trim();
        TipoAttivita tipoAttivita = tipoAttivitaSelezionato;
        Docente d = docenteSelezionato;
        Aula a = aulaSelezionata;
        LocalDate giorno = dateInputDataInizio.getValue();
        LocalDate fineRicorrenza = inputFineRicorrenza.getValue();

        LocalTime orarioInizio = LocalTime.of(inputOraInizio.getValue(), inputMinutoInizio.getValue());
        LocalTime orarioFine = LocalTime.of(inputOraFine.getValue(), inputMinutoFine.getValue());

        String errorMessage = "";
        if (nomeAttivita.isEmpty()) errorMessage += " nome attività;";
        if (tipoAttivita == null) errorMessage += " tipo attività;";
        if (d == null) errorMessage += " docente;";
        if (a == null) errorMessage += " aula;";
        if (giorno == null) errorMessage += " giorno;";

        if (!errorMessage.equals("")){
            errorLabel.setText("campi vuoti:" + errorMessage);
            errorLabel.setVisible(true);
            return;
        }
        if (orarioFine.equals(orarioInizio) || orarioFine.isBefore(orarioInizio)){
            errorLabel.setText("orario di inizio e orario di fine incompatibili.");
            errorLabel.setVisible(true);
            return;
        }
        

        if (fineRicorrenza != null && fineRicorrenza.isBefore(giorno)) {
            errorLabel.setText("giorno di inizio e giorno di fine ricorrenza incompatibili.");
            errorLabel.setVisible(true);
            return;
        }

        errorLabel.setVisible(false);

        boolean ok;
        if (modalitaModifica) {
            ok = gestoreApplicazione.getGestorePrenotazioni().modificaPrenotazione(prenotazione, d, a, tipoAttivita, nomeAttivita, giorno, orarioInizio, orarioFine);
        } else {
            Prenotazione nuova = new Prenotazione(d, a, tipoAttivita, nomeAttivita, giorno, orarioInizio, orarioFine);
            if (fineRicorrenza != null) {
                ok = gestoreApplicazione.getGestorePrenotazioni().addPrenotazione(nuova, fineRicorrenza);
            } else {
                ok = gestoreApplicazione.getGestorePrenotazioni().addPrenotazione(nuova);
            }
        }

        if (!ok) {
            errorLabel.setText("Conflitto con un'altra prenotazione: aula o docente già occupato");
            errorLabel.setVisible(true);
            return;
        }

        aggiornaCards();
        pannelloLaterale.setVisible(false);
        separatoreLaterale.setVisible(false);
        aggiungiButton.setVisible(true);
    }

    /**
     * @brief Annulla l'operazione corrente nascondendo il pannello laterale.
     *
     * @param[in] event Evento generato dall'attivazione del pulsante di annullamento.
     *
     * @post Il pannello laterale e il separatore risultano nascosti.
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
     * @details Rimuove la singola @c Prenotazione tramite @c gestoreApplicazione
     * e aggiorna le schede nella vista.
     *
     * @pre @c gestoreApplicazione e il relativo gestore delle prenotazioni
     *      devono essere inizializzati (non @c null).
     *
     * @see rimuoviRicorrenze(Prenotazione)
     * @see Prenotazione
     */
    @Override
    public void rimuovi(Object obj) {
        if (!(obj instanceof Prenotazione)) return;
        gestoreApplicazione.getGestorePrenotazioni().removePrenotazione((Prenotazione) obj);
        aggiornaCards();
    }
    
    /**
     * @brief Rimuove una prenotazione ricorrente e tutte le sue occorrenze successive.
     *
     * @details Delega a @c gestoreApplicazione l'eliminazione della prenotazione
     * @p p e delle occorrenze successive della serie, aggiornando infine le
     * schede visualizzate tramite @ref aggiornaCards().
     *
     * @param[in] p Istanza di @c Prenotazione da cui avviare la rimozione della serie.
     *
     * @pre @c gestoreApplicazione e il relativo gestore delle prenotazioni
     *      devono essere inizializzati (non @c null).
     *
     * @post La prenotazione @p p e le relative occorrenze successive sono rimosse
     *       e la vista risulta aggiornata.
     *
     * @see rimuovi(Object)
     * @see aggiornaCards()
     * @see Prenotazione
     */
    public void rimuoviRicorrenze(Prenotazione p){
        gestoreApplicazione.getGestorePrenotazioni().removePrenotazioneESuccessive(p);
        aggiornaCards();
    }


    /**
     * @brief Filtra e visualizza le prenotazioni associate al docente specificato.
     *
     * @details Svuota @c tilePrenotazioni e aggiunge una scheda per ciascuna
     * prenotazione il cui docente coincide con @p docente.
     *
     * @param[in] docente Istanza di @c Docente su cui filtrare le prenotazioni.
     *
     * @pre Il parametro @p docente, @c tilePrenotazioni e @c gestoreApplicazione
     *      non devono essere @c null.
     *
     * @post @c tilePrenotazioni contiene esclusivamente le schede delle
     *       prenotazioni associate a @p docente.
     *
     * @see ricercaPerAula(Aula)
     * @see aggiungiCard(Object)
     * @see Docente
     */
    public void ricercaPerDocente(Docente docente) {
        if (docente == null) return;
        
        docenteRadioButton.setSelected(true);
        mostraRicerca(true, false, false);
        docenteCercatoLabel.setText(docente.getCognome() + " " + docente.getNome());
        
        tilePrenotazioni.getChildren().clear();

        for (Prenotazione p : gestoreApplicazione.getGestorePrenotazioni().getPrenotazioniConDocente(docente)) {
            aggiungiCard(p);
        }
    }

    /**
     * @brief Filtra e visualizza le prenotazioni associate all'aula specificata.
     *
     * @details Svuota @c tilePrenotazioni e aggiunge una scheda per ciascuna
     * prenotazione la cui aula coincide con @p aula.
     *
     * @param[in] aula Istanza di @c Aula su cui filtrare le prenotazioni.
     *
     * @pre Il parametro @p aula, @c tilePrenotazioni e @c gestoreApplicazione
     *      non devono essere @c null.
     *
     * @post @c tilePrenotazioni contiene esclusivamente le schede delle
     *       prenotazioni associate ad @p aula.
     *
     * @see ricercaPerDocente(Docente)
     * @see aggiungiCard(Object)
     * @see Aula
     */
    public void ricercaPerAula(Aula aula) {
        if (aula == null) return;
        
        aulaRadioButton.setSelected(true); 
        mostraRicerca(false, true, false); 
        aulaCercataLabel.setText(aula.getNome() + " - " + aula.getCodice());
        
        
        
        tilePrenotazioni.getChildren().clear();

        for (Prenotazione p : gestoreApplicazione.getGestorePrenotazioni().getPrenotazioniConAula(aula)) {
            aggiungiCard(p);
        }
    }

    /**
     * @brief Filtra e visualizza le prenotazioni per data e intervallo orario.
     *
     * @details Svuota @c tilePrenotazioni, legge la data da @c inputRicercaData e
     * gli estremi orari dagli spinner di ricerca e aggiunge le schede delle
     * prenotazioni che si sovrappongono all'intervallo indicato nella data scelta.
     *
     * @param[in] event Evento generato dall'attivazione della ricerca per data.
     *
     * @pre I controlli della ricerca per data, @c tilePrenotazioni e
     *      @c gestoreApplicazione devono essere inizializzati (non @c null).
     *
     * @post Se @c inputRicercaData non è @c null, @c tilePrenotazioni contiene
     *       le schede delle prenotazioni corrispondenti alla data e alla fascia
     *       oraria selezionate.
     *
     * @see dataRadioButtonPressed(ActionEvent)
     * @see aggiungiCard(Object)
     */
    @FXML
    private void cercaPerData(ActionEvent event) {
        tilePrenotazioni.getChildren().clear();

        LocalDate data = inputRicercaData.getValue();
        if (data == null) {
            return;
        }

        LocalTime inizio = LocalTime.of(inputRicercaOraInizio.getValue(), inputRicercaMinutoInizio.getValue());
        LocalTime fine = LocalTime.of(inputRicercaOraFine.getValue(), inputRicercaMinutoFine.getValue());

        for (Prenotazione p : gestoreApplicazione.getGestorePrenotazioni().searchPrenotazione(data, inizio,fine)) {
                aggiungiCard(p);  
        }
    }

    /**
     * @brief Attiva la modalità di ricerca delle prenotazioni per data.
     *
     * @param[in] event Evento generato dalla selezione del RadioButton.
     *
     * @post È visibile solo la sezione di ricerca per data.
     *
     * @see mostraRicerca(boolean, boolean, boolean)
     */
    @FXML
    private void dataRadioButtonPressed(ActionEvent event) {
        aggiornaCards();
        mostraRicerca(false, false, true);
        aulaSelezionata=null;
        docenteSelezionato=null;
        docenteCercatoLabel.setText("Nessun Docente");
        aulaCercataLabel.setText("Nessuna Aula");
    }

    /**
     * @brief Attiva la modalità di ricerca delle prenotazioni per docente.
     *
     * @param[in] event Evento generato dalla selezione del RadioButton.
     *
     * @post Sono visibili solo il pulsante e l'etichetta di ricerca del docente.
     *
     * @see mostraRicerca(boolean, boolean, boolean)
     */
    @FXML
    private void docenteRadioButtonPressed(ActionEvent event) {
        aggiornaCards();
        mostraRicerca(true, false, false);
        aulaSelezionata=null;
        docenteSelezionato=null;
        docenteCercatoLabel.setText("");
        docenteCercatoLabel.setText("Nessun Docente");
        aulaCercataLabel.setText("Nessuna Aula");
    }

    /**
     * @brief Attiva la modalità di ricerca delle prenotazioni per aula.
     *
     * @param[in] event Evento generato dalla selezione del RadioButton.
     *
     * @post Sono visibili solo il pulsante e l'etichetta di ricerca dell'aula.
     *
     * @see mostraRicerca(boolean, boolean, boolean)
     */
    @FXML
    private void aulaRadioButtonPressed(ActionEvent event) {
        aggiornaCards();
        mostraRicerca(false, true, false);
        aulaSelezionata=null;
        docenteSelezionato=null;
        docenteCercatoLabel.setText("Nessun Docente");
        aulaCercataLabel.setText("Nessuna Aula");
    }

    /**
     * @brief Aggiorna la visibilità dei controlli delle tre modalità di ricerca.
     *
     * @param[in] docente @c true per mostrare i controlli di ricerca per docente.
     * @param[in] aula @c true per mostrare i controlli di ricerca per aula.
     * @param[in] data @c true per mostrare i controlli di ricerca per data e ora.
     *
     * @pre I controlli @c bottoneCercaDocenti, @c docenteCercatoLabel,
     *      @c bottoneCercaAule, @c aulaCercataLabel e @c ricercaPerDataBox
     *      devono essere inizializzati (non @c null).
     *
     * @post La visibilità di ciascuna sezione di ricerca corrisponde ai flag passati.
     */
    private void mostraRicerca(boolean docente, boolean aula, boolean data) {
        bottoneCercaDocenti.setVisible(docente);
        docenteCercatoLabel.setVisible(docente);
        bottoneCercaAule.setVisible(aula);
        aulaCercataLabel.setVisible(aula);
        ricercaPerDataBox.setVisible(data);
    }

    /**
     * @brief Apre il selettore dei docenti e filtra le prenotazioni per il docente scelto.
     *
     * @details Invoca @ref ToolBarController::selezionaDocente(); se viene
     * selezionato un docente non @c null, aggiorna
     * @c docenteCercatoLabel e popola @c tilePrenotazioni con le prenotazioni
     * associate al docente.
     *
     * @param[in] event Evento generato dalla pressione del pulsante di ricerca docente.
     *
     * @pre @c toolBarController, @c gestoreApplicazione, @c docenteCercatoLabel e
     *      @c tilePrenotazioni devono essere inizializzati (non @c null).
     *
     * @post Se viene selezionato un docente
     *       @c tilePrenotazioni mostra le sue prenotazioni.
     *
     * @see ToolBarController::selezionaDocente()
     * @see aggiungiCard(Object)
     */
    @FXML
    private void cercaDocenteButtonPressed(ActionEvent event) {
        Docente d = toolBarController.selezionaDocente();
        if (d != null) {
            docenteCercatoLabel.setText(d.getCognome() + " " + d.getNome());
            this.tilePrenotazioni.getChildren().clear();
            for(Prenotazione p : gestoreApplicazione.getGestorePrenotazioni().getPrenotazioniConDocente(d)){
                aggiungiCard(p);
            }
        }
    }

    /**
     * @brief Apre il selettore delle aule e filtra le prenotazioni per l'aula scelta.
     *
     * @details Invoca @ref ToolBarController::selezionaAula(); se viene
     * selezionata un'aula non @c null aggiorna
     * @c aulaCercataLabel e popola @c tilePrenotazioni con le prenotazioni
     * associate all'aula.
     *
     * @param[in] event Evento generato dalla pressione del pulsante di ricerca aula.
     *
     * @pre @c toolBarController, @c gestoreApplicazione, @c aulaCercataLabel e
     *      @c tilePrenotazioni devono essere inizializzati (non @c null).
     *
     * @post Se viene selezionata un'aula
     *       @c tilePrenotazioni mostra le sue prenotazioni.
     *
     * @see ToolBarController::selezionaAula()
     * @see aggiungiCard(Object)
     */
    @FXML
    private void cercaAulaButtonPressed(ActionEvent event) {
        Aula a = toolBarController.selezionaAula();
        if (a != null) {
            aulaCercataLabel.setText(a.getNome() + " - " + a.getCodice());
            this.tilePrenotazioni.getChildren().clear();
            for(Prenotazione p : gestoreApplicazione.getGestorePrenotazioni().getPrenotazioniConAula(a)){
                aggiungiCard(p);
            }
        }
    }

    /*SELEZIONE NEL PANNELLO LATERALE*/

    /**
     * @brief Apre la finestra di selezione dell'aula per il pannello laterale.
     *
     * @details Invoca @ref ToolBarController::selezionaAula() e, se viene
     * selezionata un'aula non @c null, aggiorna @c aulaSelezionata e
     * @c aulaSelezionataLabel.
     *
     * @param[in] event Evento generato dalla pressione del pulsante di selezione aula.
     *
     * @pre @c toolBarController e @c aulaSelezionataLabel devono essere
     *      inizializzati (non @c null).
     *
     * @post Se viene selezionata un'aula, @c aulaSelezionata e la relativa
     *       etichetta risultano aggiornate.
     *
     * @see ToolBarController::selezionaAula()
     */
    @FXML
    private void selezionaAulaButtonPressed(ActionEvent event) {
        Aula a = toolBarController.selezionaAula();
        if (a != null) {
            aulaSelezionata = a;
            aulaSelezionataLabel.setText(a.getNome() + " - " + a.getCodice());
        }
    }

    /**
     * @brief Apre la finestra di selezione del docente per il pannello laterale.
     *
     * @details Invoca @ref ToolBarController::selezionaDocente() e, se viene
     * selezionato un docente non @c null, aggiorna @c docenteSelezionato e
     * @c docenteSelezionatoLabel.
     *
     * @param[in] event Evento generato dalla pressione del pulsante di selezione docente.
     *
     * @pre @c toolBarController e @c docenteSelezionatoLabel devono essere
     *      inizializzati (non @c null).
     *
     * @post Se viene selezionato un docente, @c docenteSelezionato e la
     *       relativa etichetta risultano aggiornate.
     *
     * @see ToolBarController::selezionaDocente()
     */
    @FXML
    private void selezionaDocenteButtonPressed(ActionEvent event) {
        Docente d = toolBarController.selezionaDocente();
        if (d != null) {
            docenteSelezionato = d;
            docenteSelezionatoLabel.setText(d.getCognome() + " " + d.getNome());
        }
    }

    /**
     * @brief Abilita l'inserimento della data di fine ricorrenza nel pannello laterale.
     *
     * @details Nasconde @c ricorrenzaButton e rende visibile il contenitore
     * @c boxInputFineRicorrenza per consentire la configurazione di una
     * prenotazione ricorrente settimanale.
     *
     * @param[in] event Evento generato dalla pressione del pulsante di ricorrenza.
     *
     * @pre @c ricorrenzaButton e @c boxInputFineRicorrenza devono essere
     *      inizializzati (non @c null).
     *
     * @post @c ricorrenzaButton è invisibile e @c boxInputFineRicorrenza è visibile.
     */
    @FXML
    private void ricorrenzaButtonPressed(ActionEvent event) {
        ricorrenzaButton.setVisible(false);
        boxInputFineRicorrenza.setVisible(true);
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
        toolBarController.apriPrenotazioni(event);
    }
}