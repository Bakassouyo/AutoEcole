package ma.est.autoecole.dao.impl;

import java.sql.*;
import java.sql.Date;
import java.util.*;
import ma.est.autoecole.config.Database;
import ma.est.autoecole.dao.CandidatDao;
import ma.est.autoecole.model.Candidat;

public class JdbcCandidatDao implements CandidatDao {
	public List<Candidat> search(String mot, Integer forfaitId) throws Exception {
		List<Candidat> l = new ArrayList<>();
		String sql = "SELECT c.*,f.nom forfait_nom FROM candidat c JOIN forfait f ON f.id=c.forfait_id WHERE c.actif=1 AND (c.nom LIKE ? OR c.prenom LIKE ?) AND (? IS NULL OR c.forfait_id=?) ORDER BY c.nom";
		try (Connection c = Database.getConnection(); PreparedStatement p = c.prepareStatement(sql)) {
			String q = "%" + (mot == null ? "" : mot) + "%";
			p.setString(1, q);
			p.setString(2, q);
			if (forfaitId == null) {
				p.setNull(3, Types.INTEGER);
				p.setNull(4, Types.INTEGER);
			} else {
				p.setInt(3, forfaitId);
				p.setInt(4, forfaitId);
			}
			try (ResultSet r = p.executeQuery()) {
				while (r.next()) {
					Candidat x = new Candidat();
					x.setId(r.getInt("id"));
					x.setNom(r.getString("nom"));
					x.setPrenom(r.getString("prenom"));
					x.setCin(r.getString("cin"));
					x.setTelephone(r.getString("telephone"));
					x.setEmail(r.getString("email"));
					x.setDateInscription(r.getDate("date_inscription").toLocalDate());
					x.setForfaitId(r.getInt("forfait_id"));
					x.setForfaitNom(r.getString("forfait_nom"));
					l.add(x);
				}
			}
		}
		return l;
	}

	public void insert(Candidat x) throws Exception {
		String s = "INSERT INTO candidat(nom,prenom,cin,telephone,email,date_inscription,forfait_id) VALUES(?,?,?,?,?,?,?)";
		try (Connection c = Database.getConnection(); PreparedStatement p = c.prepareStatement(s)) {
			p.setString(1, x.getNom());
			p.setString(2, x.getPrenom());
			p.setString(3, x.getCin());
			p.setString(4, x.getTelephone());
			p.setString(5, x.getEmail());
			p.setDate(6, Date.valueOf(x.getDateInscription()));
			p.setInt(7, x.getForfaitId());
			p.executeUpdate();
		}
	}

	public void delete(int id) throws Exception {
		try (Connection c = Database.getConnection();
				PreparedStatement p = c.prepareStatement("UPDATE candidat SET actif=0 WHERE id=?")) {
			p.setInt(1, id);
			p.executeUpdate();
		}
	}

	public int count() throws Exception {
		return scalar("SELECT COUNT(*) FROM candidat WHERE actif=1", 0);
	}

	public int countLessons(int id) throws Exception {
		return scalar("SELECT COUNT(*) FROM lecon WHERE candidat_id=? AND statut<>'ANNULEE'", id);
	}

	public int forfaitLimit(int id) throws Exception {
		return scalar("SELECT f.nombre_lecons FROM candidat c JOIN forfait f ON f.id=c.forfait_id WHERE c.id=?", id);
	}

	private int scalar(String s, int id) throws Exception {
		try (Connection c = Database.getConnection(); PreparedStatement p = c.prepareStatement(s)) {
			if (id != 0)
				p.setInt(1, id);
			try (ResultSet r = p.executeQuery()) {
				return r.next() ? r.getInt(1) : 0;
			}
		}
	}
}
