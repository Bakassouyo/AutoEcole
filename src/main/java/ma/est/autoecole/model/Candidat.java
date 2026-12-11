package ma.est.autoecole.model;
import java.time.LocalDate;
public class Candidat {
    private int id, forfaitId;
    private String nom, prenom, cin, telephone, email, forfaitNom;
    private LocalDate dateInscription;
    public int getId(){return id;} public void setId(int v){id=v;}
    public int getForfaitId(){return forfaitId;} public void setForfaitId(int v){forfaitId=v;}
    public String getNom(){return nom;} public void setNom(String v){nom=v;}
    public String getPrenom(){return prenom;} public void setPrenom(String v){prenom=v;}
    public String getCin(){return cin;} public void setCin(String v){cin=v;}
    public String getTelephone(){return telephone;} public void setTelephone(String v){telephone=v;}
    public String getEmail(){return email;} public void setEmail(String v){email=v;}
    public String getForfaitNom(){return forfaitNom;} public void setForfaitNom(String v){forfaitNom=v;}
    public LocalDate getDateInscription(){return dateInscription;} public void setDateInscription(LocalDate v){dateInscription=v;}
}
