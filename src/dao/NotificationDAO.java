package dao;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import model.NotificationModel;

import java.sql.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class NotificationDAO {

    private static final ObservableList<NotificationModel> notifications = FXCollections.observableArrayList();

    public static ObservableList<NotificationModel> getObservableList() {
        loadNotifications();
        return notifications;
    }

    private static void loadNotifications() {
        notifications.clear();
        String sql = "SELECT * FROM Notification ORDER BY dateCreation DESC";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                notifications.add(new NotificationModel(
                        rs.getInt("id"),
                        rs.getString("clientNom"),
                        rs.getString("clientTel"),
                        rs.getString("lieu"),
                        rs.getString("probleme"),
                        rs.getString("solution"),
                        rs.getString("statut"),
                        rs.getInt("technicienId"),
                        rs.getString("technicienNom"),
                        rs.getTimestamp("dateCreation").toString()
                ));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void insert(String clientNom, String clientTel, String lieu, String probleme,
                              String solution, String statut, int technicienId, String technicienNom) {

        String sql = "INSERT INTO Notification (clientNom, clientTel, lieu, probleme, solution, statut, technicienId, technicienNom, dateCreation) VALUES (?,?,?,?,?,?,?,?,?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            String now = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));

            ps.setString(1, clientNom);
            ps.setString(2, clientTel);
            ps.setString(3, lieu);
            ps.setString(4, probleme);
            ps.setString(5, solution);
            ps.setString(6, statut);
            ps.setInt(7, technicienId);
            ps.setString(8, technicienNom);
            ps.setString(9, now);

            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();
            int id = 0;
            if (rs.next()) id = rs.getInt(1);

            notifications.add(new NotificationModel(id, clientNom, clientTel, lieu, probleme, solution, statut, technicienId, technicienNom, now));

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}