package ma.est.autoecole.web;

import jakarta.servlet.ServletException;

import jakarta.servlet.http.*; // types only; mapping is XML
import java.io.IOException;
import java.time.*;
import ma.est.autoecole.dao.impl.*;
import ma.est.autoecole.model.*;
import ma.est.autoecole.service.*;

public class FrontController extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private JdbcCandidatDao candidatDao;
	private JdbcMoniteurDao moniteurDao;
	private JdbcForfaitDao forfaitDao;
	private JdbcLeconDao leconDao;
	private AuthService auth;
	private AutoEcoleService service;

	@Override
	public void init() {
		candidatDao = new JdbcCandidatDao();
		moniteurDao = new JdbcMoniteurDao();
		forfaitDao = new JdbcForfaitDao();
		leconDao = new JdbcLeconDao();
		auth = new AuthService(new JdbcUtilisateurDao());
		service = new AutoEcoleService(candidatDao, leconDao);
	}

	private void view(HttpServletRequest q, HttpServletResponse p, String page) throws ServletException, IOException {
		q.getRequestDispatcher("/WEB-INF/views/" + page + ".jsp").forward(q, p);
	}

	private boolean connected(HttpServletRequest q) {
		return q.getSession(false) != null && q.getSession(false).getAttribute("user") != null;
	}

	@Override
	protected void doGet(HttpServletRequest q, HttpServletResponse p) throws ServletException, IOException {
		q.setCharacterEncoding("UTF-8");
		String path = q.getPathInfo();
		if (path == null)
			path = "/login";
		try {
			if (path.equals("/login")) {
				view(q, p, "login");
				return;
			}
			if (!connected(q)) {
				p.sendRedirect(q.getContextPath() + "/app/login");
				return;
			}
			switch (path) {
			case "/dashboard":
				q.setAttribute("nbCandidats", candidatDao.count());
				q.setAttribute("nbMoniteurs", moniteurDao.count());
				q.setAttribute("nbLecons", leconDao.count());
				view(q, p, "dashboard");
				break;
			case "/candidats":
				q.setAttribute("candidats",
						candidatDao.search(q.getParameter("q"),
								q.getParameter("forfait") == null || q.getParameter("forfait").isBlank() ? null
										: Integer.valueOf(q.getParameter("forfait"))));
				q.setAttribute("forfaits", forfaitDao.findAll());
				view(q, p, "candidats");
				break;
			case "/moniteurs":
				q.setAttribute("moniteurs", moniteurDao.findAll());
				view(q, p, "moniteurs");
				break;
			case "/lecons":
				q.setAttribute("lecons", leconDao.findAll());
				q.setAttribute("candidats", candidatDao.search("", null));
				q.setAttribute("moniteurs", moniteurDao.findAll());
				view(q, p, "lecons");
				break;
			case "/logout":
				q.getSession().invalidate();
				p.sendRedirect(q.getContextPath() + "/app/login");
				break;
			default:
				p.sendError(404);
			}
		} catch (Exception e) {
			throw new ServletException("Erreur de traitement", e);
		}
	}

	@Override
	protected void doPost(HttpServletRequest q, HttpServletResponse p) throws ServletException, IOException {
		q.setCharacterEncoding("UTF-8");
		String path = q.getPathInfo();
		try {
			if ("/login".equals(path)) {
				Utilisateur u = auth.login(q.getParameter("username"), q.getParameter("password"));
				if (u == null) {
					q.setAttribute("error", "Identifiants incorrects.");
					view(q, p, "login");
					return;
				}
				q.getSession(true).setAttribute("user", u);
				p.sendRedirect(q.getContextPath() + "/app/dashboard");
				return;
			}
			if (!connected(q)) {
				p.sendRedirect(q.getContextPath() + "/app/login");
				return;
			}
			switch (path) {
			case "/candidats/ajouter":
				Candidat c = new Candidat();
				c.setNom(q.getParameter("nom").trim());
				c.setPrenom(q.getParameter("prenom").trim());
				c.setCin(q.getParameter("cin").trim());
				c.setTelephone(q.getParameter("telephone").trim());
				c.setEmail(q.getParameter("email").isBlank() ? null : q.getParameter("email").trim());
				c.setDateInscription(LocalDate.parse(q.getParameter("dateInscription")));
				c.setForfaitId(Integer.parseInt(q.getParameter("forfaitId")));
				candidatDao.insert(c);
				p.sendRedirect(q.getContextPath() + "/app/candidats?success=added");
				return;
			case "/candidats/supprimer":
				candidatDao.delete(Integer.parseInt(q.getParameter("id")));
				p.sendRedirect(q.getContextPath() + "/app/candidats?success=deleted");
				return;
			case "/moniteurs/ajouter":
				Moniteur m = new Moniteur();
				m.setNom(q.getParameter("nom").trim());
				m.setPrenom(q.getParameter("prenom").trim());
				m.setTelephone(q.getParameter("telephone").trim());
				m.setEmail(q.getParameter("email").isBlank() ? null : q.getParameter("email").trim());
				m.setNumeroPermis(q.getParameter("numeroPermis").trim());
				moniteurDao.insert(m);
				p.sendRedirect(q.getContextPath() + "/app/moniteurs?success=added");
				return;
			case "/moniteurs/supprimer":
				moniteurDao.delete(Integer.parseInt(q.getParameter("id")));
				p.sendRedirect(q.getContextPath() + "/app/moniteurs?success=deleted");
				return;
			case "/lecons/ajouter":
				Lecon l = new Lecon();
				l.setDateLecon(LocalDate.parse(q.getParameter("date")));
				l.setHeureDebut(LocalTime.parse(q.getParameter("debut")));
				l.setHeureFin(LocalTime.parse(q.getParameter("fin")));
				l.setStatut("PLANIFIEE");
				l.setCandidatId(Integer.parseInt(q.getParameter("candidatId")));
				l.setMoniteurId(Integer.parseInt(q.getParameter("moniteurId")));
				service.ajouterLecon(l);
				p.sendRedirect(q.getContextPath() + "/app/lecons?success=added");
				return;
			case "/lecons/supprimer":
				leconDao.delete(Integer.parseInt(q.getParameter("id")));
				p.sendRedirect(q.getContextPath() + "/app/lecons?success=deleted");
				return;
			default:
				p.sendError(404);
			}
		} catch (IllegalArgumentException e) {
			q.setAttribute("error", e.getMessage());
			try {
				if ("/lecons/ajouter".equals(path)) {
					q.setAttribute("candidats", candidatDao.search("", null));
					q.setAttribute("moniteurs", moniteurDao.findAll());
					view(q, p, "lecons");
				} else {
					view(q, p, "error");
				}
			} catch (Exception x) {
				throw new ServletException(x);
			}
		} catch (Exception e) {
			throw new ServletException("Erreur de traitement", e);
		}
	}
}
