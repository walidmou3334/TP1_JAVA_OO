public class Personne {
    private String CIN;
    private String Nom;
    private String Prenom;
    private String Email;
    private int Age;
    public Personne(String cin,String nom,String prenom,String email,int age) {
        this.CIN=cin;
        this.Nom=nom;
        this.Prenom=prenom;
        this.Email=email;
        this.Age=age;
    }
    public void afficherPersonne(){
        System.out.println("CIN: "+CIN +"\nNom: "+Nom +"\nPrenom: "+Prenom +"\nEmail: "+Email +"\nAge: "+Age);
    }

}
