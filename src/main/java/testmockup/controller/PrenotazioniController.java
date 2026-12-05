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
import javafx.scene.control.MenuButton;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.HBox;
import javafx.scene.layout.TilePane;
import javafx.scene.layout.VBox;

/**
 * FXML Controller class
 *
 * @author Renyl
 */
public class PrenotazioniController implements Initializable {

    private boolean modalitaModifica;
    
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
    private Button provaCardButton;
    @FXML
    private Label errorLabelName;
    @FXML
    private Label errorLabelDocente;
    @FXML
    private Label errorLabelAula;
    @FXML
    private Label errorLabelGiorno;
    @FXML
    private HBox errorLabelFineRicorrenza;
    @FXML
    private Label errorLabelOraInizio;
    @FXML
    private Label errorLabelOraFine;
    @FXML
    private TextField nomeInput;
    @FXML
    private MenuButton attivitaInput;
    @FXML
    private TextField docenteInput;
    @FXML
    private TextField aulaInput;
    @FXML
    private TextField giornoInput;
    @FXML
    private TextField meseInput;
    @FXML
    private TextField annoInput;
    @FXML
    private TextField giornoFineInput;
    @FXML
    private TextField meseFineInput;
    @FXML
    private TextField annoFineInput;
    @FXML
    private TextField oraInizioInput;
    @FXML
    private TextField minutoInizioInput;
    @FXML
    private TextField oraFineInput;
    @FXML
    private TextField minutoFineInput;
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

    /**
     * Initializes the controller class.
     */ 
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        initErrorLabels();
        
        ricercaPerDataBox.managedProperty().bind(ricercaPerDataBox.visibleProperty());
        ricercaPerDataBox.setVisible(false);
        
        separatoreLaterale.managedProperty().bind(separatoreLaterale.visibleProperty());
        separatoreLaterale.setVisible(false);
                
        pannelloLaterale.managedProperty().bind(pannelloLaterale.visibleProperty());
        pannelloLaterale.setVisible(false);
        
        searchbar.managedProperty().bind(searchbar.visibleProperty());
        searchbar.setVisible(true);
        
        
        modalitaModifica=false;
    }    

    @FXML
    private void aggiungiButtonPressed(ActionEvent event) {
        mostraAggiuntaPrenotazioni();
    }
    
    
     private void mostraAggiuntaPrenotazioni() {
        modalitaModifica=false;
        pannelloLaterale.setVisible(true);
        separatoreLaterale.setVisible(true);

        titoloPannelloLaterale.setText("Aggiungi Prenotazione");
        confermaButton.setText("Aggiungi");    
    }
    
    public void mostraModificaPrenotazioni() {
        modalitaModifica=true;
        pannelloLaterale.setVisible(true);
        separatoreLaterale.setVisible(true);

        titoloPannelloLaterale.setText("Modifica Prenotazione");
        confermaButton.setText("Salva");   
    }
    
    
    @FXML
    private void confermaButtonPressed(ActionEvent event) {
        if(modalitaModifica){
        //Implementazione modifica Prenotazione
        }else{
        //Implementazione aggiunta prenotazione
        }
    }
    
    @FXML
    private void annullaButtonPressed(ActionEvent event) {
        separatoreLaterale.setVisible(false);
        pannelloLaterale.setVisible(false);
    }

    
    
    @FXML
    private void dataRadioButtonPressed(ActionEvent event) {
        searchbar.setVisible(false);
        ricercaPerDataBox.setVisible(true);
    }

    @FXML
    private void docenteRadioButtonPressed(ActionEvent event) {
        searchbar.setVisible(true);
        ricercaPerDataBox.setVisible(false);
    }

    @FXML
    private void aulaRadioButtonPressed(ActionEvent event) {
        searchbar.setVisible(true);
        ricercaPerDataBox.setVisible(false);
    }

    @FXML
    private void searchButtonPressed(ActionEvent event) {
    }
    
   
    /*Metodo di servizio x non intasare initialize()*/
    private void initErrorLabels(){
        errorLabelName.setVisible(false);
        errorLabelDocente.setVisible(false);
        errorLabelAula.setVisible(false);
        errorLabelGiorno.setVisible(false);
        errorLabelFineRicorrenza.setVisible(false);
        errorLabelOraInizio.setVisible(false);
        errorLabelOraFine.setVisible(false);
    }
    
    /*METODI TEMPORANEI DI TEST*/
    
    @FXML
    private void provaCardButtonPressed(ActionEvent event) {
        for(int i=0;i<30;i++){
            try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/testmockup/view/CardPrenotazioni.fxml"));
            Parent vista = loader.load();
            
            CardPrenotazioniController cardController = loader.getController();
            cardController.setController(this);
            
            tilePrenotazioni.getChildren().addAll(vista);
        } catch (IOException ex) {
            ex.printStackTrace();
        }
        
        
        }
    }
    
    
   
        
    
    
    
}
