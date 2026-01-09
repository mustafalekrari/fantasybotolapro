package com.example.fantasy.controller;

import com.example.fantasy.model.EquipeFantasy;
import com.example.fantasy.model.User;
import com.example.fantasy.service.AdminService;
import com.example.fantasy.service.FantasyService;
import com.example.fantasy.util.SceneManager;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;

import java.util.List;
import java.util.stream.Collectors;

public class ClassementImprovedController {
    @FXML private Label seasonLabel;
    @FXML private Label userRankLabel;
    
    @FXML private ComboBox<String> seasonFilter;
    @FXML private ComboBox<String> ligueFilter;
    @FXML private TextField searchField;
    
    @FXML private VBox firstPlace;
    @FXML private Label first_teamName;
    @FXML private Label first_userName;
    @FXML private Label first_points;
    
    @FXML private VBox secondPlace;
    @FXML private Label second_teamName;
    @FXML private Label second_userName;
    @FXML private Label second_points;
    
    @FXML private VBox thirdPlace;
    @FXML private Label third_teamName;
    @FXML private Label third_userName;
    @FXML private Label third_points;
    
    @FXML private VBox rankingContainer;
    @FXML private VBox bestTeamWeek;
    @FXML private VBox biggestRise;
    @FXML private VBox mostSelected;

    private FantasyService fantasyService;
    private AdminService adminService;
    private User currentUser;
    private List<RankingEntry> allRankings;

    @FXML
    public void initialize() {
        fantasyService = new FantasyService();
        adminService = new AdminService();
        currentUser = SceneManager.getCurrentUser();
        
        seasonFilter.setItems(FXCollections.observableArrayList("2024-2025", "2023-2024"));
        seasonFilter.setValue("2024-2025");
        
        ligueFilter.setItems(FXCollections.observableArrayList("Toutes les ligues", "Mes ligues"));
        ligueFilter.setValue("Toutes les ligues");
        
        loadRankings();
    }

    private void loadRankings() {
        List<EquipeFantasy> equipes = adminService.getAllEquipes();
        equipes.sort((e1, e2) -> Integer.compare(e2.getPointsTotal(), e1.getPointsTotal()));
        
        allRankings = equipes.stream()
            .map(equipe -> {
                User user = adminService.getAllUsers().stream()
                    .filter(u -> u.getId().equals(equipe.getUtilisateurId()))
                    .findFirst()
                    .orElse(null);
                return new RankingEntry(equipe, user);
            })
            .collect(Collectors.toList());
        
        displayPodium();
        displayFullRanking();
        displayUserRank();
        displayStats();
    }

    private void displayPodium() {
        if (allRankings.size() >= 1) {
            RankingEntry first = allRankings.get(0);
            first_teamName.setText(first.equipe.getNom());
            first_userName.setText(first.user != null ? first.user.getPseudo() : "Inconnu");
            first_points.setText(first.equipe.getPointsTotal() + " pts");
        }
        
        if (allRankings.size() >= 2) {
            RankingEntry second = allRankings.get(1);
            second_teamName.setText(second.equipe.getNom());
            second_userName.setText(second.user != null ? second.user.getPseudo() : "Inconnu");
            second_points.setText(second.equipe.getPointsTotal() + " pts");
        }
        
        if (allRankings.size() >= 3) {
            RankingEntry third = allRankings.get(2);
            third_teamName.setText(third.equipe.getNom());
            third_userName.setText(third.user != null ? third.user.getPseudo() : "Inconnu");
            third_points.setText(third.equipe.getPointsTotal() + " pts");
        }
    }

    private void displayFullRanking() {
        rankingContainer.getChildren().clear();
        
        int position = 1;
        for (RankingEntry entry : allRankings) {
            if (position > 3) { // Skip top 3 (already in podium)
                HBox rankCard = createRankingCard(position, entry);
                rankingContainer.getChildren().add(rankCard);
            }
            position++;
        }
    }

