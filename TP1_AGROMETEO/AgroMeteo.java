import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Scanner;


public class AgroMeteo {

    // ===================== CONSTANTES (portee : toute la classe) =====================
    static final String FICHIER_CSV = "mesures_saiss.csv";
    static final String SEPARATEUR = ",";
    static final int NB_CHAMPS = 7;

    // Plausibilite (climat du Saiss : de -15 a +50 degres C est largement suffisant)
    static final double TEMP_MIN_PLAUSIBLE = -15.0;
    static final double TEMP_MAX_PLAUSIBLE = 50.0;
    static final int HUMIDITE_MIN = 0;
    static final int HUMIDITE_MAX = 100;

    // Codes d'etat du capteur
    static final int CODE_NORMAL = 1;
    static final int CODE_SUSPECT = 2;
    static final int CODE_PANNE = 3;

    // Seuils de risque
    static final double SEUIL_GEL = 2.0;
    static final double SEUIL_CHALEUR = 30.0;
    static final double SEUIL_VENT_CRITIQUE = 35.0;
    static final double SEUIL_HUMIDITE_BASSE = 40.0;

    // Agronomie et conversions
    static final double T_BASE = 10.0;
    static final double DIVISEUR_MOYENNE_DEUX = 2.0;
    static final double FACTEUR_FAHRENHEIT = 9.0 / 5.0;
    static final double DECALAGE_FAHRENHEIT = 32.0;
    static final double POURCENT = 100.0;
    static final long MS_PAR_HEURE = 3_600_000L;
    static final int HEURES_PAR_JOUR = 24;

    static final Locale LOCALE = Locale.US; // point decimal, pas de virgule

    // ===================== VARIABLES DE CLASSE (static) =====================
    // Mesures RETENUES uniquement (listes paralleles : une position = une mesure)
    static final ArrayList<Long> horodatages = new ArrayList<>();
    static final ArrayList<String> stations = new ArrayList<>();
    static final ArrayList<Double> temperatures = new ArrayList<>();
    static final ArrayList<Integer> humidites = new ArrayList<>();
    static final ArrayList<Double> precipitations = new ArrayList<>();
    static final ArrayList<Integer> vents = new ArrayList<>();

    // Compteurs de qualite
    static int nbLues = 0;
    static int nbRejetees = 0;          // non convertibles
    static int nbEcartPannes = 0;       // code 3
    static int nbEcartImplausibles = 0; // hors plage
    static int nbRetenues = 0;

    // ===================== PARTIE 3 : LECTURE =====================

    /** Lit le CSV ligne par ligne, sans connaitre le nombre de lignes. */
    static void lireFichier(String chemin) {
        try (BufferedReader lecteur = new BufferedReader(new FileReader(chemin))) {
            lecteur.readLine(); // on ignore l'en-tete
            int numeroLigne = 1;
            String ligne;
            while ((ligne = lecteur.readLine()) != null) {
                numeroLigne++;
                nbLues++;
                traiterLigne(ligne, numeroLigne);
            }
        } catch (IOException e) {
            System.err.println("Erreur de lecture du fichier '" + chemin + "' : " + e.getMessage());
        }
    }

    /** Decoupe, convertit puis decide si la mesure est retenue. Ne lance jamais d'exception. */
    static void traiterLigne(String ligne, int numeroLigne) {
        String[] champs = ligne.split(SEPARATEUR);
        if (champs.length != NB_CHAMPS) {
            rejeterLigne(numeroLigne, "nombre de champs incorrect (" + champs.length + " au lieu de " + NB_CHAMPS + ")");
            return;
        }
        try {
            long horodatage = Long.parseLong(champs[0].trim());
            String station = champs[1].trim();
            double temperature = Double.parseDouble(champs[2].trim());
            int humidite = Integer.parseInt(champs[3].trim());
            double precipitation = Double.parseDouble(champs[4].trim());
            int vent = Integer.parseInt(champs[5].trim());
            int codeEtat = Integer.parseInt(champs[6].trim());

            if (estRetenue(temperature, humidite, codeEtat)) {
                horodatages.add(horodatage);
                stations.add(station);
                temperatures.add(temperature);
                humidites.add(humidite);
                precipitations.add(precipitation);
                vents.add(vent);
                nbRetenues++;
            }
        } catch (NumberFormatException e) {
            rejeterLigne(numeroLigne, "champ numerique non convertible -> " + e.getMessage());
        }
    }

