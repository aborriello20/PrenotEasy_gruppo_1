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
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.text.Text;
import javafx.stage.Stage;

/**
 * FXML Controller class
 *
 * @author Renyl
 */
public class ConfermaEliminazioneController implements Initializable {
    
    

    @FXML
    private Button annullaEliminazioneButton;
    @FXML
    private Button eliminaDocenteButton;
    @FXML
    private Label titoloLabel;
    @FXML
    private Label domandaLabel;
    @FXML
    private Text descrizioneLabel;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    
    
    
    public void setView(String titolo, String domanda, String descrizione){
        titoloLabel.setText(titolo);
        domandaLabel.setText(domanda);
        descrizioneLabel.setText(descrizione);
    };


    @FXML
    private void annullaEliminazioneButtonPressed(ActionEvent event) {
        chiudiFinestra(event);
    }

    @FXML
    private void eliminaDocenteButtonPressed(ActionEvent event) {
        //ELIMINAZIONE...
        
        chiudiFinestra(event);
        
        
    }
    
    
    
    private void chiudiFinestra(ActionEvent event){
      Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
      stage.close();  
    }
    
}
