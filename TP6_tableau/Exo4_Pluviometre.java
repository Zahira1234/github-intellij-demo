package org.example;

import java.util.Arrays;

public class Exo4_Pluviometre {

    static double cumul(double[] t) {
        double s = 0;
        for (double v : t) {
            s = s + v;
        }
        return s;
    }

    static int indexPlusPluvieux(double[] t) {
        int imax = 0;
        for (int i = 1; i < t.length; i++) {
            if (t[i] > t[imax]) {
                imax = i;
            }
        }
        return imax;
    }

    static int joursDePluie(double[] t) {
        int n = 0;
        for (double v : t) {
            if (v > 0) {
                n = n + 1;
            }
        }
        return n;
    }

    static int premierJourSec(double[] t) {
        for (int i = 0; i < t.length; i++) {
            if (t[i] == 0) {
                return i;
            }
        }
        return -1;
    }

    // renvoie un NOUVEAU tableau (en cm)
    static double[] enCentimetres(double[] t) {
        double[] r = new double[t.length];
        for (int i = 0; i < t.length; i++) {
            r[i] = t[i] / 10;
        }
        return r;
    }

    // modifie le tableau reçu, ne renvoie rien
    static void multiplier(double[] t, double facteur) {
        for (int i = 0; i < t.length; i++) {
            t[i] = t[i] * facteur;
        }
    }

    public static void main(String[] args) {
        double[] pluie = {4.0, 12.5, 0.0, 0.0, 7.5, 21.0, 3.0, 0.0, 15.5, 2.5};
        System.out.println("Jours mesurés : " + pluie.length);

        pluie[3] = 1.5;   // 4e jour = index 3
        System.out.println("Relevé : " + Arrays.toString(pluie));

        double total = cumul(pluie);
        double moyenne = total / pluie.length;
        System.out.println("Cumul : " + total + " mm, moyenne : " + moyenne + " mm/jour");

        int imax = indexPlusPluvieux(pluie);
        System.out.println("Plus forte pluie : " + pluie[imax] + " mm (jour " + (imax + 1) + ")");
        System.out.println("Jours de pluie : " + joursDePluie(pluie));

        int sec = premierJourSec(pluie);
        System.out.println("Premier jour sec : jour " + (sec + 1));

        double[] cm = enCentimetres(pluie);   // avant la correction
        double[] alias = pluie;               // même tableau que pluie
        multiplier(alias, 1.1);               // +10 %

        System.out.println("pluie[5] = " + pluie[5] + ", cm[5] = " + cm[5]);
        System.out.println(pluie == alias);
    }
}
