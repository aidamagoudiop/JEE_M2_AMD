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

@WebServlet("/inscription")
public class RegisterServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private static final String FORM_VIEW = "/WEB-INF/inscription.jsp";
    private static final String SUCCESS_VIEW = "/LoginServlet";

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.getRequestDispatcher(FORM_VIEW).forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String nom = request.getParameter("nom");
        String email = request.getParameter("email");
        String password = request.getParameter("password");

        Utilisateur utilisateur = new Utilisateur();
        utilisateur.setNom(nom);
        utilisateur.setEmail(email);
        utilisateur.setPassword(password);

        try {

            UtilisateurDAO.ajouter(utilisateur);

            request.setAttribute("message", "Utilisateur créé avec succès !");
            request.getRequestDispatcher("/LoginServlet").forward(request, response);

        } catch (SQLException e) {

            request.setAttribute("error", "Erreur lors de l'inscription : " + e.getMessage());
            request.getRequestDispatcher(FORM_VIEW).forward(request, response);
        }
    }
}