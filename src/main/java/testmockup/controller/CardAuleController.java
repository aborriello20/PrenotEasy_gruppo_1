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
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.stage.Modality;
import javafx.stage.Stage;

/**
 * FXML Controller class
 *
 * @author Renyl
 */
public class CardAuleController implements Initializable {
    
    private AuleController auleController;
    
    @FXML
    private Label nomeLabel;
    @FXML
    private Label codiceUnivocoLabel;
    @FXML
    private Label edificioLabel;
    @FXML
    private Label pianoLabel;
    @FXML
    private Label capienzaLabel;
    @FXML
    private Button prenotazioniButton;
    @FXML
    private Button modificaButton;
    @FXML
    private Button rimuoviButton;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    } 
    
    public void setAuleController(AuleController controller){
        this.auleController=controller;
    }
    
    

    
    
    @FXML
    private void prenotazioniButtonPressed(ActionEvent event) {
        System.out.println("Premuto");
        if(auleController !=null){
            auleController.apriPrenotazioni(event);
            
        }
    }

    @FXML
    private void modificaButtonPressed(ActionEvent event) {
        auleController.mostraModificaAule();
    }
    


    @FXML
    private void rimuoviButtonPressed(ActionEvent event) {
        System.out.println("Tasto premuto");
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/testmockup/view/ConfermaEliminazione.fxml"));
            Parent root = loader.load();
            
            ConfermaEliminazioneController controller = loader.getController();
            
            controller.setView("Rimuovi Aula", "Sei sicuro di voler eliminare l'aula?","L'operazione è irreversibile e cancellerà tutti i dati e le prenotazioni associati a questa aula.");
            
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
