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
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.stage.Modality;
import javafx.stage.Stage;

/**
 * FXML Controller class
 *
 * @author Renyl
 */
public class DocentiCardController implements Initializable {
    
    private DocentiController controller;

    @FXML
    private Button prenotazioniButton;
    @FXML
    private Button modificaDocenteButton;
    @FXML
    private Button eliminaDocenteButton;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        
    }    
    
    public void setController(DocentiController controller){
        this.controller=controller;
    }


    @FXML
    private void cercaPrenotazionePerDocente(ActionEvent event) {
        System.out.println("Premuto");
        if(controller !=null){
            controller.apriPrenotazioni(event);
        }
    }

    @FXML
    private void modificaDocenteButtonPressed(ActionEvent event) {
        controller.mostraModificaDocente();
    }

    @FXML
    private void eliminaDocenteButtonPressed(ActionEvent event) {
        System.out.println("Tasto premuto");
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/testmockup/view/ConfermaEliminazione.fxml"));
            Parent root = loader.load();
            
            ConfermaEliminazioneController controller = loader.getController();
            
            controller.setView("Rimuovi Docente", "Sei sicuro di voler eliminare il docente?","L'operazione è irreversibile e cancellerà tutti i dati e le prenotazioni associati a questo docente.");
            
            
            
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
