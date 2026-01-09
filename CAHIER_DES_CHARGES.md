# CAHIER DES CHARGES
## Application Desktop Fantasy Football - Botola Pro Marocaine

---

## 1. PRÉSENTATION GÉNÉRALE DU PROJET

### 1.1 Contexte
Le football marocain connaît un essor important avec la Botola Pro, championnat professionnel national. Les fans souhaitent s'impliquer davantage en créant leurs propres équipes virtuelles et en suivant les performances de leurs joueurs préférés.

### 1.2 Objectif du Projet
Développer une application desktop Fantasy Football permettant aux utilisateurs de:
- Créer une équipe virtuelle composée de joueurs réels de la Botola Pro
- Gagner des points selon les performances réelles des joueurs
- Participer à des ligues publiques ou privées
- Consulter classements, statistiques et résultats en temps réel

### 1.3 Périmètre du Projet
**Inclus:**
- Application desktop JavaFX
- Base de données MongoDB
- Gestion complète des utilisateurs et équipes
- Système de points automatisé
- Interface d'administration
- Gestion des ligues et classements

**Exclus:**
- Application mobile native
- Intégration avec réseaux sociaux
- Paiements en ligne
- Notifications push mobiles

---

## 2. SPÉCIFICATIONS TECHNIQUES

### 2.1 Architecture Technique

#### Technologies Utilisées
- **Langage**: Java 23
- **Framework UI**: JavaFX 21.0.6
- **Base de données**: MongoDB 7.0
- **Build Tool**: Maven 3.13.0
- **Sécurité**: BCrypt pour hachage des mots de passe

#### Architecture Logicielle
```
┌─────────────────────────────────────────┐
│     Couche Présentation (JavaFX)        │
│  - Controllers                          │
│  - FXML Views                           │
│  - Navigation (SceneManager)            │
└─────────────────────────────────────────┘
                  ↓
┌─────────────────────────────────────────┐
│     Couche Métier (Services)            │
│  - AuthService                          │
│  - FantasyService                       │
│  - AdminService                         │
│  - LeagueService                        │
│  - PointsCalculationService             │
└─────────────────────────────────────────┘
                  ↓
┌─────────────────────────────────────────┐
│     Couche Données (Repositories)       │
│  - UserRepository                       │
│  - ClubRepository                       │
│  - JoueurRepository                     │
│  - EquipeFantasyRepository              │
│  - LigueRepository                      │
│  - MatchRepository                      │
└─────────────────────────────────────────┘
                  ↓
┌─────────────────────────────────────────┐
│         MongoDB Database                │
│  Collections: users, clubs, joueurs,    │
│  equipes_fantasy, ligues, matchs        │
└─────────────────────────────────────────┘
```

### 2.2 Modèle de Données

#### Collection: users
```javascript
{
  _id: ObjectId,
  email: String (unique),
  pseudo: String (unique),
  passwordHash: String,
  photo: String,
  pointsTotal: Number,
  classementGlobal: Number,
  nombreLigues: Number,
  role: String (USER, ADMIN, MODERATOR),
  dateCreation: Date,
  actif: Boolean
}
```

#### Collection: clubs
```javascript
{
  _id: ObjectId,
  nom: String,
  ville: String,
  stade: String,
  entraineur: String,
  logo: String,
  joueurIds: [ObjectId]
}
```

#### Collection: joueurs
```javascript
{
  _id: ObjectId,
  nom: String,
  prenom: String,
  clubId: ObjectId,
  poste: String (GK, DEF, MID, ATT),
  numero: Number,
  age: Number,
  nationalite: String,
  valeurMarchande: Number,
  statut: String (ACTIF, BLESSE, SUSPENDU),
  historique: [{
    matchId: ObjectId,
    buts: Number,
    passes: Number,
    cartonsJaunes: Number,
    cartonsRouges: Number,
    minutesJouees: Number,
    penaltyRate: Boolean
  }]
}
```

