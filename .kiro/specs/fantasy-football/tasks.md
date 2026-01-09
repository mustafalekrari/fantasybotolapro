# Implementation Plan - Fantasy Football Botola Pro

## Phase 1: Infrastructure et Modèles de Base

- [ ] 1. Configurer la structure du projet et les dépendances
  - Ajouter les dépendances pour hachage de mots de passe (BCrypt)
  - Configurer les loggers
  - Créer la structure des packages (model, repository, service, controller, util)
  - _Requirements: 1.1, 11.1_

- [ ] 2. Créer les modèles de données
  - Implémenter la classe User avec tous les attributs
  - Implémenter la classe Club avec tous les attributs
  - Implémenter la classe Joueur avec historique de performances
  - Implémenter la classe EquipeFantasy avec gestion des joueurs
  - Implémenter la classe Match avec résultats
  - Implémenter la classe Ligue avec membres
  - _Requirements: 1.1, 2.1, 3.3, 4.3, 4.4, 6.1, 8.1_

- [ ]* 2.1 Écrire des tests unitaires pour les modèles
  - Tester la création et la sérialisation des modèles
  - _Requirements: 1.1, 2.1_

## Phase 2: Couche Données (Repositories)

- [ ] 3. Implémenter les repositories MongoDB
  - Créer UserRepository avec CRUD et recherche par email/pseudo
  - Créer ClubRepository avec CRUD
  - Créer JoueurRepository avec CRUD et recherche par club
  - Créer EquipeFantasyRepository avec CRUD
  - Créer MatchRepository avec CRUD
  - Créer LigueRepository avec CRUD
  - _Requirements: 1.1, 2.1, 3.3, 4.3, 4.4, 6.1, 8.1_

- [ ]* 3.1 Écrire des tests unitaires pour les repositories
  - Tester les opérations CRUD pour chaque repository
  - Tester les requêtes spécifiques (findByEmail, findByClub, etc.)
  - _Requirements: 1.1, 2.1_

## Phase 3: Services Métier - Authentification

- [ ] 4. Implémenter AuthService
  - Implémenter register() avec validation et hachage de mot de passe
  - Implémenter login() avec vérification des credentials
  - Implémenter logout()
  - Implémenter resetPassword()
  - Implémenter updateProfile()
  - _Requirements: 1.1, 1.2, 1.3, 1.4, 1.5_

- [ ]* 4.1 Écrire des tests unitaires pour AuthService
  - Tester l'enregistrement avec email/pseudo valides et invalides
  - Tester la connexion avec credentials corrects et incorrects
  - Tester la réinitialisation de mot de passe
  - _Requirements: 1.1, 1.2, 1.3_

- [ ]* 4.2 Écrire des tests de propriété pour AuthService
  - **Property 1: User Registration Persistence**
  - **Validates: Requirements 1.1**

- [ ]* 4.3 Écrire des tests de propriété pour AuthService
  - **Property 2: Login Authentication**
  - **Validates: Requirements 1.2, 1.3**

## Phase 4: Services Métier - Gestion des Clubs et Joueurs

- [ ] 5. Implémenter AdminService pour clubs et joueurs
  - Implémenter addClub() avec validation
  - Implémenter updateClub() avec persistance
  - Implémenter deleteClub() avec suppression des joueurs associés
  - Implémenter addJoueur() avec association au club
  - Implémenter updateJoueur() avec mise à jour du statut
  - Implémenter deleteJoueur()
  - _Requirements: 2.1, 2.2, 2.3, 2.4, 2.5_

- [ ]* 5.1 Écrire des tests unitaires pour AdminService
  - Tester l'ajout et la suppression de clubs
  - Tester l'ajout et la suppression de joueurs
  - Tester la mise à jour du statut des joueurs
  - _Requirements: 2.1, 2.4_

- [ ]* 5.2 Écrire des tests de propriété pour AdminService
  - **Property 3: Club Creation and Retrieval**
  - **Validates: Requirements 2.1**

- [ ]* 5.3 Écrire des tests de propriété pour AdminService
  - **Property 4: Joueur-Club Association**
  - **Validates: Requirements 2.4**