    private HBox createRankingCard(int position, RankingEntry entry) {
        HBox card = new HBox(20);
        card.setAlignment(Pos.CENTER_LEFT);
        card.getStyleClass().add("ranking-card");
        
        // Position
        StackPane positionCircle = new StackPane();
        positionCircle.getStyleClass().add("ranking-position");
        Label posLabel = new Label(String.valueOf(position));
        positionCircle.getChildren().add(posLabel);
        
        // Avatar
        StackPane avatar = new StackPane();
        avatar.getStyleClass().add("player-avatar");
        avatar.setStyle("-fx-min-width: 50; -fx-min-height: 50; -fx-max-width: 50; -fx-max-height: 50;");
        String initials = entry.user != null ? 
            entry.user.getPseudo().substring(0, Math.min(2, entry.user.getPseudo().length())).toUpperCase() : "??";
        Label avatarLabel = new Label(initials);
        avatarLabel.setStyle("-fx-font-size: 18px; -fx-font-weight: bold; -fx-text-fill: #64748b;");
        avatar.getChildren().add(avatarLabel);
        
        // Infos
        VBox info = new VBox(5);
        HBox.setHgrow(info, Priority.ALWAYS);
        Label teamName = new Label(entry.equipe.getNom());
        teamName.getStyleClass().add("ranking-team-name");
        Label userName = new Label(entry.user != null ? entry.user.getPseudo() : "Inconnu");
        userName.getStyleClass().add("ranking-user-name");
        info.getChildren().addAll(teamName, userName);
        
        // Points
        VBox pointsBox = new VBox(5);
        pointsBox.setAlignment(Pos.CENTER_RIGHT);
        Label points = new Label(String.valueOf(entry.equipe.getPointsTotal()));
        points.getStyleClass().add("ranking-points");
        Label ptsLabel = new Label("points");
        ptsLabel.setStyle("-fx-font-size: 11px; -fx-text-fill: #64748b;");
        pointsBox.getChildren().addAll(points, ptsLabel);
        
        // Badge si c'est l'utilisateur actuel
        if (currentUser != null && entry.user != null && entry.user.getId().equals(currentUser.getId())) {
            Label youBadge = new Label("VOUS");
            youBadge.getStyleClass().add("badge");
            youBadge.setStyle("-fx-background-color: #3b82f6;");
            card.getChildren().add(youBadge);
            card.setStyle("-fx-background-color: #eff6ff; -fx-border-color: #3b82f6; -fx-border-width: 2;");
        }
        
        card.getChildren().addAll(positionCircle, avatar, info, pointsBox);
        
        return card;
    }

    private void displayUserRank() {
        if (currentUser == null) return;
        
        int position = 1;
        for (RankingEntry entry : allRankings) {
            if (entry.user != null && entry.user.getId().equals(currentUser.getId())) {
                userRankLabel.setText(String.valueOf(position));
                return;
            }
            position++;
        }
        userRankLabel.setText("-");
    }

    private void displayStats() {
        // Meilleure équipe de la semaine (simulé)
        bestTeamWeek.getChildren().clear();
        Label placeholder1 = new Label("Données disponibles après les matchs");
        placeholder1.setStyle("-fx-text-fill: #64748b; -fx-font-size: 12px;");
        bestTeamWeek.getChildren().add(placeholder1);
        
        // Plus grande progression (simulé)
        biggestRise.getChildren().clear();
        Label placeholder2 = new Label("Données disponibles après les matchs");
        placeholder2.setStyle("-fx-text-fill: #64748b; -fx-font-size: 12px;");
        biggestRise.getChildren().add(placeholder2);
        
        // Joueur le plus sélectionné (simulé)
        mostSelected.getChildren().clear();
        Label placeholder3 = new Label("Données disponibles après analyse");
        placeholder3.setStyle("-fx-text-fill: #64748b; -fx-font-size: 12px;");
        mostSelected.getChildren().add(placeholder3);
    }

    @FXML
    private void onFilterChange() {
        loadRankings();
    }

    @FXML
    private void onSearch() {
        String search = searchField.getText().toLowerCase();
        if (search.isEmpty()) {
            displayFullRanking();
            return;
        }
        
        List<RankingEntry> filtered = allRankings.stream()
            .filter(entry -> 
                entry.equipe.getNom().toLowerCase().contains(search) ||
                (entry.user != null && entry.user.getPseudo().toLowerCase().contains(search))
            )
            .collect(Collectors.toList());
        
        rankingContainer.getChildren().clear();
        int position = 1;
        for (RankingEntry entry : filtered) {
            HBox rankCard = createRankingCard(position, entry);
            rankingContainer.getChildren().add(rankCard);
            position++;
        }
    }

    private static class RankingEntry {
        EquipeFantasy equipe;
        User user;
        
        RankingEntry(EquipeFantasy equipe, User user) {
            this.equipe = equipe;
            this.user = user;
        }
    }
}
