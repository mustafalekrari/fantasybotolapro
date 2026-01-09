# Requirements Document - Fantasy Football Botola Pro

## Introduction

Cette application desktop Fantasy Football permet aux utilisateurs de créer des équipes virtuelles composées de joueurs de la Botola Pro marocaine, de gagner des points selon les performances réelles, de participer à des ligues et de consulter des classements et statistiques. L'application inclut également des fonctionnalités d'administration pour gérer les clubs, joueurs, matchs et calculs de points.

## Glossary

- **Botola Pro**: Ligue professionnelle de football marocaine
- **Équipe Fantasy**: Équipe virtuelle composée de joueurs réels de la Botola Pro
- **Utilisateur**: Personne qui crée un compte et joue au jeu
- **Admin**: Administrateur système avec accès aux fonctionnalités de gestion
- **Ligue**: Groupe d'utilisateurs en compétition
- **Journée**: Semaine de matchs de la Botola Pro
- **Transfert**: Remplacement d'un joueur dans l'équipe fantasy
- **Budget**: Montant initial (100M MAD) pour sélectionner les joueurs
- **Points**: Récompenses gagnées selon les performances des joueurs
- **Clean Sheet**: Défense sans encaisser de but

## Requirements

### Requirement 1: Authentification et Gestion des Utilisateurs

**User Story:** En tant qu'utilisateur, je veux créer un compte et me connecter, afin de jouer au jeu et gérer mon profil.

#### Acceptance Criteria

1. WHEN un utilisateur remplit le formulaire d'inscription avec email, pseudo et mot de passe, THEN le système SHALL créer un nouveau compte et stocker les données dans MongoDB
2. WHEN un utilisateur entre ses identifiants corrects, THEN le système SHALL le connecter et afficher son tableau de bord
3. WHEN un utilisateur entre des identifiants incorrects, THEN le système SHALL afficher un message d'erreur et maintenir l'état de déconnexion
4. WHEN un utilisateur clique sur "Mot de passe oublié", THEN le système SHALL afficher un formulaire de réinitialisation
5. WHEN un utilisateur modifie son profil (pseudo, photo), THEN le système SHALL mettre à jour les données et persister les changements

### Requirement 2: Gestion des Clubs et Joueurs Botola Pro

**User Story:** En tant qu'administrateur, je veux gérer les clubs et joueurs de la Botola Pro, afin de maintenir les données à jour.

#### Acceptance Criteria

1. WHEN un administrateur ajoute un club avec nom, ville, stade et entraîneur, THEN le système SHALL créer le club et le stocker dans MongoDB
2. WHEN un administrateur modifie les informations d'un club, THEN le système SHALL mettre à jour les données et persister les changements
3. WHEN un administrateur supprime un club, THEN le système SHALL supprimer le club et tous ses joueurs associés
4. WHEN un administrateur ajoute un joueur avec nom, club, poste, numéro et valeur marchande, THEN le système SHALL créer le joueur et l'associer au club
5. WHEN un administrateur modifie le statut d'un joueur (blessé, suspendu), THEN le système SHALL mettre à jour le statut et notifier les utilisateurs affectés

### Requirement 3: Création d'Équipe Fantasy

**User Story:** En tant qu'utilisateur, je veux créer une équipe fantasy avec un budget limité, afin de participer au jeu.

#### Acceptance Criteria

1. WHEN un utilisateur crée une équipe avec budget initial de 100M MAD, THEN le système SHALL initialiser l'équipe avec le budget et afficher la liste des joueurs disponibles
2. WHEN un utilisateur sélectionne des joueurs respectant les contraintes (GK: 2, DEF: 5, MID: 5, ATT: 3, max 3 par club), THEN le système SHALL ajouter les joueurs à l'équipe et déduire le budget
3. WHEN le budget restant devient insuffisant pour ajouter un joueur, THEN le système SHALL désactiver le bouton d'ajout et afficher un message
4. WHEN un utilisateur désigne un capitaine et vice-capitaine, THEN le système SHALL enregistrer ces rôles et appliquer les multiplicateurs de points
5. WHEN un utilisateur confirme son équipe, THEN le système SHALL sauvegarder l'équipe dans MongoDB et afficher un message de confirmation

