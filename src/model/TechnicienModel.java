package model;

import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;

public class TechnicienModel {

    private final SimpleIntegerProperty id;
    private final SimpleStringProperty nom;
    private final SimpleStringProperty telephone;

    public TechnicienModel(int id, String nom, String telephone) {
        this.id = new SimpleIntegerProperty(id);
        this.nom = new SimpleStringProperty(nom);
        this.telephone = new SimpleStringProperty(telephone);
    }

    // Getters
    public int getId() { return id.get(); }
    public String getNom() { return nom.get(); }
    public String getTelephone() { return telephone.get(); }

    // Setters
    public void setNom(String nom) { this.nom.set(nom); }
    public void setTelephone(String telephone) { this.telephone.set(telephone); }

    // Properties JavaFX
    public SimpleIntegerProperty idProperty() { return id; }
    public SimpleStringProperty nomProperty() { return nom; }
    public SimpleStringProperty telephoneProperty() { return telephone; }

    @Override
    public String toString() {
        return nom.get(); // Affiche le nom dans les ComboBox
    }
}