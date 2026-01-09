package com.example.fantasy.controller;

import com.example.fantasy.model.Club;
import com.example.fantasy.model.Joueur;
import com.example.fantasy.service.AdminService;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;

import java.time.LocalDateTime;
import java.util.List;

public class AdminController {
    @FXML
    private TabPane adminTabPane;
    @FXML
    private ListView<Club> clubListView;
    @FXML
    private ListView<Joueur> joueurListView;
    @FXML
    private Label statsLabel;

    private AdminService adminService;
    private Club selectedClub;

    @FXML
    public void initialize() {
        adminService = new AdminService();
        loadClubs();
        loadStats();
    }

    private void loadClubs() {
        List<Club> clubs = adminService.getAllClubs();
        clubListView.setItems(FXCollections.observableArrayList(clubs));
        clubListView.setOnMouseClicked(event -> onClubSelected());
    }

    private void onClubSelected() {
        selectedClub = clubListView.getSelectionModel().getSelectedItem();
        if (selectedClub != null) {
            List<Joueur> joueurs = adminService.getAllJoueurs().stream()
                    .filter(j -> j.getClubId().equals(selectedClub.getId()))
                    .toList();
            joueurListView.setItems(FXCollections.observableArrayList(joueurs));
        }
    }

    @FXML
    private void onAddClub() {
        Dialog<Club> dialog = new Dialog<>();
        dialog.setTitle("Ajouter un Club");
        dialog.setHeaderText("Créer un nouveau club");

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);

        TextField nomField = new TextField();
        TextField villeField = new TextField();
        TextField stadeField = new TextField();
        TextField entraineurField = new TextField();

        grid.add(new Label("Nom:"), 0, 0);
        grid.add(nomField, 1, 0);
        grid.add(new Label("Ville:"), 0, 1);
        grid.add(villeField, 1, 1);
        grid.add(new Label("Stade:"), 0, 2);
        grid.add(stadeField, 1, 2);
        grid.add(new Label("Entraîneur:"), 0, 3);
        grid.add(entraineurField, 1, 3);

        dialog.getDialogPane().setContent(grid);
        dialog.getDialogPane().getButtonTypes().addAll(ButtonType.OK, ButtonType.CANCEL);

        dialog.setResultConverter(dialogButton -> {
            if (dialogButton == ButtonType.OK) {
                try {
                    return adminService.addClub(nomField.getText(), villeField.getText(), 
                            stadeField.getText(), entraineurField.getText());
                } catch (Exception e) {
                    showAlert("Erreur", e.getMessage());
                }
            }
            return null;
        });

        dialog.showAndWait().ifPresent(club -> {
            loadClubs();
            showAlert("Succès", "Club ajouté avec succès!");
        });
    }

    @FXML
    private void onAddJoueur() {
        if (selectedClub == null) {
            showAlert("Erreur", "Veuillez sélectionner un club");
            return;
        }

        Dialog<Joueur> dialog = new Dialog<>();
        dialog.setTitle("Ajouter un Joueur");
        dialog.setHeaderText("Créer un nouveau joueur");

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);

        TextField nomField = new TextField();
        TextField prenomField = new TextField();
        ComboBox<String> posteField = new ComboBox<>();
        posteField.setItems(FXCollections.observableArrayList("GK", "DEF", "MID", "ATT"));
        TextField numeroField = new TextField();
        TextField ageField = new TextField();
        TextField nationaliteField = new TextField();
        TextField valeurField = new TextField();

        grid.add(new Label("Nom:"), 0, 0);
        grid.add(nomField, 1, 0);
        grid.add(new Label("Prénom:"), 0, 1);
        grid.add(prenomField, 1, 1);
        grid.add(new Label("Poste:"), 0, 2);
        grid.add(posteField, 1, 2);
        grid.add(new Label("Numéro:"), 0, 3);
        grid.add(numeroField, 1, 3);
        grid.add(new Label("Âge:"), 0, 4);
        grid.add(ageField, 1, 4);
        grid.add(new Label("Nationalité:"), 0, 5);
        grid.add(nationaliteField, 1, 5);
        grid.add(new Label("Valeur (MAD):"), 0, 6);
        grid.add(valeurField, 1, 6);

        dialog.getDialogPane().setContent(grid);
        dialog.getDialogPane().getButtonTypes().addAll(ButtonType.OK, ButtonType.CANCEL);

        dialog.setResultConverter(dialogButton -> {
            if (dialogButton == ButtonType.OK) {
                try {
                    return adminService.addJoueur(nomField.getText(), prenomField.getText(),
                            selectedClub.getId(), posteField.getValue(), Integer.parseInt(numeroField.getText()),
                            Integer.parseInt(ageField.getText()), nationaliteField.getText(),
                            Integer.parseInt(valeurField.getText()));
                } catch (Exception e) {
                    showAlert("Erreur", e.getMessage());
                }
            }
            return null;
        });

        dialog.showAndWait().ifPresent(joueur -> {
            onClubSelected();
            showAlert("Succès", "Joueur ajouté avec succès!");
        });
    }

    private void loadStats() {
        int totalUsers = adminService.getTotalUsers();
        int totalClubs = adminService.getTotalClubs();
        int totalJoueurs = adminService.getTotalJoueurs();
        statsLabel.setText(String.format("Utilisateurs: %d | Clubs: %d | Joueurs: %d", 
                totalUsers, totalClubs, totalJoueurs));
    }

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
