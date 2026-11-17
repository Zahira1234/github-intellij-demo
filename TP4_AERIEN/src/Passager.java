package tp4.aero;

public class Passager {
    protected String nom;
    protected String prenom;
    protected String email;

    public Passager(String nom, String prenom, String email) {
        this.nom = nom;
        this.prenom = prenom;
        this.email = email;
    }

    String nomComplet() {
        return prenom + " " + nom;
    }

    // Passager standard : prix de base
    double prixAPayer(Vol v) {
        return v.prixBase;
    }

    int bagagesAutorises() {
        return 1;
    }

    void afficher() {
        System.out.println(nomComplet() + " <" + email + ">, "
                + bagagesAutorises() + " bagage(s)");
    }
}
