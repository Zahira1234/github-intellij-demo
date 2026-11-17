package tp4.aero;

public class Aeroport {
    String code;
    String ville;
    String pays;

    public Aeroport(String code, String ville, String pays) {
        this.code = code;
        this.ville = ville;
        this.pays = pays;
    }

    // Exemple : "Casablanca (CMN)"
    String decrire() {
        return ville + " (" + code + ")";
    }
}