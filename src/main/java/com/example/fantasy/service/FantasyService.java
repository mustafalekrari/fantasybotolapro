package com.example.fantasy.service;

import com.example.fantasy.model.EquipeFantasy;
import com.example.fantasy.model.Joueur;
import com.example.fantasy.model.User;
import com.example.fantasy.repository.EquipeFantasyRepository;
import com.example.fantasy.repository.JoueurRepository;
import com.example.fantasy.repository.UserRepository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class FantasyService {
    private EquipeFantasyRepository equipeRepository;
    private JoueurRepository joueurRepository;
    private UserRepository userRepository;

    public FantasyService() {
        this.equipeRepository = new EquipeFantasyRepository();
        this.joueurRepository = new JoueurRepository();
        this.userRepository = new UserRepository();
    }

    public EquipeFantasy createEquipe(String utilisateurId, String nomEquipe, List<String> joueurIds, String saison) throws Exception {
        if (joueurIds.size() != 15) {
            throw new Exception("Une équipe doit avoir exactement 15 joueurs");
        }

        validateComposition(joueurIds);
        validateBudget(joueurIds);
        validateClubLimit(joueurIds);

        EquipeFantasy equipe = new EquipeFantasy(utilisateurId, nomEquipe, saison);
        for (String joueurId : joueurIds) {
            equipe.addJoueur(joueurId);
        }

        equipeRepository.save(equipe);
        return equipe;
    }

    private void validateComposition(List<String> joueurIds) throws Exception {
        Map<String, Integer> postes = new HashMap<>();
        postes.put("GK", 0);
        postes.put("DEF", 0);
        postes.put("MID", 0);
        postes.put("ATT", 0);

        for (String joueurId : joueurIds) {
            Joueur joueur = joueurRepository.findById(joueurId);
            if (joueur != null) {
                postes.put(joueur.getPoste(), postes.get(joueur.getPoste()) + 1);
            }
        }

        if (postes.get("GK") != 2 || postes.get("DEF") != 5 || postes.get("MID") != 5 || postes.get("ATT") != 3) {
            throw new Exception("Composition invalide. Requis: GK=2, DEF=5, MID=5, ATT=3");
        }
    }

    private void validateBudget(List<String> joueurIds) throws Exception {
        int totalCost = 0;
        for (String joueurId : joueurIds) {
            Joueur joueur = joueurRepository.findById(joueurId);
            if (joueur != null) {
                totalCost += joueur.getValeurMarchande();
            }
        }

        if (totalCost > 100000000) {
            throw new Exception("Budget dépassé. Coût total: " + totalCost + " MAD");
        }
    }

    private void validateClubLimit(List<String> joueurIds) throws Exception {
        Map<String, Integer> clubCount = new HashMap<>();

        for (String joueurId : joueurIds) {
            Joueur joueur = joueurRepository.findById(joueurId);
            if (joueur != null) {
                clubCount.put(joueur.getClubId(), clubCount.getOrDefault(joueur.getClubId(), 0) + 1);
            }
        }

        for (int count : clubCount.values()) {
            if (count > 3) {
                throw new Exception("Maximum 3 joueurs par club");
            }
        }
    }

    public void setCapitaine(String equipeId, String joueurId) throws Exception {
        EquipeFantasy equipe = equipeRepository.findById(equipeId);
        if (equipe == null) {
            throw new Exception("Équipe non trouvée");
        }
        if (!equipe.getJoueurIds().contains(joueurId)) {
            throw new Exception("Joueur non dans l'équipe");
        }
        equipe.setCapitaineId(joueurId);
        equipeRepository.save(equipe);
    }

    public void setViceCaptaine(String equipeId, String joueurId) throws Exception {
        EquipeFantasy equipe = equipeRepository.findById(equipeId);
        if (equipe == null) {
            throw new Exception("Équipe non trouvée");
        }
        if (!equipe.getJoueurIds().contains(joueurId)) {
            throw new Exception("Joueur non dans l'équipe");
        }
        equipe.setViceCaptaineId(joueurId);
        equipeRepository.save(equipe);
    }

    public void transfertJoueur(String equipeId, String joueurOutId, String joueurInId) throws Exception {
        EquipeFantasy equipe = equipeRepository.findById(equipeId);
        if (equipe == null) {
            throw new Exception("Équipe non trouvée");
        }

        Joueur joueurOut = joueurRepository.findById(joueurOutId);
        Joueur joueurIn = joueurRepository.findById(joueurInId);

        if (joueurOut == null || joueurIn == null) {
            throw new Exception("Joueur non trouvé");
        }

        int budgetLibere = joueurOut.getValeurMarchande();
        int budgetNeeded = joueurIn.getValeurMarchande();

        if (equipe.getBudgetRestant() + budgetLibere < budgetNeeded) {
            throw new Exception("Budget insuffisant pour ce transfert");
        }

        equipe.removeJoueur(joueurOutId);
        equipe.addJoueur(joueurInId);
        equipe.setBudgetRestant(equipe.getBudgetRestant() + budgetLibere - budgetNeeded);

        validateComposition(equipe.getJoueurIds());
        validateClubLimit(equipe.getJoueurIds());

        equipeRepository.save(equipe);
    }

    public EquipeFantasy getEquipeFantasy(String utilisateurId) {
        return equipeRepository.findByUtilisateurId(utilisateurId);
    }
    
    public void updateEquipe(EquipeFantasy equipe) throws Exception {
        if (equipe.getId() == null) {
            throw new Exception("ID de l'équipe requis");
        }
        equipeRepository.save(equipe);
    }

    public List<User> getClassementGeneral() {
        List<User> users = userRepository.findAll();
        return users.stream()
                .sorted((u1, u2) -> Integer.compare(u2.getPointsTotal(), u1.getPointsTotal()))
                .collect(Collectors.toList());
    }

    public List<EquipeFantasy> getClassementSaison(String saison) {
        List<EquipeFantasy> equipes = equipeRepository.findBySaison(saison);
        return equipes.stream()
                .sorted((e1, e2) -> Integer.compare(e2.getPointsTotal(), e1.getPointsTotal()))
                .collect(Collectors.toList());
    }

    public List<Joueur> getJoueursDisponibles(String poste) {
        return joueurRepository.findByPoste(poste).stream()
                .filter(j -> "ACTIF".equals(j.getStatut()))
                .collect(Collectors.toList());
    }

    public List<Joueur> getJoueursParClub(String clubId) {
        return joueurRepository.findByClubId(clubId);
    }
}
