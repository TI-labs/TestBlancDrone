package presenter;

import models.entities.Drone;
import models.entities.FactoryEntities;
import models.entities.Pilote;
import models.exception.ViewException;
import models.facades.IModel;
import models.references.Grade;
import models.references.TypeDrone;
import views.facades.IView;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Presenter {
    private IModel model;
    private IView view;

    public Presenter(IModel model, IView view) {
        this.model = model;
        this.view = view;
    }

    private final int CHOIX_SORTIE = 0;

    private final String TITRE_MENU_PRINCIPAL = "Menu Principal";

    private final List<String> MENU_PRINCIPAL = new ArrayList<>(Arrays.asList(
            "Saisir un drone",
            "Afficher les drones",
            "Saisir un pilote",
            "Afficher les pilotes",
            "Afficher les drones d'un pilotes",
            "Ajouter un drone pour un pilote",
            "Utiliser un drone",
            "Recharger tout les drones d'un pilote"

    ));


    private final int TAILLE_MENU_PRINCIPAL = MENU_PRINCIPAL.size();

    public void start() throws ViewException {
        int choix;
        do {
            view.afficherMenuPrincipal(MENU_PRINCIPAL, TITRE_MENU_PRINCIPAL);
            choix = view.saisirChoixMenuAvecSortie(TAILLE_MENU_PRINCIPAL);
            gestionMenu(choix);
        } while (choix != CHOIX_SORTIE);
    }

    private void gestionMenu(int choix) throws ViewException {
        switch (choix) {
            case 1 -> saisirUnDrone();
            case 2 -> afficherLesDrones();
            case 3 -> saisirUnPilote();
            case 4 -> afficherLesPilotes();
            case 5 -> afficherLesDronesDUnPilote();
            case 6 -> ajouterUnDronePourUnPilote();
            case 7 -> utiliserUnDrone();
            case 8 -> rechargerTousLesDronesDUnPilote();
        }
    }

    private void saisirUnDrone() throws ViewException {
       String nom = view.entrerNom();
       TypeDrone typeDrone = view.choisirEnum(TypeDrone.class,TypeDrone::getNom);
       int tempsAutonomieMax = view.saisirEntier("Saisir le temps d'autonomie maximal : ") ;
       boolean estAerien = view.saisirBoolean("Le drone est il aérien");

       int altitudeMax ;
       Drone drone;

       if(estAerien){
           altitudeMax = view.saisirEntier("Saisissez l'altitude maximum du drone");
           drone = FactoryEntities.createDroneAerien(nom,typeDrone,tempsAutonomieMax, altitudeMax);
       }else{
           drone = FactoryEntities.createDroneTerrestre(nom, typeDrone,tempsAutonomieMax);
       }

       model.saveDrone(drone);

    }

    private void afficherLesDrones() throws ViewException {

        List<Drone> listeDrones = model.getDrones();
        view.afficherListe(listeDrones, Drone::toString);
    }

    private void saisirUnPilote() throws ViewException {
        String nom = view.entrerNom();
        Grade grade = view.choisirEnum(Grade.class,Grade::name);
        String nid = view.saisirString("Entrez le nid du pilote");

        Pilote pilote = FactoryEntities.createPilote(nom, grade, nid);
        model.savePilote(pilote);

    }

    private void afficherLesPilotes() throws ViewException {

        List<Pilote> listePilote = model.getPilotes();

        view.afficherListe(listePilote, Pilote::toString);

    }

    private void afficherLesDronesDUnPilote() throws ViewException {
        List<Pilote> listePilote = model.getPilotes();
        Pilote p = view.choisirDansListe(listePilote,Pilote::simplePresentation);

        List<Drone> listeDrones = p.getSetDrone().stream().toList();
        view.afficherListe(listeDrones,Drone::presentationDroneDePilote);
    }

    private void ajouterUnDronePourUnPilote() throws ViewException {
        List<Pilote> listePilote = model.getPilotes();
        Pilote pilote = view.choisirDansListe(listePilote,Pilote::simplePresentation);
        List<Drone> listeDrones = model.getDrones();
        Drone drone = view.choisirDansListe(listeDrones,Drone::toString);

        pilote.addDrone(drone);

    }

    private void utiliserUnDrone() throws ViewException {
        List<Pilote> listePilote = model.getPilotes();
        Pilote pilote = view.choisirDansListe(listePilote,Pilote::simplePresentation);

        List<Drone> listeDroneDuPilote = pilote.getSetDrone().stream().toList();
        Drone drone = view.choisirDansListe(listeDroneDuPilote,Drone::toString);
        int utilisationDrone = view.saisirEntier("Entrez le temps d'utilisation du drone : ");

       drone.setTempsUtilisationTotal(drone.getTempsUtilisationTotal() + utilisationDrone); // maj du temps total
       drone.setTempsUtilisationActuel(drone.getTempsUtilisationActuel() + utilisationDrone); // maj du temps d'utilisation actuel

    }

    private void rechargerTousLesDronesDUnPilote() throws ViewException {
        List<Pilote> listePilote = model.getPilotes();
        Pilote pilote = view.choisirDansListe(listePilote,Pilote::simplePresentation);

        List<Drone> listeDroneDuPilote = pilote.getSetDrone().stream().toList();

        for(Drone d : listeDroneDuPilote){
            d.rechargerBatterie();
            view.afficherMessage("Le drone " + d.getNom() + " de type " + d.getType()  + " a été rechargé.");
        }

    }
}
