# 🎨 Exemples d'Intégration des Images

## 📋 Vue d'Ensemble

Ce document montre comment intégrer les images dans différentes parties de l'application.

## 1. 🏆 Dashboard - Afficher les Logos des Clubs

### Dans DashboardImprovedController.java

```java
import com.example.fantasy.util.ImageManager;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

// Dans la méthode qui crée les cartes de clubs
private VBox createClubCard(Club club) {
    VBox card = new VBox(10);
    card.getStyleClass().add("club-card");
    
    // Charger le logo du club
    Image logo = ImageManager.getClubLogo(club.getNom());
    ImageView logoView = new ImageView(logo);
    logoView.setFitWidth(60);
    logoView.setFitHeight(60);
    logoView.setPreserveRatio(true);
    
    // Nom du club
    Label nomLabel = new Label(club.getNom());
    nomLabel.getStyleClass().add("club-name");
    
    // Ville
    Label villeLabel = new Label(club.getVille());
    villeLabel.getStyleClass().add("club-city");
    
    card.getChildren().addAll(logoView, nomLabel, villeLabel);
    return card;
}
```

## 2. ⚽ Sélection de Joueurs - Photos dans les Cartes

### Dans CreateEquipeTacticalController.java

```java
// Modifier la méthode createPlayerCardForOverlay
private HBox createPlayerCardForOverlay(Joueur joueur) {
    HBox card = new HBox(15);
    card.setAlignment(Pos.CENTER_LEFT);
    card.setStyle("-fx-background-color: white; -fx-border-color: #e2e8f0; " +
                 "-fx-border-width: 1; -fx-border-radius: 8; " +
                 "-fx-background-radius: 8; -fx-padding: 12; -fx-cursor: hand;");
    
    // Photo du joueur (au lieu de l'avatar texte)
    Image photo = ImageManager.getPlayerPhotoByName(joueur.getPrenom(), joueur.getNom());
    ImageView photoView = new ImageView(photo);
    photoView.setFitWidth(50);
    photoView.setFitHeight(50);
    photoView.setPreserveRatio(true);
    
    // Arrondir les coins de l'image
    Rectangle clip = new Rectangle(50, 50);
    clip.setArcWidth(25);
    clip.setArcHeight(25);
    photoView.setClip(clip);
    
    // Logo du club (petit)
    Club club = adminService.getAllClubs().stream()
        .filter(c -> c.getId().equals(joueur.getClubId()))
        .findFirst()
        .orElse(null);
    
    Image clubLogo = ImageManager.getClubLogo(club != null ? club.getNom() : "");
    ImageView clubLogoView = new ImageView(clubLogo);
    clubLogoView.setFitWidth(20);
    clubLogoView.setFitHeight(20);
    clubLogoView.setPreserveRatio(true);
    
    // Infos du joueur
    VBox info = new VBox(5);
    info.setAlignment(Pos.CENTER_LEFT);
    HBox.setHgrow(info, Priority.ALWAYS);
    
    Label name = new Label(joueur.getPrenom() + " " + joueur.getNom());
    name.setStyle("-fx-font-size: 14px; -fx-font-weight: bold;");
    
    HBox details = new HBox(10);
    details.setAlignment(Pos.CENTER_LEFT);
    
    Label poste = new Label(joueur.getPoste());
    poste.setStyle("-fx-background-color: #3b82f6; -fx-text-fill: white; " +
                  "-fx-padding: 2 8; -fx-background-radius: 4; " +
                  "-fx-font-size: 11px; -fx-font-weight: bold;");
    
    Label numero = new Label("#" + joueur.getNumero());
    numero.setStyle("-fx-font-size: 12px; -fx-text-fill: #64748b;");
    
    // Ajouter le logo du club
    details.getChildren().addAll(poste, numero, clubLogoView);
    
    Label valeur = new Label("💰 " + formatBudget(joueur.getValeurMarchande()) + " MAD");
    valeur.setStyle("-fx-font-size: 12px; -fx-font-weight: bold; -fx-text-fill: #10b981;");
    
    info.getChildren().addAll(name, details, valeur);
    
    // Bouton sélectionner
    Button selectBtn = new Button("Sélectionner");
    selectBtn.setStyle("-fx-background-color: #10b981; -fx-text-fill: white; " +
                      "-fx-font-weight: bold; -fx-padding: 8 16; " +
                      "-fx-background-radius: 6;");
    selectBtn.setOnAction(e -> {
        assignPlayerToPosition(joueur, currentPositionId);
        onCloseSelection();
    });
    
    card.getChildren().addAll(photoView, info, selectBtn);
    return card;
}
```

## 3. 👥 Vue de l'Équipe - Afficher les Photos

### Dans EquipeViewController.java

