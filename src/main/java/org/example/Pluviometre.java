

import java.util.Arrays;

public class Pluviometre {

    static double cumul(double[] t) {
        double somme = 0;
        for (double v : t) somme += v;
        return somme;
    }

    static int indexMax(double[] t) {
        int imax = 0;
        for (int i = 1; i < t.length; i++) {
            if (t[i] > t[imax]) imax = i;
        }
        return imax;
    }

    static int joursDePluie(double[] t) {
        int n = 0;
        for (double v : t) {
            if (v > 0) n++;
        }
        return n;
    }

    static int premierJourSec(double[] t) {
        for (int i = 0; i < t.length; i++) {
            if (t[i] == 0) return i;
        }
        return -1;
    }

    static double[] enCentimetres(double[] t) {
        double[] cm = new double[t.length];
        for (int i = 0; i < t.length; i++) {
            cm[i] = t[i] / 10;
        }
        return cm;
    }

    static void multiplier(double[] t, double facteur) {
        for (int i = 0; i < t.length; i++) {
            t[i] *= facteur;
        }
    }

    public static void main(String[] args) {
        double[] pluie = {4.0, 12.5, 0.0, 0.0, 7.5, 21.0, 3.0, 0.0, 15.5, 2.5};
        System.out.println("Jours mesurés : " + pluie.length);

        pluie[3] = 1.5; // correction du 4e jour

        System.out.println("Relevé : " + Arrays.toString(pluie));

        double total = cumul(pluie);
        System.out.println("Cumul : " + total + " mm, moyenne : "
                + total / pluie.length + " mm/jour");

        int imax = indexMax(pluie);
        System.out.println("Plus forte pluie : " + pluie[imax]
                + " mm (jour " + (imax + 1) + ")");

        System.out.println("Jours de pluie : " + joursDePluie(pluie));

        int sec = premierJourSec(pluie);
        if (sec == -1) {
            System.out.println("Aucun jour sec");
        } else {
            System.out.println("Premier jour sec : jour " + (sec + 1));
        }

        double[] cm = enCentimetres(pluie);   // calculé AVANT la correction
        double[] alias = pluie;               // même tableau, pas une copie
        multiplier(alias, 1.10);              // modifie aussi pluie

        System.out.println("pluie[5] = " + pluie[5] + ", cm[5] = " + cm[5]);
        System.out.println(pluie == alias);
    }
}