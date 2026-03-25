<%@ page contentType="text/html;charset=UTF-8" %>

<html>
<head>
<title>Modifier utilisateur</title>

<style>
    body {
        font-family: Arial, sans-serif;
        margin: 20px;
        background-color: #f5f5f5;
    }

    .container {
        max-width: 800px;
        margin: 0 auto;
        background-color: white;
        padding: 20px;
        border-radius: 5px;
        box-shadow: 0 0 10px rgba(0,0,0,0.1);
    }

    .header {
        background-color: #4CAF50;
        color: white;
        padding: 10px;
        border-radius: 5px;
        margin-bottom: 20px;
    }

    .menu {
        margin: 20px 0;
    }

    .menu a {
        display: inline-block;
        margin: 0 10px;
        padding: 8px 15px;
        background-color: #2196F3;
        color: white;
        text-decoration: none;
        border-radius: 3px;
    }

    .menu a:hover {
        background-color: #0b7dda;
    }

    .logout {
        background-color: #f44336;
    }

    .logout:hover {
        background-color: #da190b;
    }

    .message {
        background-color: #e7f3ff;
        border-left: 4px solid #2196F3;
        padding: 10px;
        margin-bottom: 20px;
    }

    form {
        margin-top: 20px;
    }

    label {
        display: block;
        margin-top: 10px;
        font-weight: bold;
    }

    input {
        width: 100%;
        padding: 8px;
        margin-top: 5px;
        border-radius: 4px;
        border: 1px solid #ccc;
    }

    button {
        margin-top: 15px;
        padding: 10px 15px;
        background-color: #4CAF50;
        color: white;
        border: none;
        border-radius: 3px;
        cursor: pointer;
    }

    button:hover {
        background-color: #45a049;
    }
</style>

</head>

<body>

<div class="container">

    <div class="header">
        <h2>Modifier un utilisateur</h2>
    </div>

    <form action="${pageContext.request.contextPath}/EditUser" method="post">

        <input type="hidden" name="id" value="${utilisateur.id}">

        <label>Nom</label>
        <input type="text" name="nom" value="${utilisateur.nom}" required>

        <label>Email</label>
        <input type="email" name="email" value="${utilisateur.email}" required>

        <label>Mot de passe</label>
        <input type="text" name="password" value="${utilisateur.password}" required>

        <button type="submit">Modifier</button>

    </form>

    <div class="menu">
        <a href="${pageContext.request.contextPath}/ListUser">Retour à la liste</a>
    </div>

</div>

</body>
</html>