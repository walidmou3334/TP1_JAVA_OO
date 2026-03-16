import java.util.Arrays;

public class Mainex4 {
    public static void main(String[] args) {
        Livre l1 = new Livre("home","walid",102);
        Livre l2 = new Livre("home2","moumni",87,29);
        Livre l3 = new Livre("home3","wamo",27,23.1);
        Livre l4 = new Livre("home4","walidmou",152,25.5);

        System.out.println(l1.toString());
        System.out.println(l2.toString());
        System.out.println(l3.toString());
        System.out.println(l4.toString());

        System.out.println("modifier prix de la livre "+l1.getTitre());
        l1.setPrix(33);
        System.out.println(l1.toString());

        System.out.println("Ajouter des livres dans une etagere");
        Etagere e1 = new Etagere(3);
        System.out.println("ajouter livre 1");
        e1.ajouter(l1);
        System.out.println("ajouter livre 2");
        e1.ajouter(l2);
        System.out.println("ajouter livre 3");
        e1.ajouter(l3);
        System.out.println("ajouter livre 4");
        e1.ajouter(l4);

        System.out.println("capacite de etagere :" +e1.capaciteEtagere());
        System.out.println("nombre de livre dans etagere :" +e1.getNbLivres());

        System.out.println("supprimer livre 3");
        e1.supprimerLivre(2);

        System.out.println("capacite de etagere :" +e1.capaciteEtagere());
        System.out.println("nombre de livre dans etagere :" +e1.getNbLivres());

    }
}
