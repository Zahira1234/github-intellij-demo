package tp4.aero;

public class Main {

    public static void main(String[] args) {
        System.out.println("===== PARTIE A =====");
        testerA();
        System.out.println("\n===== PARTIE B (Prediction) =====");
        Prediction.main(args);
        System.out.println("\n===== PARTIE C =====");
        testerC();
        System.out.println("\n===== PARTIE D =====");
        testerD();
    }

    // ---------- Partie A ----------
    static void testerA() {
        Aeroport cmn = new Aeroport("CMN", "Casablanca", "Maroc");
        Aeroport rak = new Aeroport("RAK", "Marrakech", "Maroc");
        Aeroport cdg = new Aeroport("CDG", "Paris", "France");
        Aeroport mad = new Aeroport("MAD", "Madrid", "Espagne");
        System.out.println(cmn.decrire());
        System.out.println(rak.decrire());
        System.out.println(cdg.decrire());
        System.out.println(mad.decrire());

        // dureeFormatee() : 185 -> 3h05, 130 -> 2h10, 125 -> 2h05, 45 -> 0h45, 60 -> 1h00
        int[] durees = {185, 130, 125, 45, 60};
        for (int d : durees) {
            Vol test = new Vol("TEST", cmn, cdg, "2026-12-18", d, 100);
            System.out.println(d + " min -> " + test.dureeFormatee());
        }

        Vol at410 = new Vol("AT 410", cmn, cdg, "2026-12-18", 185, 1800, 3);
        Vol at970 = new Vol("AT 970", cmn, mad, "2026-12-19", 130, 1200);
        at410.afficher();
        at970.afficher();

        for (int i = 1; i <= 4; i++) {
            System.out.println("vendrePlace() n°" + i + " : " + at410.vendrePlace());
        }
        // at410 est complet : un nouvel objet sert pour la suite
    }

    // ---------- Partie C ----------
    static void testerC() {
        Aeroport cmn = new Aeroport("CMN", "Casablanca", "Maroc");
        Aeroport cdg = new Aeroport("CDG", "Paris", "France");
        Vol at410 = new Vol("AT 410", cmn, cdg, "2026-12-18", 185, 1800, 3);

        Reservation r1 = new Reservation("R-0001", new Passager("Idrissi", "Salma", "salma@mail.ma"), at410);
        Reservation r2 = new Reservation("R-0002", new Passager("Amrani", "Youssef", "youssef@mail.ma"), at410);
        Reservation r3 = new Reservation("R-0003", new Passager("Alaoui", "Karim", "karim@mail.ma"), at410);
        Reservation r4 = new Reservation("R-0007", new Passager("Berrada", "Imane", "imane@mail.ma"), at410);

        System.out.println(r1.confirmer()); // true
        System.out.println(r2.confirmer()); // true
        System.out.println(r3.confirmer()); // true
        System.out.println(r4.confirmer()); // false (vol complet)

        System.out.println("Reconfirmer R-0001 : " + r1.confirmer()
                + " | places restantes : " + at410.placesRestantes()); // false | 0

        r1.afficher();
        r2.afficher();
        r3.afficher();
        r4.afficher();

        // Passager null : afficher() ne plante plus
        Reservation rNull = new Reservation("R-0099", null, at410);
        rNull.afficher();

        // Deux réservations -> même objet Vol (références, pas copies)
        System.out.println("r1.vol == r2.vol : " + (r1.vol == r2.vol)); // true
        Vol at970 = new Vol("AT 970", cmn, cdg, "2026-12-19", 130, 1200, 5);
        Reservation ra = new Reservation("R-0010", new Passager("Tazi", "Nadia", "n@mail.ma"), at970);
        Reservation rb = new Reservation("R-0011", new Passager("Tazi", "Sara", "s@mail.ma"), at970);
        ra.confirmer();
        System.out.println("places vues par rb : " + rb.vol.placesRestantes()); // 4
    }

    // ---------- Partie D ----------
    static void testerD() {
        Aeroport cmn = new Aeroport("CMN", "Casablanca", "Maroc");
        Aeroport cdg = new Aeroport("CDG", "Paris", "France");
        Vol at410 = new Vol("AT 410", cmn, cdg, "2026-12-18", 185, 1800, 3);

        Passager salma = new Passager("Idrissi", "Salma", "salma@mail.ma");
        PassagerFidelite youssef = new PassagerFidelite("Amrani", "Youssef", "youssef@mail.ma", 12000);
        PassagerAffaires karim = new PassagerAffaires("Alaoui", "Karim", "karim@atlasdata.ma", "Atlas Data");

        Reservation[] rs = {
                new Reservation("R-0001", salma, at410),
                new Reservation("R-0002", youssef, at410),
                new Reservation("R-0003", karim, at410)
        };
        for (Reservation r : rs) {
            System.out.println(r.confirmer());
            r.afficher();                       // 1800.0, 1620.0, 4500.0
        }

        salma.afficher();
        youssef.afficher();
        karim.afficher();

        // Bornes de la réduction
        int[] bornes = {9999, 10000, 49999, 50000};
        for (int m : bornes) {
            PassagerFidelite p = new PassagerFidelite("X", "Y", "xy@mail.ma", m);
            System.out.println(m + " miles -> " + p.tauxReduction() + " % -> " + p.prixAPayer(at410) + " DH");
        }

        // ajouterMiles : refus des valeurs <= 0
        youssef.ajouterMiles(-5);
        youssef.ajouterMiles(0);
        youssef.ajouterMiles(500);
        System.out.println("miles de Youssef : " + youssef.miles); // 12500

        // Nouvel adhérent à 0 mile
        PassagerFidelite nouveau = new PassagerFidelite("Z", "Nour", "nour@mail.ma");
        System.out.println(nouveau.miles + " mile, réduction " + nouveau.tauxReduction() + " %");
    }
}
