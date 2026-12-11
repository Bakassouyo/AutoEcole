package ma.est.autoecole.model;
public class Moniteur {
    private int id;
    private String nom, prenom, telephone, email, numeroPermis;
    public int getId(){return id;} public void setId(int v){id=v;}
    public String getNom(){return nom;} public void setNom(String v){nom=v;}
    public String getPrenom(){return prenom;} public void setPrenom(String v){prenom=v;}
    public String getTelephone(){return telephone;} public void setTelephone(String v){telephone=v;}
    public String getEmail(){return email;} public void setEmail(String v){email=v;}
    public String getNumeroPermis(){return numeroPermis;} public void setNumeroPermis(String v){numeroPermis=v;}
}
