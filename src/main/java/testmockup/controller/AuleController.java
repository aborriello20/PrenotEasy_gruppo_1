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
    private ToolBarController toolBarController;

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
    @FXML
    private Label errorLabelRicercaPerData;
    @FXML
    private Label errorLabelCodiceUnivoco;
    @FXML
    private Label errorLabelNome;
    @FXML
    private Label errorLabelEdificio;
    @FXML
    private Label errorLabelPiano;
    @FXML
    private Label errorLabelCapienza;
    @FXML
    private TilePane tileAule;
    


    /**
     * Initializes the controller class.
     */
    public void setToolBarController(ToolBarController toolBarController){
        this.toolBarController=toolBarController;
    }
    
    public void apriPrenotazioni(ActionEvent event){
     if(toolBarController !=null){
         toolBarController.apriPrenotazioni(event);
     }   
    }
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        initErrorLabels();
        
        campoPianoEdificio.managedProperty().bind(campoPianoEdificio.visibleProperty());
        campoPianoEdificio.setVisible(true);
        
        cercaAulaInput.managedProperty().bind(cercaAulaInput.visibleProperty());
        cercaAulaInput.setVisible(true);
         
        separatoreLaterale.managedProperty().bind(separatoreLaterale.visibleProperty());
        separatoreLaterale.setVisible(false);
        
        pannelloLaterale.managedProperty().bind(pannelloLaterale.visibleProperty());
        pannelloLaterale.setVisible(false);
        
        ricercaPerDataBox.managedProperty().bind(ricercaPerDataBox.visibleProperty());
        ricercaPerDataBox.setVisible(false);
        
        modalitaModifica=false;
        
        
        
        popolaAlberoTest();
    }    

    
    @FXML
    private void aggiungiButtonPressed(ActionEvent event) {
        mostraAggiuntaAule();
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
        //Implementazione per la modifica
        }else{
        //Implementazione per l'aggiunta
        }
    }
    
    @FXML
    private void annullaButtonPressed(ActionEvent event) {
        separatoreLaterale.setVisible(false);
        pannelloLaterale.setVisible(false);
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



    private void initErrorLabels(){
        errorLabelRicercaPerData.setVisible(false);
        errorLabelCodiceUnivoco.setVisible(false);
        errorLabelNome.setVisible(false);
        errorLabelEdificio.setVisible(false);
        errorLabelPiano.setVisible(false);
        errorLabelCapienza.setVisible(false);
    }

        /*METODI TEMPORANEI DI TEST*/
    
    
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
    private void provaCard(ActionEvent event) {
        for(int i=0;i<30;i++){
            try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/testmockup/view/CardAule.fxml"));
            Parent vista = loader.load();
            
            CardAuleController cardController = loader.getController();
            cardController.setAuleController(this);   
            tileAule.getChildren().addAll(vista);
        } catch (IOException ex) {
            ex.printStackTrace();
        }
        
        
        }
    }
}
