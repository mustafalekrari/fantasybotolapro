package com.example.fantasy.controller;

import com.example.fantasy.model.Club;
import com.example.fantasy.model.EquipeFantasy;
import com.example.fantasy.model.Joueur;
import com.example.fantasy.model.User;
import com.example.fantasy.service.AdminService;
import com.example.fantasy.service.FantasyService;
import com.example.fantasy.util.SceneManager;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;

import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

public class DashboardImprovedController {
    @FXML private Label welcomeLabel;
    @FXML private Label subtitleLabel;
    @FXML private Label totalPointsLabel;
    @FXML private Label rankingLabel;
    @FXML private Label budgetLabel;
    @FXML private Label playersCountLabel;
    
    @FXML private TextField clubSearchField;
    @FXML private VBox clubsContainer;
    @FXML private Label selectedClubLabel;
    @FXML private ComboBox<String> positionFilter;
    @FXML private GridPane playersGrid;

    private FantasyService fantasyService;
    private AdminService adminService;
    private User currentUser;
    private List<Club> allClubs;
    private Club selectedClub;

    @FXML
    public void initialize() {
        fantasyService = new FantasyService();
        adminService = new AdminService();
        currentUser = SceneManager.getCurrentUser();
        
        if (currentUser != null) {
            welcomeLabel.setText("Bienvenue, " + currentUser.getPseudo() + " 👋");
            loadUserStats();
        }
        
        positionFilter.setItems(FXCollections.observableArrayList("Tous", "GK", "DEF", "MID", "ATT"));
        positionFilter.setValue("Tous");
        
        loadClubs();
    }

    private void loadUserStats() {
        totalPointsLabel.setText(String.valueOf(currentUser.getPointsTotal()));
        
        EquipeFantasy equipe = fantasyService.getEquipeFantasy(currentUser.getId());
        if (equipe != null) {
            budgetLabel.setText(formatBudget(equipe.getBudgetRestant()));
            playersCountLabel.setText(equipe.getJoueurIds().size() + "/15");
            
            // Calculer le classement
            List<EquipeFantasy> allEquipes = adminService.getAllEquipes();
            allEquipes.sort((e1, e2) -> Integer.compare(e2.getPointsTotal(), e1.getPointsTotal()));
            int rank = 1;
            for (EquipeFantasy e : allEquipes) {
                if (e.getId().equals(equipe.getId())) {
                    rankingLabel.setText(String.valueOf(rank));
                    return;
                }
                rank++;
            }
        } else {
            budgetLabel.setText("100M");
            playersCountLabel.setText("0/15");
            rankingLabel.setText("-");
        }
    }

    private void loadClubs() {
        allClubs = adminService.getAllClubs();
        displayClubs(allClubs);
    }

    private void displayClubs(List<Club> clubs) {
        clubsContainer.getChildren().clear();
        
        for (Club club : clubs) {
            VBox clubCard = createClubCard(club);
            clubsContainer.getChildren().add(clubCard);
        }
    }

    private VBox createClubCard(Club club) {
        VBox card = new VBox(10);
        card.setAlignment(Pos.CENTER_LEFT);
        card.getStyleClass().add("club-card");
        
        HBox content = new HBox(15);
        content.setAlignment(Pos.CENTER_LEFT);
        
        // Logo du club (placeholder)
        StackPane logo = new StackPane();
        logo.getStyleClass().add("club-logo");
        Label logoText = new Label(club.getNom().substring(0, Math.min(2, club.getNom().length())).toUpperCase());
        logoText.setStyle("-fx-font-size: 20px; -fx-font-weight: bold; -fx-text-fill: #3b82f6;");
        logo.getChildren().add(logoText);
        
        // Infos du club
        VBox info = new VBox(5);
        Label name = new Label(club.getNom());
        name.getStyleClass().add("club-name");
        Label city = new Label("📍 " + club.getVille());
        city.getStyleClass().add("club-city");
        info.getChildren().addAll(name, city);
        
        content.getChildren().addAll(logo, info);
        card.getChildren().add(content);
        
        // Clic pour sélectionner
        card.setOnMouseClicked(e -> selectClub(club));
        
        return card;
    }

    private void selectClub(Club club) {
        selectedClub = club;
        selectedClubLabel.setText("⚽ " + club.getNom());
        loadPlayers();
    }

    private void loadPlayers() {
        if (selectedClub == null) return;
        
        List<Joueur> joueurs = adminService.getAllJoueurs().stream()
            .filter(j -> j.getClubId().equals(selectedClub.getId()))
            .filter(j -> "ACTIF".equals(j.getStatut()))
            .collect(Collectors.toList());
        
        String filter = positionFilter.getValue();
        if (!"Tous".equals(filter)) {
            joueurs = joueurs.stream()
                .filter(j -> j.getPoste().equals(filter))
                .collect(Collectors.toList());
        }
        
        displayPlayers(joueurs);
    }

    private void displayPlayers(List<Joueur> joueurs) {
        playersGrid.getChildren().clear();
        
        int col = 0;
        int row = 0;
        
        for (Joueur joueur : joueurs) {
            VBox playerCard = createPlayerDetailCard(joueur);
            playersGrid.add(playerCard, col, row);
            
            col++;
            if (col >= 3) {
                col = 0;
                row++;
            }
        }
    }

