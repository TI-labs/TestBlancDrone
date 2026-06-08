package models.entities;

import models.references.TypeDrone;

public class DroneAerien extends Drone{

    private int altitudeMax;

    @Override
    public void setLimiteMiseEnService(int limiteMiseEnService) {
        super.setLimiteMiseEnService(limiteMiseEnService);
    }

    protected DroneAerien(String nom, TypeDrone type, int tempsAutonomieMax) {
        super(nom, type, tempsAutonomieMax);
        setLimiteMiseEnService(2);
    }

    @Override
    public int tempsRestantMiseEnService() {
        return 0;
    }

    public int getAltitudeMax() {
        return altitudeMax;
    }

    public void setAltitudeMax(int altitudeMax) {
        this.altitudeMax = altitudeMax;
    }

    @Override
    public String toString() {
        return "DroneAerien{" +

                "nom : '" + getNom() + '\'' +
                ", type : " + getType() +
                ", temps d'utilisation maximal : " + getTempsUtilisationTotal() +
                ", altitudeMax : " + altitudeMax +
                '}';
    }

    @Override
    public String presentationDroneDePilote(){
        return "[Drone Aerien] " +
                "\n  nom : " + getNom() +
                "\n  type : " + getType() +
                "\n  Drone aerien" +
                "\n  Temps de vol actuel : " + getTempsUtilisationActuel()+
                "\n  Batterie pleine : " + isBatterieVide();

    }
}
