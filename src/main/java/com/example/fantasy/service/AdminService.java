package com.example.fantasy.service;

import com.example.fantasy.model.Club;
import com.example.fantasy.model.EquipeFantasy;
import com.example.fantasy.model.Joueur;
import com.example.fantasy.model.Match;
import com.example.fantasy.model.User;
import com.example.fantasy.repository.ClubRepository;
import com.example.fantasy.repository.EquipeFantasyRepository;
import com.example.fantasy.repository.JoueurRepository;
import com.example.fantasy.repository.MatchRepository;
import com.example.fantasy.repository.UserRepository;

import java.util.List;
import java.util.stream.Collectors;

public class AdminService {
    private ClubRepository clubRepository;
    private JoueurRepository joueurRepository;
    private MatchRepository matchRepository;
    private UserRepository userRepository;
    private EquipeFantasyRepository equipeFantasyRepository;

    public AdminService() {
        this.clubRepository = new ClubRepository();
        this.joueurRepository = new JoueurRepository();
        this.matchRepository = new MatchRepository();
        this.userRepository = new UserRepository();
        this.equipeFantasyRepository = new EquipeFantasyRepository();
    }

    // User CRUD
    public void createUser(User user) throws Exception {
        if (user.getEmail() == null || user.getEmail().isEmpty()) {
            throw new Exception("Email requis");
        }
        if (userRepository.findByEmail(user.getEmail()) != null) {
            throw new Exception("Email déjà utilisé");
        }
        userRepository.save(user);
    }

    public void updateUser(User user) throws Exception {
        if (user.getId() == null) {
            throw new Exception("ID utilisateur requis");
        }
        userRepository.save(user);
    }

    public void deleteUser(String userId) throws Exception {
        User user = userRepository.findById(userId);
        if (user == null) {
            throw new Exception("Utilisateur non trouvé");
        }
        userRepository.delete(userId);
    }

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public void activateUser(String userId) throws Exception {
        User user = userRepository.findById(userId);
        if (user == null) {
            throw new Exception("Utilisateur non trouvé");
        }
        user.setActif(true);
        userRepository.save(user);
    }

    public void deactivateUser(String userId) throws Exception {
        User user = userRepository.findById(userId);
        if (user == null) {
            throw new Exception("Utilisateur non trouvé");
        }
        user.setActif(false);
        userRepository.save(user);
    }

    // Club CRUD
    public void createClub(Club club) throws Exception {
        if (club.getNom() == null || club.getNom().isEmpty()) {
            throw new Exception("Nom du club requis");
        }
        if (clubRepository.findByNom(club.getNom()) != null) {
            throw new Exception("Un club avec ce nom existe déjà");
        }
        clubRepository.save(club);
    }

    public Club addClub(String nom, String ville, String stade, String entraineur) throws Exception {
        if (nom == null || nom.isEmpty()) {
            throw new Exception("Nom du club requis");
        }
        Club club = new Club(nom, ville, stade, entraineur);
        clubRepository.save(club);
        return club;
    }

    public void updateClub(String clubId, String nom, String ville, String stade, String entraineur) throws Exception {
        Club club = clubRepository.findById(clubId);
        if (club == null) {
            throw new Exception("Club non trouvé");
        }
        club.setNom(nom);
        club.setVille(ville);
        club.setStade(stade);
        club.setEntraineur(entraineur);
        clubRepository.save(club);
    }

    public void deleteClub(String clubId) throws Exception {
        Club club = clubRepository.findById(clubId);
        if (club == null) {
            throw new Exception("Club non trouvé");
        }
        for (String joueurId : club.getJoueurIds()) {
            joueurRepository.delete(joueurId);
        }
        clubRepository.delete(clubId);
    }

    public List<Club> getAllClubs() {
        return clubRepository.findAll();
    }

    // Joueur CRUD
    public void createJoueur(Joueur joueur) throws Exception {
        if (joueur.getNom() == null || joueur.getNom().isEmpty()) {
            throw new Exception("Nom du joueur requis");
        }
        Club club = clubRepository.findById(joueur.getClubId());
        if (club == null) {
            throw new Exception("Club non trouvé");
        }
        joueurRepository.save(joueur);
        club.addJoueurId(joueur.getId());
        clubRepository.save(club);
    }

    public Joueur addJoueur(String nom, String prenom, String clubId, String poste, int numero, int age, String nationalite, int valeurMarchande) throws Exception {
        Club club = clubRepository.findById(clubId);
        if (club == null) {
            throw new Exception("Club non trouvé");
        }
        Joueur joueur = new Joueur(nom, prenom, clubId, poste, numero, age, nationalite, valeurMarchande);
        joueurRepository.save(joueur);
        club.addJoueurId(joueur.getId());
        clubRepository.save(club);
        return joueur;
    }

    public void updateJoueur(String joueurId, String statut) throws Exception {
        Joueur joueur = joueurRepository.findById(joueurId);
        if (joueur == null) {
            throw new Exception("Joueur non trouvé");
        }
        joueur.setStatut(statut);
        joueurRepository.save(joueur);
    }

    public void deleteJoueur(String joueurId) throws Exception {
        Joueur joueur = joueurRepository.findById(joueurId);
        if (joueur == null) {
            throw new Exception("Joueur non trouvé");
        }
        Club club = clubRepository.findById(joueur.getClubId());
        if (club != null) {
            club.removeJoueurId(joueurId);
            clubRepository.save(club);
        }
        joueurRepository.delete(joueurId);
    }

    public List<Joueur> getAllJoueurs() {
        return joueurRepository.findAll();
    }

    // Equipe Fantasy
    public List<EquipeFantasy> getAllEquipes() {
        return equipeFantasyRepository.findAll();
    }

    // Match CRUD
    public List<Match> getAllMatchs() {
        return matchRepository.findAll();
    }
    
    public List<Joueur> getJoueursByClub(String clubId) {
        return joueurRepository.findAll().stream()
            .filter(j -> j.getClubId().equals(clubId))
            .collect(java.util.stream.Collectors.toList());
    }

    public Match createMatch(String clubDomicileId, String clubExterieurId, java.time.LocalDateTime date, int journee, String saison) throws Exception {
        Club domicile = clubRepository.findById(clubDomicileId);
        Club exterieur = clubRepository.findById(clubExterieurId);
        if (domicile == null || exterieur == null) {
            throw new Exception("Club non trouvé");
        }
        Match match = new Match(clubDomicileId, clubExterieurId, date, journee, saison);
        matchRepository.save(match);
        return match;
    }

    public void addResultats(String matchId, int scoreDomicile, int scoreExterieur, List<Match.Resultat> resultats) throws Exception {
        Match match = matchRepository.findById(matchId);
        if (match == null) {
            throw new Exception("Match non trouvé");
        }
        match.setScoreDomicile(scoreDomicile);
        match.setScoreExterieur(scoreExterieur);
        for (Match.Resultat resultat : resultats) {
            match.addResultat(resultat);
        }
        matchRepository.save(match);
    }
    
    public void deleteMatch(String matchId) throws Exception {
        Match match = matchRepository.findById(matchId);
        if (match == null) {
            throw new Exception("Match non trouvé");
        }
        matchRepository.delete(matchId);
    }

    // Stats
    public int getTotalUsers() {
        return getAllUsers().size();
    }

    public int getTotalClubs() {
        return getAllClubs().size();
    }

    public int getTotalJoueurs() {
        return getAllJoueurs().size();
    }
}
