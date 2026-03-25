<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Connexion</title>
    <style>
        .error {
            color: red;
            font-weight: bold;
        }
        form {
            margin: 20px;
            padding: 20px;
            border: 1px solid #ccc;
            width: 350px;
            background-color: #f9f9f9;
        }
        input {
            margin: 5px 0;
            padding: 8px;
            width: 100%;
            box-sizing: border-box;
        }
        button {
            margin-top: 10px;
            padding: 8px 20px;
            background-color: #4CAF50;
            color: white;
            border: none;
            cursor: pointer;
            width: 100%;
        }
        button:hover {
            background-color: #45a049;
        }
        .info {
            margin-top: 20px;
            padding: 10px;
            background-color: #e7f3ff;
            border-left: 4px solid #2196F3;
        }
    </style>
</head>
<body>

<h2>Connexion à l'application</h2>

<%-- Utiliser le contexte de l'application pour le chemin absolu --%>
<form action="${pageContext.request.contextPath}/LoginServlet" method="post">
    <label>Email :</label>
    <input type="email" name="email" value="${email}" required><br>
    
    <label>Mot de passe :</label>
    <input type="password" name="password" required><br>
    
    <button type="submit">Se connecter</button>
    
    <p>Pas encore de compte ?
		<a href="inscription">S'inscrire</a>
	</p>
</form>

<p class="error">${erreur}</p>

<div class="info">
    <strong>Comptes de test :</strong><br>
    Email: amy@gmail.com / Mot de passe: password123<br>
    Email: dou@gmail.com / Mot de passe: password456<br>
    Email: sokho@gmail.com / Mot de passe: password789
</div>

</body>
</html>