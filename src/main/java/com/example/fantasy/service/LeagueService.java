package com.example.fantasy.service;

import com.example.fantasy.model.EquipeFantasy;
import com.example.fantasy.model.Ligue;
import com.example.fantasy.model.User;
import com.example.fantasy.repository.EquipeFantasyRepository;
import com.example.fantasy.repository.LigueRepository;
import com.example.fantasy.repository.UserRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class LeagueService {
    private LigueRepository ligueRepository;
    private EquipeFantasyRepository equipeRepository;
    private UserRepository userRepository;

    public LeagueService() {
        this.ligueRepository = new LigueRepository();
        this.equipeRepository = new EquipeFantasyRepository();
        this.userRepository = new UserRepository();
    }

    public Ligue createLigue(String nom, String description, String createurId, String type) throws Exception {
        if (nom == null || nom.isEmpty()) {
            throw new Exception("Nom de ligue requis");
        }
        Ligue ligue = new Ligue(nom, description, createurId, type);
        ligueRepository.save(ligue);
        return ligue;
    }

    public Ligue joinLigue(String userId, String codeInvitation) throws Exception {
        Ligue ligue = ligueRepository.findByCodeInvitation(codeInvitation);
        if (ligue == null) {
            throw new Exception("Code d'invitation invalide");
        }
        if (ligue.getMembreIds().contains(userId)) {
            throw new Exception("Vous êtes déjà membre de cette ligue");
        }
        ligue.addMembre(userId);
        ligueRepository.save(ligue);
        return ligue;
    }

    public void quitLigue(String userId, String ligueId) throws Exception {
        Ligue ligue = ligueRepository.findById(ligueId);
        if (ligue == null) {
            throw new Exception("Ligue non trouvée");
        }
        if (ligue.getCreateurId().equals(userId)) {
            throw new Exception("Le créateur ne peut pas quitter la ligue");
        }
        ligue.removeMembre(userId);
        ligueRepository.save(ligue);
    }

    public List<User> getLigueClassement(String ligueId) throws Exception {
        Ligue ligue = ligueRepository.findById(ligueId);
        if (ligue == null) {
            throw new Exception("Ligue non trouvée");
        }

        List<User> classement = new ArrayList<>();
        for (String userId : ligue.getMembreIds()) {
            User user = userRepository.findById(userId);
            if (user != null) {
                classement.add(user);
            }
        }

        return classement.stream()
                .sorted((u1, u2) -> Integer.compare(u2.getPointsTotal(), u1.getPointsTotal()))
                .collect(Collectors.toList());
    }

    public List<Ligue> getPublicLigues() {
        return ligueRepository.findPublic();
    }

    public List<Ligue> getUserLigues(String userId) {
        return ligueRepository.findByMembre(userId);
    }

    public Ligue getLigueById(String ligueId) {
        return ligueRepository.findById(ligueId);
    }
}
