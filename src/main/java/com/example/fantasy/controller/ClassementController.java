package com.example.fantasy.controller;

import com.example.fantasy.model.EquipeFantasy;
import com.example.fantasy.model.User;
import com.example.fantasy.service.FantasyService;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;

import java.util.List;

public class ClassementController {
    @FXML
    private TableView<User> classementTable;
    @FXML
    private TableColumn<User, String> pseudoColumn;
    @FXML
    private TableColumn<User, Integer> pointsColumn;
    @FXML
    private TableColumn<User, Integer> classementColumn;
    @FXML
    private Label titleLabel;

    private FantasyService fantasyService;

    @FXML
    public void initialize() {
        fantasyService = new FantasyService();
        setupTable();
        loadClassementGeneral();
    }

    private void setupTable() {
        pseudoColumn.setCellValueFactory(new PropertyValueFactory<>("pseudo"));
        pointsColumn.setCellValueFactory(new PropertyValueFactory<>("pointsTotal"));
        classementColumn.setCellValueFactory(new PropertyValueFactory<>("classementGlobal"));
    }

    private void loadClassementGeneral() {
        List<User> classement = fantasyService.getClassementGeneral();
        for (int i = 0; i < classement.size(); i++) {
            classement.get(i).setClassementGlobal(i + 1);
        }
        classementTable.setItems(FXCollections.observableArrayList(classement));
        titleLabel.setText("Classement Général");
    }

    public void loadClassementSaison(String saison) {
        List<EquipeFantasy> equipes = fantasyService.getClassementSaison(saison);
        // À adapter pour afficher les équipes
        titleLabel.setText("Classement Saison " + saison);
    }
}
