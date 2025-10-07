package service;

import business.Carte;
import business.Combinaison;

import java.util.ArrayList;

// L'interface est comme l'ardoise d'un restaurant
// L'interface fait des promesses à la couche au dessus
// L'interface rend le travail de groupe harmonieux : la team Controller
// va consulter uniquement l'interface du service
public interface CroupierService {

    // Dans l'interface, il n'y a que des déclarations de méthodes

    /**
     * Cette méthode analyse la main donnée en paramètre
     *
     * @param main
     * @return
     */
    Combinaison analyserMain(ArrayList<Carte> main);

    /**
     * Cette méthode analyse la main donnée en paramètre
     * en utilisant l'API Stream
     *
     * @param main
     * @return
     */
    Combinaison analyserMainStream(ArrayList<Carte> main);

    /**
     * Cette méthode constitue un jeu de 52 cartes
     */
    void constituerJeu();

    /**
     * Cette méthode mélange le jeu de cartes
     */
    void melangerCartes();

    /**
     * Cette méthode distribue des cartes
     * Le nombre de cartes est indiqué en paramètre
     *
     * @param nbCartes
     * @return
     */
    ArrayList<Carte> distribuerCartes(int nbCartes);
}
