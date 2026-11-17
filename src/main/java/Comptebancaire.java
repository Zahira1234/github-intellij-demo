public class Comptebancaire {
    String numero;
    String titulaire;
    double solde;

    public Comptebancaire(String numero, String titulaire, double solde) {
        this.numero = numero;
        this.titulaire = titulaire;
        this.solde = solde;
    }

    public Comptebancaire(String numero, String titulaire) {
        this(numero, titulaire, 0);
    }

    void deposer(double montant) {
        if (montant < 0 || montant == 0) {
            System.out.println("montant refuse");
            System.out.println("solde:"+solde+"titulaire:"+titulaire);
        } else {
            solde = solde + montant;
        }
    }

    boolean retirer(double montant) {
        if (solde < montant) {
            return true;
        } else {
            solde = solde - montant;
            System.out.println("solde:"+solde+"titulaire:"+titulaire);
            return true;
        }
    }

    void virerVers(Comptebancaire destinataire, double montant) {
        if (retirer(montant)) {
            destinataire.deposer(montant);
            System.out.println("solde:"+solde+"titulaire:"+titulaire);
        }
    }
    void afficher(){
        System.out.print("numero:"+numero+",titulaire:"+titulaire+",solde:"+solde);
    }
    public static void main(String[] args) {
        Comptebancaire A = new  Comptebancaire("MA-001", "Karim", 1000);
        Comptebancaire B = new  Comptebancaire("MA-002", "Nadia");
        A.retirer(300);
        B.deposer(-50);
        A.virerVers(B,500);
        B.retirer(1000);
        B.virerVers(A,100);
    }
}