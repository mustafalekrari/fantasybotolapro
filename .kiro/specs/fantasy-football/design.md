# Design Document - Fantasy Football Botola Pro

## Overview

L'application Fantasy Football est une application desktop JavaFX permettant aux utilisateurs de créer des équipes virtuelles de joueurs de la Botola Pro, de participer à des ligues et de gagner des points selon les performances réelles. L'architecture utilise MongoDB pour la persistance des données et suit le pattern MVC avec séparation des couches.

## Architecture

### Architecture générale

```
┌─────────────────────────────────────────────────────────────┐
│                    Couche Présentation (JavaFX)             │
│  ┌──────────────┐  ┌──────────────┐  ┌──────────────┐      │
│  │   FXML UI    │  │  Controllers │  │   Scenes     │      │
│  └──────────────┘  └──────────────┘  └──────────────┘      │
└─────────────────────────────────────────────────────────────┘
                            ↓
┌─────────────────────────────────────────────────────────────┐
│                    Couche Métier (Services)                 │
│  ┌──────────────┐  ┌──────────────┐  ┌──────────────┐      │
│  │ AuthService  │  │ FantasyService│ │ LeagueService│      │
│  └──────────────┘  └──────────────┘  └──────────────┘      │
└─────────────────────────────────────────────────────────────┘
                            ↓
┌─────────────────────────────────────────────────────────────┐
│                    Couche Données (Repositories)            │
│  ┌──────────────┐  ┌──────────────┐  ┌──────────────┐      │
│  │ UserRepo     │  │ EquipeRepo   │  │ JoueurRepo   │      │
│  └──────────────┘  └──────────────┘  └──────────────┘      │
└─────────────────────────────────────────────────────────────┘
                            ↓
┌─────────────────────────────────────────────────────────────┐
│                    MongoDB Database                         │
│  Collections: users, equipes, joueurs, clubs, matchs, etc   │
└─────────────────────────────────────────────────────────────┘
```

## Components and Interfaces

### Modèles de Données

#### User
- id (ObjectId)
- email (String, unique)
- pseudo (String, unique)
- passwordHash (String)
- photo (String, URL)
- pointsTotal (Integer)
- classementGlobal (Integer)
- nombreLigues (Integer)
- role (String: USER, ADMIN, MODERATOR)
- dateCreation (Date)
- actif (Boolean)

#### Club
- id (ObjectId)
- nom (String)
- ville (String)
- stade (String)
- entraineur (String)
- logo (String, URL)
- effectif (List<Joueur>)

#### Joueur
- id (ObjectId)
- nom (String)
- prenom (String)
- club (ObjectId, référence Club)
- poste (String: GK, DEF, MID, ATT)
- numero (Integer)
- age (Integer)
- nationalite (String)
- valeurMarchande (Integer)
- statut (String: ACTIF, BLESSE, SUSPENDU)
- historique (List<Performance>)

#### EquipeFantasy
- id (ObjectId)
- utilisateur (ObjectId, référence User)
- nom (String)
- joueurs (List<ObjectId>, références Joueur)
- capitaine (ObjectId, référence Joueur)
- viceCaptaine (ObjectId, référence Joueur)
- budgetRestant (Integer)
- pointsTotal (Integer)
- dateCreation (Date)
- saison (String)

#### Match
- id (ObjectId)
- clubDomicile (ObjectId, référence Club)
- clubExterieur (ObjectId, référence Club)
- date (Date)
- heure (String)
- scoreDomicile (Integer)
- scoreExterieur (Integer)
- journee (Integer)
- saison (String)
- resultats (List<Resultat>)

#### Resultat
- joueur (ObjectId, référence Joueur)
- buts (Integer)
- passes (Integer)
- cartonsJaunes (Integer)
- cartonsRouges (Integer)
- minutesJouees (Integer)
- penaltyRate (Boolean)

