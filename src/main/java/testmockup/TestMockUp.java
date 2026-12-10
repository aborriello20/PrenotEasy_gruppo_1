/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package testmockup;

import it.unisa.diem.se.prenoteasygruppo1.model.aule.GestoreAule;
import it.unisa.diem.se.prenoteasygruppo1.model.docenti.GestoreDocenti;
import it.unisa.diem.se.prenoteasygruppo1.model.prenotazioni.GestorePrenotazioni;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import it.unisa.diem.se.prenoteasygruppo1.controller.common.GestoreApplicazione;
import it.unisa.diem.se.prenoteasygruppo1.controller.common.ToolBarController;

/**
 *
 * @author Renyl
 */
public class TestMockUp extends Application {
    
    @Override
    public void start(Stage stage) throws Exception {
        
        GestorePrenotazioni gestorePrenotazioni = new GestorePrenotazioni("prenotazioni.csv");
        GestoreDocenti gestoreDocenti = new GestoreDocenti(gestorePrenotazioni, "docenti.csv");
        GestoreAule gestoreAule = new GestoreAule(gestorePrenotazioni, "aule.csv");
        
        GestoreApplicazione gestoreApplicazione = new GestoreApplicazione(gestorePrenotazioni,gestoreDocenti,gestoreAule);
        
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/it/unisa/diem/se/prenoteasygruppo1/view/common/ToolBar.fxml"));
        Parent root = loader.load();
        
        ToolBarController controller = loader.getController();
        controller.setGestoreApplicazione(gestoreApplicazione);
        
        
        Scene scene = new Scene(root);
        stage.setTitle("PrenotEasy");
        stage.setScene(scene);
        stage.show();
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        launch(args);
    }
    
}
