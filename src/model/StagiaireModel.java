package model;

import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;

public class StagiaireModel {

    private final SimpleIntegerProperty id;
    private final SimpleStringProperty nom;
    private final SimpleStringProperty filiere;
    private final SimpleStringProperty email;
    private final SimpleStringProperty telephone;

    public StagiaireModel(int id, String nom, String filiere, String email, String telephone) {
        this.id = new SimpleIntegerProperty(id);
        this.nom = new SimpleStringProperty(nom);
        this.filiere = new SimpleStringProperty(filiere);
        this.email = new SimpleStringProperty(email);
        this.telephone = new SimpleStringProperty(telephone);
    }

    // ===== Getters =====
    public int getId() { return id.get(); }
    public String getNom() { return nom.get(); }
    public String getFiliere() { return filiere.get(); }
    public String getEmail() { return email.get(); }
    public String getTelephone() { return telephone.get(); }

    // ===== Properties =====
    public SimpleIntegerProperty idProperty() { return id; }
    public SimpleStringProperty nomProperty() { return nom; }
    public SimpleStringProperty filiereProperty() { return filiere; }
    public SimpleStringProperty emailProperty() { return email; }
    public SimpleStringProperty telephoneProperty() { return telephone; }
}