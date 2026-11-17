package org.example;

import java.util.Arrays;

public class Exo3_References {

    // Modifie le tableau reçu (même objet que celui de l'appelant)
    static void calibrer(double[] t, double delta) {
        for (int i = 0; i < t.length; i++) {
            t[i] += delta;
        }
    }

    // Fabrique un nouveau tableau, t reste intact
    static double[] calibree(double[] t, double delta) {
        double[] r = new double[t.length];
        for (int i = 0; i < t.length; i++) {
            r[i] = t[i] + delta;
        }
        return r;
    }

    public static void main(String[] args) {
        // Partie A
        double[] a = {20.0, 22.0, 24.0};
        double[] b = a;           // alias : même objet
        double[] c = a.clone();   // copie : nouvel objet
        b[0] = 99.0;
        c[2] = 0.0;
        System.out.println(a[0] + " " + a[2]);    // 99.0 24.0
        System.out.println(a == b);               // true
        System.out.println(a == c);               // false
        System.out.println(Arrays.equals(a, b));  // true
        System.out.println(Arrays.equals(a, c));  // false
        System.out.println();

        // Partie B
        double[] mesures = {24.5, 26.0, 23.5, 27.0, 25.5, 22.0, 26.5};
        double[] corrigees = calibree(mesures, -0.5);
        System.out.println("Original : " + Arrays.toString(mesures));
        System.out.println("Copie    : " + Arrays.toString(corrigees));

        calibrer(mesures, -0.5);
        System.out.println("Original après calibrer : " + Arrays.toString(mesures));
        System.out.println("Identiques ? " + Arrays.equals(mesures, corrigees));
    }

    /* Réflexion : == compare les adresses : mesures et corrigees sont deux objets distincts du tas, donc false.
       Arrays.equals compare le contenu case par case : après calibrer, les deux tableaux contiennent les mêmes valeurs, donc true. */
}
