package ma.est.autoecole.util;

public class PasswordSetup {
	public static void main(String[] args) {
		System.out.println("INSERT INTO auto_ecole_db.utilisateur(username,password_hash,role) VALUES");
		System.out.println("('admin','" + PasswordUtil.hash("Admin123!") + "','ADMIN'),");
		System.out.println("('secretaire','" + PasswordUtil.hash("Secretaire123!") + "','SECRETAIRE');");
	}
}
