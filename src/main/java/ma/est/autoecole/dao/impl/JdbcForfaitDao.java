package ma.est.autoecole.dao.impl;
import java.sql.*; import java.util.*;
import ma.est.autoecole.config.Database; import ma.est.autoecole.dao.ForfaitDao; import ma.est.autoecole.model.Forfait;
public class JdbcForfaitDao implements ForfaitDao {
 public List<Forfait> findAll() throws Exception {
  List<Forfait> list=new ArrayList<>();
  try(Connection c=Database.getConnection(); PreparedStatement p=c.prepareStatement("SELECT * FROM forfait ORDER BY prix"); ResultSet r=p.executeQuery()){
   while(r.next()){Forfait f=new Forfait();f.setId(r.getInt("id"));f.setNom(r.getString("nom"));f.setNombreLecons(r.getInt("nombre_lecons"));f.setPrix(r.getBigDecimal("prix"));f.setDescription(r.getString("description"));list.add(f);}
  } return list;
 }
}
