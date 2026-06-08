package models.entities;

import models.references.Grade;
import models.references.TypeDrone;

public final class FactoryEntities {

    private FactoryEntities(){}

    public static DroneAerien createDroneAerien(String nom, TypeDrone type, int tempsUtilisationTotal, int altitudeMax){
        DroneAerien drone =  new DroneAerien(nom, type, tempsUtilisationTotal);
        drone.setAltitudeMax(altitudeMax);
        return drone;
    }

    public static DroneTerrestre createDroneTerrestre(String nom, TypeDrone type, int tempsUtilisationTotal){
        return new DroneTerrestre(nom, type, tempsUtilisationTotal);
    }

    public static Pilote createPilote(String nom, Grade grade, String nid){

        return new Pilote(nom, grade, nid);
    }
}
