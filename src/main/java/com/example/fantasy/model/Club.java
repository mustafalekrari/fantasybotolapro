package com.example.fantasy.model;

import java.util.ArrayList;
import java.util.List;

public class Club {
    private String id;
    private String nom;
    private String ville;
    private String stade;
    private String entraineur;
    private String logo;
    private List<String> joueurIds;

    public Club(String nom, String ville, String stade, String entraineur) {
        this.nom = nom;
        this.ville = ville;
        this.stade = stade;
        this.entraineur = entraineur;
        this.joueurIds = new ArrayList<>();
    }

    public Club(String id, String nom, String ville, String stade, String entraineur, String logo) {
        this.id = id;
        this.nom = nom;
        this.ville = ville;
        this.stade = stade;
        this.entraineur = entraineur;
        this.logo = logo;
        this.joueurIds = new ArrayList<>();
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getVille() { return ville; }
    public void setVille(String ville) { this.ville = ville; }

    public String getStade() { return stade; }
    public void setStade(String stade) { this.stade = stade; }

    public String getEntraineur() { return entraineur; }
    public void setEntraineur(String entraineur) { this.entraineur = entraineur; }

    public String getLogo() { return logo; }
    public void setLogo(String logo) { this.logo = logo; }

    public List<String> getJoueurIds() { return joueurIds; }
    public void addJoueurId(String joueurId) { joueurIds.add(joueurId); }
    public void removeJoueurId(String joueurId) { joueurIds.remove(joueurId); }

    @Override
    public String toString() {
        return nom;
    }
}
