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

public class CreateEquipeTacticalController {
    @FXML private TextField equipeNameField;
    @FXML private ProgressBar budgetProgress;
    @FXML private Label budgetLabel;
    @FXML private ProgressBar startersProgress;
    @FXML private Label startersLabel;
    
    // Postes titulaires
    @FXML private VBox gk1;
    @FXML private Label gk1_name;
    @FXML private VBox def1, def2, def3, def4;
    @FXML private Label def1_name, def2_name, def3_name, def4_name;
    @FXML private VBox mid1, mid2, mid3;
    @FXML private Label mid1_name, mid2_name, mid3_name;
    @FXML private VBox att1, att2, att3;
    @FXML private Label att1_name, att2_name, att3_name;
    
    // Remplaçants
    @FXML private HBox sub1, sub2, sub3, sub4;
    @FXML private Label sub1_name, sub2_name, sub3_name, sub4_name;
    
    // Overlay panel
    @FXML private StackPane selectionPanel;
    @FXML private Label selectionTitle;
    @FXML private Label selectionSubtitle;
    @FXML private TextField playerSearchField;
    @FXML private VBox playersListContainer;

    private FantasyService fantasyService;
    private AdminService adminService;
    private User currentUser;
    
    private Map<String, String> positionPlayers; // positionId -> joueurId
    private Map<String, Integer> clubCount;
    private int budgetRemaining;
    private static final int BUDGET_TOTAL = 100000000;
    
    private String currentPositionId;
    private List<Joueur> currentAvailablePlayers;

    @FXML
    public void initialize() {
        fantasyService = new FantasyService();
        adminService = new AdminService();
        currentUser = SceneManager.getCurrentUser();
        
        positionPlayers = new HashMap<>();
        clubCount = new HashMap<>();
        budgetRemaining = BUDGET_TOTAL;
        
        updateDisplay();
    }

    @FXML
    private void onPositionClick(javafx.scene.input.MouseEvent event) {
        VBox clickedPosition = (VBox) event.getSource();
        currentPositionId = clickedPosition.getId();
        
        // Déterminer le poste
        String poste = getPosteFromPositionId(currentPositionId);
        
        // Afficher overlay de sélection
        showPlayerSelectionOverlay(poste, currentPositionId);
    }

    @FXML
    private void onSubstituteClick(javafx.scene.input.MouseEvent event) {
        HBox clickedSub = (HBox) event.getSource();
        currentPositionId = clickedSub.getId();
        
        // Déterminer le poste requis pour chaque remplaçant
        String requiredPoste = switch (currentPositionId) {
            case "sub1" -> "GK";   // Remplaçant 1 = Gardien
            case "sub2" -> "DEF";  // Remplaçant 2 = Défenseur
            case "sub3" -> "MID";  // Remplaçant 3 = Milieu
            case "sub4" -> "ATT";  // Remplaçant 4 = Attaquant
            default -> null;
        };
        
        // Afficher overlay de sélection avec le poste spécifique
        showPlayerSelectionOverlay(requiredPoste, currentPositionId);
    }

    private void showPlayerSelectionOverlay(String poste, String positionId) {
        currentPositionId = positionId;
        
        // Mettre à jour le titre
        selectionTitle.setText("Sélectionner un Joueur");
        selectionSubtitle.setText(poste != null ? "Choisissez un " + poste : "Choisissez un remplaçant");
        
        // Charger les joueurs disponibles
        currentAvailablePlayers = getAvailablePlayers(poste);
        
        // Afficher les joueurs
        displayPlayersInOverlay(currentAvailablePlayers);
        
        // Afficher l'overlay
        selectionPanel.setVisible(true);
        selectionPanel.setManaged(true);
    }
    
    @FXML
    private void onCloseSelection() {
        selectionPanel.setVisible(false);
        selectionPanel.setManaged(false);
        playerSearchField.clear();
    }
    
