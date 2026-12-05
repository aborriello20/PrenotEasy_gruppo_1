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
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Modality;
import javafx.stage.Stage;
import testmockup.controller.PrenotazioniController;

/**
 * FXML Controller class
 *
 * @author Renyl
 */
public class CardPrenotazioniController implements Initializable {

    /**
     * Initializes the controller class.
     */
    
    private PrenotazioniController controller;
    @FXML
    private Button modificaButton;
    @FXML
    private Button rimuoviButton;
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    
    
    
    
    public void setController(PrenotazioniController controller){
        this.controller=controller;
    }

    @FXML
    private void modificaButtonPressed(ActionEvent event) {
        controller.mostraModificaPrenotazioni();
    }

    @FXML
    private void rimuoviButtonPressed(ActionEvent event) {
        System.out.println("Tasto premuto");
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/testmockup/view/ConfermaEliminazione.fxml"));
            Parent root = loader.load();
            
            ConfermaEliminazioneController controller = loader.getController();
            
            controller.setView("Rimuovi Prenotazione", "Sei sicuro di voler eliminare la prenotazione?","L'operazione è irreversibile e cancellerà tutti i dati associati a questa prenotazione.");
            
            
            
            Stage stage = new Stage();
            stage.setTitle("Conferma Eliminazione");
            stage.setScene(new Scene(root));
        
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.show();
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }
}
