package com.demo.servlets;

import java.io.IOException;
import java.sql.SQLException;

import com.demo.beans.Utilisateur;
import com.demo.dao.UtilisateurDAO;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
    
    private static final long serialVersionUID = 1L;
    private static final String LOGIN_FORM_VIEW = "/WEB-INF/login.jsp";
    private static final String SUCCESS_VIEW = "/WEB-INF/accueil.jsp";
    private static final String ERROR_VIEW = "/WEB-INF/login.jsp";

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Afficher le formulaire de connexion
        request.getRequestDispatcher(LOGIN_FORM_VIEW).forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Correction: utiliser "email" au lieu de "login"
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        
        // On renvoie l'email dans le champ
        request.setAttribute("email", email);
        
        try {
            // Chercher l'utilisateur dans la base de données par son email
            Utilisateur utilisateur = UtilisateurDAO.trouverParEmail(email);
            
            if (utilisateur != null && utilisateur.getPassword().equals(password)) {
                // Connexion réussie
                HttpSession session = request.getSession();
                session.setAttribute("utilisateur", utilisateur);
                session.setAttribute("isConnected", true);
                
                String message = "Bienvenue " + utilisateur.getNom();
                session.setAttribute("message", message);
                
                // Rediriger vers la page d'accueil
                request.getRequestDispatcher(SUCCESS_VIEW).forward(request, response);
                
            } else {
                // Échec de connexion
                String erreur = "Email ou mot de passe incorrect";
                request.setAttribute("erreur", erreur);
                request.getRequestDispatcher(ERROR_VIEW).forward(request, response);
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
            String erreur = "Erreur technique: " + e.getMessage();
            request.setAttribute("erreur", erreur);
            request.getRequestDispatcher(ERROR_VIEW).forward(request, response);
        }
    }
}