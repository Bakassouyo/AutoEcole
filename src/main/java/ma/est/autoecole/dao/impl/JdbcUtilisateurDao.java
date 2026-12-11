package ma.est.autoecole.dao.impl;

import java.sql.*;
import ma.est.autoecole.config.Database;
import ma.est.autoecole.dao.UtilisateurDao;
import ma.est.autoecole.model.Utilisateur;

public class JdbcUtilisateurDao implements UtilisateurDao {
	public Utilisateur findByUsername(String username) throws Exception {
		String sql = "SELECT id,username,password_hash,role FROM utilisateur WHERE username=? AND actif=1";
		try (Connection c = Database.getConnection(); PreparedStatement p = c.prepareStatement(sql)) {
			p.setString(1, username);
			try (ResultSet r = p.executeQuery()) {
				if (!r.next())
					return null;
				Utilisateur u = new Utilisateur();
				u.setId(r.getInt("id"));
				u.setUsername(r.getString("username"));
				u.setPasswordHash(r.getString("password_hash"));
				u.setRole(r.getString("role"));
				return u;
			}
		}
	}
}
