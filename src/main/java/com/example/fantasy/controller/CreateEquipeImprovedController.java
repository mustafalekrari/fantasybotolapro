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

public class CreateEquipeImprovedController {
    @FXML private TextField equipeNameField;
    @FXML private ComboBox<String> positionFilter;
    @FXML private ComboBox<Club> clubFilter;
    @FXML private TextField searchField;
    @FXML private GridPane availablePlayersGrid;
    
    @FXML private ProgressBar budgetProgress;
    @FXML private Label budgetLabel;
    @FXML private ProgressBar playersProgress;
    @FXML private Label playersLabel;
    
    @FXML private ProgressBar gkProgress;
    @FXML private Label gkLabel;
    @FXML private ProgressBar defProgress;
    @FXML private Label defLabel;
    @FXML private ProgressBar midProgress;
    @FXML private Label midLabel;
    @FXML private ProgressBar attProgress;
    @FXML private Label attLabel;
    
    @FXML private VBox selectedPlayersContainer;

    private FantasyService fantasyService;
    private AdminService adminService;
    private User currentUser;
    
    private List<Joueur> allJoueurs;
    private List<String> selectedJoueurIds;
    private Map<String, Integer> composition;
    private Map<String, Integer> clubCount;
    private int budgetRemaining;
    private static final int BUDGET_TOTAL = 100000000;

    @FXML
    public void initialize() {
        fantasyService = new FantasyService();
        adminService = new AdminService();
        currentUser = SceneManager.getCurrentUser();
        
        selectedJoueurIds = new ArrayList<>();
        composition = new HashMap<>();
        composition.put("GK", 0);
        composition.put("DEF", 0);
        composition.put("MID", 0);
        composition.put("ATT", 0);
        clubCount = new HashMap<>();
        budgetRemaining = BUDGET_TOTAL;
        
        // Initialiser les filtres
        positionFilter.setItems(FXCollections.observableArrayList("Tous", "GK", "DEF", "MID", "ATT"));
        positionFilter.setValue("Tous");
        
        List<Club> clubs = adminService.getAllClubs();
        clubFilter.setItems(FXCollections.observableArrayList(clubs));
        clubFilter.setPromptText("Tous les clubs");
        
        loadJoueurs();
        updateDisplay();
    }

    private void loadJoueurs() {
        allJoueurs = adminService.getAllJoueurs().stream()
            .filter(j -> "ACTIF".equals(j.getStatut()))
            .collect(Collectors.toList());
        displayJoueurs(allJoueurs);
    }

    private void displayJoueurs(List<Joueur> joueurs) {
        availablePlayersGrid.getChildren().clear();
        
        int col = 0;
        int row = 0;
        
        for (Joueur joueur : joueurs) {
            if (!selectedJoueurIds.contains(joueur.getId())) {
                VBox playerCard = createPlayerCard(joueur);
                availablePlayersGrid.add(playerCard, col, row);
                
                col++;
                if (col >= 3) {
                    col = 0;
                    row++;
                }
            }
        }
    }

