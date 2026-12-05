/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package testmockup.controller;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.Initializable;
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
    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // TODO
    }    
    
    
    
    public void setController(PrenotazioniController controller){
        this.controller=controller;
    }
}