## Phase 5: Services Métier - Création d'Équipe Fantasy

- [ ] 6. Implémenter FantasyService pour création d'équipe
  - Implémenter createEquipe() avec validation du budget
  - Implémenter validation des contraintes de position (GK, DEF, MID, ATT)
  - Implémenter validation du nombre de joueurs par club (max 3)
  - Implémenter setCapitaine() et setViceCaptaine()
  - Implémenter saveEquipe() avec persistance
  - _Requirements: 3.2, 3.3, 3.4_

- [ ]* 6.1 Écrire des tests unitaires pour FantasyService
  - Tester la création d'équipe avec budget valide
  - Tester le rejet d'équipe avec budget insuffisant
  - Tester les contraintes de position et de club
  - _Requirements: 3.2_

- [ ]* 6.2 Écrire des tests de propriété pour FantasyService
  - **Property 5: Budget Constraint Enforcement**
  - **Validates: Requirements 3.2**

- [ ]* 6.3 Écrire des tests de propriété pour FantasyService
  - **Property 6: Position Constraint Enforcement**
  - **Validates: Requirements 3.2**

- [ ]* 6.4 Écrire des tests de propriété pour FantasyService
  - **Property 7: Club Limit Constraint**
  - **Validates: Requirements 3.2**

## Phase 6: Services Métier - Système de Points

- [ ] 7. Implémenter le système de calcul de points
  - Implémenter calculerPoints() pour tous les types d'actions
  - Implémenter addPoints() pour buts (+5)
  - Implémenter addPoints() pour passes décisives (+3)
  - Implémenter addPoints() pour clean sheet (+4)
  - Implémenter removePoints() pour carton jaune (-1)
  - Implémenter removePoints() pour carton rouge (-3)
  - Implémenter removePoints() pour penalty raté (-2)
  - Implémenter multiplicateur capitaine (×2)
  - _Requirements: 5.1, 5.2, 5.3, 5.4, 5.5, 5.6, 5.7_

- [ ]* 7.1 Écrire des tests unitaires pour le calcul de points
  - Tester chaque type d'action individuellement
  - Tester les multiplicateurs de capitaine
  - Tester les combinaisons d'actions
  - _Requirements: 5.1, 5.2, 5.3, 5.4, 5.5, 5.6, 5.7_

- [ ]* 7.2 Écrire des tests de propriété pour le calcul de points
  - **Property 8: Points Calculation - Goal**
  - **Validates: Requirements 5.1**

- [ ]* 7.3 Écrire des tests de propriété pour le calcul de points
  - **Property 9: Points Calculation - Assist**
  - **Validates: Requirements 5.2**

- [ ]* 7.4 Écrire des tests de propriété pour le calcul de points
  - **Property 10: Points Calculation - Clean Sheet**
  - **Validates: Requirements 5.3**

- [ ]* 7.5 Écrire des tests de propriété pour le calcul de points
  - **Property 11: Points Calculation - Yellow Card**
  - **Validates: Requirements 5.4**

- [ ]* 7.6 Écrire des tests de propriété pour le calcul de points
  - **Property 12: Points Calculation - Red Card**
  - **Validates: Requirements 5.5**

- [ ]* 7.7 Écrire des tests de propriété pour le calcul de points
  - **Property 13: Points Calculation - Missed Penalty**
  - **Validates: Requirements 5.6**

- [ ]* 7.8 Écrire des tests de propriété pour le calcul de points
  - **Property 14: Captain Points Multiplier**
  - **Validates: Requirements 5.7**

## Phase 7: Services Métier - Gestion des Matchs et Transferts

- [ ] 8. Implémenter AdminService pour matchs
  - Implémenter createMatch() avec validation
  - Implémenter addResultats() avec validation des données
  - Implémenter triggerPointsCalculation() après validation
  - Implémenter correctResultats() avec recalcul des points
  - _Requirements: 6.1, 6.2, 6.3, 6.4_

