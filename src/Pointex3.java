public class Pointex3 {
   private String Nom;
   private double Abscisse;
   public Pointex3(String nom, double abscisse){
       this.Nom=nom;
       this.Abscisse=abscisse;
   }
   public void afficherPointex3(){
       System.out.println("Nom: "+Nom+" | Abscisse: "+Abscisse);
   }
    public void translation(double x){
        this.Abscisse=x+this.Abscisse;
    }
}
