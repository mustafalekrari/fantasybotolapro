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

import java.util.*;
import java.util.stream.Collectors;

public class EquipeViewController {
    @FXML private Label equipeNameLabel;
    @FXML private Label saisonLabel;
    @FXML private Label pointsTotalLabel;
    @FXML private Label budgetLabel;
    @FXML private Label classementLabel;
    
    @FXML private HBox gkContainer;
    @FXML private HBox defContainer;
    @FXML private HBox midContainer;
    @FXML private HBox attContainer;
    @FXML private HBox substitutesContainer;
    
    @FXML private ListView<String> topScorersList;
    @FXML private ListView<String> topAssistsList;
    @FXML private ListView<String> clubDistributionList;
    
    // Overlay pour sélection des titulaires
    @FXML private StackPane starterSelectionPanel;
    @FXML private Label starterSelectionTitle;
    @FXML private Label starterSelectionSubtitle;
    @FXML private VBox starterPlayersContainer;

    private FantasyService fantasyService;
    private AdminService adminService;
    private EquipeFantasy equipe;
    private User currentUser;
    private Map<String, Joueur> joueursMap;
    private Map<String, String> tempStarterPositions; // Temporary storage during editing
    private boolean isEditingStarters = false;

    @FXML
    public void initialize() {
        fantasyService = new FantasyService();
        adminService = new AdminService();
        currentUser = SceneManager.getCurrentUser();
        joueursMap = new HashMap<>();
        
        if (currentUser != null) {
            loadEquipe();
        }
    }

    private void loadEquipe() {
        equipe = fantasyService.getEquipeFantasy(currentUser.getId());
        
        if (equipe == null) {
            showAlert("Info", "Vous n'avez pas encore créé d'équipe");
            onBack();
            return;
        }

        // Charger les informations de l'équipe
        equipeNameLabel.setText(equipe.getNom());
        saisonLabel.setText("Saison " + equipe.getSaison());
        pointsTotalLabel.setText(String.valueOf(equipe.getPointsTotal()));
        budgetLabel.setText(formatBudget(equipe.getBudgetRestant()));
        
        // Charger les joueurs
        List<Joueur> joueurs = new ArrayList<>();
        for (String joueurId : equipe.getJoueurIds()) {
            Joueur joueur = adminService.getAllJoueurs().stream()
                .filter(j -> j.getId().equals(joueurId))
                .findFirst()
                .orElse(null);
            if (joueur != null) {
                joueurs.add(joueur);
                joueursMap.put(joueurId, joueur);
            }
        }

        // Afficher les joueurs par poste
        if (isEditingStarters) {
            displayPlayersByPositionEditable();
        } else {
            displayPlayersByPosition(joueurs);
        }
        
        // Afficher les statistiques
        displayStats(joueurs);
        
        // Calculer le classement
        calculateRanking();
    }

    private void displayPlayersByPosition(List<Joueur> joueurs) {
        // Clear containers
        gkContainer.getChildren().clear();
        defContainer.getChildren().clear();
        midContainer.getChildren().clear();
        attContainer.getChildren().clear();
        substitutesContainer.getChildren().clear();
        
        // Check if we have starter positions defined
        Map<String, String> starterPositions = equipe.getStarterPositions();
        
        if (starterPositions != null && !starterPositions.isEmpty()) {
            // Display using defined positions
            displayWithStarterPositions(starterPositions);
        } else {
            // Display grouped by position (old behavior)
            displayGroupedByPosition(joueurs);
        }
    }
    
    private void displayWithStarterPositions(Map<String, String> starterPositions) {
        // Display starters in their positions
        String gk1Id = starterPositions.get("gk1");
        if (gk1Id != null && joueursMap.containsKey(gk1Id)) {
            gkContainer.getChildren().add(createPlayerCard(joueursMap.get(gk1Id)));
        }
        
        for (int i = 1; i <= 4; i++) {
            String defId = starterPositions.get("def" + i);
            if (defId != null && joueursMap.containsKey(defId)) {
                defContainer.getChildren().add(createPlayerCard(joueursMap.get(defId)));
            }
        }
        
        for (int i = 1; i <= 3; i++) {
            String midId = starterPositions.get("mid" + i);
            if (midId != null && joueursMap.containsKey(midId)) {
                midContainer.getChildren().add(createPlayerCard(joueursMap.get(midId)));
            }
        }
        
        for (int i = 1; i <= 3; i++) {
            String attId = starterPositions.get("att" + i);
            if (attId != null && joueursMap.containsKey(attId)) {
                attContainer.getChildren().add(createPlayerCard(joueursMap.get(attId)));
            }
        }
        
        // Display substitutes (players not in starter positions)
        Set<String> starterIds = new HashSet<>(starterPositions.values());
        List<Joueur> substitutes = joueursMap.values().stream()
            .filter(j -> !starterIds.contains(j.getId()))
            .collect(Collectors.toList());
        
        for (Joueur sub : substitutes) {
            VBox subCard = createPlayerCard(sub);
            substitutesContainer.getChildren().add(subCard);
        }
    }
    