#### Ligue
- id (ObjectId)
- nom (String)
- description (String)
- createur (ObjectId, référence User)
- type (String: PUBLIC, PRIVATE)
- codeInvitation (String, si PRIVATE)
- membres (List<ObjectId>, références User)
- dateCreation (Date)

### Services

#### AuthService
- register(email, pseudo, password): User
- login(email, password): User
- logout(userId): void
- resetPassword(email): void
- updateProfile(userId, data): User

#### FantasyService
- createEquipe(userId, joueurs): EquipeFantasy
- transfertJoueur(equipeId, joueurOut, joueurIn): EquipeFantasy
- calculerPoints(matchId): void
- getEquipeFantasy(userId): EquipeFantasy
- getClassement(): List<User>

#### LeagueService
- createLigue(nom, type, createur): Ligue
- joinLigue(userId, codeInvitation): Ligue
- getLigueClassement(ligueId): List<User>
- quitLigue(userId, ligueId): void

#### AdminService
- addClub(club): Club
- updateClub(clubId, data): Club
- deleteClub(clubId): void
- addJoueur(joueur): Joueur
- updateJoueur(joueurId, data): Joueur
- deleteJoueur(joueurId): void
- createMatch(match): Match
- addResultats(matchId, resultats): void
- createSaison(annee, dates): void
- closeSaison(saisonId): void

## Data Models

### Collections MongoDB

```javascript
// users
{
  _id: ObjectId,
  email: String,
  pseudo: String,
  passwordHash: String,
  photo: String,
  pointsTotal: Number,
  classementGlobal: Number,
  nombreLigues: Number,
  role: String,
  dateCreation: Date,
  actif: Boolean
}

// clubs
{
  _id: ObjectId,
  nom: String,
  ville: String,
  stade: String,
  entraineur: String,
  logo: String
}

// joueurs
{
  _id: ObjectId,
  nom: String,
  prenom: String,
  clubId: ObjectId,
  poste: String,
  numero: Number,
  age: Number,
  nationalite: String,
  valeurMarchande: Number,
  statut: String,
  historique: [
    {
      matchId: ObjectId,
      buts: Number,
      passes: Number,
      cartonsJaunes: Number,
      cartonsRouges: Number,
      minutesJouees: Number,
      penaltyRate: Boolean
    }
  ]
}

// equipes_fantasy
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

// matchs
{
  _id: ObjectId,
  clubDomicileId: ObjectId,
  clubExterieurId: ObjectId,
  date: Date,
  heure: String,
  scoreDomicile: Number,
  scoreExterieur: Number,
  journee: Number,
  saison: String,
  resultats: [
    {
      joueurId: ObjectId,
      buts: Number,
      passes: Number,
      cartonsJaunes: Number,
      cartonsRouges: Number,
      minutesJouees: Number,
      penaltyRate: Boolean
    }
  ]
}

// ligues
{
  _id: ObjectId,
  nom: String,
  description: String,
  createurId: ObjectId,
  type: String,
  codeInvitation: String,
  membres: [ObjectId],
  dateCreation: Date
}
```

## Correctness Properties

A property is a characteristic or behavior that should hold true across all valid executions of a system—essentially, a formal statement about what the system should do. Properties serve as the bridge between human-readable specifications and machine-verifiable correctness guarantees.

### Property 1: User Registration Persistence
*For any* new user registration with valid email, pseudo and password, after successful registration, querying the database should return a user with matching email and pseudo.
**Validates: Requirements 1.1**

### Property 2: Login Authentication
*For any* registered user with correct credentials, login should succeed and return the user object. For any user with incorrect credentials, login should fail and return null.
**Validates: Requirements 1.2, 1.3**

### Property 3: Club Creation and Retrieval
*For any* club created with name, city, stadium and coach, querying the database should return a club with identical attributes.
**Validates: Requirements 2.1**

### Property 4: Joueur-Club Association
*For any* joueur added to a club, the joueur's clubId should match the club's id, and the joueur should appear in the club's effectif list.
**Validates: Requirements 2.4**

