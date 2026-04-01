package controller;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import model.StagiaireModel;
import service.SharedData;

public class StagiairesController {

    @FXML private TableView<StagiaireModel> tableStagiaires;
    @FXML private TableColumn<StagiaireModel, String> colNom, colFiliere, colEmail, colTelephone; // Renommé colTel en colTelephone
    @FXML private Button btnSupprimer;

    @FXML
    public void initialize() {
        colNom.setCellValueFactory(cell -> cell.getValue().nomProperty());
        colFiliere.setCellValueFactory(cell -> cell.getValue().filiereProperty());
        colEmail.setCellValueFactory(cell -> cell.getValue().emailProperty());
        colTelephone.setCellValueFactory(cell -> cell.getValue().telephoneProperty()); // Correspond à colTelephone

        tableStagiaires.setItems(SharedData.getInstance().getStagiaires());

        btnSupprimer.setOnAction(e -> deleteStagiaire());
    }

    private void deleteStagiaire() {
        StagiaireModel selected = tableStagiaires.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert("Erreur", "Veuillez sélectionner un stagiaire.");
            return;
        }
        SharedData.getInstance().removeStagiaire(selected); // Appel de la méthode removeStagiaire
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}