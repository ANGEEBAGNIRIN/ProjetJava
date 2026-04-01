package service;

import model.InterventionModel;
import model.NotificationModel;
import model.StagiaireModel;
import model.TechnicienModel;
import dao.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DatabaseService {

    // ====================== TECHNICIENS ======================
    public static List<TechnicienModel> getAllTechniciens() {
        List<TechnicienModel> list = new ArrayList<>();
        String sql = "SELECT * FROM Technicien";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                list.add(new TechnicienModel(
                        rs.getInt("id"),
                        rs.getString("nom"),
                        rs.getString("telephone")
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    public static void addTechnicien(String nom, String telephone) {
        String sql = "INSERT INTO Technicien (nom, telephone) VALUES (?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, nom);
            ps.setString(2, telephone);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void deleteTechnicien(int id) {
        String sql = "DELETE FROM Technicien WHERE id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Ajout de la méthode updateTechnicien
    public static void updateTechnicien(TechnicienModel technicien) {
        String sql = "UPDATE Technicien SET nom = ?, telephone = ? WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, technicien.getNom());
            ps.setString(2, technicien.getTelephone());
            ps.setInt(3, technicien.getId());
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // ====================== INTERVENTIONS ======================
    public static List<InterventionModel> getAllInterventions() {
        List<InterventionModel> list = new ArrayList<>();
        String sql = "SELECT * FROM Intervention";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                list.add(new InterventionModel(
                        rs.getInt("id"),
                        rs.getString("clientNom"),
                        rs.getString("clientTel"),
                        rs.getString("lieu"),
                        rs.getString("probleme"),
                        rs.getString("solution"),
                        rs.getString("statut"),
                        rs.getInt("technicienId"),
                        rs.getString("technicienNom"),
                        rs.getString("dateCreation")
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    public static void addIntervention(String clientNom, String clientTel, String lieu,
                                        String probleme, String solution, String statut,
                                        int technicienId, String technicienNom) {
        String sql = """
            INSERT INTO Intervention (clientNom, clientTel, lieu, probleme, solution, statut, technicienId, technicienNom, dateCreation)
            VALUES (?, ?, ?, ?, ?, ?, ?, ?, NOW())
        """;
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, clientNom);
            ps.setString(2, clientTel);
            ps.setString(3, lieu);
            ps.setString(4, probleme);
            ps.setString(5, solution);
            ps.setString(6, statut);
            ps.setInt(7, technicienId);
            ps.setString(8, technicienNom);

            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // ====================== NOTIFICATIONS ======================
    public static void addNotification(NotificationModel notification) {
        String sql = """
            INSERT INTO Notification (clientNom, clientTel, lieu, probleme, solution, statut, technicienId, technicienNom, dateCreation)
            VALUES (?, ?, ?, ?, ?, ?, ?, ?, NOW())
        """;
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, notification.getClientNom());
            ps.setString(2, notification.getClientTel());
            ps.setString(3, notification.getLieu());
            ps.setString(4, notification.getProbleme());
            ps.setString(5, notification.getSolution());
            ps.setString(6, notification.getStatut());
            ps.setInt(7, notification.getTechnicienId());
            ps.setString(8, notification.getTechnicienNom());

            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static List<NotificationModel> getNotificationsByTechnicien(int technicienId) {
        List<NotificationModel> notifications = new ArrayList<>();
        String sql = "SELECT * FROM Notification WHERE technicienId = ? ORDER BY dateCreation DESC";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, technicienId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                NotificationModel notification = new NotificationModel(
                        rs.getInt("id"),
                        rs.getString("clientNom"),
                        rs.getString("clientTel"),
                        rs.getString("lieu"),
                        rs.getString("probleme"),
                        rs.getString("solution"),
                        rs.getString("statut"),
                        rs.getInt("technicienId"),
                        rs.getString("technicienNom"),
                        rs.getString("dateCreation")
                );
                notifications.add(notification);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return notifications;
    }

    public static void markNotificationAsRead(int notificationId) {
        String sql = "UPDATE Notification SET statut = 'LU' WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, notificationId);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void deleteNotification(int notificationId) {
        String sql = "DELETE FROM Notification WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, notificationId);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // ====================== STAGIAIRES ======================
    public static List<StagiaireModel> getAllStagiaires() {
        List<StagiaireModel> list = new ArrayList<>();
        String sql = "SELECT * FROM Stagiaire";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                list.add(new StagiaireModel(
                        rs.getInt("id"),
                        rs.getString("nom"),
                        rs.getString("filiere"),
                        rs.getString("email"),
                        rs.getString("telephone")
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }

    public static void addStagiaire(String nom, String filiere, String email, String telephone) {
        String sql = "INSERT INTO Stagiaire (nom, filiere, email, telephone) VALUES (?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, nom);
            ps.setString(2, filiere);
            ps.setString(3, email);
            ps.setString(4, telephone);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void deleteStagiaire(int id) {
        String sql = "DELETE FROM Stagiaire WHERE id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}