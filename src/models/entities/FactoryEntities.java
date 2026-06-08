package models.entities;

import models.references.Grade;
import models.references.TypeDrone;

import java.time.LocalDate;

public final class FactoryEntities {

    private FactoryEntities(){}

    public static DroneAerien createDroneAerien(String nom, TypeDrone type, int tempsAutonomieMax, int altitudeMax){
        DroneAerien drone =  new DroneAerien(nom, type, tempsAutonomieMax);
        drone.setAltitudeMax(altitudeMax);
        drone.setDateMiseEnService(LocalDate.now());
        return drone;
    }

    public static DroneTerrestre createDroneTerrestre(String nom, TypeDrone type, int tempsAutonomieMax){
        DroneTerrestre drone = new DroneTerrestre(nom, type, tempsAutonomieMax);
        drone.setDateMiseEnService(LocalDate.now());
        return drone;
    }

    public static Pilote createPilote(String nom, Grade grade, String nid){

        return new Pilote(nom, grade, nid);
    }
}