    private void displayGroupedByPosition(List<Joueur> joueurs) {
        // Grouper par poste
        Map<String, List<Joueur>> byPosition = joueurs.stream()
            .collect(Collectors.groupingBy(Joueur::getPoste));

        // Gardiens
        List<Joueur> gks = byPosition.getOrDefault("GK", new ArrayList<>());
        displayPlayers(gkContainer, gks, true);

        // Défenseurs
        List<Joueur> defs = byPosition.getOrDefault("DEF", new ArrayList<>());
        displayPlayers(defContainer, defs, false);

        // Milieux
        List<Joueur> mids = byPosition.getOrDefault("MID", new ArrayList<>());
        displayPlayers(midContainer, mids, false);

        // Attaquants
        List<Joueur> atts = byPosition.getOrDefault("ATT", new ArrayList<>());
        displayPlayers(attContainer, atts, false);
    }

    private void displayPlayers(HBox container, List<Joueur> joueurs, boolean isGK) {
        container.getChildren().clear();
        
        // Garder le label du poste
        if (container.getChildren().isEmpty()) {
            Label posLabel = new Label(isGK ? "GK" : 
                joueurs.isEmpty() ? "" : joueurs.get(0).getPoste());
            posLabel.setStyle("-fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 14px;");
            container.getChildren().add(posLabel);
        }

        for (Joueur joueur : joueurs) {
            VBox playerCard = createPlayerCard(joueur);
            container.getChildren().add(playerCard);
        }
    }

    private VBox createPlayerCard(Joueur joueur) {
        VBox card = new VBox(5);
        card.setAlignment(Pos.CENTER);
        card.getStyleClass().add("player-card");
        card.setStyle("-fx-min-width: 80; -fx-max-width: 80;");

        // Numéro du joueur
        Label numero = new Label("#" + joueur.getNumero());
        numero.setStyle("-fx-font-size: 10px; -fx-font-weight: bold; -fx-text-fill: #3b82f6;");

        // Nom du joueur
        Label nom = new Label(joueur.getPrenom().substring(0, Math.min(1, joueur.getPrenom().length())) + ". " + 
                             joueur.getNom().substring(0, Math.min(8, joueur.getNom().length())));
        nom.getStyleClass().add("player-name");
        nom.setWrapText(true);
        nom.setAlignment(Pos.CENTER);

        // Club
        Club club = adminService.getAllClubs().stream()
            .filter(c -> c.getId().equals(joueur.getClubId()))
            .findFirst()
            .orElse(null);
        Label clubLabel = new Label(club != null ? club.getNom().substring(0, Math.min(10, club.getNom().length())) : "");
        clubLabel.getStyleClass().add("player-position");

        // Points (simulés pour l'instant)
        Label points = new Label("0 pts");
        points.getStyleClass().add("player-points");

        // Indicateur capitaine
        if (equipe.getCapitaineId() != null && equipe.getCapitaineId().equals(joueur.getId())) {
            Label captain = new Label("⭐ C");
            captain.setStyle("-fx-font-size: 10px; -fx-font-weight: bold; -fx-text-fill: #f59e0b;");
            card.getChildren().add(captain);
        }

        card.getChildren().addAll(numero, nom, clubLabel, points);

        // Clic pour voir les détails
        card.setOnMouseClicked(e -> showPlayerDetails(joueur));

        return card;
    }

    private void showPlayerDetails(Joueur joueur) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Détails du Joueur");
        alert.setHeaderText(joueur.getPrenom() + " " + joueur.getNom());

