package presenter;

import models.facades.IModel;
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

    ));
    private final int TAILLE_MENU_PRINCIPAL = MENU_PRINCIPAL.size();

    public void start() {
        int choix;
        do {
            view.afficherMenuPrincipal(MENU_PRINCIPAL, TITRE_MENU_PRINCIPAL);
            choix = view.saisirChoixMenuAvecSortie(TAILLE_MENU_PRINCIPAL);
            gestionMenu(choix);
        } while (choix != CHOIX_SORTIE);
    }

    private void gestionMenu(int choix) {
        switch (choix) {

        }
    }
}
