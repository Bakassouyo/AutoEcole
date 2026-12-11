<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html lang="fr">
<head>
<meta charset="UTF-8">
<title>Candidats</title>
<link rel="stylesheet"
	href="${pageContext.request.contextPath}/assets/style.css">
</head>
<body><jsp:include page="_nav.jsp" /><main>
		<h1>Gestion des candidats</h1>
		<form method="get"
			action="${pageContext.request.contextPath}/app/candidats"
			class="inline">
			<input name="q" placeholder="Nom ou prénom"><select
				name="forfait"><option value="">Tous les forfaits</option>
				<c:forEach items="${forfaits}" var="f">
					<option value="${f.id}">${f.nom}</option>
				</c:forEach></select>
			<button>Rechercher</button>
		</form>
		<h2>Ajouter un candidat</h2>
		<form method="post"
			action="${pageContext.request.contextPath}/app/candidats/ajouter"
			class="grid">
			<input name="nom" placeholder="Nom" required><input
				name="prenom" placeholder="Prénom" required><input
				name="cin" placeholder="CIN" required><input
				name="telephone" placeholder="Téléphone" required><input
				name="email" type="email" placeholder="Email"><input
				name="dateInscription" type="date" required><select
				name="forfaitId" required><c:forEach items="${forfaits}"
					var="f">
					<option value="${f.id}">${f.nom}- ${f.nombreLecons} leçons</option>
				</c:forEach></select>
			<button>Ajouter</button>
		</form>
		<table>
			<tr>
				<th>Nom</th>
				<th>Prénom</th>
				<th>CIN</th>
				<th>Téléphone</th>
				<th>Forfait</th>
				<th>Action</th>
			</tr>
			<c:forEach items="${candidats}" var="c">
				<tr>
					<td>${c.nom}</td>
					<td>${c.prenom}</td>
					<td>${c.cin}</td>
					<td>${c.telephone}</td>
					<td>${c.forfaitNom}</td>
					<td><form method="post"
							action="${pageContext.request.contextPath}/app/candidats/supprimer"
							onsubmit="return confirm('Supprimer ce candidat ?')">
							<input type="hidden" name="id" value="${c.id}">
							<button class="danger">Supprimer</button>
						</form></td>
				</tr>
			</c:forEach>
		</table>
	</main>
</body>
</html>
