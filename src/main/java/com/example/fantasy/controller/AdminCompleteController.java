package com.example.fantasy.controller;

import com.example.fantasy.model.Club;
import com.example.fantasy.model.EquipeFantasy;
import com.example.fantasy.model.Joueur;
import com.example.fantasy.model.Match;
import com.example.fantasy.model.User;
import com.example.fantasy.service.AdminService;
import com.example.fantasy.service.PointsCalculationService;
import com.example.fantasy.util.SceneManager;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class AdminCompleteController {
    @FXML private Label statsLabel;
    @FXML private TableView<User> usersTable;
    @FXML private TableColumn<User, String> userIdColumn, userEmailColumn, userPseudoColumn, userRoleColumn;
    @FXML private TableColumn<User, Integer> userPointsColumn;
    @FXML private TableColumn<User, Boolean> userActifColumn;
    @FXML private TableColumn<User, Void> userActionsColumn;

    @FXML private TableView<Club> clubsTable;
    @FXML private TableColumn<Club, String> clubIdColumn, clubNomColumn, clubVilleColumn, clubStadeColumn, clubEntraineurColumn;
    @FXML private TableColumn<Club, Void> clubActionsColumn;

    @FXML private TableView<Joueur> joueursTable;
    @FXML private TableColumn<Joueur, String> joueurIdColumn, joueurNomColumn, joueurPrenomColumn, joueurClubColumn, joueurPosteColumn, joueurStatutColumn;
    @FXML private TableColumn<Joueur, Integer> joueurNumeroColumn, joueurAgeColumn, joueurValeurColumn;
    @FXML private TableColumn<Joueur, Void> joueurActionsColumn;
    @FXML private ComboBox<Club> clubFilter;

    @FXML private TableView<EquipeFantasy> equipesTable;
    @FXML private TableColumn<EquipeFantasy, String> equipeIdColumn, equipeNomColumn, equipeUtilisateurColumn, equipeSaisonColumn;
    @FXML private TableColumn<EquipeFantasy, Integer> equipeBudgetColumn, equipePointsColumn;
    @FXML private TableColumn<EquipeFantasy, Void> equipeActionsColumn;

    @FXML private TableView<Match> matchsTable;
    @FXML private TableColumn<Match, String> matchIdColumn, matchDomicileColumn, matchExterieurColumn, matchDateColumn;
    @FXML private TableColumn<Match, String> matchScoreColumn;
    @FXML private TableColumn<Match, Void> matchActionsColumn;

    private AdminService adminService;

    @FXML
    public void initialize() {
        adminService = new AdminService();
        
        // Vérifier que l'utilisateur est admin
        User currentUser = SceneManager.getCurrentUser();
        if (currentUser == null || !"ADMIN".equals(currentUser.getRole())) {
            showAlert("Accès refusé", "Vous n'avez pas les droits d'accès à cette page");
            try {
                SceneManager.showDashboardScene();
                return;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        
        setupTableColumns();
        loadAllData();
        updateStats();
    }

    private void setupTableColumns() {
        userIdColumn.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().getId()));
        userEmailColumn.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().getEmail()));
        userPseudoColumn.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().getPseudo()));
        userRoleColumn.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().getRole()));
        userPointsColumn.setCellValueFactory(cellData -> new javafx.beans.property.SimpleIntegerProperty(cellData.getValue().getPointsTotal()).asObject());
        userActifColumn.setCellValueFactory(cellData -> new javafx.beans.property.SimpleBooleanProperty(cellData.getValue().isActif()).asObject());
        addUserActionButtons();

        clubNomColumn.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().getNom()));
        clubVilleColumn.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().getVille()));
        clubStadeColumn.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().getStade()));
        clubEntraineurColumn.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().getEntraineur()));
        addClubActionButtons();

        joueurNomColumn.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().getNom()));
        joueurPrenomColumn.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().getPrenom()));
        joueurPosteColumn.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().getPoste()));
        joueurNumeroColumn.setCellValueFactory(cellData -> new javafx.beans.property.SimpleIntegerProperty(cellData.getValue().getNumero()).asObject());
        joueurAgeColumn.setCellValueFactory(cellData -> new javafx.beans.property.SimpleIntegerProperty(cellData.getValue().getAge()).asObject());
        joueurValeurColumn.setCellValueFactory(cellData -> new javafx.beans.property.SimpleIntegerProperty(cellData.getValue().getValeurMarchande()).asObject());
        joueurStatutColumn.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().getStatut()));
        addJoueurActionButtons();

        equipeNomColumn.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().getNom()));
        equipeBudgetColumn.setCellValueFactory(cellData -> new javafx.beans.property.SimpleIntegerProperty(cellData.getValue().getBudgetRestant()).asObject());
        equipePointsColumn.setCellValueFactory(cellData -> new javafx.beans.property.SimpleIntegerProperty(cellData.getValue().getPointsTotal()).asObject());
        equipeSaisonColumn.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().getSaison()));
        
        matchDomicileColumn.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(getClubName(cellData.getValue().getClubDomicileId())));
        matchExterieurColumn.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(getClubName(cellData.getValue().getClubExterieurId())));
        matchDateColumn.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().getDate().toString()));
        matchScoreColumn.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().getScoreDomicile() + " - " + cellData.getValue().getScoreExterieur()));
        addMatchActionButtons();
    }
    
    private void addMatchActionButtons() {
        matchActionsColumn.setCellFactory(param -> new TableCell<>() {
            private final Button resultBtn = new Button("Résultat");
            private final Button deleteBtn = new Button("Supprimer");
            private final HBox pane = new HBox(5, resultBtn, deleteBtn);

            {
                resultBtn.setOnAction(event -> {
                    Match match = getTableView().getItems().get(getIndex());
                    onEnterMatchResult(match);
                });
                deleteBtn.setOnAction(event -> {
                    Match match = getTableView().getItems().get(getIndex());
                    if (confirmDelete("Supprimer ce match ?")) {
                        try {
                            adminService.deleteMatch(match.getId());
                            onRefreshMatchs();
                        } catch (Exception e) {
                            showAlert("Erreur", e.getMessage());
                        }
                    }
                });
            }

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                setGraphic(empty ? null : pane);
            }
        });
    }

    private void addUserActionButtons() {
        userActionsColumn.setCellFactory(param -> new TableCell<>() {
            private final Button deleteBtn = new Button("Supprimer");
            private final Button toggleBtn = new Button("Activer/Désactiver");
            private final HBox pane = new HBox(5, toggleBtn, deleteBtn);

            {
                deleteBtn.setOnAction(event -> {
                    User user = getTableView().getItems().get(getIndex());
                    if (confirmDelete("Supprimer l'utilisateur " + user.getEmail() + " ?")) {
                        try {
                            adminService.deleteUser(user.getId());
                            onRefreshUsers();
                            updateStats();
                        } catch (Exception e) {
                            showAlert("Erreur", e.getMessage());
                        }
                    }
                });
                toggleBtn.setOnAction(event -> {
                    User user = getTableView().getItems().get(getIndex());
                    try {
                        if (user.isActif()) {
                            adminService.deactivateUser(user.getId());
                        } else {
                            adminService.activateUser(user.getId());
                        }
                        onRefreshUsers();
                    } catch (Exception e) {
                        showAlert("Erreur", e.getMessage());
                    }
                });
            }

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                setGraphic(empty ? null : pane);
            }
        });
    }

    private void addClubActionButtons() {
        clubActionsColumn.setCellFactory(param -> new TableCell<>() {
            private final Button deleteBtn = new Button("Supprimer");
            private final HBox pane = new HBox(5, deleteBtn);

            {
                deleteBtn.setOnAction(event -> {
                    Club club = getTableView().getItems().get(getIndex());
                    if (confirmDelete("Supprimer le club " + club.getNom() + " et tous ses joueurs ?")) {
                        try {
                            adminService.deleteClub(club.getId());
                            onRefreshClubs();
                            updateStats();
                        } catch (Exception e) {
                            showAlert("Erreur", e.getMessage());
                        }
                    }
                });
            }

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                setGraphic(empty ? null : pane);
            }
        });
    }

    private void addJoueurActionButtons() {
        joueurActionsColumn.setCellFactory(param -> new TableCell<>() {
            private final Button deleteBtn = new Button("Supprimer");
            private final Button toggleBtn = new Button("Actif/Blessé");
            private final HBox pane = new HBox(5, toggleBtn, deleteBtn);

            {
                deleteBtn.setOnAction(event -> {
                    Joueur joueur = getTableView().getItems().get(getIndex());
                    if (confirmDelete("Supprimer le joueur " + joueur.getPrenom() + " " + joueur.getNom() + " ?")) {
                        try {
                            adminService.deleteJoueur(joueur.getId());
                            onRefreshJoueurs();
                            updateStats();
                        } catch (Exception e) {
                            showAlert("Erreur", e.getMessage());
                        }
                    }
                });
                toggleBtn.setOnAction(event -> {
                    Joueur joueur = getTableView().getItems().get(getIndex());
                    try {
                        String newStatut = "ACTIF".equals(joueur.getStatut()) ? "BLESSE" : "ACTIF";
                        adminService.updateJoueur(joueur.getId(), newStatut);
                        onRefreshJoueurs();
                    } catch (Exception e) {
                        showAlert("Erreur", e.getMessage());
                    }
                });
            }

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                setGraphic(empty ? null : pane);
            }
        });
    }

    private boolean confirmDelete(String message) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Confirmation");
        alert.setHeaderText(null);
        alert.setContentText(message);
        return alert.showAndWait().orElse(ButtonType.CANCEL) == ButtonType.OK;
    }

    private void loadAllData() {
        onRefreshUsers();
        onRefreshClubs();
        onRefreshJoueurs();
        onRefreshEquipes();
        onRefreshMatchs();
    }

    @FXML
    private void onRefreshUsers() {
        List<User> users = adminService.getAllUsers();
        usersTable.setItems(FXCollections.observableArrayList(users));
    }

    @FXML
    private void onRefreshClubs() {
        List<Club> clubs = adminService.getAllClubs();
        clubsTable.setItems(FXCollections.observableArrayList(clubs));
        clubFilter.setItems(FXCollections.observableArrayList(clubs));
    }

    @FXML
    private void onRefreshJoueurs() {
        List<Joueur> joueurs = adminService.getAllJoueurs();
        joueursTable.setItems(FXCollections.observableArrayList(joueurs));
    }

    @FXML
    private void onRefreshEquipes() {
        List<EquipeFantasy> equipes = adminService.getAllEquipes();
        equipesTable.setItems(FXCollections.observableArrayList(equipes));
    }

    @FXML
    private void onRefreshMatchs() {
        List<Match> matchs = adminService.getAllMatchs();
        matchsTable.setItems(FXCollections.observableArrayList(matchs));
    }

    @FXML
    private void onAddMatch() {
        Dialog<Match> dialog = new Dialog<>();
        dialog.setTitle("Créer un match");
        dialog.setHeaderText("Planifier un nouveau match");

        ButtonType createButtonType = new ButtonType("Créer", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(createButtonType, ButtonType.CANCEL);

        ComboBox<Club> domicileCombo = new ComboBox<>(FXCollections.observableArrayList(adminService.getAllClubs()));
        domicileCombo.setPromptText("Club domicile");
        ComboBox<Club> exterieurCombo = new ComboBox<>(FXCollections.observableArrayList(adminService.getAllClubs()));
        exterieurCombo.setPromptText("Club extérieur");
        
        DatePicker datePicker = new DatePicker();
        datePicker.setValue(java.time.LocalDate.now());
        
        Spinner<Integer> heureSpinner = new Spinner<>(0, 23, 20);
        Spinner<Integer> minuteSpinner = new Spinner<>(0, 59, 0);
        
        TextField journeeField = new TextField();
        journeeField.setPromptText("Numéro de journée");
        journeeField.setText("1");
        
        TextField saisonField = new TextField();
        saisonField.setPromptText("Saison");
        saisonField.setText("2024-2025");

        javafx.scene.layout.VBox vbox = new javafx.scene.layout.VBox(10);
        vbox.getChildren().addAll(
            new Label("Club Domicile:"), domicileCombo,
            new Label("Club Extérieur:"), exterieurCombo,
            new Label("Date:"), datePicker,
            new Label("Heure:"), new HBox(5, heureSpinner, new Label(":"), minuteSpinner),
            new Label("Journée:"), journeeField,
            new Label("Saison:"), saisonField
        );
        dialog.getDialogPane().setContent(vbox);

        dialog.setResultConverter(dialogButton -> {
            if (dialogButton == createButtonType) {
                try {
                    Club domicile = domicileCombo.getValue();
                    Club exterieur = exterieurCombo.getValue();
                    if (domicile == null || exterieur == null) {
                        showAlert("Erreur", "Veuillez sélectionner les deux clubs");
                        return null;
                    }
                    if (domicile.getId().equals(exterieur.getId())) {
                        showAlert("Erreur", "Un club ne peut pas jouer contre lui-même");
                        return null;
                    }
                    
                    LocalDateTime dateTime = LocalDateTime.of(
                        datePicker.getValue(),
                        java.time.LocalTime.of(heureSpinner.getValue(), minuteSpinner.getValue())
                    );
                    
                    Match match = adminService.createMatch(
                        domicile.getId(),
                        exterieur.getId(),
                        dateTime,
                        Integer.parseInt(journeeField.getText()),
                        saisonField.getText()
                    );
                    return match;
                } catch (Exception e) {
                    showAlert("Erreur", "Erreur lors de la création: " + e.getMessage());
                }
            }
            return null;
        });

        dialog.showAndWait().ifPresent(match -> {
            showAlert("Succès", "Match créé avec succès");
            onRefreshMatchs();
        });
    }
    
    private void onEnterMatchResult(Match match) {
        Dialog<Boolean> dialog = new Dialog<>();
        dialog.setTitle("Saisir le résultat");
        dialog.setHeaderText("Match: " + getClubName(match.getClubDomicileId()) + " vs " + getClubName(match.getClubExterieurId()));

        ButtonType saveButtonType = new ButtonType("Enregistrer", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(saveButtonType, ButtonType.CANCEL);

        Spinner<Integer> scoreDomicileSpinner = new Spinner<>(0, 20, match.getScoreDomicile());
        Spinner<Integer> scoreExterieurSpinner = new Spinner<>(0, 20, match.getScoreExterieur());
        
        // Table pour les stats des joueurs
        TableView<JoueurStats> statsTable = new TableView<>();
        TableColumn<JoueurStats, String> joueurCol = new TableColumn<>("Joueur");
        joueurCol.setCellValueFactory(cellData -> new javafx.beans.property.SimpleStringProperty(cellData.getValue().joueurNom));
        TableColumn<JoueurStats, Integer> butsCol = new TableColumn<>("Buts");
        butsCol.setCellValueFactory(cellData -> new javafx.beans.property.SimpleIntegerProperty(cellData.getValue().buts).asObject());
        TableColumn<JoueurStats, Integer> passesCol = new TableColumn<>("Passes");
        passesCol.setCellValueFactory(cellData -> new javafx.beans.property.SimpleIntegerProperty(cellData.getValue().passes).asObject());
        TableColumn<JoueurStats, Integer> jaunesCol = new TableColumn<>("CJ");
        jaunesCol.setCellValueFactory(cellData -> new javafx.beans.property.SimpleIntegerProperty(cellData.getValue().cartonsJaunes).asObject());
        TableColumn<JoueurStats, Integer> rougesCol = new TableColumn<>("CR");
        rougesCol.setCellValueFactory(cellData -> new javafx.beans.property.SimpleIntegerProperty(cellData.getValue().cartonsRouges).asObject());
        
        statsTable.getColumns().addAll(joueurCol, butsCol, passesCol, jaunesCol, rougesCol);
        
        // ComboBox pour sélectionner les joueurs
        List<Joueur> joueursMatch = new ArrayList<>();
        joueursMatch.addAll(adminService.getJoueursByClub(match.getClubDomicileId()));
        joueursMatch.addAll(adminService.getJoueursByClub(match.getClubExterieurId()));
        
        ComboBox<Joueur> joueurCombo = new ComboBox<>(FXCollections.observableArrayList(joueursMatch));
        Spinner<Integer> butsSpinner = new Spinner<>(0, 10, 0);
        Spinner<Integer> passesSpinner = new Spinner<>(0, 10, 0);
        Spinner<Integer> jaunesSpinner = new Spinner<>(0, 2, 0);
        Spinner<Integer> rougesSpinner = new Spinner<>(0, 1, 0);
        Spinner<Integer> minutesSpinner = new Spinner<>(0, 120, 90);
        CheckBox penaltyRateCheck = new CheckBox("Penalty raté");
        
        Button addStatsBtn = new Button("Ajouter");
        ObservableList<JoueurStats> statsList = FXCollections.observableArrayList();
        statsTable.setItems(statsList);
        
        addStatsBtn.setOnAction(e -> {
            Joueur selectedJoueur = joueurCombo.getValue();
            if (selectedJoueur != null) {
                JoueurStats stats = new JoueurStats();
                stats.joueurId = selectedJoueur.getId();
                stats.joueurNom = selectedJoueur.getPrenom() + " " + selectedJoueur.getNom();
                stats.buts = butsSpinner.getValue();
                stats.passes = passesSpinner.getValue();
                stats.cartonsJaunes = jaunesSpinner.getValue();
                stats.cartonsRouges = rougesSpinner.getValue();
                stats.minutesJouees = minutesSpinner.getValue();
                stats.penaltyRate = penaltyRateCheck.isSelected();
                statsList.add(stats);
                
                // Reset
                joueurCombo.setValue(null);
                butsSpinner.getValueFactory().setValue(0);
                passesSpinner.getValueFactory().setValue(0);
                jaunesSpinner.getValueFactory().setValue(0);
                rougesSpinner.getValueFactory().setValue(0);
                minutesSpinner.getValueFactory().setValue(90);
                penaltyRateCheck.setSelected(false);
            }
        });

        javafx.scene.layout.VBox vbox = new javafx.scene.layout.VBox(10);
        vbox.getChildren().addAll(
            new Label("Score Domicile:"), scoreDomicileSpinner,
            new Label("Score Extérieur:"), scoreExterieurSpinner,
            new Separator(),
            new Label("Statistiques des joueurs:"),
            new Label("Joueur:"), joueurCombo,
            new HBox(5, new Label("Buts:"), butsSpinner, new Label("Passes:"), passesSpinner),
            new HBox(5, new Label("CJ:"), jaunesSpinner, new Label("CR:"), rougesSpinner),
            new HBox(5, new Label("Minutes:"), minutesSpinner, penaltyRateCheck),
            addStatsBtn,
            statsTable
        );
        dialog.getDialogPane().setContent(vbox);

        dialog.setResultConverter(dialogButton -> {
            if (dialogButton == saveButtonType) {
                try {
                    List<Match.Resultat> resultats = new ArrayList<>();
                    for (JoueurStats stats : statsList) {
                        resultats.add(new Match.Resultat(
                            stats.joueurId,
                            stats.buts,
                            stats.passes,
                            stats.cartonsJaunes,
                            stats.cartonsRouges,
                            stats.minutesJouees,
                            stats.penaltyRate
                        ));
                    }
                    
                    adminService.addResultats(
                        match.getId(),
                        scoreDomicileSpinner.getValue(),
                        scoreExterieurSpinner.getValue(),
                        resultats
                    );
                    
                    // Calculer les points pour toutes les équipes
                    PointsCalculationService pointsService = new PointsCalculationService();
                    pointsService.calculatePointsForMatch(match.getId());
                    
                    return true;
                } catch (Exception e) {
                    showAlert("Erreur", "Erreur lors de l'enregistrement: " + e.getMessage());
                }
            }
            return false;
        });

        dialog.showAndWait().ifPresent(success -> {
            if (success) {
                showAlert("Succès", "Résultat enregistré et points calculés");
                onRefreshMatchs();
            }
        });
    }
    
    private String getClubName(String clubId) {
        Club club = adminService.getAllClubs().stream()
            .filter(c -> c.getId().equals(clubId))
            .findFirst()
            .orElse(null);
        return club != null ? club.getNom() : "Inconnu";
    }
    
    // Classe interne pour les stats des joueurs dans le dialog
    private static class JoueurStats {
        String joueurId;
        String joueurNom;
        int buts;
        int passes;
        int cartonsJaunes;
        int cartonsRouges;
        int minutesJouees;
        boolean penaltyRate;
    }

    @FXML
    private void onAddUser() {
        Dialog<User> dialog = new Dialog<>();
        dialog.setTitle("Ajouter un utilisateur");
        dialog.setHeaderText("Créer un nouveau compte utilisateur");

        ButtonType createButtonType = new ButtonType("Créer", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(createButtonType, ButtonType.CANCEL);

        TextField emailField = new TextField();
        emailField.setPromptText("Email");
        TextField pseudoField = new TextField();
        pseudoField.setPromptText("Pseudo");
        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Mot de passe");
        ComboBox<String> roleCombo = new ComboBox<>(FXCollections.observableArrayList("USER", "ADMIN"));
        roleCombo.setValue("USER");

        javafx.scene.layout.VBox vbox = new javafx.scene.layout.VBox(10);
        vbox.getChildren().addAll(
            new Label("Email:"), emailField,
            new Label("Pseudo:"), pseudoField,
            new Label("Mot de passe:"), passwordField,
            new Label("Rôle:"), roleCombo
        );
        dialog.getDialogPane().setContent(vbox);

        dialog.setResultConverter(dialogButton -> {
            if (dialogButton == createButtonType) {
                try {
                    String hashedPassword = org.mindrot.jbcrypt.BCrypt.hashpw(passwordField.getText(), org.mindrot.jbcrypt.BCrypt.gensalt());
                    User user = new User(emailField.getText(), pseudoField.getText(), hashedPassword);
                    user.setRole(roleCombo.getValue());
                    adminService.createUser(user);
                    return user;
                } catch (Exception e) {
                    showAlert("Erreur", "Erreur lors de la création: " + e.getMessage());
                }
            }
            return null;
        });

        dialog.showAndWait().ifPresent(user -> {
            showAlert("Succès", "Utilisateur créé avec succès");
            onRefreshUsers();
            updateStats();
        });
    }

    @FXML
    private void onAddClub() {
        Dialog<Club> dialog = new Dialog<>();
        dialog.setTitle("Ajouter un club");
        dialog.setHeaderText("Créer un nouveau club");

        ButtonType createButtonType = new ButtonType("Créer", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(createButtonType, ButtonType.CANCEL);

        TextField nomField = new TextField();
        nomField.setPromptText("Nom du club");
        TextField villeField = new TextField();
        villeField.setPromptText("Ville");
        TextField stadeField = new TextField();
        stadeField.setPromptText("Stade");
        TextField entraineurField = new TextField();
        entraineurField.setPromptText("Entraîneur");

        javafx.scene.layout.VBox vbox = new javafx.scene.layout.VBox(10);
        vbox.getChildren().addAll(
            new Label("Nom:"), nomField,
            new Label("Ville:"), villeField,
            new Label("Stade:"), stadeField,
            new Label("Entraîneur:"), entraineurField
        );
        dialog.getDialogPane().setContent(vbox);

        dialog.setResultConverter(dialogButton -> {
            if (dialogButton == createButtonType) {
                try {
                    Club club = new Club(nomField.getText(), villeField.getText(), stadeField.getText(), entraineurField.getText());
                    adminService.createClub(club);
                    return club;
                } catch (Exception e) {
                    showAlert("Erreur", "Erreur lors de la création: " + e.getMessage());
                }
            }
            return null;
        });

        dialog.showAndWait().ifPresent(club -> {
            showAlert("Succès", "Club créé avec succès");
            onRefreshClubs();
            updateStats();
        });
    }

    @FXML
    private void onAddJoueur() {
        Dialog<Joueur> dialog = new Dialog<>();
        dialog.setTitle("Ajouter un joueur");
        dialog.setHeaderText("Créer un nouveau joueur");

        ButtonType createButtonType = new ButtonType("Créer", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(createButtonType, ButtonType.CANCEL);

        TextField nomField = new TextField();
        nomField.setPromptText("Nom");
        TextField prenomField = new TextField();
        prenomField.setPromptText("Prénom");
        ComboBox<Club> clubCombo = new ComboBox<>(FXCollections.observableArrayList(adminService.getAllClubs()));
        clubCombo.setPromptText("Sélectionner un club");
        ComboBox<String> posteCombo = new ComboBox<>(FXCollections.observableArrayList("GK", "DEF", "MID", "ATT"));
        posteCombo.setPromptText("Poste");
        TextField numeroField = new TextField();
        numeroField.setPromptText("Numéro");
        TextField ageField = new TextField();
        ageField.setPromptText("Âge");
        TextField nationaliteField = new TextField();
        nationaliteField.setPromptText("Nationalité");
        nationaliteField.setText("Maroc");
        TextField valeurField = new TextField();
        valeurField.setPromptText("Valeur marchande");

        javafx.scene.layout.VBox vbox = new javafx.scene.layout.VBox(10);
        vbox.getChildren().addAll(
            new Label("Nom:"), nomField,
            new Label("Prénom:"), prenomField,
            new Label("Club:"), clubCombo,
            new Label("Poste:"), posteCombo,
            new Label("Numéro:"), numeroField,
            new Label("Âge:"), ageField,
            new Label("Nationalité:"), nationaliteField,
            new Label("Valeur:"), valeurField
        );
        dialog.getDialogPane().setContent(vbox);

        dialog.setResultConverter(dialogButton -> {
            if (dialogButton == createButtonType) {
                try {
                    Club selectedClub = clubCombo.getValue();
                    if (selectedClub == null) {
                        showAlert("Erreur", "Veuillez sélectionner un club");
                        return null;
                    }
                    Joueur joueur = new Joueur(
                        nomField.getText(),
                        prenomField.getText(),
                        selectedClub.getId(),
                        posteCombo.getValue(),
                        Integer.parseInt(numeroField.getText()),
                        Integer.parseInt(ageField.getText()),
                        nationaliteField.getText(),
                        Integer.parseInt(valeurField.getText())
                    );
                    adminService.createJoueur(joueur);
                    return joueur;
                } catch (Exception e) {
                    showAlert("Erreur", "Erreur lors de la création: " + e.getMessage());
                }
            }
            return null;
        });

        dialog.showAndWait().ifPresent(joueur -> {
            showAlert("Succès", "Joueur créé avec succès");
            onRefreshJoueurs();
            updateStats();
        });
    }

    private void updateStats() {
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
