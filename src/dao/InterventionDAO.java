package dao;

import model.InterventionModel;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.sql.*;

public class InterventionDAO {

    public static ObservableList<InterventionModel> getAll() {
        ObservableList<InterventionModel> list = FXCollections.observableArrayList();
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
                        rs.getString("dateCreation") // Date récupérée de la base
                ));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public static void add(String clientNom, String clientTel, String lieu,
                           String probleme, String solution, String statut, String technicienNom) {

        String sql = "INSERT INTO Intervention (clientNom, clientTel, lieu, probleme, solution, statut, technicienNom) VALUES (?,?,?,?,?,?,?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, clientNom);
            ps.setString(2, clientTel);
            ps.setString(3, lieu);
            ps.setString(4, probleme);
            ps.setString(5, solution);
            ps.setString(6, statut);
            ps.setString(7, technicienNom);

            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}