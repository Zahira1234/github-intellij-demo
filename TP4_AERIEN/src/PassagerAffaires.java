package tp4.aero;

public class PassagerAffaires extends Passager {
    String entreprise;

    public PassagerAffaires(String nom, String prenom, String email, String entreprise) {
        super(nom, prenom, email);
        this.entreprise = entreprise;
    }

    @Override
    double prixAPayer(Vol v) {
        return v.prixBase * 2.5;
    }

    @Override
    int bagagesAutorises() {
        return 3;
    }

    @Override
    void afficher() {
        super.afficher();
        System.out.println("affaires : " + entreprise);
    }
}
