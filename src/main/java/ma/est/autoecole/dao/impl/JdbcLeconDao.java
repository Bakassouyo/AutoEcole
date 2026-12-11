package ma.est.autoecole.dao.impl;

import java.sql.*;
import java.sql.Date;
import java.time.*;
import java.util.*;
import ma.est.autoecole.config.Database;
import ma.est.autoecole.dao.LeconDao;
import ma.est.autoecole.model.Lecon;

public class JdbcLeconDao implements LeconDao {
	public List<Lecon> findAll() throws Exception {
		List<Lecon> l = new ArrayList<>();
		String s = "SELECT l.*,CONCAT(c.prenom,' ',c.nom) candidat_nom,CONCAT(m.prenom,' ',m.nom) moniteur_nom FROM lecon l JOIN candidat c ON c.id=l.candidat_id JOIN moniteur m ON m.id=l.moniteur_id ORDER BY date_lecon,heure_debut";
		try (Connection c = Database.getConnection();
				PreparedStatement p = c.prepareStatement(s);
				ResultSet r = p.executeQuery()) {
			while (r.next()) {
				Lecon x = new Lecon();
				x.setId(r.getInt("id"));
				x.setDateLecon(r.getDate("date_lecon").toLocalDate());
				x.setHeureDebut(r.getTime("heure_debut").toLocalTime());
				x.setHeureFin(r.getTime("heure_fin").toLocalTime());
				x.setStatut(r.getString("statut"));
				x.setCandidatId(r.getInt("candidat_id"));
				x.setMoniteurId(r.getInt("moniteur_id"));
				x.setCandidatNom(r.getString("candidat_nom"));
				x.setMoniteurNom(r.getString("moniteur_nom"));
				l.add(x);
			}
		}
		return l;
	}

	public void insert(Lecon x) throws Exception {
		String s = "INSERT INTO lecon(date_lecon,heure_debut,heure_fin,statut,candidat_id,moniteur_id) VALUES(?,?,?,?,?,?)";
		try (Connection c = Database.getConnection(); PreparedStatement p = c.prepareStatement(s)) {
			p.setDate(1, Date.valueOf(x.getDateLecon()));
			p.setTime(2, Time.valueOf(x.getHeureDebut()));
			p.setTime(3, Time.valueOf(x.getHeureFin()));
			p.setString(4, x.getStatut());
			p.setInt(5, x.getCandidatId());
			p.setInt(6, x.getMoniteurId());
			p.executeUpdate();
		}
	}

	public void delete(int id) throws Exception {
		try (Connection c = Database.getConnection();
				PreparedStatement p = c.prepareStatement("DELETE FROM lecon WHERE id=?")) {
			p.setInt(1, id);
			p.executeUpdate();
		}
	}

	public int count() throws Exception {
		try (Connection c = Database.getConnection();
				PreparedStatement p = c.prepareStatement("SELECT COUNT(*) FROM lecon");
				ResultSet r = p.executeQuery()) {
			r.next();
			return r.getInt(1);
		}
	}

	public boolean hasOverlap(int mid, LocalDate d, LocalTime a, LocalTime b) throws Exception {
		String s = "SELECT COUNT(*) FROM lecon WHERE moniteur_id=? AND date_lecon=? AND statut<>'ANNULEE' AND (? < heure_fin AND ? > heure_debut)";
		try (Connection c = Database.getConnection(); PreparedStatement p = c.prepareStatement(s)) {
			p.setInt(1, mid);
			p.setDate(2, Date.valueOf(d));
			p.setTime(3, Time.valueOf(a));
			p.setTime(4, Time.valueOf(b));
			try (ResultSet r = p.executeQuery()) {
				r.next();
				return r.getInt(1) > 0;
			}
		}
	}
}
