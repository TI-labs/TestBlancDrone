package models.facades;

import models.daos.Dao;
import models.entities.AbstractEntity;

import java.util.List;

public interface IModel {


    <T extends AbstractEntity> List<T> recupererListIndex(Dao<T> maDao);
}
