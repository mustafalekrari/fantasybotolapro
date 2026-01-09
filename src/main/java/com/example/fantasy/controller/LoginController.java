package com.example.fantasy.controller;

import com.example.fantasy.model.User;
import com.example.fantasy.service.AuthService;
import com.example.fantasy.util.SceneManager;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class LoginController {
    @FXML
    private TextField emailField;
    @FXML
    private PasswordField passwordField;

    private AuthService authService;

    @FXML
    public void initialize() {
        authService = new AuthService();
    }

    @FXML
    private void onLogin() {
        try {
            String email = emailField.getText();
            String password = passwordField.getText();

            if (email.isEmpty() || password.isEmpty()) {
                showAlert("Erreur", "Veuillez remplir tous les champs");
                return;
            }

            User user = authService.login(email, password);
            if (user != null) {
                SceneManager.setCurrentUser(user);
                SceneManager.showDashboardImprovedScene();
            }
        } catch (Exception e) {
            showAlert("Erreur", e.getMessage());
        }
    }

    @FXML
    private void onRegister() {
        try {
            String email = emailField.getText();
            String password = passwordField.getText();

            if (email.isEmpty() || password.isEmpty()) {
                showAlert("Erreur", "Veuillez remplir tous les champs");
                return;
            }

            String pseudo = email.split("@")[0];
            User user = authService.register(email, pseudo, password);
            showAlert("Succès", "Inscription réussie! Vous pouvez maintenant vous connecter.");
            emailField.clear();
            passwordField.clear();
        } catch (Exception e) {
            showAlert("Erreur", e.getMessage());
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
