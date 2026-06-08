package models.entities;

import models.references.TypeDrone;

public class DroneAerien extends Drone{

    private int altitudeMax;

    protected DroneAerien(String nom, TypeDrone type, int tempsUtilisationTotal) {
        super(nom, type, tempsUtilisationTotal);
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
}
