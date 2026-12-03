/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package testmockup.controller;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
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
    private TilePane tileAule;
    @FXML
    private VBox separatoreLaterale;
    @FXML
    private VBox pannelloLaterale;
    @FXML
    private Label titoloPannelloLaterale;
    @FXML
    private HBox campoCodiceUnivoco;
    @FXML
    private HBox campoPianoEdificio;
    @FXML
    private Button annullaButton;
    @FXML
    private Button confermaButton;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        separatoreLaterale.managedProperty().bind(separatoreLaterale.visibleProperty());
        pannelloLaterale.managedProperty().bind(pannelloLaterale.visibleProperty());
        
        separatoreLaterale.setVisible(false);
        pannelloLaterale.setVisible(false);
        
        modalitaModifica=false;
    }    

    @FXML
    private void aggiungiButtonPressed(ActionEvent event) {
        mostraAggiuntaPrenotazioni();
    }

    @FXML
    private void annullaButtonPressed(ActionEvent event) {
        separatoreLaterale.setVisible(false);
        pannelloLaterale.setVisible(false);
    }

    @FXML
    private void confermaButtonPressed(ActionEvent event) {
        if(modalitaModifica){
        
        }else{
        
        }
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
}
