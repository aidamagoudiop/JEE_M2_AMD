<%@ page contentType="text/html;charset=UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<title>Inscription</title>

<style>
body {
	font-family: Arial;
	background: #f5f5f5;
}

.container {
	width: 400px;
	margin: auto;
	margin-top: 50px;
	background: white;
	padding: 20px;
	border-radius: 5px;
	box-shadow: 0 0 10px rgba(0, 0, 0, 0.1);
}

input {
	width: 100%;
	padding: 8px;
	margin: 5px 0;
}

button {
	background: #28a745;
	color: white;
	padding: 10px;
	border: none;
	width: 100%;
}

.error {
	color: red;
}
</style>

</head>

<body>

	<div class="container">

		<h2>Inscription</h2>

		<form action="${pageContext.request.contextPath}/inscription"
			method="post">

			<label>Nom</label> <input type="text" name="nom" required> <label>Email</label>
			<input type="email" name="email" required> <label>Mot
				de passe</label> <input type="password" name="password" required>

			<button type="submit">Créer un compte</button>

		</form>

		<p class="error">${error}</p>

		<a href="LoginServlet">Retour connexion</a>

	</div>

</body>
</html>