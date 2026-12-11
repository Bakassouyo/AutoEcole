package ma.est.autoecole.service;

import ma.est.autoecole.dao.UtilisateurDao;
import ma.est.autoecole.model.Utilisateur;
import ma.est.autoecole.util.PasswordUtil;

public class AuthService {
	private final UtilisateurDao dao;

	public AuthService(UtilisateurDao dao) {
		this.dao = dao;
	}

	public Utilisateur login(String username, String password) throws Exception {
		if (username == null || password == null || username.isBlank() || password.isBlank())
			return null;
		Utilisateur u = dao.findByUsername(username.trim());
		return u != null && PasswordUtil.verify(password, u.getPasswordHash()) ? u : null;
	}
}
