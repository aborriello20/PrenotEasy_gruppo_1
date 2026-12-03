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
import javafx.scene.layout.HBox;
import javafx.scene.layout.TilePane;
import javafx.scene.layout.VBox;

/**
 * FXML Controller class
 *
 * @author Renyl
 */
public class DocentiController implements Initializable {
    
    private boolean modalitaModifica;    //indica se il pannello laterale è settato per la modifica o per l'aggiunta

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
    private Button cardPopButton;
    @FXML
    private Label titoloPannelloLaterale;
    @FXML
    private HBox campoEmail;
    @FXML
    private Button confermaButton;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        modalitaModifica=false;
        pannelloLaterale.managedProperty().bind(pannelloLaterale.visibleProperty());

        separatoreLaterale.managedProperty().bind(separatoreLaterale.visibleProperty());

        campoEmail.managedProperty().bind(campoEmail.visibleProperty());
        
        pannelloLaterale.setVisible(false);
        separatoreLaterale.setVisible(false);
    }    


    @FXML
    private void annullaButtonPressed(ActionEvent event) {
        pannelloLaterale.setVisible(false);
        separatoreLaterale.setVisible(false);
    }

    @FXML
    public void aggiungiButtonPressed(ActionEvent event) {
        mostraAggiuntaDocente();
       
    }

    @FXML
    private void aggiungiCards(ActionEvent event) {
        for(int i=0;i<30;i++){
            try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/testmockup/view/DocentiCard.fxml"));
            Parent vista = loader.load();
            
            DocentiCardController cardController = loader.getController();
            cardController.setController(this);
            
            tileDocenti.getChildren().addAll(vista);
        } catch (IOException ex) {
            ex.printStackTrace();
        }
        
        
        }
    }
    
    
    private void mostraAggiuntaDocente() {
        modalitaModifica=false;
        pannelloLaterale.setVisible(true);
        separatoreLaterale.setVisible(true);

        titoloPannelloLaterale.setText("Aggiungi docente");
        confermaButton.setText("Aggiungi");

        campoEmail.setVisible(true);
    }
    
    public void mostraModificaDocente() {
        modalitaModifica=true;
        pannelloLaterale.setVisible(true);
        separatoreLaterale.setVisible(true);

        titoloPannelloLaterale.setText("Modifica docente");
        confermaButton.setText("Salva");

        campoEmail.setVisible(false);
    }

    @FXML
    private void confermaButtonPressed(ActionEvent event) {
        if(modalitaModifica){
        //logica per salvare le modifiche sull'elemento della list
        }else{
        //logica per aggiungere un elemento alla list
        }
    }
    
    
    
    
}