### Requirement 4: Gestion des Transferts

**User Story:** En tant qu'utilisateur, je veux effectuer des transferts limités par journée, afin d'adapter mon équipe aux performances.

#### Acceptance Criteria

1. WHEN un utilisateur accède à la gestion de l'équipe avant la deadline, THEN le système SHALL afficher les joueurs actuels et les joueurs disponibles
2. WHEN un utilisateur remplace un joueur par un autre avant la deadline, THEN le système SHALL vérifier les contraintes de budget et de composition
3. WHEN la deadline est atteinte, THEN le système SHALL verrouiller les transferts et afficher un message
4. WHEN un joueur est blessé ou suspendu, THEN le système SHALL notifier l'utilisateur et permettre un remplacement d'urgence
5. WHEN un utilisateur confirme un transfert, THEN le système SHALL mettre à jour l'équipe et persister les changements

### Requirement 5: Système de Points

**User Story:** En tant qu'utilisateur, je veux que mes points soient calculés automatiquement selon les performances réelles, afin de suivre mon score.

#### Acceptance Criteria

1. WHEN un joueur marque un but, THEN le système SHALL ajouter 5 points à l'équipe fantasy contenant ce joueur
2. WHEN un joueur fait une passe décisive, THEN le système SHALL ajouter 3 points à l'équipe fantasy
3. WHEN une défense n'encaisse pas de but (clean sheet), THEN le système SHALL ajouter 4 points à chaque défenseur et gardien de cette équipe
4. WHEN un joueur reçoit un carton jaune, THEN le système SHALL retirer 1 point à l'équipe fantasy
5. WHEN un joueur reçoit un carton rouge, THEN le système SHALL retirer 3 points à l'équipe fantasy
6. WHEN un joueur rate un penalty, THEN le système SHALL retirer 2 points à l'équipe fantasy
7. WHEN le capitaine marque un but, THEN le système SHALL ajouter 10 points (5 × 2) à l'équipe fantasy

### Requirement 6: Gestion des Matchs et Résultats

**User Story:** En tant qu'administrateur, je veux créer le calendrier des matchs et ajouter les résultats, afin de mettre à jour les performances.

#### Acceptance Criteria

1. WHEN un administrateur crée un match avec deux clubs, date et heure, THEN le système SHALL créer le match et le stocker dans MongoDB
2. WHEN un administrateur ajoute les résultats (buts, passes, cartons, minutes), THEN le système SHALL valider les données et les stocker
3. WHEN les résultats sont validés, THEN le système SHALL déclencher le calcul automatique des points pour toutes les équipes fantasy
4. WHEN un administrateur corrige une erreur dans les résultats, THEN le système SHALL recalculer les points affectés et mettre à jour les classements
5. WHEN une journée est complète, THEN le système SHALL afficher les résultats et les performances individuelles des joueurs

### Requirement 7: Classements et Statistiques

**User Story:** En tant qu'utilisateur, je veux consulter les classements et statistiques, afin de suivre ma progression.

#### Acceptance Criteria

1. WHEN un utilisateur accède au classement général, THEN le système SHALL afficher tous les utilisateurs triés par points décroissants
2. WHEN un utilisateur accède au classement d'une ligue, THEN le système SHALL afficher les utilisateurs de cette ligue triés par points
3. WHEN un utilisateur accède aux statistiques personnelles, THEN le système SHALL afficher ses points totaux, classement global et historique des saisons
4. WHEN un utilisateur consulte les statistiques d'une journée, THEN le système SHALL afficher les points gagnés et les performances des joueurs
5. WHEN un utilisateur consulte l'historique des classements, THEN le système SHALL afficher l'évolution de son classement au fil des journées

### Requirement 8: Ligues Fantasy

**User Story:** En tant qu'utilisateur, je veux créer ou rejoindre des ligues publiques ou privées, afin de compétitionner avec d'autres joueurs.

#### Acceptance Criteria

