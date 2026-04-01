package controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import model.User;
import service.Session;
import dao.UserDAO;

import java.io.IOException;

public class LoginController {

    @FXML private ComboBox<String> roleCombo;
    @FXML private TextField usernameField;
    @FXML private PasswordField passwordField;
    @FXML private Button loginButton;
    @FXML private Label errorLabel;

    @FXML
    public void initialize() {
        // Ajouter les rôles dans la combo
        roleCombo.getItems().addAll("ADMIN", "TECHNICIEN");

        // Action du bouton login
        loginButton.setOnAction(e -> handleLogin());

        // Entrée clavier (Enter) sur le passwordField
        passwordField.setOnAction(e -> handleLogin());

        // Masquer le label d'erreur au départ
        errorLabel.setVisible(false);
    }

    private void handleLogin() {
        errorLabel.setVisible(false);

        String username = usernameField.getText().trim();
        String password = passwordField.getText().trim();
        String role = roleCombo.getValue();

        if (username.isEmpty() || password.isEmpty() || role == null) {
            showError("Veuillez remplir tous les champs.");
            return;
        }

        User user = UserDAO.findByUsernameAndRole(username, role);

        if (user != null && user.getPassword().equals(password)) {
            Session.setUser(user);
            openMainWindow(user);
        } else {
            showError("Identifiants ou rôle incorrects.");
        }
    }

    private void openMainWindow(User user) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/Main.fxml"));
            Parent root = loader.load();

            // Récupérer le controller de Main.fxml
            controller.MainController mainController = loader.getController();

            // Récupérer le Stage actuel
            Stage stage = (Stage) loginButton.getScene().getWindow();

            // Passer le Stage au MainController
            mainController.setStage(stage);

            // Configurer et afficher la scène principale
            stage.setTitle("Gestion Interventions - " + user.getRole());
            stage.setScene(new Scene(root, 1200, 800));
            stage.centerOnScreen();
        } catch (IOException e) {
            e.printStackTrace();
            showError("Erreur lors du chargement de l'application.");
        }
    }

    private void showError(String message) {
        errorLabel.setText(message);
        errorLabel.setVisible(true);
    }
}