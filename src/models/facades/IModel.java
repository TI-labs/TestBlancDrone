package models.facades;

import models.daos.Dao;
import models.entities.AbstractEntity;
import models.entities.Drone;
import models.entities.Pilote;

import java.util.List;

public interface IModel {


    <T extends AbstractEntity> List<T> recupererListIndex(Dao<T> maDao);

    void saveDrone(Drone drone);

    void savePilote(Pilote p);

    List<Drone> getDrones();

    List<Pilote> getPilotes();
}