1. WHEN un utilisateur crée une ligue publique avec nom et description, THEN le système SHALL créer la ligue et la rendre visible à tous
2. WHEN un utilisateur crée une ligue privée, THEN le système SHALL générer un code d'invitation et permettre l'accès uniquement aux utilisateurs avec le code
3. WHEN un utilisateur rejoint une ligue avec le code correct, THEN le système SHALL ajouter l'utilisateur à la ligue et afficher le classement interne
4. WHEN un utilisateur accède à une ligue, THEN le système SHALL afficher le classement interne, les statistiques et les détails des autres joueurs
5. WHEN un utilisateur quitte une ligue, THEN le système SHALL supprimer l'utilisateur de la ligue et mettre à jour le classement

### Requirement 9: Notifications

**User Story:** En tant qu'utilisateur, je veux recevoir des notifications importantes, afin de ne pas manquer les deadlines et les mises à jour.

#### Acceptance Criteria

1. WHEN la deadline d'une journée approche (24h avant), THEN le système SHALL envoyer une notification à l'utilisateur
2. WHEN un joueur de l'équipe fantasy est blessé ou suspendu, THEN le système SHALL envoyer une notification immédiate
3. WHEN les résultats d'une journée sont disponibles, THEN le système SHALL envoyer une notification avec les points gagnés
4. WHEN un transfert est confirmé, THEN le système SHALL envoyer une notification de confirmation
5. WHEN l'utilisateur est classé dans le top 10 d'une ligue, THEN le système SHALL envoyer une notification de félicitations

### Requirement 10: Gestion des Saisons

**User Story:** En tant qu'administrateur, je veux gérer les saisons, afin de maintenir l'application à jour avec le calendrier réel.

#### Acceptance Criteria

1. WHEN un administrateur crée une nouvelle saison avec année et dates, THEN le système SHALL initialiser la saison et réinitialiser les équipes fantasy
2. WHEN une saison est clôturée, THEN le système SHALL archiver les données et calculer les statistiques finales
3. WHEN une saison est archivée, THEN le système SHALL permettre la consultation de l'historique mais interdire les modifications
4. WHEN une nouvelle saison commence, THEN le système SHALL réinitialiser les budgets et les équipes de tous les utilisateurs
5. WHEN un utilisateur consulte l'historique des saisons, THEN le système SHALL afficher ses performances passées et ses classements

### Requirement 11: Sécurité et Authentification Admin

**User Story:** En tant qu'administrateur, je veux un accès sécurisé avec des rôles différents, afin de protéger les données sensibles.

#### Acceptance Criteria

1. WHEN un administrateur se connecte avec ses identifiants, THEN le système SHALL vérifier les credentials et accorder l'accès au tableau de bord admin
2. WHEN un administrateur principal crée un modérateur, THEN le système SHALL assigner le rôle et les permissions appropriées
3. WHEN un utilisateur non-admin tente d'accéder aux fonctionnalités admin, THEN le système SHALL refuser l'accès et afficher un message d'erreur
4. WHEN un administrateur effectue une action sensible, THEN le système SHALL enregistrer l'action dans les logs avec timestamp et détails
5. WHEN les données sont modifiées, THEN le système SHALL créer une sauvegarde automatique dans MongoDB

### Requirement 12: Tableau de Bord Admin

**User Story:** En tant qu'administrateur, je veux consulter un tableau de bord avec les statistiques globales, afin de monitorer l'application.

#### Acceptance Criteria

1. WHEN un administrateur accède au tableau de bord, THEN le système SHALL afficher le nombre d'utilisateurs actifs
2. WHEN un administrateur consulte les statistiques, THEN le système SHALL afficher les joueurs les plus sélectionnés et les clubs les plus utilisés
3. WHEN un administrateur consulte les statistiques journalières, THEN le système SHALL afficher les activités du jour (connexions, transferts, créations de ligues)
4. WHEN un administrateur consulte la liste des utilisateurs, THEN le système SHALL afficher tous les utilisateurs avec options d'activation/désactivation
5. WHEN un administrateur consulte la liste des ligues, THEN le système SHALL afficher toutes les ligues avec options de suppression pour les ligues frauduleuses
