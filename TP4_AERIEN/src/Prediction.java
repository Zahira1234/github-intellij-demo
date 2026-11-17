package tp4.aero;

public class Prediction {
    static void augmenter(Vol x, double montant) {
        x.prixBase = x.prixBase + montant;
    }

    static void remplacer(Vol x) {
        x = new Vol("AT 999", x.depart, x.arrivee, "2027-01-01", 60, 0);
        x.prixBase = 50;
    }

    public static void main(String[] args) {
        Aeroport a1 = new Aeroport("FEZ", "Fès", "Maroc");
        Aeroport a2 = a1;
        Aeroport a3 = new Aeroport("FEZ", "Fès", "Maroc");
        Vol v = new Vol("AT 100", a1, a3, "2026-12-01", 70, 900);
        a2.ville = "Fès-Saïss";
        System.out.println(v.depart.ville);                 // A
        System.out.println(v.arrivee.ville);                // B
        System.out.println(a1 == a2);                       // C
        System.out.println(a1 == a3);                       // D
        System.out.println(a1.code.equals(a3.code));        // E
        augmenter(v, 100);
        System.out.println(v.prixBase);                     // F
        remplacer(v);
        System.out.println(v.numero + " " + v.prixBase);    // G
        Vol w = v;
        w.vendrePlace();
        v = new Vol("AT 200", a3, a1, "2026-12-02", 70, 700);
        System.out.println(w.numero + " " + w.placesVendues); // H
        System.out.println(v.placesVendues);                  // I
    }
}
