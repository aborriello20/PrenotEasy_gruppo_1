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
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.control.TreeItem;
import javafx.scene.control.TreeView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.TilePane;
import javafx.scene.layout.VBox;

/**
 * FXML Controller class
 *
 * @author Renyl
 */
public class AuleController implements Initializable {
    private boolean modalitaModifica;

    @FXML
    private Button aggiungiButton;
    @FXML
    private VBox separatoreLaterale;
    @FXML
    private VBox pannelloLaterale;
    @FXML
    private Button annullaButton;
    @FXML
    private Label titoloPannelloLaterale;
    @FXML
    private HBox campoCodiceUnivoco;
    @FXML
    private HBox campoPianoEdificio;
    @FXML
    private Button confermaButton;
    @FXML
    private Button provaCardButton;
    @FXML
    private TreeView<String> treeEdifici;  //String per il test. Non so se saranno String alla fine.
    @FXML
    private VBox codiceUnivocoBox;
    @FXML
    private RadioButton aulaRadioButton;
    @FXML
    private ToggleGroup ricercaRadio;
    @FXML
    private RadioButton capienzaRadioButton;
    @FXML
    private RadioButton dataRadioButton;
    @FXML
    private HBox ricercaPerDataBox;
    @FXML
    private Button searchButton;
    @FXML
    private TextField cercaAulaInput;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        cercaAulaInput.managedProperty().bind(cercaAulaInput.visibleProperty());
        cercaAulaInput.setVisible(true);
        
        
        separatoreLaterale.managedProperty().bind(separatoreLaterale.visibleProperty());
        pannelloLaterale.managedProperty().bind(pannelloLaterale.visibleProperty());
        
        separatoreLaterale.setVisible(false);
        pannelloLaterale.setVisible(false);
        
        modalitaModifica=false;
        
        popolaAlberoTest();
        
        ricercaPerDataBox.managedProperty().bind(ricercaPerDataBox.visibleProperty());
        ricercaPerDataBox.setVisible(false);
    }    

    @FXML
    private void aggiungiButtonPressed(ActionEvent event) {
        mostraAggiuntaAule();
    }

    @FXML
    private void annullaButtonPressed(ActionEvent event) {
        separatoreLaterale.setVisible(false);
        pannelloLaterale.setVisible(false);
    }
    
    
    
    
    private void mostraAggiuntaAule() {
        modalitaModifica=false;
        pannelloLaterale.setVisible(true);
        separatoreLaterale.setVisible(true);

        titoloPannelloLaterale.setText("Aggiungi Aula");
        confermaButton.setText("Aggiungi");

        campoCodiceUnivoco.setVisible(true);
    }
    
    public void mostraModificaAule() {
        modalitaModifica=true;
        pannelloLaterale.setVisible(true);
        separatoreLaterale.setVisible(true);

        titoloPannelloLaterale.setText("Modifica Aula");
        confermaButton.setText("Salva");

        campoPianoEdificio.setVisible(false);
    }

    @FXML
    private void confermaButtonPressed(ActionEvent event) {
        if(modalitaModifica){
        
        }else{
        
        }
    }

    @FXML
    private void provaCard(ActionEvent event) {
    }
    
    

/*
    Metodo di test.
    L'albero qui viene popolato manualmente inserendo esempi.
    Serve metodo per la popolazione automatica dell'albero partendo dall'elenco degli edifici e delle aule.
    Nel nostro modello è presente un'interfaccia adatta a questo scopo.
*/  

private void popolaAlberoTest() {        

    // Nodo principale (non visibile)
    TreeItem<String> root = new TreeItem<>("Edifici");

    // Edificio A
    TreeItem<String> edificioA = new TreeItem<>("Edificio A");

    TreeItem<String> piano0A = new TreeItem<>("Piano 0");
    TreeItem<String> piano1A = new TreeItem<>("Piano 1");
    TreeItem<String> piano2A = new TreeItem<>("Piano 2");

    edificioA.getChildren().addAll(
        piano0A, piano1A, piano2A
    );

    // Edificio B
    TreeItem<String> edificioB = new TreeItem<>("Edificio B");

    TreeItem<String> piano0B = new TreeItem<>("Piano 0");
    TreeItem<String> piano1B = new TreeItem<>("Piano 1");

    edificioB.getChildren().addAll(
        piano0B, piano1B
    );

    // Inserimento degli edifici nel nodo principale
    root.getChildren().addAll(edificioA, edificioB);

    // Assegnazione al TreeView
    treeEdifici.setRoot(root);

    // Nasconde il nodo principale
    treeEdifici.setShowRoot(false);

    // Espande automaticamente gli edifici
    root.getChildren().forEach(edificio -> edificio.setExpanded(true));
}

    @FXML
    private void aulaRadioButtonPressed(ActionEvent event) {
        cercaAulaInput.setVisible(true);
        ricercaPerDataBox.setVisible(false);
        
    }

    @FXML
    private void capienzaRadioButtonPressed(ActionEvent event) {
        cercaAulaInput.setVisible(true);
        ricercaPerDataBox.setVisible(false);
    }

    @FXML
    private void dataRadioButtonPressed(ActionEvent event) {
        ricercaPerDataBox.setVisible(true);
        cercaAulaInput.setVisible(false);
    }

    @FXML
    private void searchButtonPressed(ActionEvent event) {
    }






    
}