    private VBox createPlayerCard(Joueur joueur) {
        VBox card = new VBox();
        card.getStyleClass().add("player-detail-card");
        card.setPrefWidth(250);
        
        // En-tête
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
        name.setWrapText(true);
        name.setAlignment(Pos.CENTER);
        
        // Badges
        HBox badges = new HBox(10);
        badges.setAlignment(Pos.CENTER);
        Label numero = new Label("#" + joueur.getNumero());
        numero.getStyleClass().add("badge");
        Label poste = new Label(joueur.getPoste());
        poste.getStyleClass().add("badge");
        poste.setStyle("-fx-background-color: " + getPosteColor(joueur.getPoste()) + ";");
        badges.getChildren().addAll(numero, poste);
        
        header.getChildren().addAll(avatar, name, badges);
        
        // Corps
        VBox body = new VBox(8);
        body.getStyleClass().add("player-card-body");
        
        // Club
        Club club = adminService.getAllClubs().stream()
            .filter(c -> c.getId().equals(joueur.getClubId()))
            .findFirst()
            .orElse(null);
        
        body.getChildren().addAll(
            createStatRow("Club", club != null ? club.getNom() : "Inconnu"),
            createStatRow("Âge", joueur.getAge() + " ans"),
            createStatRow("Valeur", formatBudget(joueur.getValeurMarchande()))
        );
        
        // Bouton
        Button addBtn = new Button("➕ Sélectionner");
        addBtn.getStyleClass().add("button-success");
        addBtn.setMaxWidth(Double.MAX_VALUE);
        addBtn.setOnAction(e -> addJoueur(joueur));
        
        // Vérifier si on peut ajouter
        if (!canAddJoueur(joueur)) {
            addBtn.setDisable(true);
            addBtn.setText("❌ Indisponible");
            addBtn.setStyle("-fx-background-color: #94a3b8;");
        }
        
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

    private boolean canAddJoueur(Joueur joueur) {
        // Vérifier budget
        if (budgetRemaining < joueur.getValeurMarchande()) {
            return false;
        }
        
        // Vérifier composition
        int maxForPoste = getMaxForPoste(joueur.getPoste());
        if (composition.get(joueur.getPoste()) >= maxForPoste) {
            return false;
        }
        
        // Vérifier limite par club
        int currentClubCount = clubCount.getOrDefault(joueur.getClubId(), 0);
        if (currentClubCount >= 3) {
            return false;
        }
        
        return true;
    }

    private void addJoueur(Joueur joueur) {
        if (!canAddJoueur(joueur)) {
            showAlert("Erreur", "Impossible d'ajouter ce joueur");
            return;
        }
        
        selectedJoueurIds.add(joueur.getId());
        budgetRemaining -= joueur.getValeurMarchande();
        composition.put(joueur.getPoste(), composition.get(joueur.getPoste()) + 1);
        clubCount.put(joueur.getClubId(), clubCount.getOrDefault(joueur.getClubId(), 0) + 1);
        
        updateDisplay();
        applyFilters();
    }

    private void removeJoueur(Joueur joueur) {
        selectedJoueurIds.remove(joueur.getId());
        budgetRemaining += joueur.getValeurMarchande();
        composition.put(joueur.getPoste(), composition.get(joueur.getPoste()) - 1);
        clubCount.put(joueur.getClubId(), clubCount.get(joueur.getClubId()) - 1);
        
        updateDisplay();
        applyFilters();
    }

    private void updateDisplay() {
        // Budget
        double budgetPercent = (double) budgetRemaining / BUDGET_TOTAL;
        budgetProgress.setProgress(budgetPercent);
        budgetLabel.setText(formatBudget(budgetRemaining) + " / " + formatBudget(BUDGET_TOTAL) + " MAD");
        
        // Joueurs
        double playersPercent = (double) selectedJoueurIds.size() / 15;
        playersProgress.setProgress(playersPercent);
        playersLabel.setText(selectedJoueurIds.size() + " / 15 joueurs");
        
        // Composition
        gkProgress.setProgress((double) composition.get("GK") / 2);
        gkLabel.setText(composition.get("GK") + "/2");
        
        defProgress.setProgress((double) composition.get("DEF") / 5);
        defLabel.setText(composition.get("DEF") + "/5");
        
        midProgress.setProgress((double) composition.get("MID") / 5);
        midLabel.setText(composition.get("MID") + "/5");
        
        attProgress.setProgress((double) composition.get("ATT") / 3);
        attLabel.setText(composition.get("ATT") + "/3");
        
        // Liste des sélectionnés
        updateSelectedList();
    }

    private void updateSelectedList() {
        selectedPlayersContainer.getChildren().clear();
        
        for (String joueurId : selectedJoueurIds) {
            Joueur joueur = allJoueurs.stream()
                .filter(j -> j.getId().equals(joueurId))
                .findFirst()
                .orElse(null);
            
            if (joueur != null) {
                HBox playerRow = createSelectedPlayerRow(joueur);
                selectedPlayersContainer.getChildren().add(playerRow);
            }
        }
    }

    private HBox createSelectedPlayerRow(Joueur joueur) {
        HBox row = new HBox(10);
        row.setAlignment(Pos.CENTER_LEFT);
        row.setStyle("-fx-background-color: white; -fx-padding: 10; -fx-background-radius: 8; " +
                    "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.08), 5, 0, 0, 2);");
        
        // Avatar mini
        StackPane avatar = new StackPane();
        avatar.setStyle("-fx-background-color: #e2e8f0; -fx-background-radius: 50%; " +
                       "-fx-min-width: 40; -fx-min-height: 40; -fx-max-width: 40; -fx-max-height: 40;");
        Label avatarText = new Label(joueur.getPrenom().substring(0, 1) + joueur.getNom().substring(0, 1));
        avatarText.setStyle("-fx-font-size: 14px; -fx-font-weight: bold; -fx-text-fill: #64748b;");
        avatar.getChildren().add(avatarText);
        
        // Info
        VBox info = new VBox(3);
        HBox.setHgrow(info, Priority.ALWAYS);
        Label name = new Label(joueur.getPrenom() + " " + joueur.getNom());
        name.setStyle("-fx-font-size: 13px; -fx-font-weight: bold;");
        Label details = new Label(joueur.getPoste() + " • " + formatBudget(joueur.getValeurMarchande()));
        details.setStyle("-fx-font-size: 11px; -fx-text-fill: #64748b;");
        info.getChildren().addAll(name, details);
        
        // Bouton supprimer
        Button removeBtn = new Button("✗");
        removeBtn.getStyleClass().add("button-danger");
        removeBtn.setStyle("-fx-min-width: 30; -fx-min-height: 30; -fx-font-size: 14px;");
        removeBtn.setOnAction(e -> removeJoueur(joueur));
        
        row.getChildren().addAll(avatar, info, removeBtn);
        
        return row;
    }

    @FXML
    private void onFilterChange() {
        applyFilters();
    }

    @FXML
    private void onSearch() {
        applyFilters();
    }

    private void applyFilters() {
        List<Joueur> filtered = new ArrayList<>(allJoueurs);
        
        // Filtre par poste
        String poste = positionFilter.getValue();
        if (poste != null && !"Tous".equals(poste)) {
            filtered = filtered.stream()
                .filter(j -> j.getPoste().equals(poste))
                .collect(Collectors.toList());
        }
        
        // Filtre par club
        Club club = clubFilter.getValue();
        if (club != null) {
            filtered = filtered.stream()
                .filter(j -> j.getClubId().equals(club.getId()))
                .collect(Collectors.toList());
        }
        
        // Recherche
        String search = searchField.getText();
        if (search != null && !search.isEmpty()) {
            String searchLower = search.toLowerCase();
            filtered = filtered.stream()
                .filter(j -> j.getNom().toLowerCase().contains(searchLower) ||
                           j.getPrenom().toLowerCase().contains(searchLower))
                .collect(Collectors.toList());
        }
        
        displayJoueurs(filtered);
    }

    @FXML
    private void onCreateEquipe() {
        try {
            String nomEquipe = equipeNameField.getText();
            if (nomEquipe == null || nomEquipe.isEmpty()) {
                showAlert("Erreur", "Veuillez entrer un nom pour l'équipe");
                return;
            }
            
            if (selectedJoueurIds.size() != 15) {
                showAlert("Erreur", "Vous devez sélectionner exactement 15 joueurs");
                return;
            }
            
            EquipeFantasy equipe = fantasyService.createEquipe(
                currentUser.getId(),
                nomEquipe,
                selectedJoueurIds,
                "2024-2025"
            );
            
            showAlert("Succès", "Équipe créée avec succès!");
            SceneManager.showDashboardImprovedScene();
        } catch (Exception e) {
            showAlert("Erreur", e.getMessage());
        }
    }

    @FXML
    private void onCancel() {
        try {
            SceneManager.showDashboardImprovedScene();
        } catch (Exception e) {
            showAlert("Erreur", "Impossible de retourner au dashboard");
        }
    }

    private int getMaxForPoste(String poste) {
        return switch (poste) {
            case "GK" -> 2;
            case "DEF" -> 5;
            case "MID" -> 5;
            case "ATT" -> 3;
            default -> 0;
        };
    }

    private String getPosteColor(String poste) {
        return switch (poste) {
            case "GK" -> "#f59e0b";
            case "DEF" -> "#3b82f6";
            case "MID" -> "#10b981";
            case "ATT" -> "#ef4444";
            default -> "#64748b";
        };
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
