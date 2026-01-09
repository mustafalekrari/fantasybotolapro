package com.example.fantasy.model;

public class Resultat {
    private String joueurId;
    private int buts;
    private int passes;
    private int cartonsJaunes;
    private int cartonsRouges;
    private int minutesJouees;
    private boolean penaltyRate;

    public Resultat(String joueurId) {
        this.joueurId = joueurId;
        this.buts = 0;
        this.passes = 0;
        this.cartonsJaunes = 0;
        this.cartonsRouges = 0;
        this.minutesJouees = 0;
        this.penaltyRate = false;
    }

    // Getters and Setters
    public String getJoueurId() { return joueurId; }
    public void setJoueurId(String joueurId) { this.joueurId = joueurId; }

    public int getButs() { return buts; }
    public void setButs(int buts) { this.buts = buts; }

    public int getPasses() { return passes; }
    public void setPasses(int passes) { this.passes = passes; }

    public int getCartonsJaunes() { return cartonsJaunes; }
    public void setCartonsJaunes(int cartonsJaunes) { this.cartonsJaunes = cartonsJaunes; }

    public int getCartonsRouges() { return cartonsRouges; }
    public void setCartonsRouges(int cartonsRouges) { this.cartonsRouges = cartonsRouges; }

    public int getMinutesJouees() { return minutesJouees; }
    public void setMinutesJouees(int minutesJouees) { this.minutesJouees = minutesJouees; }

    public boolean isPenaltyRate() { return penaltyRate; }
    public void setPenaltyRate(boolean penaltyRate) { this.penaltyRate = penaltyRate; }
}
