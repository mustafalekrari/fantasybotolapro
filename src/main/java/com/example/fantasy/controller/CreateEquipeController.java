package com.example.fantasy.controller;

import com.example.fantasy.model.Club;
import com.example.fantasy.model.EquipeFantasy;
import com.example.fantasy.model.Joueur;
import com.example.fantasy.service.AdminService;
import com.example.fantasy.service.FantasyService;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CreateEquipeController {
    @FXML
    private TextField equipeNameField;
    @FXML
    private ComboBox<String> positionFilter;
    @FXML
    private ListView<Joueur> availableJoueursList;
    @FXML
    private ListView<Joueur> selectedJoueursList;
    @FXML
    private Label budgetLabel;
    @FXML
    private Label compositionLabel;

    private FantasyService fantasyService;
    private AdminService adminService;
    private List<String> selectedJoueurIds;
    private int budgetRemaining;
    private Map<String, Integer> composition;
    private String userId;

    @FXML
    public void initialize() {
        fantasyService = new FantasyService();
        adminService = new AdminService();
        selectedJoueurIds = new ArrayList<>();
        budgetRemaining = 100000000;
        composition = new HashMap<>();
        composition.put("GK", 0);
        composition.put("DEF", 0);
        composition.put("MID", 0);
        composition.put("ATT", 0);

        positionFilter.setItems(FXCollections.observableArrayList("Tous", "GK", "DEF", "MID", "ATT"));
        positionFilter.setValue("Tous");
        positionFilter.setOnAction(e -> loadAvailableJoueurs());
        
        loadAvailableJoueurs();
        updateBudgetDisplay();
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    private void loadAvailableJoueurs() {
        String filter = positionFilter.getValue();
        List<Joueur> joueurs = adminService.getAllJoueurs().stream()
                .filter(j -> "ACTIF".equals(j.getStatut()))
                .filter(j -> "Tous".equals(filter) || j.getPoste().equals(filter))
                .toList();
        
        ObservableList<Joueur> list = FXCollections.observableArrayList(joueurs);
        availableJoueursList.setItems(list);
    }

    @FXML
    private void onAddJoueur() {
        Joueur selected = availableJoueursList.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert("Erreur", "Veuillez sélectionner un joueur");
            return;
        }

        if (selectedJoueurIds.contains(selected.getId())) {
            showAlert("Erreur", "Ce joueur est déjà sélectionné");
            return;
        }

        if (budgetRemaining < selected.getValeurMarchande()) {
            showAlert("Erreur", "Budget insuffisant");
            return;
        }

        if (composition.get(selected.getPoste()) >= getMaxForPoste(selected.getPoste())) {
            showAlert("Erreur", "Limite de joueurs pour ce poste atteinte");
            return;
        }

        selectedJoueurIds.add(selected.getId());
        budgetRemaining -= selected.getValeurMarchande();
        composition.put(selected.getPoste(), composition.get(selected.getPoste()) + 1);
        
        updateSelectedList();
        updateBudgetDisplay();
    }

    @FXML
    private void onRemoveJoueur() {
        Joueur selected = selectedJoueursList.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert("Erreur", "Veuillez sélectionner un joueur à retirer");
            return;
        }

        selectedJoueurIds.remove(selected.getId());
        budgetRemaining += selected.getValeurMarchande();
        composition.put(selected.getPoste(), composition.get(selected.getPoste()) - 1);
        
        updateSelectedList();
        updateBudgetDisplay();
    }

    @FXML
    private void onCreateEquipe() {
        try {
            if (equipeNameField.getText().isEmpty()) {
                showAlert("Erreur", "Veuillez entrer un nom pour l'équipe");
                return;
            }

            if (selectedJoueurIds.size() != 15) {
                showAlert("Erreur", "Une équipe doit avoir exactement 15 joueurs");
                return;
            }

            EquipeFantasy equipe = fantasyService.createEquipe(userId, equipeNameField.getText(), selectedJoueurIds, "2024-2025");
            showAlert("Succès", "Équipe créée avec succès!");
            onCancel();
        } catch (Exception e) {
            showAlert("Erreur", e.getMessage());
        }
    }

    @FXML
    private void onCancel() {
        try {
            com.example.fantasy.util.SceneManager.showDashboardScene();
        } catch (Exception e) {
            showAlert("Erreur", "Impossible de retourner au tableau de bord");
        }
    }

    private void updateSelectedList() {
        List<Joueur> selected = new ArrayList<>();
        for (String joueurId : selectedJoueurIds) {
            Joueur j = adminService.getAllJoueurs().stream()
                    .filter(jj -> jj.getId().equals(joueurId))
                    .findFirst()
                    .orElse(null);
            if (j != null) selected.add(j);
        }
        selectedJoueursList.setItems(FXCollections.observableArrayList(selected));
    }

    private void updateBudgetDisplay() {
        budgetLabel.setText(String.format("Budget: %d / 100000000 MAD", budgetRemaining));
        compositionLabel.setText(String.format("GK: %d/2 | DEF: %d/5 | MID: %d/5 | ATT: %d/3",
                composition.get("GK"), composition.get("DEF"), composition.get("MID"), composition.get("ATT")));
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

    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
