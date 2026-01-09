package com.example.fantasy.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class EquipeFantasy {
    private String id;
    private String utilisateurId;
    private String nom;
    private List<String> joueurIds;
    private String capitaineId;
    private String viceCaptaineId;
    private int budgetRestant;
    private int pointsTotal;
    private LocalDateTime dateCreation;
    private String saison;
    private Map<String, String> starterPositions; // positionId -> joueurId (for 11 starters)

    public EquipeFantasy(String utilisateurId, String nom, String saison) {
        this.utilisateurId = utilisateurId;
        this.nom = nom;
        this.joueurIds = new ArrayList<>();
        this.budgetRestant = 100000000;
        this.pointsTotal = 0;
        this.dateCreation = LocalDateTime.now();
        this.saison = saison;
        this.starterPositions = new HashMap<>();
    }

    public EquipeFantasy(String id, String utilisateurId, String nom, List<String> joueurIds, String capitaineId,
                         String viceCaptaineId, int budgetRestant, int pointsTotal, LocalDateTime dateCreation, String saison) {
        this.id = id;
        this.utilisateurId = utilisateurId;
        this.nom = nom;
        this.joueurIds = joueurIds;
        this.capitaineId = capitaineId;
        this.viceCaptaineId = viceCaptaineId;
        this.budgetRestant = budgetRestant;
        this.pointsTotal = pointsTotal;
        this.dateCreation = dateCreation;
        this.saison = saison;
        this.starterPositions = new HashMap<>();
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getUtilisateurId() { return utilisateurId; }
    public void setUtilisateurId(String utilisateurId) { this.utilisateurId = utilisateurId; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public List<String> getJoueurIds() { return joueurIds; }
    public void addJoueur(String joueurId) { joueurIds.add(joueurId); }
    public void removeJoueur(String joueurId) { joueurIds.remove(joueurId); }

    public String getCapitaineId() { return capitaineId; }
    public void setCapitaineId(String capitaineId) { this.capitaineId = capitaineId; }

    public String getViceCaptaineId() { return viceCaptaineId; }
    public void setViceCaptaineId(String viceCaptaineId) { this.viceCaptaineId = viceCaptaineId; }

    public int getBudgetRestant() { return budgetRestant; }
    public void setBudgetRestant(int budgetRestant) { this.budgetRestant = budgetRestant; }

    public int getPointsTotal() { return pointsTotal; }
    public void setPointsTotal(int pointsTotal) { this.pointsTotal = pointsTotal; }
    public void addPoints(int points) { this.pointsTotal += points; }

    public LocalDateTime getDateCreation() { return dateCreation; }
    public void setDateCreation(LocalDateTime dateCreation) { this.dateCreation = dateCreation; }

    public String getSaison() { return saison; }
    public void setSaison(String saison) { this.saison = saison; }
    
    public Map<String, String> getStarterPositions() { return starterPositions; }
    public void setStarterPositions(Map<String, String> starterPositions) { this.starterPositions = starterPositions; }

    @Override
    public String toString() {
        return nom;
    }
}
