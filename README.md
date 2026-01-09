# ⚽ Fantasy Football - Botola Pro

Application desktop de Fantasy Football dédiée au championnat marocain de football professionnel (Botola Pro).

![Java](https://img.shields.io/badge/Java-23-orange)
![JavaFX](https://img.shields.io/badge/JavaFX-21.0.6-blue)
![MongoDB](https://img.shields.io/badge/MongoDB-7.0-green)
![Maven](https://img.shields.io/badge/Maven-3.9-red)
![License](https://img.shields.io/badge/License-MIT-yellow)

## 📋 Description

Application complète permettant aux passionnés de football marocain de créer et gérer leur équipe fantasy basée sur les joueurs réels de la Botola Pro. Suivez les performances de vos joueurs, gérez votre budget, et affrontez d'autres managers dans un classement en temps réel.

## ✨ Fonctionnalités Principales

### Pour les Utilisateurs
- 🎮 **Création d'équipe** avec formation tactique 1-4-3-3
- ⚽ **Sélection interactive** de 15 joueurs (11 titulaires + 4 remplaçants)
- 💰 **Gestion du budget** de 100M MAD
- 📊 **Suivi des performances** et calcul automatique des points
- 🏆 **Classement en temps réel** entre les équipes
- 👥 **Composition personnalisée** avec respect des contraintes

### Pour les Administrateurs
- 🏢 **Gestion des clubs** (16 clubs de la Botola Pro)
- ⚽ **Gestion des joueurs** (240 joueurs pré-chargés)
- 🎯 **Gestion des matchs** et saisie des résultats
- 📈 **Calcul automatique des points** basé sur les performances
- 👥 **Gestion des utilisateurs** et des rôles

## 🛠️ Technologies Utilisées

- **Langage** : Java 23
- **Interface** : JavaFX 21.0.6
- **Base de données** : MongoDB 7.0
- **Build** : Maven 3.9
- **Sécurité** : BCrypt pour le hashage des mots de passe
- **Architecture** : MVC (Model-View-Controller)

## 📦 Prérequis

- Java JDK 23 ou supérieur
- Maven 3.9 ou supérieur
- MongoDB 7.0 ou supérieur (installé et en cours d'exécution)
- 2 GB RAM minimum
- 500 MB d'espace disque

## 🚀 Installation

### 1. Cloner le repository
```bash
git clone https://github.com/votre-username/fantasy-football-botola.git
cd fantasy-football-botola
```

### 2. Installer MongoDB
```bash
# macOS
brew tap mongodb/brew
brew install mongodb-community@7.0
brew services start mongodb-community@7.0

# Ubuntu/Debian
sudo apt-get install mongodb-org
sudo systemctl start mongod

# Windows
# Télécharger depuis https://www.mongodb.com/try/download/community
```

### 3. Compiler le projet
```bash
mvn clean install
```

### 4. Lancer l'application
```bash
mvn javafx:run
```

## 🎮 Utilisation

### Premier Lancement

Au premier démarrage, l'application initialise automatiquement :
- 16 clubs de la Botola Pro
- 240 joueurs (15 par club)
- 1 compte administrateur

### Connexion Admin
- **Email** : `admin@test.com`
- **Mot de passe** : `password123`

### Créer un Compte Utilisateur
1. Cliquer sur "S'inscrire" sur l'écran de connexion
2. Remplir le formulaire d'inscription
3. Se connecter avec vos identifiants

### Créer une Équipe
1. Cliquer sur "⚽ Créer Équipe" dans la navbar
2. Choisir un nom pour votre équipe
3. Cliquer sur chaque poste du terrain pour sélectionner un joueur
4. Respecter les contraintes :
   - Budget : 100M MAD
   - Formation : 1-4-3-3 (1 GK, 4 DEF, 3 MID, 3 ATT)
   - Remplaçants : 1 GK, 1 DEF, 1 MID, 1 ATT
   - Maximum 3 joueurs par club
5. Valider votre équipe

## 📊 Système de Points

| Action | Points |
|--------|--------|
| But marqué | +5 |
| Passe décisive | +3 |
| Clean sheet (GK/DEF) | +4 |
| Carton jaune | -1 |
| Carton rouge | -3 |
| Pénalty raté | -2 |
| Capitaine | ×2 |

## 🎨 Système d'Images

L'application supporte l'ajout de logos de clubs et photos de joueurs.

### Ajouter des Images

1. **Créer les images par défaut** :
   - Ouvrir `generateur_images.html` dans un navigateur
   - Télécharger les 2 images générées
   - Les placer dans `src/main/resources/images/default/`

2. **Ajouter des logos de clubs** :
   - Format : `{nom_club}.png` (ex: `raja_casablanca.png`)
   - Placer dans `src/main/resources/images/clubs/`
   - Taille recommandée : 200x200 pixels

3. **Ajouter des photos de joueurs** :
   - Format : `{prenom}_{nom}.png` (ex: `youssef_saidi.png`)
   - Placer dans `src/main/resources/images/joueurs/`
   - Taille recommandée : 300x400 pixels

Voir [GUIDE_IMAGES.md](GUIDE_IMAGES.md) pour plus de détails.

## 📚 Documentation

- [CAHIER_DES_CHARGES.md](CAHIER_DES_CHARGES.md) - Spécifications complètes
- [FONCTIONNALITES_IMPLEMENTEES.md](FONCTIONNALITES_IMPLEMENTEES.md) - Liste des fonctionnalités
- [GUIDE_IMAGES.md](GUIDE_IMAGES.md) - Guide pour les images
- [INDEX_DOCUMENTATION.md](INDEX_DOCUMENTATION.md) - Index complet de la documentation
- [CONCLUSION_GENERALE.md](CONCLUSION_GENERALE.md) - Bilan du projet

## 🏗️ Architecture

```
src/main/java/com/example/fantasy/
├── controller/         # Contrôleurs JavaFX
│   ├── LoginController.java
│   ├── DashboardController.java
│   ├── CreateEquipeTacticalController.java
│   ├── AdminCompleteController.java
│   └── ...
├── model/             # Modèles de données
│   ├── User.java
│   ├── Club.java
│   ├── Joueur.java
│   ├── EquipeFantasy.java
│   └── Match.java
├── repository/        # Accès base de données
│   ├── UserRepository.java
│   ├── ClubRepository.java
│   └── ...
├── service/           # Logique métier
│   ├── AuthService.java
│   ├── FantasyService.java
│   └── PointsCalculationService.java
└── util/              # Utilitaires
    ├── ImageManager.java
    ├── DataInitializer.java
    └── SceneManager.java
```

## 🤝 Contribution

Les contributions sont les bienvenues ! Pour contribuer :

1. Fork le projet
2. Créer une branche (`git checkout -b feature/AmazingFeature`)
3. Commit vos changements (`git commit -m 'Add some AmazingFeature'`)
4. Push vers la branche (`git push origin feature/AmazingFeature`)
5. Ouvrir une Pull Request

## 📝 Roadmap

### Version 1.1 (À venir)
- [ ] Système de ligues privées
- [ ] Notifications en temps réel
- [ ] Statistiques avancées avec graphiques
- [ ] Export PDF des équipes

### Version 2.0 (Futur)
- [ ] Version web responsive
- [ ] Application mobile (iOS/Android)
- [ ] API REST publique
- [ ] Intégration avec API de statistiques en temps réel

## 🐛 Problèmes Connus

- Les images ne s'affichent pas si les fichiers par défaut ne sont pas créés
- MongoDB doit être en cours d'exécution avant de lancer l'application

## 📄 License

Ce projet est sous licence MIT. Voir le fichier [LICENSE](LICENSE) pour plus de détails.

## 👨‍💻 Auteur

**Votre Nom**
- GitHub: [@votre-username](https://github.com/votre-username)
- Email: votre.email@example.com

## 🙏 Remerciements

- Données des joueurs basées sur la Botola Pro 2024-2025
- Inspiration : Fantasy Premier League, MPG
- Communauté JavaFX pour les ressources et tutoriels

## 📸 Screenshots

### Écran de Connexion
![Login](docs/screenshots/login.png)

### Dashboard
![Dashboard](docs/screenshots/dashboard.png)

### Création d'Équipe
![Create Team](docs/screenshots/create-team.png)

### Interface Admin
![Admin](docs/screenshots/admin.png)

---

⭐ Si ce projet vous plaît, n'hésitez pas à lui donner une étoile sur GitHub !

**Fait avec ❤️ pour les passionnés de football marocain**
