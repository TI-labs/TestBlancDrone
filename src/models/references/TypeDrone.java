package models.references;

public enum TypeDrone {

    COMBAT("Combat"),
    SOUTIEN("Soutien"),
    LOGISTIQUE("Logistique");

    private final String nom;

    TypeDrone(String nom) {
        this.nom = nom;
    }

    public String getNom() {
        return nom;
    }
}