#### Collection: equipes_fantasy
```javascript
{
  _id: ObjectId,
  utilisateurId: ObjectId,
  nom: String,
  joueurs: [ObjectId],
  capitaineId: ObjectId,
  viceCaptaineId: ObjectId,
  budgetRestant: Number,
  pointsTotal: Number,
  dateCreation: Date,
  saison: String
}
```

#### Collection: matchs
```javascript
{
  _id: ObjectId,
  clubDomicileId: ObjectId,
  clubExterieurId: ObjectId,
  date: Date,
  scoreDomicile: Number,
  scoreExterieur: Number,
  journee: Number,
  saison: String,
  resultats: [{
    joueurId: ObjectId,
    buts: Number,
    passes: Number,
    cartonsJaunes: Number,
    cartonsRouges: Number,
    minutesJouees: Number,
    penaltyRate: Boolean
  }]
}
```

#### Collection: ligues
```javascript
{
  _id: ObjectId,
  nom: String,
  description: String,
  createurId: ObjectId,
  type: String (PUBLIC, PRIVATE),
  codeInvitation: String,
  membres: [ObjectId],
  dateCreation: Date
}
```

---

## 3. FONCTIONNALITÉS DÉTAILLÉES

### 3.1 Module Utilisateur

#### 3.1.1 Inscription & Authentification
**Fonctionnalités:**
- Création de compte avec email, pseudo et mot de passe
- Validation des données (email valide, pseudo unique, mot de passe ≥ 6 caractères)
- Hachage sécurisé des mots de passe avec BCrypt
- Connexion avec email et mot de passe
- Déconnexion
- Réinitialisation de mot de passe

**Règles de Gestion:**
- Email doit être unique dans le système
- Pseudo doit être unique et avoir au moins 3 caractères
- Mot de passe doit avoir au moins 6 caractères
- Compte désactivé ne peut pas se connecter

#### 3.1.2 Profil Utilisateur
**Informations Affichées:**
- Pseudo
- Photo de profil
- Points totaux
- Classement global
- Nombre de ligues
- Historique des saisons

**Actions Possibles:**
- Modifier pseudo
- Modifier photo de profil
- Consulter statistiques personnelles

#### 3.1.3 Création d'Équipe Fantasy
**Contraintes:**
- Budget initial: 100 000 000 MAD
- Composition obligatoire:
  - 2 Gardiens (GK)
  - 5 Défenseurs (DEF)
  - 5 Milieux (MID)
  - 3 Attaquants (ATT)
- Maximum 3 joueurs par club
- Total: 15 joueurs

**Processus:**
1. Nommer l'équipe
2. Sélectionner 15 joueurs respectant les contraintes
3. Désigner un capitaine (points × 2)
4. Désigner un vice-capitaine
5. Valider et sauvegarder

**Règles de Gestion:**
- Vérification du budget en temps réel
- Affichage de la composition actuelle
- Blocage si contraintes non respectées
- Sauvegarde dans MongoDB

#### 3.1.4 Gestion de l'Équipe
**Transferts:**
- Nombre limité de transferts par journée
- Deadline avant chaque journée
- Vérification des contraintes lors des transferts
- Ajustement automatique du budget

**Remplacements d'Urgence:**
- Joueur blessé → remplacement autorisé
- Joueur suspendu → remplacement autorisé
- Notification automatique

#### 3.1.5 Système de Points
**Barème:**
| Action | Points |
|--------|--------|
| But | +5 |
| Passe décisive | +3 |
| Clean Sheet (GK/DEF) | +4 |
| Carton jaune | -1 |
| Carton rouge | -3 |
| Penalty raté | -2 |
| Capitaine | Points × 2 |

**Calcul Automatique:**
- Déclenchement après validation des résultats
- Mise à jour des points de toutes les équipes
- Mise à jour des classements
- Historique conservé

### 3.2 Module Ligues

#### 3.2.1 Ligues Publiques
- Accessibles à tous
- Classement global
- Nombre illimité de participants

