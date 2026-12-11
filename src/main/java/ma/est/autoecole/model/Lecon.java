package ma.est.autoecole.model;
import java.time.LocalDate;
import java.time.LocalTime;
public class Lecon {
    private int id, candidatId, moniteurId;
    private LocalDate dateLecon;
    private LocalTime heureDebut, heureFin;
    private String statut, candidatNom, moniteurNom;
    public int getId(){return id;} public void setId(int v){id=v;}
    public int getCandidatId(){return candidatId;} public void setCandidatId(int v){candidatId=v;}
    public int getMoniteurId(){return moniteurId;} public void setMoniteurId(int v){moniteurId=v;}
    public LocalDate getDateLecon(){return dateLecon;} public void setDateLecon(LocalDate v){dateLecon=v;}
    public LocalTime getHeureDebut(){return heureDebut;} public void setHeureDebut(LocalTime v){heureDebut=v;}
    public LocalTime getHeureFin(){return heureFin;} public void setHeureFin(LocalTime v){heureFin=v;}
    public String getStatut(){return statut;} public void setStatut(String v){statut=v;}
    public String getCandidatNom(){return candidatNom;} public void setCandidatNom(String v){candidatNom=v;}
    public String getMoniteurNom(){return moniteurNom;} public void setMoniteurNom(String v){moniteurNom=v;}
}
