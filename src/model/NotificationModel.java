package model;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.SimpleIntegerProperty;

public class NotificationModel {

    private final SimpleIntegerProperty id;
    private final SimpleStringProperty clientNom;
    private final SimpleStringProperty clientTel;
    private final SimpleStringProperty lieu;
    private final SimpleStringProperty probleme;
    private final SimpleStringProperty solution;
    private final SimpleStringProperty statut;
    private final SimpleIntegerProperty technicienId;
    private final SimpleStringProperty technicienNom;
    private final SimpleStringProperty dateCreation;

    private final SimpleStringProperty fullMessage;

    public NotificationModel(int id, String clientNom, String clientTel, String lieu,
                             String probleme, String solution, String statut,
                             int technicienId, String technicienNom, String dateCreation) {
        this.id = new SimpleIntegerProperty(id);
        this.clientNom = new SimpleStringProperty(clientNom);
        this.clientTel = new SimpleStringProperty(clientTel);
        this.lieu = new SimpleStringProperty(lieu);
        this.probleme = new SimpleStringProperty(probleme);
        this.solution = new SimpleStringProperty(solution);
        this.statut = new SimpleStringProperty(statut);
        this.technicienId = new SimpleIntegerProperty(technicienId);
        this.technicienNom = new SimpleStringProperty(technicienNom);
        this.dateCreation = new SimpleStringProperty(dateCreation);
        this.fullMessage = new SimpleStringProperty(buildFullMessage());
    }

    private String buildFullMessage() {
        return  "Client : " + getClientNom() + " (" + getClientTel() + ")\n" +
                "Lieu : " + getLieu() + "\n" +
                "Problème : " + getProbleme() + "\n" +
                "Solution : " + getSolution() + "\n" +
                "Technicien : " + getTechnicienNom() + "\n" +
                "Statut : " + getStatut() + "\n" +
                "Date : " + getDateCreation();
    }

    public int getId() { return id.get(); }
    public String getClientNom() { return clientNom.get(); }
    public String getClientTel() { return clientTel.get(); }
    public String getLieu() { return lieu.get(); }
    public String getProbleme() { return probleme.get(); }
    public String getSolution() { return solution.get(); }
    public String getStatut() { return statut.get(); }
    public int getTechnicienId() { return technicienId.get(); }
    public String getTechnicienNom() { return technicienNom.get(); }
    public String getDateCreation() { return dateCreation.get(); }
    public String getFullMessage() { return fullMessage.get(); }

    // Propriétés JavaFX
    public SimpleStringProperty clientNomProperty() {
        return clientNom;
    }
    public SimpleStringProperty fullMessageProperty() {
        return fullMessage;
    }
    public SimpleStringProperty dateCreationProperty() {
        return dateCreation;
    }

    public void setStatut(String statut) {
        this.statut.set(statut);
    }
}