#### 3.2.2 Ligues Privées
- Création avec code d'invitation unique
- Partage du code entre amis
- Classement interne
- Chat simple (optionnel)

**Fonctionnalités:**
- Créer une ligue
- Rejoindre une ligue (code requis si privée)
- Quitter une ligue
- Consulter le classement interne
- Voir les équipes des autres membres

### 3.3 Module Classements

**Types de Classements:**
1. **Classement Général**: Tous les utilisateurs
2. **Classement par Ligue**: Membres d'une ligue
3. **Classement par Journée**: Points de la journée
4. **Historique**: Évolution au fil des journées

**Informations Affichées:**
- Position
- Pseudo
- Points totaux
- Points de la journée
- Évolution (↑↓)

### 3.4 Module Journées & Matchs

**Affichage:**
- Liste des matchs de la journée
- Horaires et stades
- Résultats en temps réel
- Performances individuelles des joueurs

**Statistiques Détaillées:**
- Buts et passeurs
- Cartons
- Minutes jouées
- Notes des joueurs

---

## 4. FONCTIONNALITÉS ADMINISTRATEUR

### 4.1 Authentification Admin
- Connexion sécurisée
- Rôles: Admin Principal, Modérateur
- Accès restreint aux fonctionnalités sensibles

### 4.2 Gestion des Utilisateurs
**Fonctionnalités:**
- Liste complète des utilisateurs
- Recherche et filtrage
- Activation/Désactivation de compte
- Réinitialisation de mot de passe
- Suppression d'utilisateur
- Statistiques globales

**Tableau de Bord:**
- Nombre d'utilisateurs actifs
- Nouveaux inscrits (jour/semaine/mois)
- Utilisateurs les plus actifs

### 4.3 Gestion des Clubs Botola Pro
**Opérations CRUD:**
- Ajouter un club
- Modifier les informations (nom, ville, stade, entraîneur)
- Ajouter le logo
- Gérer l'effectif
- Supprimer un club

**Informations Club:**
- Nom
- Ville
- Stade
- Entraîneur
- Logo
- Liste des joueurs

### 4.4 Gestion des Joueurs
**Opérations CRUD:**
- Ajouter un joueur
- Modifier les informations
- Mettre à jour le statut (actif, blessé, suspendu)
- Ajuster la valeur marchande
- Supprimer un joueur

**Informations Joueur:**
- Nom et prénom
- Club
- Poste
- Numéro
- Âge
- Nationalité
- Valeur marchande
- Statut
- Historique des performances

### 4.5 Gestion des Matchs
**Création du Calendrier:**
- Planification des journées
- Attribution des matchs
- Définition des horaires

**Saisie des Résultats:**
- Score final
- Statistiques par joueur:
  - Buts
  - Passes décisives
  - Cartons
  - Minutes jouées
  - Penalties ratés

**Validation:**
- Vérification des données
- Validation officielle
- Déclenchement du calcul des points
- Correction possible en cas d'erreur

### 4.6 Calcul des Points Fantasy
**Modes:**
- Calcul automatique après validation des résultats
- Calcul manuel si nécessaire
- Correction manuelle des erreurs

**Processus:**
1. Récupération des résultats validés
2. Calcul des points pour chaque joueur
3. Application des multiplicateurs (capitaine)
4. Mise à jour des équipes fantasy
5. Mise à jour des classements
6. Génération de l'historique

### 4.7 Gestion des Saisons
**Opérations:**
- Créer une nouvelle saison
- Clôturer une saison
- Archiver les données
- Réinitialiser les équipes
- Générer les statistiques finales

**Workflow:**
1. Fin de saison → Archivage
2. Calcul des champions
3. Réinitialisation des budgets
4. Nouvelle saison → Nouvelle sélection

### 4.8 Tableaux de Bord Admin
**Statistiques Affichées:**
- Nombre d'utilisateurs actifs
- Nombre de clubs
- Nombre de joueurs
- Joueurs les plus sélectionnés
- Clubs les plus utilisés
- Statistiques journalières
- Activité récente

