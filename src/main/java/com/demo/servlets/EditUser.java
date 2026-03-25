package com.demo.servlets;

import java.io.IOException;
import java.sql.SQLException;

import com.demo.beans.Utilisateur;
import com.demo.dao.UtilisateurDAO;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/EditUser")
public class EditUser extends HttpServlet {

    private static final String FORM_VIEW = "/WEB-INF/editUser.jsp";

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {

            int id = Integer.parseInt(request.getParameter("id"));

            Utilisateur utilisateur = UtilisateurDAO.trouverParId(id);

            request.setAttribute("utilisateur", utilisateur);

            request.getRequestDispatcher(FORM_VIEW).forward(request, response);

        } catch (Exception e) {

            response.sendRedirect("ListUser");
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {

            int id = Integer.parseInt(request.getParameter("id"));
            String nom = request.getParameter("nom");
            String email = request.getParameter("email");
            String password = request.getParameter("password");

            Utilisateur utilisateur = new Utilisateur();

            utilisateur.setId(id);
            utilisateur.setNom(nom);
            utilisateur.setEmail(email);
            utilisateur.setPassword(password);

            UtilisateurDAO.modifier(utilisateur);

            response.sendRedirect("ListUser");

        } catch (SQLException e) {

            e.printStackTrace();
        }
    }
}