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

@WebServlet("/TestServlet")
public class TestServlet extends HttpServlet {
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        response.setContentType("text/html");
        response.getWriter().println("<h2 style='color:green'>SUCCES - Servlet fonctionne!</h2>");
        response.getWriter().println("<p>Tomcat a bien déployé votre projet.</p>");
        response.getWriter().println("<p>Chemin: " + request.getContextPath() + "</p>");
    }
}