    @FXML
    private void onSearchPlayer() {
        String searchText = playerSearchField.getText().toLowerCase();
        
        if (searchText.isEmpty()) {
            displayPlayersInOverlay(currentAvailablePlayers);
        } else {
            List<Joueur> filtered = currentAvailablePlayers.stream()
                .filter(j -> (j.getPrenom() + " " + j.getNom()).toLowerCase().contains(searchText))
                .collect(Collectors.toList());
            displayPlayersInOverlay(filtered);
        }
    }
    
    @FXML
    private void onRemovePlayer() {
        removePlayerFromPosition(currentPositionId);
        onCloseSelection();
    }
    
    private void displayPlayersInOverlay(List<Joueur> joueurs) {
        playersListContainer.getChildren().clear();
        
        for (Joueur joueur : joueurs) {
            HBox playerCard = createPlayerCardForOverlay(joueur);
            playersListContainer.getChildren().add(playerCard);
        }
        
        if (joueurs.isEmpty()) {
            Label noPlayers = new Label("Aucun joueur disponible");
            noPlayers.setStyle("-fx-font-size: 14px; -fx-text-fill: #64748b; -fx-padding: 20;");
            playersListContainer.getChildren().add(noPlayers);
        }
    }
    
    private HBox createPlayerCardForOverlay(Joueur joueur) {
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
        
        // Infos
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
        
        Label valeur = new Label("💰 " + formatBudget(joueur.getValeurMarchande()) + " MAD");
        valeur.setStyle("-fx-font-size: 12px; -fx-font-weight: bold; -fx-text-fill: #10b981;");
        
        info.getChildren().addAll(name, details, valeur);
        
        // Bouton sélectionner
        Button selectBtn = new Button("Sélectionner");
        selectBtn.setStyle("-fx-background-color: #10b981; -fx-text-fill: white; -fx-font-weight: bold; " +
                          "-fx-padding: 8 16; -fx-background-radius: 6; -fx-cursor: hand;");
        selectBtn.setOnAction(e -> {
            assignPlayerToPosition(joueur, currentPositionId);
            onCloseSelection();
        });
        
        card.getChildren().addAll(avatar, info, selectBtn);
        
        // Hover effect
        card.setOnMouseEntered(e -> card.setStyle(card.getStyle() + "-fx-background-color: #f8fafc;"));
        card.setOnMouseExited(e -> card.setStyle(card.getStyle().replace("-fx-background-color: #f8fafc;", "-fx-background-color: white;")));
        
        return card;
    }

    private String getPosteFromPositionId(String positionId) {
        if (positionId.startsWith("gk")) return "GK";
        if (positionId.startsWith("def")) return "DEF";
        if (positionId.startsWith("mid")) return "MID";
        if (positionId.startsWith("att")) return "ATT";
        return null;
    }

    private List<Joueur> getAvailablePlayers(String poste) {
        List<Joueur> allJoueurs = adminService.getAllJoueurs().stream()
            .filter(j -> "ACTIF".equals(j.getStatut()))
            .collect(Collectors.toList());
        
        // Filtrer par poste si spécifié
        if (poste != null) {
            allJoueurs = allJoueurs.stream()
                .filter(j -> j.getPoste().equals(poste))
                .collect(Collectors.toList());
        }
        
        // Exclure les joueurs déjà sélectionnés
        Set<String> selectedIds = new HashSet<>(positionPlayers.values());
        allJoueurs = allJoueurs.stream()
            .filter(j -> !selectedIds.contains(j.getId()))
            .collect(Collectors.toList());
        
        // Filtrer par budget et limite club
        allJoueurs = allJoueurs.stream()
            .filter(j -> canAddJoueur(j))
            .collect(Collectors.toList());
        
        return allJoueurs;
    }

    private boolean canAddJoueur(Joueur joueur) {
        // Vérifier budget
        if (budgetRemaining < joueur.getValeurMarchande()) {
            return false;
        }
        
        // Vérifier limite par club
        int currentClubCount = clubCount.getOrDefault(joueur.getClubId(), 0);
        if (currentClubCount >= 3) {
            return false;
        }
        
        return true;
    }

