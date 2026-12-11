<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%><!DOCTYPE html>
<html lang="fr">
<head>
<meta charset="UTF-8">
<title>Dashboard</title>
<link rel="stylesheet"
	href="${pageContext.request.contextPath}/assets/style.css">
</head>
<body><jsp:include page="_nav.jsp" /><main>
		<h1>Tableau de bord</h1>
		<div class="cards">
			<div class="card">
				Candidats<strong>${nbCandidats}</strong>
			</div>
			<div class="card">
				Moniteurs<strong>${nbMoniteurs}</strong>
			</div>
			<div class="card">
				Leçons<strong>${nbLecons}</strong>
			</div>
		</div>
	</main>
</body>
</html>
