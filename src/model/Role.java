package model;

public class Role {

    private int id;
    private String nom;

    // Constructeur complet
    public Role(int id, String nom) {
        this.id = id;
        this.nom = nom;
    }

    // Constructeur uniquement avec le nom (utile pour créer un nouveau rôle)
    public Role(String nom) {
        this.nom = nom;
    }

    // Getters et Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    // Pour affichage dans les ComboBox
    @Override
    public String toString() { return nom; }
}