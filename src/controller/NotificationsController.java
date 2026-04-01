package controller;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.text.Text;
import javafx.util.Duration;
import model.NotificationModel;
import service.DatabaseService;
import service.SharedData;

public class NotificationsController {

    @FXML private TableView<NotificationModel> tableNotifications;
    @FXML private TableColumn<NotificationModel, String> colExpediteur;
    @FXML private TableColumn<NotificationModel, String> colMessage;
    @FXML private TableColumn<NotificationModel, String> colDate;
    @FXML private Button btnMarquerLues, btnSupprimer, btnActualiser;

    private int technicienId = 1; // ID du technicien connecté

    @FXML
    public void initialize() {
        // Liaison des colonnes avec les propriétés
        colExpediteur.setCellValueFactory(cell -> cell.getValue().clientNomProperty());
        colMessage.setCellValueFactory(cell -> cell.getValue().fullMessageProperty());
        colDate.setCellValueFactory(cell -> cell.getValue().dateCreationProperty());

        // Affichage du message multiligne
        colMessage.setCellFactory(tc -> new TableCell<>() {
            private final Text text = new Text();
            {
                text.wrappingWidthProperty().bind(tc.widthProperty().subtract(10));
                setGraphic(text);
            }
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) setGraphic(null);
                else {
                    text.setText(item);
                    setGraphic(text);
                }
            }
        });

        ObservableList<NotificationModel> list = SharedData.getInstance().getNotifications();
        tableNotifications.setItems(list);

        // Charger les notifications pour le technicien connecté
        SharedData.getInstance().loadNotifications(technicienId);

        // Actions des boutons
        btnActualiser.setOnAction(e -> SharedData.getInstance().loadNotifications(technicienId));
        btnMarquerLues.setOnAction(e -> markAsRead());
        btnSupprimer.setOnAction(e -> deleteSelected());

        // Rafraîchissement automatique toutes les 5 secondes
        Timeline timeline = new Timeline(new KeyFrame(Duration.seconds(5),
                e -> SharedData.getInstance().loadNotifications(technicienId)));
        timeline.setCycleCount(Timeline.INDEFINITE);
        timeline.play();
    }

    // Marquer la notification comme lue
    private void markAsRead() {
        NotificationModel selected = tableNotifications.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert("Erreur", "Veuillez sélectionner une notification.");
            return;
        }
        DatabaseService.markNotificationAsRead(selected.getId());
        selected.setStatut("LU");
        tableNotifications.refresh();
    }

    // Supprimer la notification sélectionnée
    private void deleteSelected() {
        NotificationModel selected = tableNotifications.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert("Erreur", "Veuillez sélectionner une notification.");
            return;
        }
        DatabaseService.deleteNotification(selected.getId());
        tableNotifications.getItems().remove(selected);
    }

    // Afficher une alerte
    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}