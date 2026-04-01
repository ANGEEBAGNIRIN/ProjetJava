package dao;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import model.TechnicienModel;
import java.sql.*;

public class TechnicienDAO {

    private static final ObservableList<TechnicienModel> techniciens = FXCollections.observableArrayList();

    public static ObservableList<TechnicienModel> getObservableList() {
        loadFromDatabase();
        return techniciens;
    }

    private static void loadFromDatabase() {
        techniciens.clear();
        String sql = "SELECT * FROM Technicien";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                techniciens.add(new TechnicienModel(
                        rs.getInt("id"),
                        rs.getString("nom"),
                        rs.getString("telephone")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void insert(String nom, String telephone) {
        String sql = "INSERT INTO Technicien(nom, telephone) VALUES (?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, nom);
            ps.setString(2, telephone);
            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();
            int id = 0;
            if (rs.next()) id = rs.getInt(1);

            techniciens.add(new TechnicienModel(id, nom, telephone));

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}