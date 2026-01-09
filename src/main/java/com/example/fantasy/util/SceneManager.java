package com.example.fantasy.util;

import com.example.fantasy.model.User;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class SceneManager {
    private static Stage primaryStage;
    private static User currentUser;

    public static void setPrimaryStage(Stage stage) {
        primaryStage = stage;
    }

    public static void setCurrentUser(User user) {
        currentUser = user;
    }

    public static User getCurrentUser() {
        return currentUser;
    }

    public static void showLoginScene() throws IOException {
        FXMLLoader loader = new FXMLLoader(SceneManager.class.getResource("/com/example/fantasy/login-view.fxml"));
        Scene scene = new Scene(loader.load(), 500, 400);
        primaryStage.setScene(scene);
        primaryStage.setTitle("Fantasy Football - Connexion");
    }

    public static void showDashboardScene() throws IOException {
        FXMLLoader loader = new FXMLLoader(SceneManager.class.getResource("/com/example/fantasy/dashboard-view.fxml"));
        Scene scene = new Scene(loader.load(), 1200, 800);
        primaryStage.setScene(scene);
        primaryStage.setTitle("Fantasy Football - Tableau de Bord");
    }

    public static void showCreateEquipeScene() throws IOException {
        FXMLLoader loader = new FXMLLoader(SceneManager.class.getResource("/com/example/fantasy/create-equipe-view.fxml"));
        Scene scene = new Scene(loader.load(), 1000, 700);
        primaryStage.setScene(scene);
        primaryStage.setTitle("Fantasy Football - Créer Équipe");
    }

    public static void showClassementScene() throws IOException {
        FXMLLoader loader = new FXMLLoader(SceneManager.class.getResource("/com/example/fantasy/classement-view.fxml"));
        Scene scene = new Scene(loader.load(), 800, 600);
        primaryStage.setScene(scene);
        primaryStage.setTitle("Fantasy Football - Classement");
    }

    public static void showAdminScene() throws IOException {
        FXMLLoader loader = new FXMLLoader(SceneManager.class.getResource("/com/example/fantasy/admin-complete-view.fxml"));
        Scene scene = new Scene(loader.load(), 1400, 900);
        primaryStage.setScene(scene);
        primaryStage.setTitle("Fantasy Football - Administration");
    }
    
    public static void showEquipeViewScene() throws IOException {
        FXMLLoader loader = new FXMLLoader(SceneManager.class.getResource("/com/example/fantasy/equipe-view.fxml"));
        Scene scene = new Scene(loader.load(), 1200, 800);
        scene.getStylesheets().add(SceneManager.class.getResource("/com/example/fantasy/styles/main.css").toExternalForm());
        primaryStage.setScene(scene);
        primaryStage.setTitle("Fantasy Football - Mon Équipe");
    }
    
    public static void showDashboardImprovedScene() throws IOException {
        FXMLLoader loader = new FXMLLoader(SceneManager.class.getResource("/com/example/fantasy/dashboard-improved-view.fxml"));
        Scene scene = new Scene(loader.load(), 1400, 900);
        scene.getStylesheets().add(SceneManager.class.getResource("/com/example/fantasy/styles/main.css").toExternalForm());
        primaryStage.setScene(scene);
        primaryStage.setTitle("Fantasy Football - Dashboard");
    }
    
    public static void showClassementImprovedScene() throws IOException {
        FXMLLoader loader = new FXMLLoader(SceneManager.class.getResource("/com/example/fantasy/classement-improved-view.fxml"));
        Scene scene = new Scene(loader.load(), 1200, 900);
        scene.getStylesheets().add(SceneManager.class.getResource("/com/example/fantasy/styles/main.css").toExternalForm());
        primaryStage.setScene(scene);
        primaryStage.setTitle("Fantasy Football - Classement");
    }
    
    public static void showCreateEquipeImprovedScene() throws IOException {
        FXMLLoader loader = new FXMLLoader(SceneManager.class.getResource("/com/example/fantasy/create-equipe-improved-view.fxml"));
        Scene scene = new Scene(loader.load(), 1400, 900);
        scene.getStylesheets().add(SceneManager.class.getResource("/com/example/fantasy/styles/main.css").toExternalForm());
        primaryStage.setScene(scene);
        primaryStage.setTitle("Fantasy Football - Créer Équipe");
    }
    
    public static void showCreateEquipeTacticalScene() throws IOException {
        FXMLLoader loader = new FXMLLoader(SceneManager.class.getResource("/com/example/fantasy/create-equipe-tactical-view.fxml"));
        Scene scene = new Scene(loader.load(), 1400, 900);
        scene.getStylesheets().add(SceneManager.class.getResource("/com/example/fantasy/styles/main.css").toExternalForm());
        primaryStage.setScene(scene);
        primaryStage.setTitle("Fantasy Football - Créer Équipe (Tactique)");
    }
}
