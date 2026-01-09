package com.example.fantasy.controller;

import com.example.fantasy.model.User;
import com.example.fantasy.util.SceneManager;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

import java.io.IOException;

public class NavbarController {
    @FXML
    private Label userLabel;
    @FXML
    private Button adminBtn;

    private User currentUser;

    @FXML
    public void initialize() {
        // Récupérer l'utilisateur depuis SceneManager
        currentUser = SceneManager.getCurrentUser();
        
        if (currentUser != null) {
            userLabel.setText("Bienvenue, " + currentUser.getPseudo() + " (" + currentUser.getRole() + ")");
            
            if (!"ADMIN".equals(currentUser.getRole())) {
                adminBtn.setVisible(false);
            }
        } else {
            userLabel.setText("Utilisateur non connecté");
            adminBtn.setVisible(false);
        }
    }

    public void setCurrentUser(User user) {
        this.currentUser = user;
        if (userLabel != null) {
            userLabel.setText("Bienvenue, " + user.getPseudo() + " (" + user.getRole() + ")");
            
            if (!"ADMIN".equals(user.getRole())) {
                adminBtn.setVisible(false);
            }
        }
    }

    @FXML
    private void onDashboard() {
        try {
            SceneManager.showDashboardImprovedScene();
        } catch (IOException e) {
            showError("Erreur de navigation");
        }
    }

    @FXML
    private void onCreateEquipe() {
        try {
            // Vérifier si l'utilisateur a déjà une équipe
            com.example.fantasy.service.FantasyService fantasyService = new com.example.fantasy.service.FantasyService();
            com.example.fantasy.model.EquipeFantasy existingEquipe = fantasyService.getEquipeFantasy(currentUser.getId());
            
            if (existingEquipe != null) {
                // Si l'équipe existe, proposer de la modifier ou d'en créer une nouvelle
                javafx.scene.control.Alert alert = new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.CONFIRMATION);
                alert.setTitle("Équipe Existante");
                alert.setHeaderText("Vous avez déjà une équipe");
                alert.setContentText("Voulez-vous modifier votre équipe existante ou en créer une nouvelle?");
                
                javafx.scene.control.ButtonType modifyBtn = new javafx.scene.control.ButtonType("Modifier");
                javafx.scene.control.ButtonType newBtn = new javafx.scene.control.ButtonType("Nouvelle");
                javafx.scene.control.ButtonType cancelBtn = new javafx.scene.control.ButtonType("Annuler", javafx.scene.control.ButtonBar.ButtonData.CANCEL_CLOSE);
                
                alert.getButtonTypes().setAll(modifyBtn, newBtn, cancelBtn);
                
                alert.showAndWait().ifPresent(response -> {
                    try {
                        if (response == modifyBtn) {
                            SceneManager.showEquipeViewScene();
                        } else if (response == newBtn) {
                            SceneManager.showCreateEquipeTacticalScene();
                        }
                    } catch (IOException e) {
                        showError("Erreur de navigation: " + e.getMessage());
                    }
                });
            } else {
                SceneManager.showCreateEquipeTacticalScene();
            }
        } catch (Exception e) {
            showError("Erreur de navigation: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    @FXML
    private void onViewEquipe() {
        try {
            // Vérifier si l'utilisateur a une équipe
            com.example.fantasy.service.FantasyService fantasyService = new com.example.fantasy.service.FantasyService();
            com.example.fantasy.model.EquipeFantasy existingEquipe = fantasyService.getEquipeFantasy(currentUser.getId());
            
            if (existingEquipe == null) {
                javafx.scene.control.Alert alert = new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.INFORMATION);
                alert.setTitle("Aucune Équipe");
                alert.setHeaderText(null);
                alert.setContentText("Vous n'avez pas encore créé d'équipe. Voulez-vous en créer une maintenant?");
                
                javafx.scene.control.ButtonType createBtn = new javafx.scene.control.ButtonType("Créer");
                javafx.scene.control.ButtonType cancelBtn = new javafx.scene.control.ButtonType("Annuler", javafx.scene.control.ButtonBar.ButtonData.CANCEL_CLOSE);
                
                alert.getButtonTypes().setAll(createBtn, cancelBtn);
                
                alert.showAndWait().ifPresent(response -> {
                    if (response == createBtn) {
                        try {
                            SceneManager.showCreateEquipeTacticalScene();
                        } catch (IOException e) {
                            showError("Erreur de navigation: " + e.getMessage());
                        }
                    }
                });
            } else {
                SceneManager.showEquipeViewScene();
            }
        } catch (Exception e) {
            showError("Erreur de navigation: " + e.getMessage());
            e.printStackTrace();
        }
    }

    @FXML
    private void onClassement() {
        try {
            SceneManager.showClassementImprovedScene();
        } catch (IOException e) {
            showError("Erreur de navigation: " + e.getMessage());
            e.printStackTrace();
        }
    }

    @FXML
    private void onLigues() {
        showError("Fonctionnalité en développement");
    }

    @FXML
    private void onAdmin() {
        try {
            SceneManager.showAdminScene();
        } catch (IOException e) {
            showError("Erreur de navigation: " + e.getMessage());
            e.printStackTrace();
        }
    }

    @FXML
    private void onLogout() {
        try {
            SceneManager.setCurrentUser(null);
            SceneManager.showLoginScene();
        } catch (IOException e) {
            showError("Erreur de déconnexion");
        }
    }

    private void showError(String message) {
        javafx.scene.control.Alert alert = new javafx.scene.control.Alert(javafx.scene.control.Alert.AlertType.ERROR);
        alert.setTitle("Erreur");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
