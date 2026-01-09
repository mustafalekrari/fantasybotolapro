package com.example.fantasy.model;

import java.util.ArrayList;
import java.util.List;

public class Joueur {
    private String id;
    private String nom;
    private String prenom;
    private String clubId;
    private String poste;
    private int numero;
    private int age;
    private String nationalite;
    private int valeurMarchande;
    private String statut;
    private String photoUrl;  // URL ou chemin vers la photo du joueur
    private List<Performance> historique;

    public Joueur(String nom, String prenom, String clubId, String poste, int numero, int age, String nationalite, int valeurMarchande) {
        this.nom = nom;
        this.prenom = prenom;
        this.clubId = clubId;
        this.poste = poste;
        this.numero = numero;
        this.age = age;
        this.nationalite = nationalite;
        this.valeurMarchande = valeurMarchande;
        this.statut = "ACTIF";
        this.historique = new ArrayList<>();
    }

    public Joueur(String id, String nom, String prenom, String clubId, String poste, int numero, int age, 
                  String nationalite, int valeurMarchande, String statut) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.clubId = clubId;
        this.poste = poste;
        this.numero = numero;
        this.age = age;
        this.nationalite = nationalite;
        this.valeurMarchande = valeurMarchande;
        this.statut = statut;
        this.historique = new ArrayList<>();
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getPrenom() { return prenom; }
    public void setPrenom(String prenom) { this.prenom = prenom; }

    public String getClubId() { return clubId; }
    public void setClubId(String clubId) { this.clubId = clubId; }

    public String getPoste() { return poste; }
    public void setPoste(String poste) { this.poste = poste; }

    public int getNumero() { return numero; }
    public void setNumero(int numero) { this.numero = numero; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public String getNationalite() { return nationalite; }
    public void setNationalite(String nationalite) { this.nationalite = nationalite; }

    public int getValeurMarchande() { return valeurMarchande; }
    public void setValeurMarchande(int valeurMarchande) { this.valeurMarchande = valeurMarchande; }

    public String getStatut() { return statut; }
    public void setStatut(String statut) { this.statut = statut; }

    public String getPhotoUrl() { return photoUrl; }
    public void setPhotoUrl(String photoUrl) { this.photoUrl = photoUrl; }

    public List<Performance> getHistorique() { return historique; }
    public void addPerformance(Performance perf) { historique.add(perf); }

    @Override
    public String toString() {
        return prenom + " " + nom;
    }

    public static class Performance {
        private String matchId;
        private int buts;
        private int passes;
        private int cartonsJaunes;
        private int cartonsRouges;
        private int minutesJouees;
        private boolean penaltyRate;

        public Performance(String matchId, int buts, int passes, int cartonsJaunes, int cartonsRouges, int minutesJouees, boolean penaltyRate) {
            this.matchId = matchId;
            this.buts = buts;
            this.passes = passes;
            this.cartonsJaunes = cartonsJaunes;
            this.cartonsRouges = cartonsRouges;
            this.minutesJouees = minutesJouees;
            this.penaltyRate = penaltyRate;
        }

        public String getMatchId() { return matchId; }
        public int getButs() { return buts; }
        public int getPasses() { return passes; }
        public int getCartonsJaunes() { return cartonsJaunes; }
        public int getCartonsRouges() { return cartonsRouges; }
        public int getMinutesJouees() { return minutesJouees; }
        public boolean isPenaltyRate() { return penaltyRate; }
    }
}
