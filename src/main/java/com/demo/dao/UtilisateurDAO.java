package com.demo.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;

import com.demo.beans.Utilisateur;

public class UtilisateurDAO {
    
    // Méthode pour lister tous les utilisateurs
    public static ArrayList<Utilisateur> lister() throws SQLException {
        ArrayList<Utilisateur> utilisateurs = new ArrayList<>();
        String sql = "SELECT * FROM utilisateurs";
        
        System.out.println("=== LISTE DES UTILISATEURS ===");
        
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Utilisateur u = new Utilisateur();
                u.setId(rs.getInt("id"));
                u.setNom(rs.getString("nom"));
                u.setEmail(rs.getString("email"));
                u.setPassword(rs.getString("password"));
                utilisateurs.add(u);
                
                System.out.println("Utilisateur: " + u.getNom() + " (Email: " + u.getEmail() + ")");
            }
            
            System.out.println("Total: " + utilisateurs.size() + " utilisateur(s)");
        }
        
        return utilisateurs;
    }
    
    // Méthode pour trouver un utilisateur par email (connexion)
    public static Utilisateur trouverParEmail(String email) throws SQLException {
        String sql = "SELECT * FROM utilisateurs WHERE email = ?";
        
        System.out.println("=== RECHERCHE PAR EMAIL ===");
        System.out.println("Email recherché: " + email);
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, email);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    Utilisateur u = new Utilisateur();
                    u.setId(rs.getInt("id"));
                    u.setNom(rs.getString("nom"));
                    u.setEmail(rs.getString("email"));
                    u.setPassword(rs.getString("password"));
                    
                    System.out.println("Utilisateur trouvé: " + u.getNom());
                    return u;
                } else {
                    System.out.println("Aucun utilisateur trouvé avec cet email");
                    return null;
                }
            }
        }
    }
    
    // Méthode pour ajouter un utilisateur
    public static boolean ajouter(Utilisateur utilisateur) throws SQLException {
        String sql = "INSERT INTO utilisateurs (nom, email, password) VALUES (?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            pstmt.setString(1, utilisateur.getNom());
            pstmt.setString(2, utilisateur.getEmail());
            pstmt.setString(3, utilisateur.getPassword());
            
            int affectedRows = pstmt.executeUpdate();
            
            if (affectedRows > 0) {
                try (ResultSet generatedKeys = pstmt.getGeneratedKeys()) {
                    if (generatedKeys.next()) {
                        utilisateur.setId(generatedKeys.getInt(1));
                    }
                }
                return true;
            }
            return false;
        }
    }
    
    // Méthode pour supprimer un utilisateur
    public static boolean supprimer(int id) throws SQLException {
        String sql = "DELETE FROM utilisateurs WHERE id = ?";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;
        }
    }
    
 // Ajoutez cette méthode dans votre classe UtilisateurDAO
    public static Utilisateur trouverParLogin(String login) throws SQLException {
        String sql = "SELECT * FROM utilisateurs WHERE email = ?"; // Utilisez "email" car votre table n'a pas "login"
        
        System.out.println("=== METHODE TROUVER PAR LOGIN (BASE DE DONNEES) ===");
        System.out.println("Recherche de l'utilisateur avec email: " + login);
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, login);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    Utilisateur u = new Utilisateur();
                    u.setId(rs.getInt("id"));
                    u.setNom(rs.getString("nom"));
                    u.setPassword(rs.getString("password"));
                    
                    System.out.println("Utilisateur trouvé: " + u.getNom());
                    return u;
                } else {
                    System.out.println("Aucun utilisateur trouvé avec l'email: " + login);
                    return null;
                }
            }
            
        } catch (SQLException e) {
            System.err.println("Erreur lors de la recherche: " + e.getMessage());
            throw e;
        }
    }
    
    
    public static Utilisateur trouverParId(int id) throws SQLException {

        String sql = "SELECT * FROM utilisateurs WHERE id=?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                Utilisateur u = new Utilisateur();
                u.setId(rs.getInt("id"));
                u.setNom(rs.getString("nom"));
                u.setEmail(rs.getString("email"));
                u.setPassword(rs.getString("password"));

                return u;
            }
        }

        return null;
    }
    
    
    
    public static boolean modifier(Utilisateur utilisateur) throws SQLException {

        String sql = "UPDATE utilisateurs SET nom=?, email=?, password=? WHERE id=?";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, utilisateur.getNom());
            ps.setString(2, utilisateur.getEmail());
            ps.setString(3, utilisateur.getPassword());
            ps.setInt(4, utilisateur.getId());

            return ps.executeUpdate() > 0;
        }
    }
}