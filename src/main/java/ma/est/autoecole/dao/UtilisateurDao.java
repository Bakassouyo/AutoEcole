package ma.est.autoecole.dao;
import ma.est.autoecole.model.Utilisateur;

public interface UtilisateurDao {
	Utilisateur findByUsername(String username) throws Exception;
}
