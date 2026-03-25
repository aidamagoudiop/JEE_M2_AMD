package com.demo.beans;

public class Utilisateur {
    private int id;
    private String nom;
    private String email;
    private String password;
    
    // Constructeur par défaut
    public Utilisateur() {
        super();
    }
    
    // Constructeur avec paramètres (sans id)
    public Utilisateur(String nom, String email, String password) {
        super();
        this.nom = nom;
        this.email = email;
        this.password = password;
    }
    
    // Constructeur avec tous les paramètres
    public Utilisateur(int id, String nom, String email, String password) {
        super();
        this.id = id;
        this.nom = nom;
        this.email = email;
        this.password = password;
    }
    
    // Getters et Setters
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public String getNom() {
        return nom;
    }
    
    public void setNom(String nom) {
        this.nom = nom;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public String getPassword() {
        return password;
    }
    
    public void setPassword(String password) {
        this.password = password;
    }
}