    static void rejeterLigne(int numeroLigne, String cause) {
        nbRejetees++;
        System.err.println("Ligne " + numeroLigne + " rejetee : " + cause);
    }

    /** Pourcentage de part dans total. 100.0 force la division en double (evite le 0 de la division entiere). */
    static double tauxPourcentage(int part, int total) {
        if (total == 0) {
            return 0.0;
        }
        return POURCENT * part / total;
    }

    static void afficherBilanQualite() {
        int nbConverties = nbLues - nbRejetees;
        System.out.println("----- Bilan de qualite des donnees -----");
        System.out.println("Lignes lues                  : " + nbLues);
        System.out.println("Lignes acceptees (converties): " + nbConverties);
        System.out.println("Lignes rejetees              : " + nbRejetees);
        System.out.printf(LOCALE, "Taux de lignes acceptees     : %.2f %%%n", tauxPourcentage(nbConverties, nbLues));
        System.out.println("Ecartees (panne, code 3)     : " + nbEcartPannes);
        System.out.println("Ecartees (valeurs implausibles): " + nbEcartImplausibles);
        System.out.println("Mesures retenues pour calculs: " + nbRetenues);
        System.out.printf(LOCALE, "Taux de mesures retenues     : %.2f %%%n", tauxPourcentage(nbRetenues, nbLues));
    }

    // ===================== PARTIE 4 : VALIDATION =====================

    static boolean temperaturePlausible(double temperature) {
        return temperature >= TEMP_MIN_PLAUSIBLE && temperature <= TEMP_MAX_PLAUSIBLE;
    }

    static boolean humiditePlausible(int humidite) {
        return humidite >= HUMIDITE_MIN && humidite <= HUMIDITE_MAX;
    }

    static String libelleEtat(int codeEtat) {
        switch (codeEtat) {
            case CODE_NORMAL:
                return "Normal";
            case CODE_SUSPECT:
                return "Suspecte";
            case CODE_PANNE:
                return "Panne";
            default:
                return "Code inconnu";
        }
    }

    /** Retenue = plausible ET pas en panne (la convertibilite est deja garantie par l'appelant). */
    static boolean estRetenue(double temperature, int humidite, int codeEtat) {
        if (codeEtat == CODE_PANNE) {
            nbEcartPannes++;
            return false;
        }
        if (!temperaturePlausible(temperature) || !humiditePlausible(humidite)) {
            nbEcartImplausibles++;
            // Comparaison avec le code declare par le capteur
            System.err.println("Info : mesure ecartee (temp=" + temperature + ", hum=" + humidite
                    + ") ; etat declare = " + libelleEtat(codeEtat));
            return false;
        }
        return true;
    }

    // ===================== PARTIE 5 : INDICATEURS =====================

    /** L'ordre compte : l'incendie (plus grave) doit etre teste AVANT le simple stress thermique. */
    static String niveauRisque(double temperature, int vent, int humidite) {
        if (temperature < SEUIL_GEL) {
            return "Risque de gel";
        } else if (temperature > SEUIL_CHALEUR && vent > SEUIL_VENT_CRITIQUE && humidite < SEUIL_HUMIDITE_BASSE) {
            return "Risque d'incendie";
        } else if (temperature > SEUIL_CHALEUR) {
            return "Stress thermique";
        } else {
            return "Conditions normales";
        }
    }

    static double degresJoursCroissance(double tMax, double tMin) {
        double djc = moyenne(tMax, tMin) - T_BASE;
        return djc < 0 ? 0.0 : djc;
    }

    static double celsiusEnFahrenheit(double celsius) {
        return celsius * FACTEUR_FAHRENHEIT + DECALAGE_FAHRENHEIT;
    }