```java
import javafx.scene.shape.Circle;

// Créer une carte de joueur avec photo
private VBox createPlayerCard(Joueur joueur, boolean isStarter) {
    VBox card = new VBox(8);
    card.setAlignment(Pos.CENTER);
    card.getStyleClass().add("player-card");
    
    // Photo du joueur avec forme circulaire
    Image photo = ImageManager.getPlayerPhotoByName(joueur.getPrenom(), joueur.getNom());
    ImageView photoView = new ImageView(photo);
    photoView.setFitWidth(80);
    photoView.setFitHeight(80);
    photoView.setPreserveRatio(true);
    
    // Clip circulaire
    Circle clip = new Circle(40, 40, 40);
    photoView.setClip(clip);
    
    // Badge pour le poste
    Label posteLabel = new Label(joueur.getPoste());
    posteLabel.setStyle("-fx-background-color: #3b82f6; -fx-text-fill: white; " +
                       "-fx-padding: 3 10; -fx-background-radius: 10; " +
                       "-fx-font-size: 10px; -fx-font-weight: bold;");
    
    // Nom du joueur
    Label nomLabel = new Label(joueur.getPrenom() + " " + joueur.getNom());
    nomLabel.setStyle("-fx-font-size: 12px; -fx-font-weight: bold;");
    
    // Logo du club (petit)
    Club club = getClubById(joueur.getClubId());
    Image clubLogo = ImageManager.getClubLogo(club != null ? club.getNom() : "");
    ImageView clubLogoView = new ImageView(clubLogo);
    clubLogoView.setFitWidth(20);
    clubLogoView.setFitHeight(20);
    
    // Badge titulaire/remplaçant
    if (isStarter) {
        Label starterBadge = new Label("⭐ TITULAIRE");
        starterBadge.setStyle("-fx-background-color: #10b981; -fx-text-fill: white; " +
                             "-fx-padding: 2 8; -fx-background-radius: 8; " +
                             "-fx-font-size: 9px; -fx-font-weight: bold;");
        card.getChildren().add(starterBadge);
    }
    
    card.getChildren().addAll(photoView, posteLabel, nomLabel, clubLogoView);
    return card;
}
```

## 4. 🏅 Classement - Logos dans le Tableau

### Dans ClassementImprovedController.java

```java
// Créer une ligne de classement avec logo
private HBox createRankingRow(int position, EquipeFantasy equipe, User user, int points) {
    HBox row = new HBox(20);
    row.setAlignment(Pos.CENTER_LEFT);
    row.getStyleClass().add("ranking-card");
    row.setPadding(new Insets(15));
    
    // Position
    Label posLabel = new Label(String.valueOf(position));
    posLabel.getStyleClass().add("ranking-position");
    if (position <= 3) {
        posLabel.getStyleClass().add("ranking-position-" + position);
    }
    
    // Avatar de l'équipe (logo du premier club des joueurs)
    String firstClubId = equipe.getJoueurIds().isEmpty() ? null : 
        getJoueurById(equipe.getJoueurIds().get(0)).getClubId();
    Club firstClub = firstClubId != null ? getClubById(firstClubId) : null;
    
    Image logo = ImageManager.getClubLogo(firstClub != null ? firstClub.getNom() : "");
    ImageView logoView = new ImageView(logo);
    logoView.setFitWidth(50);
    logoView.setFitHeight(50);
    logoView.setPreserveRatio(true);
    
    // Infos de l'équipe
    VBox info = new VBox(5);
    HBox.setHgrow(info, Priority.ALWAYS);
    
    Label teamName = new Label(equipe.getNom());
    teamName.getStyleClass().add("ranking-team-name");
    
    Label userName = new Label("👤 " + user.getUsername());
    userName.getStyleClass().add("ranking-user-name");
    
    info.getChildren().addAll(teamName, userName);
    
    // Points
    Label pointsLabel = new Label(points + " pts");
    pointsLabel.getStyleClass().add("ranking-points");
    
    row.getChildren().addAll(posLabel, logoView, info, pointsLabel);
    return row;
}
```

## 5. 🎨 Styles CSS pour les Images

### Ajouter dans main.css

```css
/* Images arrondies */
.rounded-image {
    -fx-background-radius: 50%;
    -fx-border-radius: 50%;
    -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.2), 5, 0, 0, 2);
}

/* Cartes avec images */
.player-card-with-image {
    -fx-background-color: white;
    -fx-background-radius: 12;
    -fx-padding: 15;
    -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 10, 0, 0, 3);
}

.player-card-with-image:hover {
    -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.2), 15, 0, 0, 5);
    -fx-translate-y: -3;
}

/* Logo de club dans les cartes */
.club-logo-small {
    -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.15), 3, 0, 0, 1);
}

/* Photo de joueur */
.player-photo {
    -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.3), 8, 0, 0, 3);
}

/* Badge avec logo */
.badge-with-logo {
    -fx-background-color: white;
    -fx-padding: 5;
    -fx-background-radius: 8;
    -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 5, 0, 0, 2);
}
```

## 6. 🔄 Chargement Asynchrone (Avancé)

