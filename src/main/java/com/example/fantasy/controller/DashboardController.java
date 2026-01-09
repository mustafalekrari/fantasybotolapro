package com.example.fantasy.controller;

import com.example.fantasy.model.Club;
import com.example.fantasy.model.EquipeFantasy;
import com.example.fantasy.model.Joueur;
import com.example.fantasy.model.User;
import com.example.fantasy.service.AdminService;
import com.example.fantasy.service.FantasyService;
import com.example.fantasy.util.SceneManager;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.io.IOException;
import java.util.List;

public class DashboardController {
    @FXML
    private Label userLabel;
    @FXML
    private Label pointsLabel;
    @FXML
    private ListView<Club> clubListView;
    @FXML
    private ListView<Joueur> joueurListView;
    @FXML
    private ListView<EquipeFantasy> equipeListView;
    @FXML
    private Label budgetLabel;
    @FXML
    private Label compositionLabel;

    private FantasyService fantasyService;
    private AdminService adminService;
    private User currentUser;
    private Club selectedClub;

    @FXML
    public void initialize() {
        fantasyService = new FantasyService();
        adminService = new AdminService();
        currentUser = SceneManager.getCurrentUser();
        if (currentUser != null) {
            userLabel.setText("Bienvenue, " + currentUser.getPseudo());
            pointsLabel.setText("Points: " + currentUser.getPointsTotal());
        }
        loadClubs();
        loadEquipes();
    }

    private void loadClubs() {
        List<Club> clubs = adminService.getAllClubs();
        ObservableList<Club> clubList = FXCollections.observableArrayList(clubs);
        clubListView.setItems(clubList);
        clubListView.setOnMouseClicked(event -> onClubSelected());
    }

    private void onClubSelected() {
        selectedClub = clubListView.getSelectionModel().getSelectedItem();
        if (selectedClub != null) {
            List<Joueur> joueurs = adminService.getAllJoueurs().stream()
                    .filter(j -> j.getClubId().equals(selectedClub.getId()))
                    .toList();
            ObservableList<Joueur> joueurList = FXCollections.observableArrayList(joueurs);
            joueurListView.setItems(joueurList);
        }
    }

    private void loadEquipes() {
        if (currentUser != null) {
            EquipeFantasy equipe = fantasyService.getEquipeFantasy(currentUser.getId());
            if (equipe != null) {
                budgetLabel.setText("Budget restant: " + equipe.getBudgetRestant() + " MAD");
                compositionLabel.setText("Joueurs: " + equipe.getJoueurIds().size() + "/15");
                equipeListView.setItems(FXCollections.observableArrayList(equipe));
            } else {
                budgetLabel.setText("Aucune équipe créée");
                compositionLabel.setText("Créez votre équipe pour commencer!");
            }
        }
    }

    @FXML
    private void onCreateEquipe() {
        try {
            SceneManager.showCreateEquipeScene();
        } catch (IOException e) {
            showAlert("Erreur", "Impossible de charger l'écran de création d'équipe");
        }
    }
    
    @FXML
    private void onViewEquipe() {
        if (currentUser != null) {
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
    }

    @FXML
    private void onViewClassement() {
        try {
            SceneManager.showClassementScene();
        } catch (IOException e) {
            showAlert("Erreur", "Impossible de charger l'écran de classement");
        }
    }

    @FXML
    private void onViewLigues() {
        Dialog<String> dialog = new Dialog<>();
        dialog.setTitle("Mes Ligues");
        dialog.setHeaderText("Gérer vos ligues");

        ButtonType createButtonType = new ButtonType("Créer une ligue", ButtonBar.ButtonData.OK_DONE);
        ButtonType joinButtonType = new ButtonType("Rejoindre", ButtonBar.ButtonData.OTHER);
        dialog.getDialogPane().getButtonTypes().addAll(createButtonType, joinButtonType, ButtonType.CLOSE);

        ListView<String> liguesList = new ListView<>();
        TextField ligueNameField = new TextField();
        ligueNameField.setPromptText("Nom de la nouvelle ligue");
        TextField codeField = new TextField();
        codeField.setPromptText("Code de la ligue à rejoindre");

        javafx.scene.layout.VBox vbox = new javafx.scene.layout.VBox(10);
        vbox.getChildren().addAll(
            new Label("Mes ligues:"),
            liguesList,
            new Label("Créer une nouvelle ligue:"),
            ligueNameField,
            new Label("Rejoindre une ligue:"),
            codeField
        );
        dialog.getDialogPane().setContent(vbox);

        // Charger les ligues de l'utilisateur
        try {
            com.example.fantasy.service.LeagueService leagueService = new com.example.fantasy.service.LeagueService();
            List<com.example.fantasy.model.Ligue> ligues = leagueService.getUserLigues(currentUser.getId());
            ObservableList<String> ligueNames = FXCollections.observableArrayList();
            for (com.example.fantasy.model.Ligue ligue : ligues) {
                String code = ligue.getCodeInvitation() != null ? ligue.getCodeInvitation() : "Public";
                ligueNames.add(ligue.getNom() + " (Code: " + code + ")");
            }
            liguesList.setItems(ligueNames);
        } catch (Exception e) {
            showAlert("Erreur", "Impossible de charger les ligues: " + e.getMessage());
        }

        dialog.setResultConverter(dialogButton -> {
            if (dialogButton == createButtonType && !ligueNameField.getText().isEmpty()) {
                try {
                    com.example.fantasy.service.LeagueService leagueService = new com.example.fantasy.service.LeagueService();
                    com.example.fantasy.model.Ligue ligue = leagueService.createLigue(
                        ligueNameField.getText(), 
                        "Ligue créée depuis l'application", 
                        currentUser.getId(), 
                        "PRIVATE"
                    );
                    String code = ligue.getCodeInvitation() != null ? ligue.getCodeInvitation() : "N/A";
                    showAlert("Succès", "Ligue créée! Code: " + code);
                    return code;
                } catch (Exception e) {
                    showAlert("Erreur", "Erreur lors de la création: " + e.getMessage());
                }
            } else if (dialogButton == joinButtonType && !codeField.getText().isEmpty()) {
                try {
                    com.example.fantasy.service.LeagueService leagueService = new com.example.fantasy.service.LeagueService();
                    leagueService.joinLigue(currentUser.getId(), codeField.getText());
                    showAlert("Succès", "Vous avez rejoint la ligue!");
                    return codeField.getText();
                } catch (Exception e) {
                    showAlert("Erreur", "Erreur: " + e.getMessage());
                }
            }
            return null;
        });

        dialog.showAndWait();
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
