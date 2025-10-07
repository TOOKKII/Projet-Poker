package business;

public class Couleur {

    // Attributs
    // Qu'est-ce qui définit une couleur ?
    private String nom;

    // Constructeur
    // méthode qui sert à construire une instance (autrement dit un objet de type Couleur)

    public Couleur(String nom) {
        this.nom = nom;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    @Override
    public String toString() {
        return "Couleur{" +
                "nom='" + nom + '\'' +
                '}';
    }
}
