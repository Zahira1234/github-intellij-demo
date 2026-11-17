public class Main {
    static void deplacer(Point p) { p.x = p.x + 1; p.y = p.y + 1; }
    static void reinitialiser(Point p) { p = new Point(0, 0); }

    public static void main(String[] args) {
        Point p1 = new Point(2, 3);
        Point p2 = p1;
        Point p3 = new Point(2, 3);
        p2.x = 10;

        System.out.println(p1.x);              // ligne A
        System.out.println(p1 == p2);          // ligne B
        System.out.println(p1 == p3);          // ligne C
        deplacer(p3);
        System.out.println(p3.x + ", " + p3.y); // ligne D
        reinitialiser(p1);
        System.out.println(p1.x);              // ligne E
    }
}