package model;

import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;

public class InterventionModel {

    private final SimpleIntegerProperty id;
    private final SimpleStringProperty clientNom;
    private final SimpleStringProperty clientTel;
    private final SimpleStringProperty lieu;
    private final SimpleStringProperty probleme;
    private final SimpleStringProperty solution;
    private final SimpleStringProperty statut;
    private final SimpleStringProperty technicienNom;
    private final SimpleStringProperty dateCreation;

    public InterventionModel(int id, String clientNom, String clientTel, String lieu,
                             String probleme, String solution, String statut,
                             int technicienId, String technicienNom, String dateCreation) {
        this.id = new SimpleIntegerProperty(id);
        this.clientNom = new SimpleStringProperty(clientNom);
        this.clientTel = new SimpleStringProperty(clientTel);
        this.lieu = new SimpleStringProperty(lieu);
        this.probleme = new SimpleStringProperty(probleme);
        this.solution = new SimpleStringProperty(solution);
        this.statut = new SimpleStringProperty(statut);
        this.technicienNom = new SimpleStringProperty(technicienNom);
        this.dateCreation = new SimpleStringProperty(dateCreation);
    }

    public int getId() { return id.get(); }
    public SimpleIntegerProperty idProperty() { return id; }

    public String getClientNom() { return clientNom.get(); }
    public SimpleStringProperty clientNomProperty() { return clientNom; }

    public String getClientTel() { return clientTel.get(); }
    public SimpleStringProperty clientTelProperty() { return clientTel; }

    public String getLieu() { return lieu.get(); }
    public SimpleStringProperty lieuProperty() { return lieu; }

    public String getProbleme() { return probleme.get(); }
    public SimpleStringProperty problemeProperty() { return probleme; }

    public String getSolution() { return solution.get(); }
    public SimpleStringProperty solutionProperty() { return solution; }

    public String getStatut() { return statut.get(); }
    public SimpleStringProperty statutProperty() { return statut; }

    public String getTechnicienNom() { return technicienNom.get(); }
    public SimpleStringProperty technicienNomProperty() { return technicienNom; }

    public String getDateCreation() { return dateCreation.get(); }
    public SimpleStringProperty dateCreationProperty() { return dateCreation; }
}