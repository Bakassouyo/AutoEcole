package ma.est.autoecole.dao.impl;
import java.sql.*;import java.util.*;import ma.est.autoecole.config.Database;import ma.est.autoecole.dao.MoniteurDao;import ma.est.autoecole.model.Moniteur;
public class JdbcMoniteurDao implements MoniteurDao{
 public List<Moniteur> findAll()throws Exception{List<Moniteur>l=new ArrayList<>();try(Connection c=Database.getConnection();PreparedStatement p=c.prepareStatement("SELECT * FROM moniteur WHERE actif=1 ORDER BY nom");ResultSet r=p.executeQuery()){while(r.next()){Moniteur m=new Moniteur();m.setId(r.getInt("id"));m.setNom(r.getString("nom"));m.setPrenom(r.getString("prenom"));m.setTelephone(r.getString("telephone"));m.setEmail(r.getString("email"));m.setNumeroPermis(r.getString("numero_permis"));l.add(m);}}return l;}
 public void insert(Moniteur m)throws Exception{try(Connection c=Database.getConnection();PreparedStatement p=c.prepareStatement("INSERT INTO moniteur(nom,prenom,telephone,email,numero_permis) VALUES(?,?,?,?,?)")){p.setString(1,m.getNom());p.setString(2,m.getPrenom());p.setString(3,m.getTelephone());p.setString(4,m.getEmail());p.setString(5,m.getNumeroPermis());p.executeUpdate();}}
 public void delete(int id)throws Exception{try(Connection c=Database.getConnection();PreparedStatement p=c.prepareStatement("UPDATE moniteur SET actif=0 WHERE id=?")){p.setInt(1,id);p.executeUpdate();}}
 public int count()throws Exception{try(Connection c=Database.getConnection();PreparedStatement p=c.prepareStatement("SELECT COUNT(*) FROM moniteur WHERE actif=1");ResultSet r=p.executeQuery()){r.next();return r.getInt(1);}}
}
