# Guide d'Ajout des Images - Joueurs et Clubs

## 📁 Structure des Dossiers

Les images doivent être placées dans les dossiers suivants :

```
src/main/resources/images/
├── clubs/          # Logos des clubs
├── joueurs/        # Photos des joueurs
└── default/        # Images par défaut
```

## 🏆 Images des Clubs

### Emplacement
`src/main/resources/images/clubs/`

### Format de Nommage
Le nom du fichier doit correspondre au nom du club, normalisé :
- Tout en minuscules
- Espaces remplacés par des underscores `_`
- Accents supprimés
- Extension : `.png`

### Exemples
| Nom du Club | Nom du Fichier |
|--------------|----------------|
| Raja Casablanca | `raja_casablanca.png` |
| Wydad Casablanca | `wydad_casablanca.png` |
| FAR Rabat | `far_rabat.png` |
| Renaissance Berkane | `renaissance_berkane.png` |
| Maghreb Fès | `maghreb_fes.png` |
| Hassania Agadir | `hassania_agadir.png` |
| Olympique Safi | `olympique_safi.png` |
| Moghreb Tétouan | `moghreb_tetouan.png` |
| Ittihad Tanger | `ittihad_tanger.png` |
| Difaâ El Jadida | `difaa_el_jadida.png` |
| Chabab Mohammedia | `chabab_mohammedia.png` |
| Youssoufia Berrechid | `youssoufia_berrechid.png` |
| Rapide Oued Zem | `rapide_oued_zem.png` |
| Wydad Fès | `wydad_fes.png` |
| Jeunesse Sportive Soualem | `jeunesse_sportive_soualem.png` |
| Chabab Riadi Salmi | `chabab_riadi_salmi.png` |

### Dimensions Recommandées
- **Taille** : 200x200 pixels minimum
- **Format** : PNG avec fond transparent
- **Résolution** : 72 DPI minimum

## ⚽ Photos des Joueurs

### Emplacement
`src/main/resources/images/joueurs/`

### Format de Nommage - Option 1 : Par ID
Le nom du fichier doit être l'ID MongoDB du joueur :
```
{joueur_id}.png
```

### Format de Nommage - Option 2 : Par Nom
Le nom du fichier peut aussi être basé sur le nom du joueur :
```
{prenom}_{nom}.png
```

Exemple : `youssef_saidi.png`, `mohamed_alaoui.png`

### Dimensions Recommandées
- **Taille** : 300x400 pixels (portrait)
- **Format** : PNG ou JPG
- **Résolution** : 72 DPI minimum
- **Cadrage** : Photo de face, buste ou corps entier

## 🖼️ Images Par Défaut

### Emplacement
`src/main/resources/images/default/`

### Fichiers Requis

1. **`club_default.png`** - Logo par défaut pour les clubs
   - Taille : 200x200 pixels
   - Icône générique de club de football

2. **`player_default.png`** - Photo par défaut pour les joueurs
   - Taille : 300x400 pixels
   - Silhouette ou avatar générique de joueur

## 📥 Comment Ajouter les Images

### Méthode 1 : Manuellement
1. Téléchargez les logos/photos
2. Renommez-les selon le format ci-dessus
3. Copiez-les dans le dossier approprié
4. Relancez l'application

### Méthode 2 : Via Script (à venir)
Un script d'import automatique pourra être créé pour télécharger les images depuis une source externe.

## 🔧 Utilisation dans le Code

### Récupérer le logo d'un club
```java
import com.example.fantasy.util.ImageManager;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

// Par nom de club
Image logo = ImageManager.getClubLogo("Raja Casablanca");
ImageView imageView = new ImageView(logo);
imageView.setFitWidth(50);
imageView.setFitHeight(50);
```

### Récupérer la photo d'un joueur
```java
// Par ID
Image photo = ImageManager.getPlayerPhoto(joueur.getId());

// Par nom
Image photo = ImageManager.getPlayerPhotoByName(joueur.getPrenom(), joueur.getNom());

ImageView imageView = new ImageView(photo);
imageView.setFitWidth(80);
imageView.setFitHeight(100);
```

### Vérifier si une image existe
```java
boolean hasLogo = ImageManager.hasClubLogo("Raja Casablanca");
boolean hasPhoto = ImageManager.hasPlayerPhoto(joueurId);
```

## 📝 Sources Recommandées pour les Images

### Logos des Clubs
- Site officiel de chaque club
- Wikipedia (logos libres de droits)
- Transfermarkt
- Botola Pro (site officiel)

### Photos des Joueurs
- Transfermarkt
- Site officiel des clubs
- Botola Pro (site officiel)
- Réseaux sociaux officiels des clubs

## ⚠️ Notes Importantes

1. **Droits d'auteur** : Assurez-vous d'avoir le droit d'utiliser les images
2. **Performance** : Optimisez les images pour réduire la taille des fichiers
3. **Cohérence** : Utilisez le même format et la même qualité pour toutes les images
4. **Backup** : Gardez une copie de vos images dans un dossier séparé

## 🎨 Outils Recommandés

- **Redimensionnement** : GIMP, Photoshop, ou outils en ligne (tinypng.com)
- **Suppression de fond** : remove.bg
- **Optimisation** : TinyPNG, ImageOptim
- **Conversion** : CloudConvert, XnConvert

## 📊 Exemple de Structure Complète

```
src/main/resources/images/
├── clubs/
│   ├── raja_casablanca.png
│   ├── wydad_casablanca.png
│   ├── far_rabat.png
│   └── ...
├── joueurs/
│   ├── youssef_saidi.png
│   ├── mohamed_alaoui.png
│   ├── soufiane_rahimi.png
│   └── ...
└── default/
    ├── club_default.png
    └── player_default.png
```

## 🚀 Prochaines Étapes

1. Créer les images par défaut
2. Télécharger les logos des 16 clubs de la Botola Pro
3. Ajouter progressivement les photos des joueurs
4. Tester l'affichage dans l'application

---

**Note** : L'application fonctionnera même sans images. Les images par défaut ou des avatars générés automatiquement seront affichés.
