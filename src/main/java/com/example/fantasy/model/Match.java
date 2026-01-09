package com.example.fantasy.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Match {
    private String id;
    private String clubDomicileId;
    private String clubExterieurId;
    private LocalDateTime date;
    private int scoreDomicile;
    private int scoreExterieur;
    private int journee;
    private String saison;
    private List<Resultat> resultats;

    public Match(String clubDomicileId, String clubExterieurId, LocalDateTime date, int journee, String saison) {
        this.clubDomicileId = clubDomicileId;
        this.clubExterieurId = clubExterieurId;
        this.date = date;
        this.journee = journee;
        this.saison = saison;
        this.scoreDomicile = 0;
        this.scoreExterieur = 0;
        this.resultats = new ArrayList<>();
    }

    public Match(String id, String clubDomicileId, String clubExterieurId, LocalDateTime date, int scoreDomicile,
                 int scoreExterieur, int journee, String saison, List<Resultat> resultats) {
        this.id = id;
        this.clubDomicileId = clubDomicileId;
        this.clubExterieurId = clubExterieurId;
        this.date = date;
        this.scoreDomicile = scoreDomicile;
        this.scoreExterieur = scoreExterieur;
        this.journee = journee;
        this.saison = saison;
        this.resultats = resultats;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getClubDomicileId() { return clubDomicileId; }
    public void setClubDomicileId(String clubDomicileId) { this.clubDomicileId = clubDomicileId; }

    public String getClubExterieurId() { return clubExterieurId; }
    public void setClubExterieurId(String clubExterieurId) { this.clubExterieurId = clubExterieurId; }

    public LocalDateTime getDate() { return date; }
    public void setDate(LocalDateTime date) { this.date = date; }

    public int getScoreDomicile() { return scoreDomicile; }
    public void setScoreDomicile(int scoreDomicile) { this.scoreDomicile = scoreDomicile; }

    public int getScoreExterieur() { return scoreExterieur; }
    public void setScoreExterieur(int scoreExterieur) { this.scoreExterieur = scoreExterieur; }

    public int getJournee() { return journee; }
    public void setJournee(int journee) { this.journee = journee; }

    public String getSaison() { return saison; }
    public void setSaison(String saison) { this.saison = saison; }

    public List<Resultat> getResultats() { return resultats; }
    public void addResultat(Resultat resultat) { resultats.add(resultat); }

    public static class Resultat {
        private String joueurId;
        private int buts;
        private int passes;
        private int cartonsJaunes;
        private int cartonsRouges;
        private int minutesJouees;
        private boolean penaltyRate;

        public Resultat(String joueurId, int buts, int passes, int cartonsJaunes, int cartonsRouges, int minutesJouees, boolean penaltyRate) {
            this.joueurId = joueurId;
            this.buts = buts;
            this.passes = passes;
            this.cartonsJaunes = cartonsJaunes;
            this.cartonsRouges = cartonsRouges;
            this.minutesJouees = minutesJouees;
            this.penaltyRate = penaltyRate;
        }

        public String getJoueurId() { return joueurId; }
        public int getButs() { return buts; }
        public int getPasses() { return passes; }
        public int getCartonsJaunes() { return cartonsJaunes; }
        public int getCartonsRouges() { return cartonsRouges; }
        public int getMinutesJouees() { return minutesJouees; }
        public boolean isPenaltyRate() { return penaltyRate; }
    }
}
