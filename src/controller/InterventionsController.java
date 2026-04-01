package controller;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import model.InterventionModel;
import model.TechnicienModel;
import service.SharedData;

import java.text.SimpleDateFormat;
import java.util.Date;

public class InterventionsController {

    @FXML private TextField txtClientNom, txtClientTel, txtLieu, txtProbleme, txtSolution;
    @FXML private ComboBox<String> comboStatut;
    @FXML private ComboBox<TechnicienModel> comboTechnicien;
    @FXML private DatePicker dateIntervention;

    @FXML private Button btnAjouter, btnEnvoyer, btnExporterCSV, btnImporterCSV;

    @FXML private TableView<InterventionModel> tableInterventions;
    @FXML private TableColumn<InterventionModel, String> colClient, colTel, colLieu, colProbleme,
            colSolution, colStatut, colTechnicien, colDate;

    @FXML
    public void initialize() {
        colClient.setCellValueFactory(cell -> cell.getValue().clientNomProperty());
        colTel.setCellValueFactory(cell -> cell.getValue().clientTelProperty());
        colLieu.setCellValueFactory(cell -> cell.getValue().lieuProperty());
        colProbleme.setCellValueFactory(cell -> cell.getValue().problemeProperty());
        colSolution.setCellValueFactory(cell -> cell.getValue().solutionProperty());
        colStatut.setCellValueFactory(cell -> cell.getValue().statutProperty());
        colTechnicien.setCellValueFactory(cell -> cell.getValue().technicienNomProperty());
        colDate.setCellValueFactory(cell -> cell.getValue().dateCreationProperty());

        tableInterventions.setItems(SharedData.getInstance().getInterventions());
        comboStatut.setItems(FXCollections.observableArrayList("En attente", "En cours", "Terminé"));
        comboTechnicien.setItems(SharedData.getInstance().getTechniciens());

        btnAjouter.setOnAction(e -> ajouterIntervention());
        btnEnvoyer.setOnAction(e -> envoyerNotification());
        btnExporterCSV.setOnAction(e -> exportInterventions());
        btnImporterCSV.setOnAction(e -> importInterventions());
    }

    private void ajouterIntervention() {
        TechnicienModel tech = comboTechnicien.getValue();
        String clientNom = txtClientNom.getText();
        String clientTel = txtClientTel.getText();
        String statut = comboStatut.getValue();

        if (clientNom.isEmpty() || clientTel.isEmpty() || tech == null || statut == null) {
            showAlert("Erreur", "Veuillez remplir tous les champs obligatoires !");
            return;
        }

        // Utilisation de la date actuelle
        String currentDate = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());

        InterventionModel intervention = new InterventionModel(
                0,  // ID généré par la base de données ou autre logique
                clientNom,
                clientTel,
                txtLieu.getText(),
                txtProbleme.getText(),
                txtSolution.getText(),
                statut,
                tech.getId(),
                tech.getNom(),
                currentDate // Date actuelle
        );

        SharedData.getInstance().addIntervention(intervention, tech.getId());
        clearForm();
    }

    private void envoyerNotification() {
        InterventionModel selected = tableInterventions.getSelectionModel().getSelectedItem();
        TechnicienModel tech = comboTechnicien.getValue();

        if (selected == null || tech == null) {
            showAlert("Erreur", "Veuillez sélectionner une intervention et un technicien.");
            return;
        }

        // Envoi de la notification
        SharedData.getInstance().sendNotificationToTechnicien(tech.getId(), selected);

        showAlert("Succès", "Notification envoyée à " + tech.getNom());
    }

    private void exportInterventions() {
        // Implémentation pour l'exportation CSV
    }

    private void importInterventions() {
        // Implémentation pour l'importation CSV
    }

    private void clearForm() {
        txtClientNom.clear();
        txtClientTel.clear();
        txtLieu.clear();
        txtProbleme.clear();
        txtSolution.clear();
        comboStatut.setValue(null);
        comboTechnicien.setValue(null);
        dateIntervention.setValue(null);
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}