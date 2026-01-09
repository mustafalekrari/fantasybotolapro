# Création d'Équipe Tactique - Système de Postes Cliquables

## 🎯 Concept

Interface de création d'équipe avec **11 postes cliquables sur un terrain de football**. Chaque clic ouvre un dialog pour choisir un joueur pour ce poste spécifique.

## ⚽ Formation: 1-4-3-3

### Disposition sur le Terrain
```
                    ATT1    ATT2    ATT3
                    
                MID1        MID2        MID3
                
        DEF1        DEF2        DEF3        DEF4
        
                        GK1
```

### Composition
- **1 Gardien** (GK)
- **4 Défenseurs** (DEF)
- **3 Milieux** (MID)
- **3 Attaquants** (ATT)
- **4 Remplaçants** (SUB)

## 🎨 Interface

### Terrain de Football
- Fond vert avec lignes blanches
- 11 cercles blancs cliquables
- Effet hover (agrandissement + changement couleur)
- Label du poste au-dessus
- Nom du joueur en dessous

### États des Postes

#### Vide (Non rempli)
- Cercle blanc avec "+"
- Bordure bleue
- Texte: "Cliquez pour choisir"

#### Rempli
- Cercle blanc avec initiales du joueur
- Bordure verte
- Nom du joueur affiché
- Hover: Bordure rouge (pour retirer)

### Panneau Droit

#### Statistiques
- **Budget**: Barre de progression + Label
- **Titulaires**: 0/11 avec barre

#### Remplaçants (4 slots)
- 4 zones cliquables horizontales
- Numérotées 1 à 4
- Même système de sélection
- Peuvent être de n'importe quel poste

#### Règles
- 11 titulaires + 4 remplaçants
- Budget 100M MAD
- Max 3 joueurs par club
- Formation 1-4-3-3

## 🔄 Workflow Utilisateur

### Étape 1: Nom de l'Équipe
- Entrer le nom dans le champ

### Étape 2: Sélectionner les Titulaires
1. **Cliquer sur un poste** (ex: GK1)
2. **Dialog s'ouvre** avec joueurs disponibles pour ce poste
3. **Grille de cartes** (3 colonnes)
4. **Cliquer sur un joueur** pour le sélectionner
5. **Cliquer "Sélectionner"**
6. Le joueur apparaît sur le terrain

### Étape 3: Sélectionner les Remplaçants
1. **Cliquer sur un slot remplaçant** (SUB1-4)
2. **Dialog s'ouvre** avec TOUS les joueurs disponibles
3. **Sélectionner un joueur**
4. Il apparaît dans la liste des remplaçants

### Étape 4: Valider
- Vérifier que les 15 postes sont remplis
- Cliquer sur "✓ Valider l'Équipe"

## 🎴 Dialog de Sélection

### Contenu
- **Titre**: "Sélectionner un Joueur"
- **Sous-titre**: "Choisissez un [POSTE]"
- **Grille**: 3 colonnes de cartes joueurs
- **Scroll**: Vertical si beaucoup de joueurs

### Cartes Joueurs
- Avatar avec initiales
- Nom complet
- Badges: Numéro + Poste
- Club
- Valeur marchande
- **Clic**: Sélection (bordure verte)

### Boutons
- **"Sélectionner"**: Valide le choix
- **"Retirer"**: Retire le joueur actuel du poste
- **"Annuler"**: Ferme sans action

## ✅ Validations

### Filtrage Automatique
Les joueurs affichés dans le dialog sont filtrés par:
1. **Poste**: Uniquement le poste demandé (sauf remplaçants)
2. **Statut**: Uniquement ACTIF
3. **Déjà sélectionné**: Exclus
4. **Budget**: Uniquement ceux qu'on peut se permettre
5. **Limite club**: Exclus si club a déjà 3 joueurs

### Vérifications Finales
Avant de créer l'équipe:
- ✓ Nom renseigné
- ✓ 11 titulaires remplis
- ✓ 4 remplaçants remplis
- ✓ Budget respecté
- ✓ Limite club respectée

## 🎨 Styles CSS

### Postes Cliquables
```css
.position-slot - Conteneur du poste
.player-slot - Cercle cliquable
.player-slot:hover - Effet hover
.player-slot-filled - Poste rempli
```

### Remplaçants
```css
.substitute-slot - Slot remplaçant
.substitute-slot:hover - Hover
.substitute-slot-filled - Rempli
```

## 🔄 Gestion de l'État

### Map des Positions
```java
Map<String, String> positionPlayers
// "gk1" -> "joueurId123"
// "def1" -> "joueurId456"
// ...
// "sub1" -> "joueurId789"
```

### Compteurs
- `budgetRemaining`: Budget disponible
- `clubCount`: Nombre de joueurs par club
- `startersCount`: Nombre de titulaires (0-11)

## 🎯 Avantages

### Pour l'Utilisateur
1. **Visuel**: Voit directement la formation
2. **Intuitif**: Clic sur poste = choisir joueur
3. **Guidé**: Filtrage automatique par poste
4. **Flexible**: Peut changer n'importe quel joueur
5. **Clair**: Distinction titulaires/remplaçants

### Pour le Développeur
1. **Validation**: Impossible de mettre mauvais poste
2. **Logique**: Séparation claire titulaires/remplaçants
3. **Maintenable**: Code modulaire
4. **Extensible**: Facile d'ajouter formations

## 🔄 Modification d'un Joueur

### Pour Changer un Joueur
1. **Re-cliquer sur le poste**
2. **Dialog s'ouvre** avec joueurs disponibles
3. **Sélectionner nouveau joueur** OU **Cliquer "Retirer"**
4. L'ancien est remplacé/retiré
5. Budget et compteurs mis à jour

## 📊 Affichage sur le Terrain

### Poste Vide
```
    GK
    ⭕ +
  Cliquez
```

### Poste Rempli
```
    GK
    ⭕ AB
  A. Ben Said
```

## 🎨 Couleurs

### Bordures
- **Vide**: Bleu (#3b82f6)
- **Hover vide**: Vert (#10b981)
- **Rempli**: Vert (#10b981)
- **Hover rempli**: Rouge (#ef4444) - pour retirer

### Fond
- **Terrain**: Vert dégradé
- **Cercles**: Blanc avec transparence
- **Remplaçants**: Blanc

## 🚀 Intégration

### Navigation
- **Depuis**: Dashboard, Navbar
- **Méthode**: `SceneManager.showCreateEquipeTacticalScene()`
- **Après création**: Retour au Dashboard

### Données
- Chargement des joueurs par poste
- Filtrage côté client
- Validation en temps réel

## 🎉 Résultat Final

Une interface tactique moderne qui:
- ✅ Affiche un vrai terrain de football
- ✅ Permet de cliquer sur chaque poste
- ✅ Filtre automatiquement par poste
- ✅ Distingue titulaires et remplaçants
- ✅ Valide la formation (1-4-3-3)
- ✅ Respecte toutes les contraintes
- ✅ Offre une expérience intuitive

Exactement comme dans les vrais jeux de fantasy football! ⚽🎮
