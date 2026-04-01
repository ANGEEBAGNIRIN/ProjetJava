package controller;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import model.TechnicienModel;
import service.SharedData;
import utils.CSVUtils;

import java.io.File;
import java.util.List;

public class TechniciensController {

    @FXML private TextField txtNom, txtTel;
    @FXML private Button btnAjouter, btnModifier, btnSupprimer, btnExporter, btnImporter;
    @FXML private TableView<TechnicienModel> tableTechniciens;
    @FXML private TableColumn<TechnicienModel, String> colNom, colTel;

    @FXML
    public void initialize() {
        colNom.setCellValueFactory(cell -> cell.getValue().nomProperty());
        colTel.setCellValueFactory(cell -> cell.getValue().telephoneProperty());

        tableTechniciens.setItems(SharedData.getInstance().getTechniciens());

        btnAjouter.setOnAction(e -> addTechnicien());
        btnModifier.setOnAction(e -> modifyTechnicien());
        btnSupprimer.setOnAction(e -> deleteTechnicien());
        btnExporter.setOnAction(e -> exportTechniciens());
        btnImporter.setOnAction(e -> importTechniciens());
    }

    private void addTechnicien() {
        String nom = txtNom.getText();
        String tel = txtTel.getText();

        if (nom.isEmpty() || tel.isEmpty()) {
            showAlert("Erreur", "Veuillez remplir tous les champs.");
            return;
        }

        TechnicienModel newTechnicien = new TechnicienModel(0, nom, tel);  // ID généré par la base
        SharedData.getInstance().addTechnicien(newTechnicien);
        clearFields();
    }

    private void modifyTechnicien() {
        TechnicienModel selectedTechnicien = tableTechniciens.getSelectionModel().getSelectedItem();
        if (selectedTechnicien == null) {
            showAlert("Erreur", "Veuillez sélectionner un technicien.");
            return;
        }

        // Modifiez ici les informations du technicien (par exemple, nom, téléphone)
        selectedTechnicien.setNom(txtNom.getText());
        selectedTechnicien.setTelephone(txtTel.getText());

        SharedData.getInstance().updateTechnicien(selectedTechnicien);
        clearFields();
    }

    private void deleteTechnicien() {
        TechnicienModel selected = tableTechniciens.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert("Erreur", "Veuillez sélectionner un technicien.");
            return;
        }
        SharedData.getInstance().removeTechnicien(selected); // Appel de la méthode removeTechnicien
    }

    private void exportTechniciens() {
        File file = CSVUtils.chooseFileToExport(); // Appel à la méthode pour choisir le fichier
        if (file != null) {
            CSVUtils.exportTechniciens(SharedData.getInstance().getTechniciens(), file.getAbsolutePath());
        }
    }

    private void importTechniciens() {
        File file = CSVUtils.chooseFileToImport(); // Appel à la méthode pour choisir le fichier
        if (file != null) {
            List<TechnicienModel> imported = CSVUtils.importTechniciens(file.getAbsolutePath());
            SharedData.getInstance().getTechniciens().setAll(imported);
        }
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    private void clearFields() {
        txtNom.clear();
        txtTel.clear();
    }
}