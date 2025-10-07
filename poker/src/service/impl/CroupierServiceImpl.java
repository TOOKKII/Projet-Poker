package service.impl;

import business.Carte;
import business.Combinaison;
import business.Couleur;
import service.CroupierService;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class CroupierServiceImpl implements CroupierService {

    // Attributs
    private static ArrayList<Couleur> couleurs = new ArrayList<>();
    private static ArrayList<Carte> cartes = new ArrayList<>();

    @Override
    public Combinaison analyserMain(ArrayList<Carte> main) {
        int[] occurrences = new int[15];
        int nbPaires = 0;
        boolean possedeCarre = false;
        boolean possedeBrelan = false;
        boolean possedeCouleur = true;
        boolean possedeSuite = false;
        int valeurCarteHaute = 0;
        Couleur premiereCouleur = main.get(0).getCouleur();

        for (Carte carte : main) {
            occurrences[carte.getValeur()]++;
            if (!carte.getCouleur().equals(premiereCouleur)) {
                possedeCouleur = false;
            }
            if (carte.getValeur()>valeurCarteHaute) {
                valeurCarteHaute = carte.getValeur();
            }
        }

        for (int i=2; i < 11; i++) {
            if (occurrences[i] == 1 && occurrences[i+1] == 1 && occurrences[i+2] == 1 && occurrences[i+3] == 1 && occurrences[i+4] == 1 ) {
                possedeSuite = true;
            }
        }

        for (int i=2; i < occurrences.length; i++) {
            if (occurrences[i] == 2) {
                nbPaires++;
            } else if (occurrences[i] == 3) {
                possedeBrelan = true;
            } else if (occurrences[i] == 4) {
                possedeCarre = true;
            }
        }

        if (valeurCarteHaute==14 && possedeCouleur && possedeSuite) {
            return Combinaison.QUINTE_FLUSH_ROYALE;
        } else if (possedeCouleur && possedeSuite) {
            return Combinaison.QUINTE_FLUSH;
        }
        else if (possedeCarre) {
            return Combinaison.CARRE;
        }
        else if (possedeBrelan && nbPaires==1) {
            return Combinaison.FULL;
        }
        else if (possedeCouleur) {
            return Combinaison.COULEUR;
        }
        else if (possedeSuite) {
            return Combinaison.SUITE;
        }
        else if (possedeBrelan && nbPaires==0) {
            return Combinaison.BRELAN;
        }
        else if (nbPaires==2) {
            return Combinaison.DOUBLE_PAIRE;
        }
        else if (nbPaires==1) {
            return Combinaison.PAIRE;
        }

        return Combinaison.CARTE_HAUTE;

    }

    @Override
    public Combinaison analyserMainStream(ArrayList<Carte> main) {

        long nbPaires = 0;
        boolean possedeCarre = false;
        boolean possedeBrelan = false;
        boolean possedeSuite = false;
        boolean possedeCouleur = true;

        // Toutes les cartes qui ont une valeur > 5
        // et de couleur coeur
        List<Carte> cartesCorrespondantes =  cartes.stream()
                .filter(c -> Integer.valueOf(c.getValeur())>5)
                .filter(carte -> carte.getCouleur().getNom().equals("Coeur"))
                .toList();

        // Nb de cartes qui ont une valeur > 5
        // et de couleur coeur
        long nbCartesCorrespondantes =  cartes
                .stream()
                .filter(c -> Integer.valueOf(c.getValeur())>5)
                .filter(carte -> carte.getCouleur().getNom().equals("Coeur"))
                .count();

        // Valeur totale des cartes dans la main donnée en paramètre
        // filtrer par valeur > 5 et de coeur
        long sommeDesValeursDesCartesCorrespondantes =  main
                .stream()
                .filter(c -> Integer.valueOf(c.getValeur())>5)
                .filter(carte -> carte.getCouleur().getNom().equals("Coeur"))
                //.mapToInt(c -> Integer.valueOf(c.getValeur()))
                .mapToInt(Carte::getValeur)
                .sum();


        // On constitue une map d'occurrences
        // K : valeur de la carte
        // V : le nombre d'occurences (combien de cartes ayant cette valeur)
        // On regroupe les cartes par valeur

        Map<Integer, Long> occurrencesParValeur = main
                .stream()
                .collect(Collectors.groupingBy(Carte::getValeur, Collectors.counting()));

        Map<Couleur, Long> occurrencesParCouleur = main
                .stream()
                .collect(Collectors.groupingBy(Carte::getCouleur, Collectors.counting()));

        nbPaires = occurrencesParValeur.values().stream().filter(v -> v==2).count();
        possedeBrelan = occurrencesParValeur.values().stream().anyMatch(v -> v == 3);
        possedeCarre = occurrencesParValeur.values().stream().anyMatch(v -> v == 4);
        // Big up William !
        possedeCarre = main
                .stream()
                .collect(Collectors.groupingBy(Carte::getValeur))
                .containsValue(4L);


        int valeurMin = main.stream().min((carte1, carte2) -> Integer.compare(carte1.getValeur(), carte2.getValeur())).get().getValeur();
        int valeurMax = main.stream().max((carte1, carte2) -> Integer.compare(carte1.getValeur(), carte2.getValeur())).get().getValeur();
        possedeSuite = valeurMax - valeurMin == 4 && main.stream().map(Carte::getValeur).distinct().count() == 5;
        possedeCouleur = occurrencesParCouleur.size()==1;

        if (valeurMax==14 && possedeCouleur && possedeSuite) {
            return Combinaison.QUINTE_FLUSH_ROYALE;
        } else if (possedeCouleur && possedeSuite) {
            return Combinaison.QUINTE_FLUSH;
        }
        else if (possedeCarre) {
            return Combinaison.CARRE;
        }
        else if (possedeBrelan && nbPaires==1) {
            return Combinaison.FULL;
        }
        else if (possedeCouleur) {
            return Combinaison.COULEUR;
        }
        else if (possedeSuite) {
            return Combinaison.SUITE;
        }
        else if (possedeBrelan && nbPaires==0) {
            return Combinaison.BRELAN;
        }
        else if (nbPaires==2) {
            return Combinaison.DOUBLE_PAIRE;
        }
        else if (nbPaires==1) {
            return Combinaison.PAIRE;
        }
        else {
            return Combinaison.CARTE_HAUTE;
        }
    }

    @Override
    public void constituerJeu() {
        Couleur couleur1 = new Couleur("Coeur");
        Couleur couleur2 = new Couleur("Pique");
        Couleur couleur3 = new Couleur("Trèfle");
        Couleur couleur4 = new Couleur("Carreau");

        // On invoque la méthode add sur notre objet couleurs de type ArrayList
        couleurs.add(couleur1);
        couleurs.add(couleur2);
        couleurs.add(couleur3);
        couleurs.add(couleur4);

        for (Couleur couleur : couleurs) {
            for (int i = 2; i <= 14; i++) {
                cartes.add(new Carte(i, couleur));
            }
        }

    }

    @Override
    public void melangerCartes() {
        Collections.shuffle(cartes);
    }

    @Override
    public ArrayList<Carte> distribuerCartes(int nbCartes) {
        ArrayList<Carte> cartesObtenues = new ArrayList<>();
        for (int i = 0; i < nbCartes; i++) {
            cartesObtenues.add(cartes.remove(0));
        }
        return cartesObtenues;
    }
}
