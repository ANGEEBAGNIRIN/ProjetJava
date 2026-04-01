package service;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import model.InterventionModel;
import model.NotificationModel;
import model.StagiaireModel;
import model.TechnicienModel;

public class SharedData {

    private static SharedData instance;

    private final ObservableList<TechnicienModel> techniciens;
    private final ObservableList<StagiaireModel> stagiaires;
    private final ObservableList<InterventionModel> interventions;
    private final ObservableList<NotificationModel> notifications;

    private SharedData() {
        techniciens = FXCollections.observableArrayList();
        stagiaires = FXCollections.observableArrayList();
        interventions = FXCollections.observableArrayList();
        notifications = FXCollections.observableArrayList();
    }

    public static SharedData getInstance() {
        if (instance == null) instance = new SharedData();
        return instance;
    }

    // ================== MÉTHODE DE CHARGEMENT ==================
    public void loadAll() {
        techniciens.setAll(DatabaseService.getAllTechniciens());
        stagiaires.setAll(DatabaseService.getAllStagiaires());
        interventions.setAll(DatabaseService.getAllInterventions());
        // Notifications sont chargées par technicien individuellement
    }

    // ================== GETTERS ==================
    public ObservableList<TechnicienModel> getTechniciens() { return techniciens; }
    public ObservableList<StagiaireModel> getStagiaires() { return stagiaires; }
    public ObservableList<InterventionModel> getInterventions() { return interventions; }
    public ObservableList<NotificationModel> getNotifications() { return notifications; }

    // ================== STAGIAIRES ==================
    public void addStagiaire(StagiaireModel s) {
        DatabaseService.addStagiaire(s.getNom(), s.getFiliere(), s.getEmail(), s.getTelephone());
        stagiaires.setAll(DatabaseService.getAllStagiaires());
    }

    public void removeStagiaire(StagiaireModel s) {
        DatabaseService.deleteStagiaire(s.getId());
        stagiaires.setAll(DatabaseService.getAllStagiaires());
    }

    // ================== TECHNICIENS ==================
    public void addTechnicien(TechnicienModel t) {
        DatabaseService.addTechnicien(t.getNom(), t.getTelephone());
        techniciens.setAll(DatabaseService.getAllTechniciens());
    }

    public void removeTechnicien(TechnicienModel t) {
        DatabaseService.deleteTechnicien(t.getId());
        techniciens.setAll(DatabaseService.getAllTechniciens());
    }

    public void updateTechnicien(TechnicienModel technicien) {
        DatabaseService.updateTechnicien(technicien);  // Assure-toi que la méthode updateTechnicien existe dans DatabaseService
        techniciens.setAll(DatabaseService.getAllTechniciens());
    }

    // ================== INTERVENTIONS ==================
    public void addIntervention(InterventionModel intervention, int technicienId) {
        DatabaseService.addIntervention(
                intervention.getClientNom(),
                intervention.getClientTel(),
                intervention.getLieu(),
                intervention.getProbleme(),
                intervention.getSolution(),
                intervention.getStatut(),
                technicienId,
                intervention.getTechnicienNom()
        );
        interventions.setAll(DatabaseService.getAllInterventions());
        loadNotifications(technicienId);

        // Envoi de la notification après ajout de l'intervention
        sendNotificationToTechnicien(technicienId, intervention);
    }

    // ================== NOTIFICATIONS ==================
    public void sendNotificationToTechnicien(int technicienId, InterventionModel intervention) {
        // Création de la notification
        NotificationModel notification = new NotificationModel(
            0, // ID généré automatiquement
            intervention.getClientNom(),
            intervention.getClientTel(),
            intervention.getLieu(),
            intervention.getProbleme(),
            intervention.getSolution(),
            "Non Lu", // Statut de notification
            technicienId,
            intervention.getTechnicienNom(),
            "" // Date à générer ou à utiliser la date actuelle
        );

        // Ajouter la notification dans la base de données
        DatabaseService.addNotification(notification);

        // Charger les notifications du technicien
        loadNotifications(technicienId);
    }

    public void loadNotifications(int technicienId) {
        notifications.setAll(DatabaseService.getNotificationsByTechnicien(technicienId));
    }

    public void markNotificationAsRead(int id) {
        DatabaseService.markNotificationAsRead(id);
        // Mettre à jour la liste après lecture
        notifications.removeIf(n -> n.getId() == id);
    }

    public void deleteNotification(int id) {
        DatabaseService.deleteNotification(id);
        notifications.removeIf(n -> n.getId() == id);
    }
}