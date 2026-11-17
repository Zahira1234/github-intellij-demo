package tp4.aero;

public class Vol {
    String numero;
    Aeroport depart;
    Aeroport arrivee;
    String date;
    int dureeMinutes;
    double prixBase;
    int capacite;
    int placesVendues;

    // Constructeur complet : placesVendues démarre toujours à 0
    public Vol(String numero, Aeroport depart, Aeroport arrivee, String date,
               int dureeMinutes, double prixBase, int capacite) {
        this.numero = numero;
        this.depart = depart;
        this.arrivee = arrivee;
        this.date = date;
        this.dureeMinutes = dureeMinutes;
        this.prixBase = prixBase;
        this.capacite = capacite;
        this.placesVendues = 0;
    }

    // Capacité par défaut : 180 places (délégation au constructeur complet)
    public Vol(String numero, Aeroport depart, Aeroport arrivee, String date,
               int dureeMinutes, double prixBase) {
        this(numero, depart, arrivee, date, dureeMinutes, prixBase, 180);
    }

    int placesRestantes() {
        return capacite - placesVendues;
    }

    boolean estComplet() {
        return placesRestantes() == 0;
    }

    boolean vendrePlace() {
        if (estComplet()) {
            return false;
        }
        placesVendues++;
        return true;
    }


    String dureeFormatee() {
        return String.format("%dh%02d", dureeMinutes / 60, dureeMinutes % 60);
    }

    void afficher() {
        System.out.println(numero + " | " + depart.decrire() + " -> " + arrivee.decrire()
                + " | " + date + " | " + dureeFormatee() + " | " + prixBase + " DH | "
                + placesRestantes() + " places libres");
    }
}
