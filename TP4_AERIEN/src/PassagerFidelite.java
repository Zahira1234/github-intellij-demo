package tp4.aero;

public class PassagerFidelite extends Passager {
    int miles;

    public PassagerFidelite(String nom, String prenom, String email, int miles) {
        super(nom, prenom, email);
        this.miles = miles;
    }

    // Nouvel adhérent : 0 mile
    public PassagerFidelite(String nom, String prenom, String email) {
        this(nom, prenom, email, 0);
    }

    int tauxReduction() {
        if (miles >= 50000) {
            return 20;
        }
        if (miles >= 10000) {
            return 10;
        }
        return 0;
    }

    void ajouterMiles(int m) {
        if (m <= 0) {
            System.out.println("Refus : nombre de miles invalide (" + m + ").");
            return;
        }
        miles += m;
    }

    @Override
    double prixAPayer(Vol v) {
        return v.prixBase * (100 - tauxReduction()) / 100;
    }

    @Override
    int bagagesAutorises() {
        return 2;
    }

    @Override
    void afficher() {
        super.afficher();
        System.out.println("fidélité : " + miles + " miles, réduction " + tauxReduction() + " %");
    }
}
