package ma.est.autoecole.model;

import java.math.BigDecimal;

public class Forfait {
	private int id, nombreLecons;
	private String nom, description;
	private BigDecimal prix;

	public int getId() {
		return id;
	}

	public void setId(int v) {
		id = v;
	}

	public int getNombreLecons() {
		return nombreLecons;
	}

	public void setNombreLecons(int v) {
		nombreLecons = v;
	}

	public String getNom() {
		return nom;
	}

	public void setNom(String v) {
		nom = v;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String v) {
		description = v;
	}

	public BigDecimal getPrix() {
		return prix;
	}

	public void setPrix(BigDecimal v) {
		prix = v;
	}
}