    static double fahrenheitEnCelsius(double fahrenheit) {
        return (fahrenheit - DECALAGE_FAHRENHEIT) / FACTEUR_FAHRENHEIT;
    }

    // ===================== PARTIE 6 : SURCHARGE + PASSAGE PAR VALEUR =====================
    /** Version tableau. */
    static double moyenne(double[] valeurs) {
        if (valeurs.length == 0) {
            return 0.0;}
        double somme = 0.0;
        for (double v : valeurs) {
            somme += v;}
        return somme / valeurs.length;}
    /** Version deux valeurs (surcharge). */
    static double moyenne(double a, double b) {
        return (a + b) / DIVISEUR_MOYENNE_DEUX;
    }
    /** Ne modifie PAS la variable de l'appelant : on incremente une copie (passage par valeur). */
    static void incrementer(int compteur) {
        compteur++;
    }
    // ===================== RAPPORTS =====================
    static boolean stationExiste(String nom) {
        for (String s : stations) {
            if (s.equalsIgnoreCase(nom)) {
                return true;}}
        return false;}
    static String heureUtc(long horodatage) {
        long heure = (horodatage / MS_PAR_HEURE) % HEURES_PAR_JOUR;
        return String.format("%02d:00", heure);}
    static void afficherRapportStation(String nom) {
        int n = 0;
        for (String s : stations) {
            if (s.equalsIgnoreCase(nom)) {
                n++;}}
        double[] temps = new double[n];
        double cumulPluie = 0.0;
        double tMin = Double.MAX_VALUE;
        double tMax = -Double.MAX_VALUE;
        int k = 0;
        System.out.println("===== Rapport : " + nom.toUpperCase() + " =====");
        System.out.printf("%-8s %12s %9s %6s %10s %-20s%n",
                "Heure", "Temp (C)", "Hum (%)", "Vent", "Pluie(mm)", "Niveau");
        for (int i = 0; i < stations.size(); i++) {
            if (!stations.get(i).equalsIgnoreCase(nom)) {
                continue;
            }
            double t = temperatures.get(i);
            temps[k++] = t;
            cumulPluie += precipitations.get(i);
            if (t < tMin) {
                tMin = t;
            }
            if (t > tMax) {
                tMax = t;
            }
            System.out.printf(LOCALE, "%-8s %12.2f %9d %6d %10.2f %-20s%n",
                    heureUtc(horodatages.get(i)), t, humidites.get(i), vents.get(i),
                    precipitations.get(i), niveauRisque(t, vents.get(i), humidites.get(i)));
        }
        double moy = moyenne(temps);
        System.out.println("---------------------------------------------");
        System.out.printf(LOCALE, "Temperature min      : %8.2f C%n", tMin);
        System.out.printf(LOCALE, "Temperature max      : %8.2f C%n", tMax);
        System.out.printf(LOCALE, "Amplitude thermique  : %8.2f C%n", tMax - tMin);
        System.out.printf(LOCALE, "Temperature moyenne  : %8.2f C  (%.2f F)%n", moy, celsiusEnFahrenheit(moy));
        System.out.printf(LOCALE, "Cumul precipitations : %8.2f mm%n", cumulPluie);
        System.out.printf(LOCALE, "Degres-jours (DJC)   : %8.2f C.j%n", degresJoursCroissance(tMax, tMin));}
    static void afficherToutesAlertes() {
        System.out.println("===== Alertes =====");
        int nbAlertes = 0;
        for (int i = 0; i < stations.size(); i++) {
            String niveau = niveauRisque(temperatures.get(i), vents.get(i), humidites.get(i));
            if (!niveau.equals("Conditions normales")) {
                nbAlertes++;
                System.out.printf(LOCALE, "%-10s %-6s %7.2f C  vent %3d km/h  hum %3d %%  -> %s%n",
                        stations.get(i), heureUtc(horodatages.get(i)), temperatures.get(i),
                        vents.get(i), humidites.get(i), niveau);}}
        if (nbAlertes == 0) {
            System.out.println("Aucune alerte.");}}

    // ===================== PARTIE 7 : MENU ET SAISIES =====================

