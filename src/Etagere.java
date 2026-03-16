public class Etagere {
    private Livre[] livres;
    private int nbLivres;
    public Etagere(int n) {
        this.livres = new Livre[n];
        this.nbLivres = 0;
    }
    public int getNbLivres(){
        return this.nbLivres;
    }
    public int capaciteEtagere(){
        return this.livres.length;
    }
    public void ajouter (Livre l){
        if (this.nbLivres < this.livres.length){
            this.livres[this.nbLivres] = l;
            this.nbLivres++;
        }else {
            System.out.println("l'étagère est pleine.");
        }
    }
    public Livre getLivre(int id){
        if (id >= 1 && id <= this.nbLivres){
            return this.livres[id-1];
        }
        else {
            return null;
        }
    }
    public int chercherLivre(String titre, String auteur){
        for (int i = 0; i < this.nbLivres; i++) {
            if (this.livres[i].getTitre().equals(titre) && this.livres[i].getAuteur().equals(auteur)){
                return i+1;
            }
        }
        return 0;
    }
    public void supprimerLivre(int id){
        for (int i = id-1; i < this.nbLivres-1; i++) {
            this.livres[i] = this.livres[i+1];
        }
        this.livres[this.nbLivres-1] = null;
        this.nbLivres--;
    }
}