        Club club = adminService.getAllClubs().stream()
            .filter(c -> c.getId().equals(joueur.getClubId()))
            .findFirst()
            .orElse(null);

        String content = String.format(
            "Poste: %s\n" +
            "Numéro: %d\n" +
            "Club: %s\n" +
            "Âge: %d ans\n" +
            "Nationalité: %s\n" +
            "Valeur: %,d MAD\n" +
            "Statut: %s",
            joueur.getPoste(),
            joueur.getNumero(),
            club != null ? club.getNom() : "Inconnu",
            joueur.getAge(),
            joueur.getNationalite(),
            joueur.getValeurMarchande(),
            joueur.getStatut()
        );

        alert.setContentText(content);
        alert.showAndWait();
    }

    private void displayStats(List<Joueur> joueurs) {
        // Top scorers (simulé)
        topScorersList.setItems(FXCollections.observableArrayList(
            "En attente des résultats de matchs..."
        ));

        // Top assists (simulé)
        topAssistsList.setItems(FXCollections.observableArrayList(
            "En attente des résultats de matchs..."
        ));

        // Distribution par club
        Map<String, Long> clubCount = joueurs.stream()
            .collect(Collectors.groupingBy(Joueur::getClubId, Collectors.counting()));

        List<String> clubStats = new ArrayList<>();
        for (Map.Entry<String, Long> entry : clubCount.entrySet()) {
            Club club = adminService.getAllClubs().stream()
                .filter(c -> c.getId().equals(entry.getKey()))
                .findFirst()
                .orElse(null);
            if (club != null) {
                clubStats.add(club.getNom() + ": " + entry.getValue() + " joueur(s)");
            }
        }
        clubDistributionList.setItems(FXCollections.observableArrayList(clubStats));
    }

    private void calculateRanking() {
        List<EquipeFantasy> allEquipes = adminService.getAllEquipes();
        allEquipes.sort((e1, e2) -> Integer.compare(e2.getPointsTotal(), e1.getPointsTotal()));
        
        int rank = 1;
        for (EquipeFantasy e : allEquipes) {
            if (e.getId().equals(equipe.getId())) {
                classementLabel.setText(String.valueOf(rank));
                return;
            }
            rank++;
        }
        classementLabel.setText("-");
    }

    private String formatBudget(int budget) {
        if (budget >= 1000000) {
            return String.format("%.1fM", budget / 1000000.0);
        }
        return String.format("%,d", budget);
    }

    @FXML
    private void onModifyEquipe() {
        try {
            SceneManager.showCreateEquipeScene();
        } catch (Exception e) {
            showAlert("Erreur", "Impossible de modifier l'équipe");
        }
    }

    @FXML
    private void onSetCaptain() {
        List<Joueur> joueurs = new ArrayList<>(joueursMap.values());
        
        ChoiceDialog<Joueur> dialog = new ChoiceDialog<>(null, joueurs);
        dialog.setTitle("Définir le Capitaine");
        dialog.setHeaderText("Choisissez votre capitaine");
        dialog.setContentText("Le capitaine gagne le double de points:");

        dialog.showAndWait().ifPresent(joueur -> {
            equipe.setCapitaineId(joueur.getId());
            try {
                fantasyService.updateEquipe(equipe);
                showAlert("Succès", joueur.getPrenom() + " " + joueur.getNom() + " est maintenant capitaine!");
                loadEquipe();
            } catch (Exception e) {
                showAlert("Erreur", "Impossible de définir le capitaine");
            }
        });
    }

    @FXML
    private void onViewHistory() {
        showAlert("Info", "Historique des points disponible prochainement");
    }

    @FXML
    private void onModifyStarters() {
        isEditingStarters = true;
        tempStarterPositions = new HashMap<>(equipe.getStarterPositions());
        
        // Redisplay with clickable positions
        displayPlayersByPositionEditable();
    }
    
    @FXML
    private void onCloseStarterSelection() {
        starterSelectionPanel.setVisible(false);
        starterSelectionPanel.setManaged(false);
    }
    
    @FXML
    private void onSaveStarters() {
        try {
            equipe.setStarterPositions(new HashMap<>(tempStarterPositions));
            fantasyService.updateEquipe(equipe);
            isEditingStarters = false;
            showAlert("Succès", "Titulaires mis à jour avec succès!");
            loadEquipe();
            onCloseStarterSelection();
        } catch (Exception e) {
            showAlert("Erreur", "Impossible de sauvegarder les titulaires");
        }
    }
    
    private void displayPlayersByPositionEditable() {
        // Clear containers
        gkContainer.getChildren().clear();
        defContainer.getChildren().clear();
        midContainer.getChildren().clear();
        attContainer.getChildren().clear();
        substitutesContainer.getChildren().clear();
        
        // Get all players
        List<Joueur> allJoueurs = new ArrayList<>(joueursMap.values());
        
        // Create clickable positions for 1-4-3-3 formation
        createClickablePosition(gkContainer, "gk1", "GK", tempStarterPositions);
        
        for (int i = 1; i <= 4; i++) {
            createClickablePosition(defContainer, "def" + i, "DEF", tempStarterPositions);
        }
        
        for (int i = 1; i <= 3; i++) {
            createClickablePosition(midContainer, "mid" + i, "MID", tempStarterPositions);
        }
        
        for (int i = 1; i <= 3; i++) {
            createClickablePosition(attContainer, "att" + i, "ATT", tempStarterPositions);
        }
        
        // Display substitutes (players not in starter positions)
        Set<String> starterIds = new HashSet<>(tempStarterPositions.values());
        List<Joueur> substitutes = allJoueurs.stream()
            .filter(j -> !starterIds.contains(j.getId()))
            .collect(Collectors.toList());
        
        for (Joueur sub : substitutes) {
            VBox subCard = createPlayerCard(sub);
            substitutesContainer.getChildren().add(subCard);
        }
    }
    
    private void createClickablePosition(HBox container, String positionId, String poste, Map<String, String> positions) {
        VBox positionSlot = new VBox(5);
        positionSlot.setAlignment(Pos.CENTER);
        positionSlot.setStyle("-fx-min-width: 80; -fx-max-width: 80; -fx-cursor: hand; -fx-padding: 10; " +
                             "-fx-background-color: rgba(255, 255, 255, 0.1); -fx-background-radius: 8;");
        
        // Check if position has a player
        String joueurId = positions.get(positionId);
        Joueur joueur = joueurId != null ? joueursMap.get(joueurId) : null;
        
        if (joueur != null) {
            Label numero = new Label("#" + joueur.getNumero());
            numero.setStyle("-fx-font-size: 10px; -fx-font-weight: bold; -fx-text-fill: #3b82f6;");
            
            Label nom = new Label(joueur.getPrenom().substring(0, Math.min(1, joueur.getPrenom().length())) + ". " + 
                                 joueur.getNom().substring(0, Math.min(8, joueur.getNom().length())));
            nom.setStyle("-fx-font-size: 11px; -fx-font-weight: bold; -fx-text-fill: white;");
            nom.setWrapText(true);
            nom.setAlignment(Pos.CENTER);
            
            positionSlot.getChildren().addAll(numero, nom);
        } else {
            Label placeholder = new Label("+");
            placeholder.setStyle("-fx-font-size: 24px; -fx-text-fill: white;");
            Label posLabel = new Label(poste);
            posLabel.setStyle("-fx-font-size: 10px; -fx-text-fill: white;");
            positionSlot.getChildren().addAll(placeholder, posLabel);
        }
        
        // Make clickable
        positionSlot.setOnMouseClicked(e -> showStarterSelectionForPosition(positionId, poste));
        
        // Hover effect
        positionSlot.setOnMouseEntered(e -> 
            positionSlot.setStyle(positionSlot.getStyle() + "-fx-background-color: rgba(255, 255, 255, 0.2);"));
        positionSlot.setOnMouseExited(e -> 
            positionSlot.setStyle(positionSlot.getStyle().replace("-fx-background-color: rgba(255, 255, 255, 0.2);", 
                                                                  "-fx-background-color: rgba(255, 255, 255, 0.1);")));
        
        container.getChildren().add(positionSlot);
    }
    
    private void showStarterSelectionForPosition(String positionId, String poste) {
        starterSelectionTitle.setText("Sélectionner un " + poste);
        starterSelectionSubtitle.setText("Choisissez un joueur pour ce poste");
        
        // Get available players for this position
        List<Joueur> availablePlayers = joueursMap.values().stream()
            .filter(j -> j.getPoste().equals(poste))
            .collect(Collectors.toList());
        
        // Display players
        starterPlayersContainer.getChildren().clear();
        
        for (Joueur joueur : availablePlayers) {
            HBox playerCard = createStarterSelectionCard(joueur, positionId);
            starterPlayersContainer.getChildren().add(playerCard);
        }
        
        // Show overlay
        starterSelectionPanel.setVisible(true);
        starterSelectionPanel.setManaged(true);
    }
    
    private HBox createStarterSelectionCard(Joueur joueur, String positionId) {
        HBox card = new HBox(15);
        card.setAlignment(Pos.CENTER_LEFT);
        card.setStyle("-fx-background-color: white; -fx-border-color: #e2e8f0; -fx-border-width: 1; " +
                     "-fx-border-radius: 8; -fx-background-radius: 8; -fx-padding: 12; -fx-cursor: hand;");
        
        // Avatar
        StackPane avatar = new StackPane();
        avatar.setStyle("-fx-background-color: linear-gradient(135deg, #667eea 0%, #764ba2 100%); " +
                       "-fx-background-radius: 25; -fx-min-width: 50; -fx-min-height: 50; " +
                       "-fx-max-width: 50; -fx-max-height: 50;");
        Label avatarText = new Label(joueur.getPrenom().substring(0, 1) + joueur.getNom().substring(0, 1));
        avatarText.setStyle("-fx-font-size: 18px; -fx-font-weight: bold; -fx-text-fill: white;");
        avatar.getChildren().add(avatarText);
        
        // Info
        VBox info = new VBox(5);
        info.setAlignment(Pos.CENTER_LEFT);
        HBox.setHgrow(info, Priority.ALWAYS);
        
        Label name = new Label(joueur.getPrenom() + " " + joueur.getNom());
        name.setStyle("-fx-font-size: 14px; -fx-font-weight: bold; -fx-text-fill: #1e293b;");
        
        HBox details = new HBox(10);
        details.setAlignment(Pos.CENTER_LEFT);
        
        Label poste = new Label(joueur.getPoste());
        poste.setStyle("-fx-background-color: #3b82f6; -fx-text-fill: white; -fx-padding: 2 8; " +
                      "-fx-background-radius: 4; -fx-font-size: 11px; -fx-font-weight: bold;");
        
        Label numero = new Label("#" + joueur.getNumero());
        numero.setStyle("-fx-font-size: 12px; -fx-text-fill: #64748b;");
        
        Club club = adminService.getAllClubs().stream()
            .filter(c -> c.getId().equals(joueur.getClubId()))
            .findFirst()
            .orElse(null);
        Label clubLabel = new Label(club != null ? club.getNom() : "Inconnu");
        clubLabel.setStyle("-fx-font-size: 12px; -fx-text-fill: #64748b;");
        
        details.getChildren().addAll(poste, numero, clubLabel);
        info.getChildren().addAll(name, details);
        
        // Check if already selected
        boolean isSelected = tempStarterPositions.containsValue(joueur.getId());
        
        // Button
        Button selectBtn = new Button(isSelected ? "Déjà sélectionné" : "Sélectionner");
        selectBtn.setStyle("-fx-background-color: " + (isSelected ? "#94a3b8" : "#10b981") + 
                          "; -fx-text-fill: white; -fx-font-weight: bold; " +
                          "-fx-padding: 8 16; -fx-background-radius: 6; -fx-cursor: hand;");
        selectBtn.setDisable(isSelected);
        selectBtn.setOnAction(e -> {
            // Remove old player from this position if exists
            tempStarterPositions.put(positionId, joueur.getId());
            
            // Refresh display
            displayPlayersByPositionEditable();
            onCloseStarterSelection();
        });
        
        card.getChildren().addAll(avatar, info, selectBtn);
        
        // Hover effect
        card.setOnMouseEntered(e -> card.setStyle(card.getStyle() + "-fx-background-color: #f8fafc;"));
        card.setOnMouseExited(e -> card.setStyle(card.getStyle().replace("-fx-background-color: #f8fafc;", "-fx-background-color: white;")));
        
        return card;
    }

    @FXML
    private void onBack() {
        try {
            SceneManager.showDashboardScene();
        } catch (Exception e) {
            showAlert("Erreur", "Impossible de retourner au dashboard");
        }
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
