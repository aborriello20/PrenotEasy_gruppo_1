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


public class PrenotazioniController implements Initializable, IntControllerPrincipale {

    private boolean modalitaModifica;

    private GestoreApplicazione gestoreApplicazione;
    private ToolBarController toolBarController;

    // Dati del pannello laterale
    private TipoAttivita tipoAttivitaSelezionato = null;
    private Prenotazione prenotazione = null;
    private Aula aulaSelezionata = null;
    private Docente docenteSelezionato = null;

    // Dati della ricerca
    private Docente docenteCercato = null;
    private Aula aulaCercata = null;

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
    private SVGPath docenteIcon;
    @FXML
    private SVGPath aulaIcon;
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
     * Il metodo viene invocato automaticamente da JavaFX dopo il caricamento del file FXML.
     * Associa le proprietà @c managed e @c visible degli elementi che possono essere nascosti,
     * nasconde il pannello laterale, attiva la ricerca per docente e inizializza
     * gli spinner e il menu delle attività.
     *
     * @param[in] url URL per la risoluzione dei percorsi relativi, oppure @c null.
     * @param[in] rb Risorse di localizzazione, oppure @c null.
     *
     * @post Il pannello laterale e il separatore sono invisibili.
     * @post È visibile solo la sezione di ricerca per docente.
     * @post La modalità di modifica è disattivata.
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
    }

    @Override
    public void setToolBarController(ToolBarController toolBarController) {
        this.toolBarController = toolBarController;
    }

    @Override
    public void setGestoreApplicazione(GestoreApplicazione gestoreApplicazione) {
        this.gestoreApplicazione = gestoreApplicazione;
        aggiornaCards();
    }

    public GestoreApplicazione getGestoreApplicazione() {
        return gestoreApplicazione;
    }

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

    private String etichettaAttivita(TipoAttivita t) {
        return t.name().charAt(0) + t.name().substring(1).toLowerCase();
    }

    @Override
    public void aggiornaCards() {
        tilePrenotazioni.getChildren().clear();

        for (Prenotazione p : gestoreApplicazione.getGestorePrenotazioni().getPrenotazioni()) {
            aggiungiCard(p);
        }
    }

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
     * @param[in] event Evento generato dall'attivazione del pulsante di aggiunta.
     *
     * @see mostraAggiunta()
     */
    @FXML
    private void aggiungiButtonPressed(ActionEvent event) {
        mostraAggiunta();
    }

    /**
     * @brief Predispone il pannello laterale per l'inserimento di una prenotazione.
     *
     * @post @c modalitaModifica impostato a @c false.
     * @post I campi del pannello sono svuotati e gli orari riportati ai valori iniziali.
     * @post Il pannello laterale e il separatore verticale sono visibili.
     *
     * @see mostraModifica(Object)
     * @see confermaButtonPressed(ActionEvent)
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
     * @brief Predispone il pannello laterale per la modifica di una prenotazione.
     *
     * @param[in] obj Prenotazione da modificare.
     *
     * @post @c modalitaModifica impostato a @c true.
     * @post I campi del pannello contengono i dati della prenotazione.
     * @post Il pannello laterale e il separatore verticale sono visibili.
     *
     * @see mostraAggiunta()
     * @see confermaButtonPressed(ActionEvent)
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

    private void impostaOrari(LocalTime inizio, LocalTime fine) {
        inputOraInizio.getValueFactory().setValue(inizio.getHour());
        inputMinutoInizio.getValueFactory().setValue(inizio.getMinute());
        inputOraFine.getValueFactory().setValue(fine.getHour());
        inputMinutoFine.getValueFactory().setValue(fine.getMinute());
    }

    /**
     * @brief Gestisce la pressione del pulsante di conferma del pannello laterale.
     *
     * Valida i dati inseriti e, in base a @c modalitaModifica, modifica la prenotazione
     * corrente oppure ne aggiunge una nuova (eventualmente ricorrente).
     *
     * @param[in] event Evento generato dall'attivazione del tasto di conferma.
     *
     * @post In caso di dati non validi o di operazione fallita viene mostrato un errore.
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

        if (nomeAttivita.isEmpty() || tipoAttivita == null || d == null || a == null || giorno == null
                || (fineRicorrenza != null && fineRicorrenza.isBefore(giorno))
                || !orarioFine.isAfter(orarioInizio)) {
            errorLabel.setText("Errore input");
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
            errorLabel.setText("Errore aggiunta/modifica");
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
     */
    @FXML
    private void annullaButtonPressed(ActionEvent event) {
        separatoreLaterale.setVisible(false);
        pannelloLaterale.setVisible(false);
        aggiungiButton.setVisible(true);
    }

    @Override
    public void rimuovi(Object obj) {
        if (!(obj instanceof Prenotazione)) return;
        gestoreApplicazione.getGestorePrenotazioni().removePrenotazione((Prenotazione) obj);
        aggiornaCards();
    }
    
    public void rimuoviRicorrenze(Prenotazione p){
        gestoreApplicazione.getGestorePrenotazioni().removePrenotazioneESuccessive(p);
        aggiornaCards();
    }

    /*RICERCA*/
    /*
    private void cercaPrenotazione(ActionEvent event) {
        if (docenteRadioButton.isSelected() && docenteCercato != null) {
            ricercaPerDocente(docenteCercato);
        } else if (aulaRadioButton.isSelected() && aulaCercata != null) {
            ricercaPerAula(aulaCercata);
        }
    }
    */

    public void ricercaPerDocente(Docente docente) {
        if (docente == null) return;
        
        docenteCercato = docente;
        docenteRadioButton.setSelected(true);
        mostraRicerca(true, false, false);
        docenteCercatoLabel.setText(docente.getCognome() + " " + docente.getNome());
        
        tilePrenotazioni.getChildren().clear();

        for (Prenotazione p : gestoreApplicazione.getGestorePrenotazioni().getPrenotazioniConDocente(docente)) {
            aggiungiCard(p);
        }
    }

    public void ricercaPerAula(Aula aula) {
        if (aula == null) return;
        
        aulaCercata = aula; 
        aulaRadioButton.setSelected(true); 
        mostraRicerca(false, true, false); 
        aulaCercataLabel.setText(aula.getNome() + " - " + aula.getCodice());
        
        
        
        tilePrenotazioni.getChildren().clear();

        for (Prenotazione p : gestoreApplicazione.getGestorePrenotazioni().getPrenotazioniConAula(aula)) {
            aggiungiCard(p);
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
        LocalTime fine = LocalTime.of(inputRicercaOraFine.getValue(), inputRicercaMinutoFine.getValue());

        for (Prenotazione p : gestoreApplicazione.getGestorePrenotazioni().getPrenotazioni()) {
            if (p.getData().equals(data) && p.getOraInizio().isBefore(fine) && p.getOraFine().isAfter(inizio)) {
                aggiungiCard(p);
            }
        }
    }

    /**
     * @brief Attiva la modalità di ricerca delle prenotazioni per data.
     *
     * @param[in] event Evento generato dalla selezione del RadioButton.
     *
     * @post È visibile solo la sezione di ricerca per data.
     */
    @FXML
    private void dataRadioButtonPressed(ActionEvent event) {
        mostraRicerca(false, false, true);
    }

    /**
     * @brief Attiva la modalità di ricerca delle prenotazioni per docente.
     *
     * @param[in] event Evento generato dalla selezione del RadioButton.
     *
     * @post Sono visibili solo il pulsante e l'etichetta di ricerca del docente.
     */
    @FXML
    private void docenteRadioButtonPressed(ActionEvent event) {
        mostraRicerca(true, false, false);
    }

    /**
     * @brief Attiva la modalità di ricerca delle prenotazioni per aula.
     *
     * @param[in] event Evento generato dalla selezione del RadioButton.
     *
     * @post Sono visibili solo il pulsante e l'etichetta di ricerca dell'aula.
     */
    @FXML
    private void aulaRadioButtonPressed(ActionEvent event) {
        mostraRicerca(false, true, false);
    }

    private void mostraRicerca(boolean docente, boolean aula, boolean data) {
        bottoneCercaDocenti.setVisible(docente);
        docenteCercatoLabel.setVisible(docente);
        bottoneCercaAule.setVisible(aula);
        aulaCercataLabel.setVisible(aula);
        ricercaPerDataBox.setVisible(data);
    }

    @FXML
    private void cercaDocenteButtonPressed(ActionEvent event) {
        Docente d = toolBarController.selezionaDocente();
        if (d != null) {
            docenteCercato = d;
            docenteCercatoLabel.setText(d.getCognome() + " " + d.getNome());
            this.tilePrenotazioni.getChildren().clear();
            for(Prenotazione p : gestoreApplicazione.getGestorePrenotazioni().getPrenotazioniConDocente(d)){
                aggiungiCard(p);
            }
        }
    }

    @FXML
    private void cercaAulaButtonPressed(ActionEvent event) {
        Aula a = toolBarController.selezionaAula();
        if (a != null) {
            aulaCercata = a;
            aulaCercataLabel.setText(a.getNome() + " - " + a.getCodice());
            this.tilePrenotazioni.getChildren().clear();
            for(Prenotazione p : gestoreApplicazione.getGestorePrenotazioni().getPrenotazioniConAula(a)){
                aggiungiCard(p);
            }
        }
    }

    /*SELEZIONE NEL PANNELLO LATERALE*/

    @FXML
    private void selezionaAulaButtonPressed(ActionEvent event) {
        Aula a = toolBarController.selezionaAula();
        if (a != null) {
            aulaSelezionata = a;
            aulaSelezionataLabel.setText(a.getNome() + " - " + a.getCodice());
        }
    }

    @FXML
    private void selezionaDocenteButtonPressed(ActionEvent event) {
        Docente d = toolBarController.selezionaDocente();
        if (d != null) {
            docenteSelezionato = d;
            docenteSelezionatoLabel.setText(d.getCognome() + " " + d.getNome());
        }
    }

    @FXML
    private void ricorrenzaButtonPressed(ActionEvent event) {
        ricorrenzaButton.setVisible(false);
        boxInputFineRicorrenza.setVisible(true);
    }
}