### Pour éviter de bloquer l'interface

```java
import javafx.concurrent.Task;

// Charger une image en arrière-plan
private void loadPlayerPhotoAsync(Joueur joueur, ImageView imageView) {
    Task<Image> loadTask = new Task<>() {
        @Override
        protected Image call() {
            return ImageManager.getPlayerPhotoByName(
                joueur.getPrenom(), 
                joueur.getNom()
            );
        }
    };
    
    loadTask.setOnSucceeded(e -> {
        imageView.setImage(loadTask.getValue());
    });
    
    loadTask.setOnFailed(e -> {
        // Afficher l'image par défaut en cas d'erreur
        imageView.setImage(ImageManager.getPlayerPhotoByName("", ""));
    });
    
    new Thread(loadTask).start();
}
```

## 7. 📱 Images Responsives

### Adapter la taille selon le contexte

```java
// Petite taille (liste)
private ImageView createSmallPlayerPhoto(Joueur joueur) {
    Image photo = ImageManager.getPlayerPhotoByName(
        joueur.getPrenom(), 
        joueur.getNom()
    );
    ImageView view = new ImageView(photo);
    view.setFitWidth(40);
    view.setFitHeight(40);
    view.setPreserveRatio(true);
    return view;
}

// Taille moyenne (carte)
private ImageView createMediumPlayerPhoto(Joueur joueur) {
    Image photo = ImageManager.getPlayerPhotoByName(
        joueur.getPrenom(), 
        joueur.getNom()
    );
    ImageView view = new ImageView(photo);
    view.setFitWidth(80);
    view.setFitHeight(80);
    view.setPreserveRatio(true);
    return view;
}

// Grande taille (détail)
private ImageView createLargePlayerPhoto(Joueur joueur) {
    Image photo = ImageManager.getPlayerPhotoByName(
        joueur.getPrenom(), 
        joueur.getNom()
    );
    ImageView view = new ImageView(photo);
    view.setFitWidth(150);
    view.setFitHeight(150);
    view.setPreserveRatio(true);
    return view;
}
```

## 8. ✨ Effets Visuels

### Ajouter des effets sur les images

```java
import javafx.scene.effect.DropShadow;
import javafx.scene.effect.ColorAdjust;
import javafx.scene.paint.Color;

// Ombre portée
DropShadow shadow = new DropShadow();
shadow.setColor(Color.rgb(0, 0, 0, 0.3));
shadow.setRadius(10);
shadow.setOffsetY(3);
imageView.setEffect(shadow);

// Effet hover (survol)
imageView.setOnMouseEntered(e -> {
    ColorAdjust brighten = new ColorAdjust();
    brighten.setBrightness(0.2);
    imageView.setEffect(brighten);
});

imageView.setOnMouseExited(e -> {
    imageView.setEffect(shadow);
});
```

## 9. 🎯 Placeholder pendant le Chargement

### Afficher un indicateur de chargement

```java
import javafx.scene.control.ProgressIndicator;

private StackPane createImageWithLoader(Joueur joueur) {
    StackPane container = new StackPane();
    
    // Indicateur de chargement
    ProgressIndicator loader = new ProgressIndicator();
    loader.setMaxSize(40, 40);
    
    // ImageView
    ImageView imageView = new ImageView();
    imageView.setFitWidth(80);
    imageView.setFitHeight(80);
    
    container.getChildren().addAll(loader, imageView);
    
    // Charger l'image en arrière-plan
    Task<Image> loadTask = new Task<>() {
        @Override
        protected Image call() {
            return ImageManager.getPlayerPhotoByName(
                joueur.getPrenom(), 
                joueur.getNom()
            );
        }
    };
    
    loadTask.setOnSucceeded(e -> {
        imageView.setImage(loadTask.getValue());
        loader.setVisible(false);
    });
    
    new Thread(loadTask).start();
    
    return container;
}
```

## 10. 📊 Cache des Images (Optimisation)

### Éviter de recharger les mêmes images

```java
import java.util.HashMap;
import java.util.Map;

public class ImageCache {
    private static final Map<String, Image> cache = new HashMap<>();
    
    public static Image getCachedImage(String key, Supplier<Image> loader) {
        if (!cache.containsKey(key)) {
            cache.put(key, loader.get());
        }
        return cache.get(key);
    }
    
    public static void clearCache() {
        cache.clear();
    }
}

// Utilisation
Image photo = ImageCache.getCachedImage(
    "player_" + joueur.getId(),
    () -> ImageManager.getPlayerPhoto(joueur.getId())
);
```

---

## ✅ Checklist d'Intégration

- [ ] Importer `ImageManager` dans les contrôleurs
- [ ] Remplacer les avatars texte par des images
- [ ] Ajouter les logos des clubs dans les cartes
- [ ] Tester avec et sans images
- [ ] Vérifier les performances
- [ ] Ajouter des effets visuels
- [ ] Optimiser le chargement

**Bon développement !** 🚀
