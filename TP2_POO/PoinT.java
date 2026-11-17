public class PoinT {
    double x, y;

    PoinT(double x, double y) {
        this.x = x;
        this.y = y;
    }

    double distance(PoinT autre) {
        return Math.sqrt(Math.pow(autre.x - x, 2) + Math.pow(autre.y - y, 2));
    }

    // ---------------- Rectangle ----------------
    static class Rectangle {
        PoinT coinHautGauche;
        double largeur, hauteur;

        Rectangle(PoinT coin, double largeur, double hauteur) {
            this.coinHautGauche = new PoinT(coin.x, coin.y);   // copie du point
            this.largeur = largeur;
            this.hauteur = hauteur;
        }

        double surface()   { return largeur * hauteur; }
        double perimetre() { return 2 * (largeur + hauteur); }

        PoinT coinBasDroit() {
            return new PoinT(coinHautGauche.x + largeur, coinHautGauche.y + hauteur);
        }

        boolean contient(PoinT p) {   // bords inclus
            return p.x >= coinHautGauche.x && p.x <= coinHautGauche.x + largeur
                    && p.y >= coinHautGauche.y && p.y <= coinHautGauche.y + hauteur;
        }

        void translater(double dx, double dy) {
            coinHautGauche.x += dx;
            coinHautGauche.y += dy;
        }
    }

    // ---------------- Cercle ----------------
    static class Cercle {
        PoinT centre;
        double rayon;

        Cercle(PoinT centre, double rayon) {
            this.centre = new PoinT(centre.x, centre.y);
            this.rayon = rayon;
        }

        double surface() { return Math.PI * rayon * rayon; }

        boolean contient(PoinT p) {   // bord inclus
            return centre.distance(p) <= rayon;
        }
    }

    // ---------------- Programme principal ----------------
    public static void main(String[] args) {
        Rectangle R = new Rectangle(new PoinT(1, 1), 4, 3);
        Cercle C = new Cercle(new PoinT(0, 0), 5);

        // Un point sur le bord est considéré DANS la forme (true)
        System.out.println("Surface R = " + R.surface());
        System.out.println("Perimetre R = " + R.perimetre());
        PoinT bd = R.coinBasDroit();
        System.out.println("Coin bas droit R = (" + bd.x + ", " + bd.y + ")");
        System.out.printf("Surface C = %.2f%n", C.surface());

        PoinT[] tests = { new PoinT(2, 2), new PoinT(5, 4), new PoinT(6, 1),
                new PoinT(3, 4), new PoinT(0, 5) };
        for (PoinT t : tests) {
            System.out.println("(" + t.x + ", " + t.y + ") -> Rectangle : "
                    + R.contient(t) + " | Cercle : " + C.contient(t));
        }

        R.translater(2, 1);
        System.out.println("Apres translater(2, 1) : coin = ("
                + R.coinHautGauche.x + ", " + R.coinHautGauche.y + ")");

        // Piège : on modifie le point d'origine après la construction
        PoinT p = new PoinT(1, 1);
        Rectangle R2 = new Rectangle(p, 4, 3);
        p.x = 100;
        System.out.println("Apres p.x = 100 : coin de R2 = ("
                + R2.coinHautGauche.x + ", " + R2.coinHautGauche.y + ")");
    }
}