    /** Lit un entier ; redemande tant que la saisie n'est pas valide (au moins une saisie : do-while). */
    static int lireEntier(Scanner sc, String message) {
        Integer resultat = null;
        do {
            System.out.print(message);
            String saisie = sc.nextLine().trim();   // nextLine partout : pas de retour chariot "oublie"
            try {
                resultat = Integer.parseInt(saisie);
            } catch (NumberFormatException e) {
                System.out.println("Saisie invalide : veuillez entrer un nombre entier.");
            }
        } while (resultat == null);
        return resultat;
    }

    static double lireDecimal(Scanner sc, String message) {
        Double resultat = null;
        do {
            System.out.print(message);
            String saisie = sc.nextLine().trim().replace(',', '.');
            try {
                resultat = Double.parseDouble(saisie);
            } catch (NumberFormatException e) {
                System.out.println("Saisie invalide : veuillez entrer un nombre (ex. 21.5).");
            }
        } while (resultat == null);
        return resultat;
    }

    static String lireStationExistante(Scanner sc) {
        String nom;
        do {
            System.out.print("Nom de la station (ex. SAISS-01) : ");
            nom = sc.nextLine().trim();
            if (!stationExiste(nom)) {
                System.out.println("Station inconnue ou sans mesure retenue : '" + nom + "'.");
            }
        } while (!stationExiste(nom));
        return nom;
    }

    static void afficherMenu() {
        System.out.println();
        System.out.println("===== AgroMeteo Saiss =====");
        System.out.println("1. Afficher le rapport d'une station");
        System.out.println("2. Afficher toutes les alertes");
        System.out.println("3. Convertir une temperature (C <-> F)");
        System.out.println("4. Afficher le bilan de qualite des donnees");
        System.out.println("0. Quitter");
    }

    static void menuConversion(Scanner sc) {
        int sens = lireEntier(sc, "1 = C vers F, 2 = F vers C : ");
        switch (sens) {
            case 1: {
                double c = lireDecimal(sc, "Temperature en C : ");
                System.out.printf(LOCALE, "%.2f C = %.2f F%n", c, celsiusEnFahrenheit(c));
                break;
            }
            case 2: {
                double f = lireDecimal(sc, "Temperature en F : ");
                System.out.printf(LOCALE, "%.2f F = %.2f C%n", f, fahrenheitEnCelsius(f));
                break;
            }
            default:
                System.out.println("Choix invalide (1 ou 2 attendu).");
        }
    }

    // ===================== MAIN =====================

    public static void main(String[] args) {
        // Partie 6.2 : demonstration du passage par valeur
        int compteur = 0;                       // variable LOCALE (portee : main)
        System.out.println("Compteur avant : " + compteur);
        incrementer(compteur);
        System.out.println("Compteur apres : " + compteur + "  (inchange : passage par valeur)");

        lireFichier(FICHIER_CSV);
        afficherBilanQualite();

        // Partie 6.1 : utilisation des deux versions de moyenne
        double[] tousLesTemps = new double[temperatures.size()];
        for (int i = 0; i < tousLesTemps.length; i++) {
            tousLesTemps[i] = temperatures.get(i);
        }
        System.out.printf(LOCALE, "Moyenne globale (tableau)  : %.2f C%n", moyenne(tousLesTemps));
        System.out.printf(LOCALE, "Moyenne de 18.4 et 26.9    : %.2f C%n", moyenne(18.4, 26.9));

        Scanner sc = new Scanner(System.in);
        int choix;
        do {
            afficherMenu();
            choix = lireEntier(sc, "Votre choix : ");
            switch (choix) {
                case 1:
                    afficherRapportStation(lireStationExistante(sc));
                    break;
                case 2:
                    afficherToutesAlertes();
                    break;
                case 3:
                    menuConversion(sc);
                    break;
                case 4:
                    afficherBilanQualite();
                    break;
                case 0:
                    System.out.println("Au revoir !");
                    break;
                default:
                    System.out.println("Choix hors menu : tapez 0, 1, 2, 3 ou 4.");
            }
        } while (choix != 0);
        sc.close();
    }
}