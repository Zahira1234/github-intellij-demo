public class Main {
    public static void main(String[] args) {
        double[] notes = {13.00, 16.5, 14, 0};
        double somme = 0;

        for (int i = 0; i < notes.length; i++) {
            System.out.println(notes[i]);
            somme = somme + notes[i];
        }

        System.out.println("moyenne: " + somme / notes.length);
    }
}