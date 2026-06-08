package models.facades;

import models.daos.*;
import models.entities.AbstractEntity;
import models.entities.Drone;
import models.entities.FactoryEntities;
import models.entities.Pilote;
import models.references.Grade;
import models.references.TypeDrone;

import java.util.ArrayList;
import java.util.List;

public class ModelImpl implements IModel{

    public ModelImpl(){
        init();
    }

    IDroneDAO droneDao = new DroneMemory();
    IPilote piloteDao = new PiloteMemory();


    private void init(){

        Drone drone1 = FactoryEntities.createDroneTerrestre("D1LOG", TypeDrone.LOGISTIQUE,50);
        Drone drone2 = FactoryEntities.createDroneAerien("DA1COM",TypeDrone.COMBAT,19,3000);
        Drone drone3 = FactoryEntities.createDroneTerrestre("D2SOUTIEN", TypeDrone.SOUTIEN,50);
        saveDrone(drone1);
        saveDrone(drone2);
        saveDrone(drone3);

        Pilote pilote1 = FactoryEntities.createPilote("Albert", Grade.ADJUDANT,"21987PO");
        Pilote pilote2 = FactoryEntities.createPilote("Guibert", Grade.MAJOR, "21478PP");

        savePilote(pilote1);
        savePilote(pilote2);

        pilote1.addDrone(drone1);
        pilote2.addDrone(drone2);
        pilote1.addDrone(drone3);

    }



    @Override
    public <T extends AbstractEntity> List<T> recupererListIndex(Dao<T> maDao) {
        Iterable<T> iterable = maDao.readAll();
        List<T> list = new ArrayList<>();

        for( T t : iterable ){
            list.add(t);
        }
        return list ;
    }

    @Override
    public void saveDrone(Drone d) {
        droneDao.create(d);
    }

    @Override
    public void savePilote(Pilote p){
        piloteDao.create(p);
    }

    @Override
    public List<Drone> getDrones() {
        return recupererListIndex(droneDao);
    }

    @Override
    public List<Pilote> getPilotes() {
        return recupererListIndex(piloteDao);
    }
}
