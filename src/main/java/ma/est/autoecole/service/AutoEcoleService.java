package ma.est.autoecole.service;


import ma.est.autoecole.dao.*;
import ma.est.autoecole.model.*;

public class AutoEcoleService {
	private final CandidatDao candidats;
	private final LeconDao lecons;

	public AutoEcoleService(CandidatDao c, LeconDao l) {
		candidats = c;
		lecons = l;
	}

	public void ajouterLecon(Lecon l) throws Exception {
		if (l.getHeureFin() == null || l.getHeureDebut() == null || !l.getHeureFin().isAfter(l.getHeureDebut()))
			throw new IllegalArgumentException("L'heure de fin doit être après l'heure de début.");
		if (candidats.countLessons(l.getCandidatId()) >= candidats.forfaitLimit(l.getCandidatId()))
			throw new IllegalArgumentException("Le candidat a atteint le nombre de leçons de son forfait.");
		if (lecons.hasOverlap(l.getMoniteurId(), l.getDateLecon(), l.getHeureDebut(), l.getHeureFin()))
			throw new IllegalArgumentException("Le moniteur a déjà une leçon sur ce créneau.");
		lecons.insert(l);
	}
}
