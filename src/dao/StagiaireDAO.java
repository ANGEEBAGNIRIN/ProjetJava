package dao;

import model.StagiaireModel;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import java.sql.*;

public class StagiaireDAO {

    public static ObservableList<StagiaireModel> getAll() {
        ObservableList<StagiaireModel> list = FXCollections.observableArrayList();
        String sql = "SELECT * FROM Stagiaire";
        try(Connection conn = DBConnection.getConnection();
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql)) {
            while(rs.next()){
                list.add(new StagiaireModel(
                    rs.getInt("id"),
                    rs.getString("nom"),
                    rs.getString("filiere"),
                    rs.getString("email"),
                    rs.getString("telephone")
                ));
            }
        } catch(Exception e){ e.printStackTrace(); }
        return list;
    }
}