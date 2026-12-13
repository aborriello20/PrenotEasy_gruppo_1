/**
 * @file Main.java
 * @brief Questo file definisce il punto di ingresso dell'applicazione JavaFX PrenotEasy.
 *
 * @details La classe @c Main estende @c Application e si occupa dell'inizializzazione
 * dei gestori di dominio, del caricamento dei dati persistiti da file CSV,
 * della configurazione del contenitore applicativo e dell'avvio dell'interfaccia
 * grafica principale.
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
import javafx.scene.image.Image;

/**
 * @class Main
 * @brief Classe principale dell'applicazione JavaFX PrenotEasy.
 *
 * @details Gestisce il ciclo di vita iniziale dell'applicazione istanziando
 * @c GestorePrenotazioni, @c GestoreDocenti e @c GestoreAule, caricando i dati
 * dai rispettivi file CSV tramite @c GestoreCaricamenti, aggregando i servizi
 * in @c GestoreApplicazione e caricando la vista principale @c ToolBar.fxml.
 *
 * @see GestoreApplicazione
 * @see ToolBarController
 * @see GestoreCaricamenti
 */
public class Main extends Application {
    
    /**
     * @brief Inizializza i dati applicativi e avvia la finestra principale.
     *
     * @details Crea i gestori per prenotazioni, docenti e aule collegati ai
     * rispettivi file CSV, imposta i risolutori delle prenotazioni e carica i
     * dati tramite @c GestoreCaricamenti. Se il caricamento fallisce, termina
     * l'esecuzione con codice di uscita @c 1 per preservare l'integrità dei
     * file. Altrimenti istanzia @c GestoreApplicazione, carica @c ToolBar.fxml,
     * configura @c ToolBarController e visualizza lo @c Stage principale.
     *
     * @param[in] stage Finestra principale (@c Stage) fornita dal runtime JavaFX.
     *
     * @throws Exception Se si verifica un errore durante il caricamento della
     *                   risorsa FXML o dell'icona dell'applicazione.
     *
     * @pre Le risorse @c ToolBar.fxml e @c icona.png devono essere presenti nel
     *      classpath.
     *
     * @post Se il caricamento dei file CSV ha successo, i gestori risultano
     *       popolati e la finestra principale viene configurata e mostrata.
     * @post Se il caricamento dei dati fallisce, il processo termina con stato @c 1.
     *
     * @see GestoreCaricamenti::carica
     * @see GestoreApplicazione
     * @see ToolBarController
     */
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
     * @brief Punto di ingresso principale del programma Java.
     *
     * @details Avvia il runtime dell'applicazione JavaFX invocando @c launch(args).
     *
     * @param[in] args Argomenti passati da riga di comando.
     */
    public static void main(String[] args) {
        launch(args);
    }
    
}