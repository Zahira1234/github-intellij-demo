package tp4.aero;

public class Reservation {
    String code;
    Passager passager;
    Vol vol;
    boolean confirmee;
    double prixPaye;

    public Reservation(String code, Passager passager, Vol vol) {
        this.code = code;
        this.passager = passager;
        this.vol = vol;
        this.confirmee = false;
    }

    boolean confirmer() {
        if (passager == null || vol == null) {
            return false;                         // objet null : on ne vend rien
        }
        if (confirmee) {
            return false;                         // jamais deux places pour une réservation
        }
        if (!vol.vendrePlace()) {
            return false;                         // vol complet
        }
        prixPaye = passager.prixAPayer(vol);      // le type réel du passager décide du prix
        confirmee = true;
        return true;
    }

    void afficher() {
        String qui = (passager == null) ? "passager inconnu" : passager.nomComplet();
        String quoi = (vol == null) ? "vol inconnu"
                : vol.numero + " " + vol.depart.code + "->" + vol.arrivee.code;
        String prix = confirmee ? prixPaye + " DH" : "NON CONFIRMÉE";
        System.out.println(code + " | " + qui + " | " + quoi + " | " + prix);
    }
}