---

## 5. INTERFACES UTILISATEUR

### 5.1 Écran de Connexion
**Éléments:**
- Logo de l'application
- Champs: Email, Mot de passe
- Boutons: Connexion, Inscription
- Lien: Mot de passe oublié

### 5.2 Tableau de Bord Principal
**Sections:**
- Barre de navigation (Tableau de bord, Créer Équipe, Classement, Ligues, Admin, Déconnexion)
- Informations utilisateur (pseudo, points, classement)
- Liste des clubs Botola Pro
- Liste des joueurs par club
- Mon équipe fantasy
- Statistiques rapides

### 5.3 Écran Création d'Équipe
**Sections:**
- Informations de l'équipe (nom)
- Filtres (par poste, par club)
- Liste des joueurs disponibles
- Équipe sélectionnée (15 joueurs)
- Affichage du budget restant
- Affichage de la composition (GK/DEF/MID/ATT)
- Boutons: Créer Équipe, Annuler

### 5.4 Écran Classement
**Affichage:**
- Tableau avec colonnes: Position, Pseudo, Points, Évolution
- Filtres: Général, Par Ligue, Par Journée
- Recherche par pseudo
- Pagination

### 5.5 Panneau d'Administration
**Onglets:**
1. **Utilisateurs**: Tableau avec actions (activer, désactiver, supprimer)
2. **Clubs**: Liste avec CRUD complet
3. **Joueurs**: Liste avec filtrage et CRUD
4. **Équipes Fantasy**: Visualisation et gestion
5. **Matchs**: Création et saisie des résultats

---

## 6. SÉCURITÉ

### 6.1 Authentification
- Hachage BCrypt des mots de passe (salt automatique)
- Sessions sécurisées
- Timeout de session après inactivité
- Protection contre les attaques par force brute

### 6.2 Autorisation
- Contrôle d'accès basé sur les rôles (RBAC)
- Vérification des permissions à chaque action
- Séparation stricte USER/ADMIN

### 6.3 Validation des Données
- Validation côté client (JavaFX)
- Validation côté serveur (Services)
- Protection contre les injections
- Sanitization des entrées utilisateur

### 6.4 Logs et Audit
- Enregistrement des actions sensibles
- Logs d'authentification
- Logs des modifications admin
- Horodatage de toutes les opérations

---

## 7. CONTRAINTES ET EXIGENCES

### 7.1 Contraintes Techniques
- Java 23 minimum
- MongoDB 7.0 minimum
- JavaFX 21.0.6
- Résolution minimale: 1200×800 pixels
- Connexion Internet requise (MongoDB)

### 7.2 Contraintes Fonctionnelles
- Temps de réponse < 2 secondes
- Disponibilité: 99% (hors maintenance)
- Sauvegarde automatique toutes les 24h
- Support de 1000 utilisateurs simultanés

### 7.3 Contraintes de Performance
- Chargement de la liste des joueurs < 1 seconde
- Calcul des points pour 1000 équipes < 5 secondes
- Affichage du classement < 1 seconde

---

## 8. LIVRABLES

### 8.1 Livrables Techniques
1. **Code Source**
   - Projet Maven complet
   - Code Java documenté
   - Fichiers FXML
   - Configuration MongoDB

2. **Base de Données**
   - Scripts d'initialisation
   - Données de test
   - Schéma de données

3. **Documentation Technique**
   - Architecture détaillée
   - Diagrammes UML
   - Documentation API
   - Guide d'installation

### 8.2 Livrables Utilisateur
1. **Manuel Utilisateur**
   - Guide de démarrage
   - Tutoriels pas à pas
   - FAQ
   - Captures d'écran

2. **Guide Administrateur**
   - Gestion des utilisateurs
   - Gestion des données
   - Maintenance
   - Résolution de problèmes

### 8.3 Livrables Projet
1. **Cahier des Charges** (ce document)
2. **Spécifications Techniques**
3. **Plan de Tests**
4. **Rapport de Projet**