### Property 5: Budget Constraint Enforcement
*For any* equipe fantasy creation, the sum of player values should not exceed the initial budget of 100M MAD.
**Validates: Requirements 3.2**

### Property 6: Position Constraint Enforcement
*For any* equipe fantasy, the count of joueurs by position should respect: GK=2, DEF=5, MID=5, ATT=3.
**Validates: Requirements 3.2**

### Property 7: Club Limit Constraint
*For any* equipe fantasy, no more than 3 joueurs from the same club should be present.
**Validates: Requirements 3.2**

### Property 8: Points Calculation - Goal
*For any* match where a joueur scores a goal, the fantasy team containing that joueur should gain exactly 5 points.
**Validates: Requirements 5.1**

### Property 9: Points Calculation - Assist
*For any* match where a joueur makes an assist, the fantasy team containing that joueur should gain exactly 3 points.
**Validates: Requirements 5.2**

### Property 10: Points Calculation - Clean Sheet
*For any* match where a team doesn't concede a goal, each defender and goalkeeper of that team in fantasy equipes should gain exactly 4 points.
**Validates: Requirements 5.3**

### Property 11: Points Calculation - Yellow Card
*For any* match where a joueur receives a yellow card, the fantasy team containing that joueur should lose exactly 1 point.
**Validates: Requirements 5.4**

### Property 12: Points Calculation - Red Card
*For any* match where a joueur receives a red card, the fantasy team containing that joueur should lose exactly 3 points.
**Validates: Requirements 5.5**

### Property 13: Points Calculation - Missed Penalty
*For any* match where a joueur misses a penalty, the fantasy team containing that joueur should lose exactly 2 points.
**Validates: Requirements 5.6**

### Property 14: Captain Points Multiplier
*For any* match where the captain scores a goal, the fantasy team should gain exactly 10 points (5 × 2).
**Validates: Requirements 5.7**

### Property 15: Transfer Deadline Enforcement
*For any* equipe fantasy, transfers should be allowed before the deadline and blocked after the deadline.
**Validates: Requirements 4.3**

### Property 16: Injured Player Replacement
*For any* joueur marked as injured or suspended, users should be able to replace that joueur with an available joueur.
**Validates: Requirements 4.4**

### Property 17: League Membership
*For any* user joining a private league with correct invitation code, the user should appear in the league's members list.
**Validates: Requirements 8.2, 8.3**

### Property 18: League Ranking Consistency
*For any* league, the ranking should be sorted by total points in descending order.
**Validates: Requirements 8.4**

### Property 19: Season Isolation
*For any* season, equipes and points from different seasons should not be mixed in calculations.
**Validates: Requirements 10.1**

### Property 20: Admin Access Control
*For any* non-admin user attempting to access admin functions, the system should deny access and return an error.
**Validates: Requirements 11.3**

## Error Handling

- **Authentication Errors**: Email/pseudo déjà existant, mot de passe faible, identifiants incorrects
- **Validation Errors**: Budget insuffisant, contraintes de composition violées, données invalides
- **Database Errors**: Connexion perdue, opération échouée, données corrompues
- **Business Logic Errors**: Deadline dépassée, joueur indisponible, ligue pleine

## Testing Strategy

### Unit Testing
- Tester les validations de budget et de composition
- Tester les calculs de points pour chaque type d'action
- Tester les contraintes de transfert et de deadline
- Tester les validations d'authentification

### Property-Based Testing
- Utiliser **fast-check** (JavaScript) ou **QuickCheck** (Haskell) pour générer des données aléatoires
- Tester que les propriétés de correctness sont respectées pour tous les cas
- Minimum 100 itérations par test
- Chaque test doit être tagué avec le numéro de la propriété

### Integration Testing
- Tester les workflows complets (inscription → création équipe → transfert → calcul points)
- Tester les interactions entre services
- Tester la persistance MongoDB

### Test Framework
- **JUnit 5** pour les tests unitaires
- **Testcontainers** pour MongoDB en environnement de test
- **Mockito** pour les mocks si nécessaire
