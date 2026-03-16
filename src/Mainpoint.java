public class Mainpoint {
    public static void main(String[] args) {
        Point p1 = new Point('x',0.5);
        Point p2 = new Point('y',3.5);
        Point p3 = new Point(p1);
        p1.affiche();
        p2.affiche();
        p3.affiche();
        System.out.println("Après translation :");
        p3.translation(0.5);
        p3.affiche();
    }
}