    private VBox createPlayerDetailCard(Joueur joueur) {
        VBox card = new VBox();
        card.getStyleClass().add("player-detail-card");
        card.setPrefWidth(200);
        
        // En-tête avec dégradé
        VBox header = new VBox(10);
        header.getStyleClass().add("player-card-header");
        header.setAlignment(Pos.CENTER);
        
        // Avatar
        StackPane avatar = new StackPane();
        avatar.getStyleClass().add("player-avatar");
        Label avatarText = new Label(joueur.getPrenom().substring(0, 1) + joueur.getNom().substring(0, 1));
        avatarText.setStyle("-fx-font-size: 28px; -fx-font-weight: bold; -fx-text-fill: #64748b;");
        avatar.getChildren().add(avatarText);
        
        // Nom
        Label name = new Label(joueur.getPrenom() + " " + joueur.getNom());
        name.setStyle("-fx-text-fill: white; -fx-font-size: 14px; -fx-font-weight: bold;");
        
        // Numéro et poste
        HBox badges = new HBox(10);
        badges.setAlignment(Pos.CENTER);
        Label numero = new Label("#" + joueur.getNumero());
        numero.getStyleClass().add("badge");
        Label poste = new Label(joueur.getPoste());
        poste.getStyleClass().add("badge");
        poste.setStyle("-fx-background-color: #10b981;");
        badges.getChildren().addAll(numero, poste);
        
        header.getChildren().addAll(avatar, name, badges);
        
        // Corps de la carte
        VBox body = new VBox(8);
        body.getStyleClass().add("player-card-body");
        
        body.getChildren().addAll(
            createStatRow("Âge", joueur.getAge() + " ans"),
            createStatRow("Nationalité", joueur.getNationalite()),
            createStatRow("Valeur", formatBudget(joueur.getValeurMarchande())),
            createStatRow("Statut", joueur.getStatut())
        );
        
        // Bouton d'action
        Button addBtn = new Button("➕ Ajouter");
        addBtn.getStyleClass().add("button-success");
        addBtn.setMaxWidth(Double.MAX_VALUE);
        addBtn.setOnAction(e -> showPlayerDetails(joueur));
        body.getChildren().add(addBtn);
        
        card.getChildren().addAll(header, body);
        
        return card;
    }

    private HBox createStatRow(String label, String value) {
        HBox row = new HBox(10);
        row.getStyleClass().add("player-stat-row");
        row.setAlignment(Pos.CENTER_LEFT);
        
        Label labelNode = new Label(label + ":");
        labelNode.getStyleClass().add("player-stat-label");
        
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        
        Label valueNode = new Label(value);
        valueNode.getStyleClass().add("player-stat-value");
        
        row.getChildren().addAll(labelNode, spacer, valueNode);
        return row;
    }

    private void showPlayerDetails(Joueur joueur) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Détails du Joueur");
        alert.setHeaderText(joueur.getPrenom() + " " + joueur.getNom());
        
        String content = String.format(
            "Poste: %s\n" +
            "Numéro: %d\n" +
            "Club: %s\n" +
            "Âge: %d ans\n" +
            "Nationalité: %s\n" +
            "Valeur: %s\n" +
            "Statut: %s",
            joueur.getPoste(),
            joueur.getNumero(),
            selectedClub != null ? selectedClub.getNom() : "Inconnu",
            joueur.getAge(),
            joueur.getNationalite(),
            formatBudget(joueur.getValeurMarchande()),
            joueur.getStatut()
        );
        
        alert.setContentText(content);
        alert.showAndWait();
    }

    @FXML
    private void onSearchClub() {
        String search = clubSearchField.getText().toLowerCase();
        List<Club> filtered = allClubs.stream()
            .filter(c -> c.getNom().toLowerCase().contains(search) || 
                        c.getVille().toLowerCase().contains(search))
            .collect(Collectors.toList());
        displayClubs(filtered);
    }

    @FXML
    private void onFilterPosition() {
        loadPlayers();
    }

    @FXML
    private void onCreateEquipe() {
        try {
            SceneManager.showCreateEquipeTacticalScene();
        } catch (IOException e) {
            showAlert("Erreur", "Impossible de charger l'écran de création");
        }
    }

    @FXML
    private void onViewEquipe() {
        EquipeFantasy equipe = fantasyService.getEquipeFantasy(currentUser.getId());
        if (equipe != null) {
            try {
                SceneManager.showEquipeViewScene();
            } catch (IOException e) {
                showAlert("Erreur", "Impossible de charger la vue de l'équipe");
            }
        } else {
            showAlert("Info", "Vous devez d'abord créer une équipe");
        }
    }

    @FXML
    private void onViewClassement() {
        try {
            SceneManager.showClassementImprovedScene();
        } catch (IOException e) {
            showAlert("Erreur", "Impossible de charger le classement");
        }
    }

    @FXML
    private void onViewLigues() {
        showAlert("Info", "Gestion des ligues disponible depuis le dashboard principal");
    }

    @FXML
    private void onViewStats() {
        showAlert("Info", "Statistiques détaillées disponibles prochainement");
    }

    private String formatBudget(int budget) {
        if (budget >= 1000000) {
            return String.format("%.1fM", budget / 1000000.0);
        }
        return String.format("%,d", budget);
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
