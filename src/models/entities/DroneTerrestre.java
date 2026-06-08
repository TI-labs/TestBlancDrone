package models.entities;

import models.references.TypeDrone;

public class DroneTerrestre extends Drone {

    protected DroneTerrestre(String nom, TypeDrone type, int tempsAutonomieMax) {

        super(nom, type, tempsAutonomieMax);
        setLimiteMiseEnService(5);
    }

    @Override
    public int tempsRestantMiseEnService() {
        return 0;
    }

    @Override
    public String toString() {
        return "DroneTerrestre{" +
                "nom : " + getNom() + '\'' +
                ", type : " + getType() + '\'' +
                ", temps d'utilisation maxilmal : " + getTempsUtilisationTotal() +
                '}';
    }

    @Override
    public String presentationDroneDePilote() {
        return "[Drone Terrestre] " +
                "\n  nom : " + getNom() +
                "\n  type : " + getType() +
                "\n  Drone terrestre" +
                "\n  Temps de vol actuel : " + getTempsUtilisationActuel() +
                "\n  Batterie pleine : " + isBatterieVide();

    }
}