- [ ] 9. Implémenter FantasyService pour transferts
  - Implémenter transfertJoueur() avec vérification de deadline
  - Implémenter vérification des contraintes de budget et composition
  - Implémenter remplacement d'urgence pour joueurs blessés/suspendus
  - Implémenter verrouillage après deadline
  - _Requirements: 4.1, 4.2, 4.3, 4.4_

- [ ]* 9.1 Écrire des tests unitaires pour les transferts
  - Tester les transferts avant et après deadline
  - Tester les remplacements d'urgence
  - Tester les contraintes de budget
  - _Requirements: 4.1, 4.2, 4.3, 4.4_

- [ ]* 9.2 Écrire des tests de propriété pour les transferts
  - **Property 15: Transfer Deadline Enforcement**
  - **Validates: Requirements 4.3**

- [ ]* 9.3 Écrire des tests de propriété pour les transferts
  - **Property 16: Injured Player Replacement**
  - **Validates: Requirements 4.4**

## Phase 8: Services Métier - Classements et Ligues

- [ ] 10. Implémenter FantasyService pour classements
  - Implémenter getClassementGeneral() trié par points
  - Implémenter getClassementJournee() pour une journée spécifique
  - Implémenter getHistoriqueClassement() pour l'évolution
  - Implémenter getStatistiquesPersonnelles() pour un utilisateur
  - _Requirements: 7.1, 7.2, 7.3, 7.4, 7.5_

- [ ] 11. Implémenter LeagueService
  - Implémenter createLigue() pour ligues publiques et privées
  - Implémenter generateInvitationCode() pour ligues privées
  - Implémenter joinLigue() avec validation du code
  - Implémenter getLigueClassement() trié par points
  - Implémenter quitLigue() avec mise à jour des données
  - _Requirements: 8.1, 8.2, 8.3, 8.4, 8.5_

- [ ]* 11.1 Écrire des tests unitaires pour LeagueService
  - Tester la création de ligues publiques et privées
  - Tester l'adhésion avec code valide et invalide
  - Tester le classement interne
  - _Requirements: 8.1, 8.2, 8.3, 8.4_

- [ ]* 11.2 Écrire des tests de propriété pour LeagueService
  - **Property 17: League Membership**
  - **Validates: Requirements 8.2, 8.3**

- [ ]* 11.3 Écrire des tests de propriété pour LeagueService
  - **Property 18: League Ranking Consistency**
  - **Validates: Requirements 8.4**

## Phase 9: Services Métier - Saisons et Admin

- [ ] 12. Implémenter AdminService pour saisons
  - Implémenter createSaison() avec initialisation
  - Implémenter closeSaison() avec archivage
  - Implémenter resetEquipes() pour nouvelle saison
  - Implémenter getHistoriqueSaisons()
  - _Requirements: 10.1, 10.2, 10.3, 10.4, 10.5_

- [ ] 13. Implémenter AdminService pour gestion globale
  - Implémenter getListeUtilisateurs() avec filtres
  - Implémenter activateUser() / deactivateUser()
  - Implémenter deleteUser()
  - Implémenter getStatistiquesGlobales()
  - Implémenter getTableauDeBord() avec statistiques
  - _Requirements: 4.2, 4.8, 4.9, 11.1, 11.2_

- [ ]* 12.1 Écrire des tests de propriété pour les saisons
  - **Property 19: Season Isolation**
  - **Validates: Requirements 10.1**

## Phase 10: Contrôle d'Accès et Sécurité

- [ ] 14. Implémenter le contrôle d'accès
  - Implémenter vérification des rôles (USER, ADMIN, MODERATOR)
  - Implémenter AuthenticationFilter pour les endpoints admin
  - Implémenter logging des actions sensibles
  - Implémenter gestion des sessions
  - _Requirements: 11.1, 11.2, 11.3, 11.4, 11.5_

- [ ]* 14.1 Écrire des tests de propriété pour le contrôle d'accès
  - **Property 20: Admin Access Control**
  - **Validates: Requirements 11.3**

## Phase 11: Interface Utilisateur - Écrans Principaux

