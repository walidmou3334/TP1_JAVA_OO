public class Livre {
    private String titre;
    private String auteur;
    private double prix;
    private int nb_pages;
    private boolean prixFixe;
    public Livre(String titre,String auteur,int nb_pages) {
        this.titre=titre;
        this.auteur=auteur;
        this.nb_pages=nb_pages;
        this.prix=-1;
    }
    public Livre(String titre,String auteur,int nb_pages,double prix) {
        this.titre=titre;
        this.auteur=auteur;
        this.prix=prix;
        this.nb_pages=nb_pages;
    }
    public String getTitre() {
        return titre;
    }
    public void setTitre(String title) {
        this.titre = title;
    }
    public String getAuteur() {
        return auteur;
    }
    public void setAuteur(String auteur) {
        this.auteur = auteur;
    }
    public double getPrix() {
        return prix;
    }
    public void setPrix(double prix) {
        if (prixFixe) {
            System.out.println("Erreur : le prix est déjà fixé !");
        } else {
            this.prix = prix;
            this.prixFixe = true;
        }
    }
    public int getNb_pages() {
        return nb_pages;
    }
    public void setNb_pages(int nb_pages) {
        this.nb_pages = nb_pages;
    }
    public String toString() {
        if (prix == -1) {
            return "Livre : " + titre + " | Auteur : " + auteur +" | Pages : " + nb_pages + " | Prix pas encore donné";
        } else {
            return "Livre : " + titre + " | Auteur : " + auteur + " | Pages : " + nb_pages + " | Prix : " + prix;
        }
    }
    public boolean prixFixe() {
        return prixFixe;
    }
    public int compare(Livre l) {
        if (this.nb_pages == l.nb_pages) {
            return 0;
        } else if (this.nb_pages > l.nb_pages) {
            return 1;
        } else {
            return -1;
        }
    }

}
