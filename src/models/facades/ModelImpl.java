package models.facades;

import models.daos.Dao;
import models.daos.DroneMemory;
import models.daos.IDroneDAO;
import models.entities.AbstractEntity;

import java.util.ArrayList;
import java.util.List;

public class ModelImpl implements IModel{

    public ModelImpl(){
        init();
    }

    private void init(){}

    IDroneDAO DroneDao = new DroneMemory();

    @Override
    public <T extends AbstractEntity> List<T> recupererListIndex(Dao<T> maDao) {
        Iterable<T> iterable = maDao.readAll();
        List<T> list = new ArrayList<>();

        for( T t : iterable ){
            list.add(t);
        }
        return list ;
    }
}
