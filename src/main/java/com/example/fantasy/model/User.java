package com.example.fantasy.model;

import java.time.LocalDateTime;

public class User {
    private String id;
    private String email;
    private String pseudo;
    private String passwordHash;
    private String photo;
    private int pointsTotal;
    private int classementGlobal;
    private int nombreLigues;
    private String role;
    private LocalDateTime dateCreation;
    private boolean actif;

    public User(String email, String pseudo, String passwordHash) {
        this.email = email;
        this.pseudo = pseudo;
        this.passwordHash = passwordHash;
        this.pointsTotal = 0;
        this.classementGlobal = 0;
        this.nombreLigues = 0;
        this.role = "USER";
        this.dateCreation = LocalDateTime.now();
        this.actif = true;
    }

    public User(String id, String email, String pseudo, String passwordHash, String photo, int pointsTotal,
                int classementGlobal, int nombreLigues, String role, LocalDateTime dateCreation, boolean actif) {
        this.id = id;
        this.email = email;
        this.pseudo = pseudo;
        this.passwordHash = passwordHash;
        this.photo = photo;
        this.pointsTotal = pointsTotal;
        this.classementGlobal = classementGlobal;
        this.nombreLigues = nombreLigues;
        this.role = role;
        this.dateCreation = dateCreation;
        this.actif = actif;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPseudo() { return pseudo; }
    public void setPseudo(String pseudo) { this.pseudo = pseudo; }

    public String getPasswordHash() { return passwordHash; }
    public void setPasswordHash(String passwordHash) { this.passwordHash = passwordHash; }

    public String getPhoto() { return photo; }
    public void setPhoto(String photo) { this.photo = photo; }

    public int getPointsTotal() { return pointsTotal; }
    public void setPointsTotal(int pointsTotal) { this.pointsTotal = pointsTotal; }

    public int getClassementGlobal() { return classementGlobal; }
    public void setClassementGlobal(int classementGlobal) { this.classementGlobal = classementGlobal; }

    public int getNombreLigues() { return nombreLigues; }
    public void setNombreLigues(int nombreLigues) { this.nombreLigues = nombreLigues; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    public LocalDateTime getDateCreation() { return dateCreation; }
    public void setDateCreation(LocalDateTime dateCreation) { this.dateCreation = dateCreation; }

    public boolean isActif() { return actif; }
    public void setActif(boolean actif) { this.actif = actif; }

    @Override
    public String toString() {
        return pseudo;
    }
}
