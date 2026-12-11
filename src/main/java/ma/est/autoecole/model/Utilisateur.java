package ma.est.autoecole.model;
public class Utilisateur {
    private int id; private String username, passwordHash, role;
    public int getId(){return id;} public void setId(int v){id=v;}
    public String getUsername(){return username;} public void setUsername(String v){username=v;}
    public String getPasswordHash(){return passwordHash;} public void setPasswordHash(String v){passwordHash=v;}
    public String getRole(){return role;} public void setRole(String v){role=v;}
}
