<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="fr">
<head>
<meta charset="UTF-8">
<title>Connexion - Auto-école</title>
<link rel="stylesheet"
	href="${pageContext.request.contextPath}/assets/style.css">
</head>
<body class="login">
	<main class="panel">
		<h1>Auto-école</h1>
		<p>Connectez-vous à votre espace</p>
		<%
		if (request.getAttribute("error") != null) {
		%><p class="error">${error}</p>
		<%
		}
		%>
		<form method="post"
			action="${pageContext.request.contextPath}/app/login">
			<label>Nom d'utilisateur</label><input name="username" required>
			<label>Mot de passe</label><input type="password" name="password"
				required>
			<button>Se connecter</button>
		</form>
	</main>
</body>
</html>
