/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package it.unisa.diem.se.prenoteasygruppo1;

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
import it.unisa.diem.se.prenoteasygruppo1.model.persistenza.GestoreCaricamenti;
import static javafx.application.Application.launch;
import javafx.scene.image.Image;

/**
 *
 * @author Renyl
 */
public class Main extends Application {
    
    @Override
    public void start(Stage stage) throws Exception {
        
        String fileDocenti="docenti.csv";
        String filePrenotazioni="prenotazioni.csv";
        String fileAule="aule.csv";
        
        GestorePrenotazioni gestorePrenotazioni = new GestorePrenotazioni(filePrenotazioni);
        GestoreDocenti gestoreDocenti = new GestoreDocenti(gestorePrenotazioni, fileDocenti);
        GestoreAule gestoreAule = new GestoreAule(gestorePrenotazioni, fileAule);
        
        gestorePrenotazioni.setRisolutori(gestoreAule, gestoreDocenti);
        boolean recuperoDati = GestoreCaricamenti.carica(fileDocenti, gestoreDocenti)
                  && GestoreCaricamenti.carica(fileAule, gestoreAule)
                  && GestoreCaricamenti.carica(filePrenotazioni, gestorePrenotazioni);
        
        if (recuperoDati==false) {
            System.out.println("Caricamento dei dati fallito: avvio annullato, i file non sono stati modificati, così da mantenerne l'integrità.");
            System.exit(1);
        }
        
        GestoreApplicazione gestoreApplicazione = new GestoreApplicazione(gestorePrenotazioni,gestoreDocenti,gestoreAule);
        
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/it/unisa/diem/se/prenoteasygruppo1/view/common/ToolBar.fxml"));
        Parent root = loader.load();
        
        ToolBarController controller = loader.getController();
        controller.setGestoreApplicazione(gestoreApplicazione);
        
        
        Scene scene = new Scene(root);
        stage.setTitle("PrenotEasy");
        stage.getIcons().add( new Image(getClass().getResourceAsStream("/it/unisa/diem/se/prenoteasygruppo1/view/immagini/icona.png")) );
        stage.setScene(scene);
        stage.setMaximized(true);
        stage.setFullScreen(true);
        stage.setResizable(false);
        stage.show();
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        launch(args);
    }
    
}
