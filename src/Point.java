public class Point {
    private char Nom;
    private double abscisse;
    public Point(char nom,double abscisse ) {
        this.Nom=nom;
        this.abscisse=abscisse;
    }
    public Point(Point p) {
        this.Nom=p.Nom;
        this.abscisse=p.abscisse;
    }
    public void affiche(){
        System.out.println("Nom: "+Nom+"\nAbscisse: "+abscisse);
    }
    public void translation(double x){
        this.abscisse=x+this.abscisse;
    }
}