---

## 9. PLANNING PRÉVISIONNEL

### Phase 1: Conception (2 semaines)
- Analyse des besoins
- Conception de l'architecture
- Modélisation de la base de données
- Maquettes des interfaces

### Phase 2: Développement Backend (4 semaines)
- Modèles de données
- Repositories MongoDB
- Services métier
- Système de points
- Tests unitaires

### Phase 3: Développement Frontend (4 semaines)
- Interfaces JavaFX
- Contrôleurs
- Navigation
- Intégration avec le backend
- Tests d'interface

### Phase 4: Intégration et Tests (2 semaines)
- Tests d'intégration
- Tests de performance
- Corrections de bugs
- Optimisations

### Phase 5: Documentation et Déploiement (1 semaine)
- Rédaction de la documentation
- Guides utilisateur
- Préparation du déploiement
- Formation

**Durée Totale: 13 semaines**

---

## 10. ÉVOLUTIONS FUTURES

### 10.1 Court Terme
- Notifications en temps réel
- Chat dans les ligues
- Statistiques avancées
- Export des données (PDF, Excel)

### 10.2 Moyen Terme
- Application mobile (Android/iOS)
- API REST publique
- Intégration réseaux sociaux
- Mode Live Scoring

### 10.3 Long Terme
- Intelligence Artificielle pour suggestions
- Analyse prédictive des performances
- Sponsoring et publicités
- Récompenses et badges
- Tournois officiels

---

## 11. BUDGET ESTIMATIF

### 11.1 Ressources Humaines
- Développeur Java/JavaFX: 3 mois
- Designer UI/UX: 1 mois
- Testeur QA: 1 mois

### 11.2 Infrastructure
- Serveur MongoDB: 50€/mois
- Hébergement: 30€/mois
- Nom de domaine: 15€/an

### 11.3 Outils et Licences
- IntelliJ IDEA: Gratuit (Community)
- MongoDB: Gratuit (Community)
- JavaFX: Gratuit (Open Source)

**Budget Total Estimé: 5000€ - 8000€**

---

## 12. CRITÈRES DE SUCCÈS

### 12.1 Critères Techniques
- ✅ Application fonctionnelle sans bugs critiques
- ✅ Temps de réponse respectés
- ✅ Sécurité validée
- ✅ Tests passés à 95%

### 12.2 Critères Fonctionnels
- ✅ Toutes les fonctionnalités implémentées
- ✅ Interface intuitive et ergonomique
- ✅ Données persistantes et cohérentes
- ✅ Calcul des points correct

### 12.3 Critères Utilisateur
- ✅ Satisfaction utilisateur > 80%
- ✅ Taux d'adoption > 70%
- ✅ Temps d'apprentissage < 30 minutes
- ✅ Taux de rétention > 60%

---

## ANNEXES

### Annexe A: Clubs de la Botola Pro (Saison 2024-2025)
1. Raja Casablanca
2. Wydad Casablanca
3. FUS Rabat
4. AS FAR
5. Difaa El Jadida
6. Moghreb Fès
7. Hassania Agadir
8. Kawkab Marrakech
9. Ittihad Tanger
10. Olympique Khouribga
11. Renaissance Zemamra
12. Chabab Mohammedia
13. Union Touarga
14. Maghreb Fès
15. Youssoufia Berrechid
16. Riadi Salmi

### Annexe B: Glossaire Technique
- **JavaFX**: Framework Java pour interfaces graphiques
- **MongoDB**: Base de données NoSQL orientée documents
- **BCrypt**: Algorithme de hachage cryptographique
- **CRUD**: Create, Read, Update, Delete
- **MVC**: Model-View-Controller
- **Repository Pattern**: Pattern d'accès aux données

---

**Document rédigé le:** 19 Décembre 2025  
**Version:** 1.0  
**Auteur:** Équipe Projet Fantasy Football Botola Pro  
**Statut:** Validé
