package models.entities;

import models.references.TypeDrone;

import java.time.LocalDate;
import java.util.Objects;

public abstract class Drone extends AbstractEntity {

    private String nom;
    private TypeDrone type;
    private boolean batterieVide;
    private int tempsUtilisationTotal;
    private int tempsUtilisationActuel;
    private int tempsAutonomieMax;
    private LocalDate dateMiseEnService;
    private int limiteMiseEnService;

    public abstract int tempsRestantMiseEnService();

    public void rechargerBatterie(){
        setBatterieVide(false);
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public TypeDrone getType() {
        return type;
    }

    public void setType(TypeDrone type) {
        this.type = type;
    }

    public boolean isBatterieVide() {
        return batterieVide;
    }

    public void setBatterieVide(boolean batterieVide) {
        this.batterieVide = batterieVide;
    }

    public int getTempsUtilisationTotal() {
        return tempsUtilisationTotal;
    }

    public void setTempsUtilisationTotal(int tempsUtilisationTotal) {
        this.tempsUtilisationTotal = tempsUtilisationTotal;
        if(tempsUtilisationTotal > tempsAutonomieMax){
            batterieVide = true;
        }
    }

    public int getTempsUtilisationActuel() {
        return tempsUtilisationActuel;
    }

    public void setTempsUtilisationActuel(int tempsUtilisationActuel) {
        this.tempsUtilisationActuel = tempsUtilisationActuel;
    }

    public LocalDate getDateMiseEnService() {
        return dateMiseEnService;
    }

    public void setDateMiseEnService(LocalDate dateMiseEnService) {
        this.dateMiseEnService = dateMiseEnService;


    }

    public int getLimiteMiseEnService() {
        return limiteMiseEnService;
    }

    public void setLimiteMiseEnService(int limiteMiseEnService) {
        this.limiteMiseEnService = limiteMiseEnService;
    }

    public int getTempsAutonomieMax() {
        return tempsAutonomieMax;
    }

    public void setTempsAutonomieMax(int tempsAutonomieMax) {
        this.tempsAutonomieMax = tempsAutonomieMax;
    }

    protected Drone(String nom, TypeDrone type, int tempsAutonomieMax) {
        setNom(nom);
        setType(type);
        setTempsAutonomieMax(tempsAutonomieMax);
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        Drone drone = (Drone) o;
        return Objects.equals(getNom(), drone.getNom()) && getType() == drone.getType();
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), getNom(), getType());
    }

    @Override
    public String toString() {
        return "Drone{" +
                "nom='" + nom + '\'' +
                ", type=" + type +
                '}';
    }

    public abstract String presentationDroneDePilote();
}
