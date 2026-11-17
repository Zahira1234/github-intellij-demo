package org.example;

public class Exo2_Statistiques {

    static final double ABSENT = -999;

    static double moyenneValide(double[] t) {
        double somme = 0;
        int n = 0;
        for (int i = 0; i < t.length; i++) {
            if (t[i] != ABSENT) {
                somme = somme + t[i];
                n = n + 1;
            }
        }
        if (n == 0) {
            return 0;
        }
        return somme / n;
    }

    static int indexMax(double[] t) {
        int iMax = -1;
        for (int i = 0; i < t.length; i++) {
            if (t[i] != ABSENT) {
                if (iMax == -1 || t[i] > t[iMax]) {
                    iMax = i;
                }
            }
        }
        return iMax;
    }

    static int indexMin(double[] t) {
        int iMin = -1;
        for (int i = 0; i < t.length; i++) {
            if (t[i] != ABSENT) {
                if (iMin == -1 || t[i] < t[iMin]) {
                    iMin = i;
                }
            }
        }
        return iMin;
    }

    static int compterAuDessus(double[] t, double seuil) {
        int n = 0;
        for (int i = 0; i < t.length; i++) {
            if (t[i] != ABSENT && t[i] > seuil) {
                n = n + 1;
            }
        }
        return n;
    }

    static int premiereAbsence(double[] t) {
        for (int i = 0; i < t.length; i++) {
            if (t[i] == ABSENT) {
                return i;
            }
        }
        return -1;
    }

    static int nbAbsences(double[] t) {
        int n = 0;
        for (int i = 0; i < t.length; i++) {
            if (t[i] == ABSENT) {
                n = n + 1;
            }
        }
        return n;
    }

    static int plusLongueSerie(double[] t, double seuil) {
        int courante = 0;
        int meilleure = 0;
        for (int i = 0; i < t.length; i++) {
            if (t[i] != ABSENT && t[i] > seuil) {
                courante = courante + 1;
                if (courante > meilleure) {
                    meilleure = courante;
                }
            } else {
                courante = 0;
            }
        }
        return meilleure;
    }

    public static void main(String[] args) {
        double[] t = {21.0, 23.5, -999, 25.0, 26.5, 24.0, 22.5,
                      -999, 19.5, 18.0, 20.5, 27.5, 28.0, 24.5};
        int iMax = indexMax(t);
        int iMin = indexMin(t);

        System.out.println("=== Station Fès-Saïss : " + t.length + " jours ===");
        System.out.println("Mesures absentes  : " + nbAbsences(t) + " (première au jour " + (premiereAbsence(t) + 1) + ")");
        System.out.printf("Moyenne valide    : %.2f °C%n", moyenneValide(t));
        System.out.println("Maximum           : " + t[iMax] + " °C (jour " + (iMax + 1) + ")");
        System.out.println("Minimum           : " + t[iMin] + " °C (jour " + (iMin + 1) + ")");
        System.out.println("Jours > 24 °C     : " + compterAuDessus(t, 24));
        System.out.println("Plus longue série > 24 °C : " + plusLongueSerie(t, 24) + " jour(s)");
    }
}