- [ ] 15. Créer l'interface d'authentification
  - Créer l'écran de connexion avec email et mot de passe
  - Créer l'écran d'inscription avec validation
  - Créer l'écran de réinitialisation de mot de passe
  - Créer l'écran de modification de profil
  - Intégrer AuthService
  - _Requirements: 1.1, 1.2, 1.3, 1.4, 1.5_

- [ ] 16. Créer l'interface de gestion d'équipe
  - Créer l'écran de création d'équipe avec sélection de joueurs
  - Implémenter la visualisation du budget et des contraintes
  - Créer l'écran de gestion des transferts
  - Créer l'écran de visualisation du terrain
  - Intégrer FantasyService
  - _Requirements: 3.2, 3.3, 3.4, 4.1, 4.2, 4.3, 4.4_

- [ ] 17. Créer l'interface des classements et statistiques
  - Créer l'écran du classement général
  - Créer l'écran du classement par ligue
  - Créer l'écran des statistiques personnelles
  - Créer l'écran de l'historique des classements
  - Intégrer FantasyService
  - _Requirements: 7.1, 7.2, 7.3, 7.4, 7.5_

- [ ] 18. Créer l'interface des ligues
  - Créer l'écran de création de ligue
  - Créer l'écran de rejoindre une ligue
  - Créer l'écran du classement interne de ligue
  - Créer l'écran de gestion des ligues
  - Intégrer LeagueService
  - _Requirements: 8.1, 8.2, 8.3, 8.4, 8.5_

## Phase 12: Interface Administrateur

- [ ] 19. Créer l'interface d'administration des clubs et joueurs
  - Créer l'écran de gestion des clubs (CRUD)
  - Créer l'écran de gestion des joueurs (CRUD)
  - Créer l'écran de gestion des statuts (blessé, suspendu)
  - Intégrer AdminService
  - _Requirements: 2.1, 2.2, 2.3, 2.4, 2.5, 4.3, 4.4_

- [ ] 20. Créer l'interface d'administration des matchs
  - Créer l'écran de création du calendrier
  - Créer l'écran d'ajout des résultats
  - Créer l'écran de correction des résultats
  - Intégrer AdminService
  - _Requirements: 4.5, 6.1, 6.2, 6.3, 6.4_

- [ ] 21. Créer le tableau de bord administrateur
  - Créer l'écran avec statistiques globales
  - Afficher le nombre d'utilisateurs actifs
  - Afficher les joueurs les plus sélectionnés
  - Afficher les clubs les plus utilisés
  - Afficher les statistiques journalières
  - Intégrer AdminService
  - _Requirements: 4.9, 12.1, 12.2, 12.3, 12.4, 12.5_

## Phase 13: Notifications et Fonctionnalités Avancées

- [ ] 22. Implémenter le système de notifications
  - Implémenter NotificationService
  - Implémenter notifications de deadline
  - Implémenter notifications de blessures/suspensions
  - Implémenter notifications de résultats
  - Implémenter notifications de transferts
  - _Requirements: 9.1, 9.2, 9.3, 9.4, 9.5_

- [ ] 23. Implémenter les journées et matchs
  - Implémenter MatchService pour gestion des journées
  - Implémenter affichage des matchs de la journée
  - Implémenter affichage des résultats en temps réel
  - Implémenter affichage des performances individuelles
  - _Requirements: 3.6, 6.1, 6.2, 6.3_

## Phase 14: Tests d'Intégration et Finalisation

- [ ] 24. Écrire les tests d'intégration
  - Tester le workflow complet d'inscription
  - Tester le workflow de création d'équipe
  - Tester le workflow de transfert et calcul de points
  - Tester le workflow de participation à une ligue
  - _Requirements: 1.1, 3.2, 4.1, 8.1_

- [ ] 25. Checkpoint - Vérifier que tous les tests passent
  - Assurer tous les tests unitaires passent
  - Assurer tous les tests de propriété passent
  - Assurer tous les tests d'intégration passent
  - Demander à l'utilisateur s'il y a des questions

- [ ] 26. Documentation et déploiement
  - Créer la documentation technique
  - Créer le manuel utilisateur
  - Créer le guide administrateur
  - Préparer le déploiement
  - _Requirements: 7.1, 7.2, 7.3_
