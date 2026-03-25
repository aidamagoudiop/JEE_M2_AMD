<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="com.demo.beans.Utilisateur" %>
<%
    // Vérifier si l'utilisateur est connecté
    Utilisateur utilisateur = (Utilisateur) session.getAttribute("utilisateur");
    if (utilisateur == null) {
        response.sendRedirect("LoginServlet");
        return;
    }
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Accueil</title>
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
    </style>
</head>
<body>
    <div class="container">
        <div class="header">
            <h2>Bienvenue dans l'application</h2>
        </div>
        
        <div class="message">
            <strong><%= session.getAttribute("message") != null ? session.getAttribute("message") : "" %></strong>
        </div>
        
        <div class="menu">
            <a href="ListUser">Voir la liste des utilisateurs</a>
            <a href="inscription">Ajouter un utilisateur</a>
        </div>
        
        <div>
            <h3>Informations de connexion :</h3>
            <p><strong>Nom :</strong> <%= utilisateur.getNom() %></p>
            <p><strong>Email :</strong> <%= utilisateur.getEmail() %></p>
        </div>
    </div>
</body>
</html>