public class Livre {
    String titre;
    String auteur;
    int nombrepage;
    double prix;

    public Livre(String titre, String auteur, int nombrepage, double prix) {
        this.titre = titre;
        this.auteur = auteur;
        this.nombrepage = nombrepage;
        this.prix = prix;
    }

    void afficher() {
        System.out.println("titre:" + titre + ",auteur:" + auteur + ",nb page:" + nombrepage + ",prix:" + prix);
    }

    boolean estLong() {
        if (nombrepage > 300) {
            return true;
        } else {
            return false;
        }
    }

    public void appliquerRemise(double pourcentage) {
        if (pourcentage < 0 || pourcentage > 50) {
            System.out.println("remise refusee");
        } else {
            prix = prix - prix * pourcentage / 100;
            System.out.println("demande acceptee");
        }
    }

    public static void main(String[] args) {
        Livre e1 = new Livre("mobydick", "benjamin", 33, 85.00);
        Livre e2 = new Livre("red shoes", "albert", 120, 70.00);
        Livre e3 = new Livre("who is the layer", "john", 20, 80.00);

        e1.afficher();
        e2.afficher();
        e3.afficher();

        e1.appliquerRemise(10);
        e2.appliquerRemise(80);

        e1.afficher();
        e2.afficher();
        e3.afficher();
    }
}