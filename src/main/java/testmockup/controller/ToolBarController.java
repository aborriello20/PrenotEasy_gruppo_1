/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package testmockup.controller;

import testmockup.controller.MenuController;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.layout.BorderPane;

/**
 * FXML Controller class
 *
 * @author Renyl
 */
public class ToolBarController implements Initializable {

    @FXML
    private BorderPane mainBorderPane;
    @FXML
    private Button prenotazioniButton;
    @FXML
    private Button homeButton;
    @FXML
    private Button docentiButton;
    @FXML
    private Button auleButton;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        caricaVista("Menu.fxml");
    }

    @FXML
    public void apriPrenotazioni(ActionEvent event) {
        caricaVista("Prenotazioni.fxml");
    }

    @FXML
    public void apriHome(ActionEvent event) {
        caricaVista("Menu.fxml");
    }

    private void caricaVista(String fxml) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/testmockup/view/" + fxml));
            Parent vista = loader.load();

            Object controller = loader.getController();
            if (controller instanceof MenuController) {
                ((MenuController) controller).setToolBarController(this);
            } else if (controller instanceof AuleController){
                ((AuleController) controller).setToolBarController(this);
            } else if (controller instanceof DocentiController){
                ((DocentiController) controller).setToolBarController(this);
            }

            mainBorderPane.setCenter(vista);
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }

    @FXML
    public void apriDocenti(ActionEvent event) {
        caricaVista("Docenti.fxml");
    }

    @FXML
    public void apriAule(ActionEvent event) {
        caricaVista("Aule.fxml");
    }
}