    private void assignPlayerToPosition(Joueur joueur, String positionId) {
        // Retirer l'ancien joueur si existe
        if (positionPlayers.containsKey(positionId)) {
            String oldJoueurId = positionPlayers.get(positionId);
            Joueur oldJoueur = adminService.getAllJoueurs().stream()
                .filter(j -> j.getId().equals(oldJoueurId))
                .findFirst()
                .orElse(null);
            if (oldJoueur != null) {
                budgetRemaining += oldJoueur.getValeurMarchande();
                clubCount.put(oldJoueur.getClubId(), clubCount.get(oldJoueur.getClubId()) - 1);
            }
        }
        
        // Ajouter le nouveau
        positionPlayers.put(positionId, joueur.getId());
        budgetRemaining -= joueur.getValeurMarchande();
        clubCount.put(joueur.getClubId(), clubCount.getOrDefault(joueur.getClubId(), 0) + 1);
        
        // Mettre à jour l'affichage
        updatePositionDisplay(positionId, joueur);
        updateDisplay();
    }

    private void removePlayerFromPosition(String positionId) {
        if (positionPlayers.containsKey(positionId)) {
            String joueurId = positionPlayers.get(positionId);
            Joueur joueur = adminService.getAllJoueurs().stream()
                .filter(j -> j.getId().equals(joueurId))
                .findFirst()
                .orElse(null);
            
            if (joueur != null) {
                budgetRemaining += joueur.getValeurMarchande();
                clubCount.put(joueur.getClubId(), clubCount.get(joueur.getClubId()) - 1);
            }
            
            positionPlayers.remove(positionId);
            clearPositionDisplay(positionId);
            updateDisplay();
        }
    }

    private void updatePositionDisplay(String positionId, Joueur joueur) {
        Label nameLabel = getNameLabelForPosition(positionId);
        if (nameLabel != null) {
            String shortName = joueur.getPrenom().substring(0, Math.min(1, joueur.getPrenom().length())) + ". " + 
                              joueur.getNom().substring(0, Math.min(8, joueur.getNom().length()));
            nameLabel.setText(shortName);
            
            // Style différent pour les remplaçants
            if (positionId.startsWith("sub")) {
                nameLabel.setStyle("-fx-text-fill: #1e293b; -fx-font-size: 12px; -fx-font-weight: bold;");
                
                // Ajouter classe CSS pour indiquer que le remplaçant est rempli
                HBox subBox = getSubstituteBox(positionId);
                if (subBox != null && !subBox.getStyleClass().contains("substitute-slot-filled")) {
                    subBox.getStyleClass().add("substitute-slot-filled");
                }
            } else {
                nameLabel.setStyle("-fx-text-fill: white; -fx-font-size: 11px; -fx-font-weight: bold;");
            }
        }
        
        // Mettre à jour le slot pour les titulaires uniquement
        VBox positionBox = getPositionBox(positionId);
        if (positionBox != null) {
            StackPane slot = (StackPane) positionBox.getChildren().get(1);
            slot.getStyleClass().add("player-slot-filled");
            Label plusLabel = (Label) slot.getChildren().get(0);
            plusLabel.setText(joueur.getPrenom().substring(0, 1) + joueur.getNom().substring(0, 1));
            plusLabel.setStyle("-fx-font-size: 16px; -fx-text-fill: #1e293b; -fx-font-weight: bold;");
        }
    }

