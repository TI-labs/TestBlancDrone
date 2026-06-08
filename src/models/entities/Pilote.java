package models.entities;

import models.references.Grade;

import java.util.Collections;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

public class Pilote extends AbstractEntity{

    private String nom;
    private Grade grade;
    private String nid;
    private Set<Drone> hashSetDrone = new HashSet<>();
    private int tempsDeVolTotal;

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public Grade getGrade() {
        return grade;
    }

    public void setGrade(Grade grade) {
        this.grade = grade;
    }

    public String getNid() {
        return nid;
    }

    public void setNid(String nid) {
        this.nid = nid;
    }

    public Set<Drone> getSetDrone() {
        return Collections.unmodifiableSet(hashSetDrone);
    }

    public void setSetDrone(Set<Drone> setDrone) {
        this.hashSetDrone = setDrone;
    }

    public void addDrone(Drone d){
        hashSetDrone.add(d);
    }

    public void removeDrone(Drone d){
        hashSetDrone.remove(d);
    }

    protected Pilote(String nom, Grade grade, String nid) {
        setNom(nom);
        setGrade(grade);
        setNid(nid);
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        Pilote pilote = (Pilote) o;
        return Objects.equals(getNid(), pilote.getNid());
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), getNid());
    }


    @Override
    public String toString() {
        return "Pilote{" +
                "nom : '" + nom + '\'' +
                ", grade : " + grade +
                ", tempsDeVolTotal : " + tempsDeVolTotal +
                '}';
    }

    public String simplePresentation(){
        return getGrade() +" "+ getNom();
    }
}
