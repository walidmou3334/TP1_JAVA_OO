import java.util.Arrays;

public class Mainex3 {
    public static void main(String[] args) {
        Pointex3 p1 = new Pointex3("point1",3.1);
        Pointex3 p2 = new Pointex3("point2",3.2);
        Pointex3 p3 = new Pointex3("point3",3.3);
        p1.afficherPointex3();
        p2.afficherPointex3();
        p3.afficherPointex3();
        System.out.println("Après translation :");
        p1.translation(2.3);
        p2.translation(0.3);
        p1.afficherPointex3();
        p2.afficherPointex3();
    }
}
