package org.example;

import java.util.Arrays;

public class Exo1_Releve {
    public static void main(String[] args) {
        double[] temp = {18.5, 22.0, 25.5, 23.0, 19.0, 21.5, 20.0};
        String[] jours = {"Lun", "Mar", "Mer", "Jeu", "Ven", "Sam", "Dim"};

        // Question 1
        System.out.println("Relevé brut : " + Arrays.toString(temp));
        // System.out.println(temp);  // affiche une adresse du type [D@1b6d3586 : c'est la référence, pas le contenu

        // Question 2
        System.out.println("Nombre de jours : " + temp.length);
        System.out.println("Premier jour : " + temp[0] + " °C, dernier jour : " + temp[temp.length - 1] + " °C");

        // Question 3 : mardi = index 1
        temp[1] = 23.0;
        System.out.println("Après correction de mardi : " + Arrays.toString(temp));

        // Question 4
        for (int i = 0; i < temp.length; i++) {
            System.out.println(jours[i] + " : " + temp[i] + " °C");
        }

        // Question 5
        for (double v : temp) {
            System.out.print(v + " ");
        }
        System.out.println();

        // Question 6 : erreur volontaire
        // System.out.println(temp[7]);
        // Message : ArrayIndexOutOfBoundsException: Index 7 out of bounds for length 7
        //           at Exo1_Releve.main(Exo1_Releve.java:<numéro de ligne>)
    }
}
