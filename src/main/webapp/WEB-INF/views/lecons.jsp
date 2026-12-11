<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%><%@ taglib
	prefix="c" uri="jakarta.tags.core"%><!DOCTYPE html>
<html lang="fr">
<head>
<meta charset="UTF-8">
<title>Leçons</title>
<link rel="stylesheet"
	href="${pageContext.request.contextPath}/assets/style.css">
</head>
<body><jsp:include page="_nav.jsp" /><main>
		<h1>Gestion des leçons</h1>
		<c:if test="${not empty error}">
			<p class="error">${error}</p>
		</c:if>
		<form method="post"
			action="${pageContext.request.contextPath}/app/lecons/ajouter"
			class="grid">
			<label>Candidat<select name="candidatId" required><c:forEach
						items="${candidats}" var="c">
						<option value="${c.id}">${c.prenom}${c.nom}</option>
					</c:forEach></select></label><label>Moniteur<select name="moniteurId" required><c:forEach
						items="${moniteurs}" var="m">
						<option value="${m.id}">${m.prenom}${m.nom}</option>
					</c:forEach></select></label><label>Date<input type="date" name="date" required></label><label>Début<input
				type="time" name="debut" required></label><label>Fin<input
				type="time" name="fin" required></label>
			<button>Planifier</button>
		</form>
		<table>
			<tr>
				<th>Date</th>
				<th>Début</th>
				<th>Fin</th>
				<th>Candidat</th>
				<th>Moniteur</th>
				<th>Statut</th>
				<th>Action</th>
			</tr>
			<c:forEach items="${lecons}" var="l">
				<tr>
					<td>${l.dateLecon}</td>
					<td>${l.heureDebut}</td>
					<td>${l.heureFin}</td>
					<td>${l.candidatNom}</td>
					<td>${l.moniteurNom}</td>
					<td>${l.statut}</td>
					<td><form method="post"
							action="${pageContext.request.contextPath}/app/lecons/supprimer"
							onsubmit="return confirm('Supprimer ?')">
							<input type="hidden" name="id" value="${l.id}">
							<button class="danger">Supprimer</button>
						</form></td>
				</tr>
			</c:forEach>
		</table>
	</main>
</body>
</html>
