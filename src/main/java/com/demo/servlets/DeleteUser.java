package com.demo.servlets;

import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;

import com.demo.beans.Utilisateur;
import com.demo.dao.UtilisateurDAO;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/DeleteUser")
public class DeleteUser extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        String idParam = request.getParameter("id");
        if (idParam != null) {
            try {
                int id = Integer.parseInt(idParam);
                boolean deleted = UtilisateurDAO.supprimer(id);
                if (deleted) {
                    request.getSession().setAttribute("message", "Utilisateur supprimé avec succès");
                } else {
                    request.getSession().setAttribute("error", "Erreur lors de la suppression");
                }
            } catch (NumberFormatException | SQLException e) {
                request.getSession().setAttribute("error", "Erreur: " + e.getMessage());
            }
        }
        response.sendRedirect(request.getContextPath() + "/ListUser");
    }
}