    private void clearPositionDisplay(String positionId) {
        Label nameLabel = getNameLabelForPosition(positionId);
        if (nameLabel != null) {
            // Texte différent pour les remplaçants
            if (positionId.startsWith("sub")) {
                String defaultText = switch (positionId) {
                    case "sub1" -> "Cliquez pour choisir un gardien";
                    case "sub2" -> "Cliquez pour choisir un défenseur";
                    case "sub3" -> "Cliquez pour choisir un milieu";
                    case "sub4" -> "Cliquez pour choisir un attaquant";
                    default -> "Cliquez pour choisir";
                };
                nameLabel.setText(defaultText);
                nameLabel.setStyle("-fx-font-size: 12px;");
                
                // Retirer classe CSS
                HBox subBox = getSubstituteBox(positionId);
                if (subBox != null) {
                    subBox.getStyleClass().remove("substitute-slot-filled");
                }
            } else {
                nameLabel.setText("Cliquez");
                nameLabel.setStyle("-fx-text-fill: white; -fx-font-size: 10px;");
            }
        }
        
        VBox positionBox = getPositionBox(positionId);
        if (positionBox != null) {
            StackPane slot = (StackPane) positionBox.getChildren().get(1);
            slot.getStyleClass().remove("player-slot-filled");
            Label plusLabel = (Label) slot.getChildren().get(0);
            plusLabel.setText("+");
            plusLabel.setStyle("-fx-font-size: 24px; -fx-text-fill: white;");
        }
    }

    private Label getNameLabelForPosition(String positionId) {
        return switch (positionId) {
            case "gk1" -> gk1_name;
            case "def1" -> def1_name;
            case "def2" -> def2_name;
            case "def3" -> def3_name;
            case "def4" -> def4_name;
            case "mid1" -> mid1_name;
            case "mid2" -> mid2_name;
            case "mid3" -> mid3_name;
            case "att1" -> att1_name;
            case "att2" -> att2_name;
            case "att3" -> att3_name;
            case "sub1" -> sub1_name;
            case "sub2" -> sub2_name;
            case "sub3" -> sub3_name;
            case "sub4" -> sub4_name;
            default -> null;
        };
    }

    private VBox getPositionBox(String positionId) {
        return switch (positionId) {
            case "gk1" -> gk1;
            case "def1" -> def1;
            case "def2" -> def2;
            case "def3" -> def3;
            case "def4" -> def4;
            case "mid1" -> mid1;
            case "mid2" -> mid2;
            case "mid3" -> mid3;
            case "att1" -> att1;
            case "att2" -> att2;
            case "att3" -> att3;
            default -> null;
        };
    }

    private HBox getSubstituteBox(String positionId) {
        return switch (positionId) {
            case "sub1" -> sub1;
            case "sub2" -> sub2;
            case "sub3" -> sub3;
            case "sub4" -> sub4;
            default -> null;
        };
    }

    private void updateDisplay() {
        // Budget
        double budgetPercent = (double) budgetRemaining / BUDGET_TOTAL;
        budgetProgress.setProgress(budgetPercent);
        budgetLabel.setText(formatBudget(budgetRemaining) + " / " + formatBudget(BUDGET_TOTAL) + " MAD");
        
        // Titulaires (11)
        long startersCount = positionPlayers.keySet().stream()
            .filter(id -> !id.startsWith("sub"))
            .count();
        double startersPercent = (double) startersCount / 11;
        startersProgress.setProgress(startersPercent);
        startersLabel.setText(startersCount + " / 11 joueurs");
    }

    @FXML
    private void onValidateEquipe() {
        try {
            String nomEquipe = equipeNameField.getText();
            if (nomEquipe == null || nomEquipe.isEmpty()) {
                showAlert("Erreur", "Veuillez entrer un nom pour l'équipe");
                return;
            }
            
            if (positionPlayers.size() != 15) {
                showAlert("Erreur", "Vous devez sélectionner 11 titulaires + 4 remplaçants (15 joueurs)");
                return;
            }
            
            // Vérifier que les 11 postes titulaires sont remplis
            long startersCount = positionPlayers.keySet().stream()
                .filter(id -> !id.startsWith("sub"))
                .count();
            if (startersCount != 11) {
                showAlert("Erreur", "Vous devez remplir les 11 postes titulaires");
                return;
            }
            
            List<String> joueurIds = new ArrayList<>(positionPlayers.values());
            
            EquipeFantasy equipe = fantasyService.createEquipe(
                currentUser.getId(),
                nomEquipe,
                joueurIds,
                "2024-2025"
            );
            
            // Sauvegarder les positions des titulaires
            equipe.setStarterPositions(new HashMap<>(positionPlayers));
            fantasyService.updateEquipe(equipe);
            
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
