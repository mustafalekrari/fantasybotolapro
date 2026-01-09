package com.example.fantasy.service;

import com.example.fantasy.model.EquipeFantasy;
import com.example.fantasy.model.Joueur;
import com.example.fantasy.model.Match;
import com.example.fantasy.repository.EquipeFantasyRepository;
import com.example.fantasy.repository.JoueurRepository;
import com.example.fantasy.repository.MatchRepository;

import java.util.List;

public class PointsCalculationService {
    private EquipeFantasyRepository equipeRepository;
    private JoueurRepository joueurRepository;
    private MatchRepository matchRepository;

    public PointsCalculationService() {
        this.equipeRepository = new EquipeFantasyRepository();
        this.joueurRepository = new JoueurRepository();
        this.matchRepository = new MatchRepository();
    }
    
    public void calculatePointsForMatch(String matchId) {
        Match match = matchRepository.findById(matchId);
        if (match != null) {
            calculatePointsForMatch(match);
        }
    }

    public void calculatePointsForMatch(Match match) {
        List<EquipeFantasy> equipes = equipeRepository.findAll();

        for (EquipeFantasy equipe : equipes) {
            int pointsGagnes = 0;

            for (Match.Resultat resultat : match.getResultats()) {
                if (equipe.getJoueurIds().contains(resultat.getJoueurId())) {
                    int points = calculatePointsForJoueur(resultat, match, equipe);
                    pointsGagnes += points;
                }
            }

            equipe.addPoints(pointsGagnes);
            equipeRepository.save(equipe);
        }
    }

    private int calculatePointsForJoueur(Match.Resultat resultat, Match match, EquipeFantasy equipe) {
        int points = 0;

        points += resultat.getButs() * 5;
        points += resultat.getPasses() * 3;
        points -= resultat.getCartonsJaunes() * 1;
        points -= resultat.getCartonsRouges() * 3;
        if (resultat.isPenaltyRate()) {
            points -= 2;
        }

        Joueur joueur = joueurRepository.findById(resultat.getJoueurId());
        if (joueur != null && "DEF".equals(joueur.getPoste()) || "GK".equals(joueur.getPoste())) {
            if (isCleanSheet(match, joueur.getClubId())) {
                points += 4;
            }
        }

        if (equipe.getCapitaineId() != null && equipe.getCapitaineId().equals(resultat.getJoueurId())) {
            points *= 2;
        }

        return points;
    }

    private boolean isCleanSheet(Match match, String clubId) {
        if (match.getClubDomicileId().equals(clubId)) {
            return match.getScoreExterieur() == 0;
        } else if (match.getClubExterieurId().equals(clubId)) {
            return match.getScoreDomicile() == 0;
        }
        return false;
    }
}
