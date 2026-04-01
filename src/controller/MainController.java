package controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.layout.StackPane;
import javafx.scene.control.Button;
import javafx.stage.Stage;
import model.User;
import service.Session;

import java.io.IOException;

public class MainController {

    @FXML private StackPane contentPane;

    @FXML private Button btnDashboard;
    @FXML private Button btnInterventions;
    @FXML private Button btnTechniciens;
    @FXML private Button btnStagiaires;
    @FXML private Button btnNotifications;
    @FXML private Button btnLogout;

    private Stage stage;

    // Méthode pour recevoir le Stage depuis LoginController
    public void setStage(Stage stage) {
        this.stage = stage;
        this.stage.setMinWidth(1000);
        this.stage.setMinHeight(700);
    }

    @FXML
    public void initialize() {
        User user = Session.getUser();
        if (user == null) {
            redirectToLogin();
            return;
        }

        boolean isAdmin = "ADMIN".equals(user.getRole());
        btnTechniciens.setDisable(!isAdmin);
        btnStagiaires.setDisable(!isAdmin);

        loadView("Dashboard.fxml");

        btnDashboard.setOnAction(e -> loadView("Dashboard.fxml"));
        btnInterventions.setOnAction(e -> loadView("Interventions.fxml"));
        btnTechniciens.setOnAction(e -> loadView("Techniciens.fxml"));
        btnStagiaires.setOnAction(e -> loadView("Stagiaires.fxml"));
        btnNotifications.setOnAction(e -> loadView("Notifications.fxml"));
        btnLogout.setOnAction(e -> logout());
    }

    private void loadView(String fxmlFile) {
        try {
            Node view = FXMLLoader.load(getClass().getResource("/view/" + fxmlFile));
            contentPane.getChildren().setAll(view);
        } catch (IOException e) {
            e.printStackTrace();
            System.err.println("Erreur chargement vue : " + fxmlFile);
        }
    }

    private void logout() {
        Session.setUser(null);
        redirectToLogin();
    }

    private void redirectToLogin() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/Login.fxml"));
            stage.setScene(new javafx.scene.Scene(loader.load()));
            stage.centerOnScreen();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}