package models.entities;

import models.references.TypeDrone;

public class DroneTerrestre extends Drone{

    protected DroneTerrestre(String nom, TypeDrone type, int tempsUtilisationTotal) {
        super(nom, type, tempsUtilisationTotal);
    }

    @Override
    public int tempsRestantMiseEnService() {
        return 0;
    }
}
