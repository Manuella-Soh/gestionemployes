package com.example.gestionemployes.entity;

public class Employe {
    private Long id;
    private String nom;
    private String prenom;
    private String poste;
    private double salaire;

    // Constructeur vide : indispensable pour que Spring puisse créer l'objet
    public Employe() {
    }

    // Constructeur complet : pratique pour créer un employé en une ligne
    public Employe(Long id, String nom, String prenom, String poste, double salaire) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.poste = poste;
        this.salaire = salaire;
    }

    // Getters : pour LIRE une valeur depuis l'extérieur de la classe
    public Long getId() { return id; }
    public String getNom() { return nom; }
    public String getPrenom() { return prenom; }
    public String getPoste() { return poste; }
    public double getSalaire() { return salaire; }

    // Setters : pour MODIFIER une valeur depuis l'extérieur de la classe
    public void setId(Long id) { this.id = id; }
    public void setNom(String nom) { this.nom = nom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }
    public void setPoste(String poste) { this.poste = poste; }
    public void setSalaire(double salaire) { this.salaire = salaire; }
}
