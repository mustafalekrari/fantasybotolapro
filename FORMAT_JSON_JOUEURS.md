# 📋 Format JSON pour Importer les Joueurs de la Botola Pro

## 🎯 Structure du Fichier JSON

### Format Complet avec Explications

```json
{
  "clubs": [
    {
      "nom": "Nom du Club",
      "ville": "Ville du Club",
      "stade": "Nom du Stade",
      "joueurs": [
        {
          "nom": "Nom de famille",
          "prenom": "Prénom",
          "poste": "GK|DEF|MID|ATT",
          "numero": 1,
          "age": 25,
          "nationalite": "Maroc",
          "valeurMarchande": 5000000
        }
      ]
    }
  ]
}
```

---

## 📝 Détails des Champs

### Niveau Club
| Champ | Type | Obligatoire | Description | Exemple |
|-------|------|-------------|-------------|---------|
| `nom` | String | ✅ Oui | Nom complet du club | "Raja Casablanca" |
| `ville` | String | ✅ Oui | Ville du club | "Casablanca" |
| `stade` | String | ✅ Oui | Nom du stade | "Stade Mohamed V" |
| `joueurs` | Array | ✅ Oui | Liste des joueurs | [...] |

### Niveau Joueur
| Champ | Type | Obligatoire | Description | Exemple |
|-------|------|-------------|-------------|---------|
| `nom` | String | ✅ Oui | Nom de famille | "Rahimi" |
| `prenom` | String | ✅ Oui | Prénom | "Soufiane" |
| `poste` | String | ✅ Oui | Position (GK/DEF/MID/ATT) | "MID" |
| `numero` | Number | ✅ Oui | Numéro de maillot (1-99) | 10 |
| `age` | Number | ✅ Oui | Âge du joueur | 25 |
| `nationalite` | String | ✅ Oui | Nationalité | "Maroc" |
| `valeurMarchande` | Number | ✅ Oui | Valeur en MAD | 5000000 |

---

## 🎮 Valeurs Acceptées

### Postes (poste)
- `"GK"` - Gardien de but
- `"DEF"` - Défenseur
- `"MID"` - Milieu de terrain
- `"ATT"` - Attaquant

### Valeurs Marchandes Recommandées (en MAD)
- **Gardiens (GK)**: 1,500,000 - 3,000,000
- **Défenseurs (DEF)**: 2,000,000 - 5,000,000
- **Milieux (MID)**: 3,000,000 - 7,000,000
- **Attaquants (ATT)**: 4,000,000 - 10,000,000

⚠️ **Important**: Le budget total par équipe est de 100,000,000 MAD pour 15 joueurs.

---

## 📄 Exemple Complet pour un Club

```json
{
  "clubs": [
    {
      "nom": "Raja Casablanca",
      "ville": "Casablanca",
      "stade": "Stade Mohamed V",
      "joueurs": [
        {
          "nom": "Zniti",
          "prenom": "Anas",
          "poste": "GK",
          "numero": 1,
          "age": 28,
          "nationalite": "Maroc",
          "valeurMarchande": 2000000
        },
        {
          "nom": "Hafidi",
          "prenom": "Mohsine",
          "poste": "DEF",
          "numero": 4,
          "age": 26,
          "nationalite": "Maroc",
          "valeurMarchande": 3500000
        },
        {
          "nom": "Rahimi",
          "prenom": "Soufiane",
          "poste": "MID",
          "numero": 8,
          "age": 23,
          "nationalite": "Maroc",
          "valeurMarchande": 5000000
        },
        {
          "nom": "Bouzok",
          "prenom": "Hamza",
          "poste": "ATT",
          "numero": 9,
          "age": 27,
          "nationalite": "Maroc",
          "valeurMarchande": 6000000
        }
      ]
    }
  ]
}
```

---

## 🏆 Template pour Tous les Clubs de la Botola Pro

```json
{
  "clubs": [
    {
      "nom": "Raja Casablanca",
      "ville": "Casablanca",
      "stade": "Stade Mohamed V",
      "joueurs": []
    },
    {
      "nom": "Wydad Casablanca",
      "ville": "Casablanca",
      "stade": "Stade Mohamed V",
      "joueurs": []
    },
    {
      "nom": "FAR Rabat",
      "ville": "Rabat",
      "stade": "Stade Moulay Abdellah",
      "joueurs": []
    },
    {
      "nom": "Renaissance Berkane",
      "ville": "Berkane",
      "stade": "Stade Municipal de Berkane",
      "joueurs": []
    },
    {
      "nom": "Maghreb Fès",
      "ville": "Fès",
      "stade": "Complexe Sportif de Fès",
      "joueurs": []
    },
    {
      "nom": "Hassania Agadir",
      "ville": "Agadir",
      "stade": "Stade Adrar",
      "joueurs": []
    },
    {
      "nom": "Olympique Safi",
      "ville": "Safi",
      "stade": "Stade El Massira",
      "joueurs": []
    },
    {
      "nom": "Moghreb Tétouan",
      "ville": "Tétouan",
      "stade": "Stade Saniat Rmel",
      "joueurs": []
    },
    {
      "nom": "Ittihad Tanger",
      "ville": "Tanger",
      "stade": "Stade Ibn Batouta",
      "joueurs": []
    },
    {
      "nom": "Difaâ El Jadida",
      "ville": "El Jadida",
      "stade": "Stade El Abdi",
      "joueurs": []
    },
    {
      "nom": "Chabab Mohammedia",
      "ville": "Mohammedia",
      "stade": "Stade El Bachir",
      "joueurs": []
    },
    {
      "nom": "Youssoufia Berrechid",
      "ville": "Berrechid",
      "stade": "Stade Municipal de Berrechid",
      "joueurs": []
    },
    {
      "nom": "Rapide Oued Zem",
      "ville": "Oued Zem",
      "stade": "Stade Municipal d'Oued Zem",
      "joueurs": []
    },
    {
      "nom": "Wydad Fès",
      "ville": "Fès",
      "stade": "Complexe Sportif de Fès",
      "joueurs": []
    },
    {
      "nom": "Jeunesse Sportive Soualem",
      "ville": "Soualem",
      "stade": "Stade Municipal de Soualem",
      "joueurs": []
    },
    {
      "nom": "Chabab Riadi Salmi",
      "ville": "Salé",
      "stade": "Stade Boubker Ammar",
      "joueurs": []
    }
  ]
}
```

---

## ✅ Règles de Validation

### Obligatoires
- ✅ Chaque club doit avoir au minimum **15 joueurs**
- ✅ Chaque club doit avoir au minimum **2 gardiens (GK)**
- ✅ Les numéros de maillot doivent être uniques par club
- ✅ Les postes doivent être exactement: GK, DEF, MID, ou ATT

### Recommandations
- 📊 **Composition recommandée par club**:
  - 2-3 Gardiens (GK)
  - 6-8 Défenseurs (DEF)
  - 6-8 Milieux (MID)
  - 4-6 Attaquants (ATT)
  - **Total**: 20-25 joueurs par club

- 💰 **Valeurs marchandes**:
  - Moyenne par joueur: 3,000,000 - 5,000,000 MAD
  - Stars du club: 8,000,000 - 12,000,000 MAD
  - Jeunes talents: 1,500,000 - 3,000,000 MAD

---

## 🔧 Exemple de Joueur Complet

```json
{
  "nom": "En-Nesyri",
  "prenom": "Youssef",
  "poste": "ATT",
  "numero": 9,
  "age": 26,
  "nationalite": "Maroc",
  "valeurMarchande": 10000000
}
```

---

## 📍 Où Placer le Fichier

Place ton fichier JSON ici:
```
src/main/resources/data/joueurs_botola.json
```

---

## 🚀 Comment Importer les Données

Une fois ton fichier JSON prêt, utilise l'utilitaire d'importation que je vais créer:

```java
// Dans DataInitializer ou via l'admin panel
JsonJoueursImporter importer = new JsonJoueursImporter();
importer.importFromJson("data/joueurs_botola.json");
```

---

## 💡 Conseils

1. **Commence petit**: Importe d'abord 2-3 clubs pour tester
2. **Vérifie les valeurs**: Assure-toi que les valeurs marchandes permettent de créer des équipes
3. **Numéros uniques**: Vérifie que chaque joueur d'un club a un numéro unique
4. **Postes équilibrés**: Assure-toi d'avoir assez de joueurs par poste
5. **Validation JSON**: Utilise un validateur JSON en ligne avant d'importer

---

## 🐛 Erreurs Courantes

### ❌ Erreur: Poste invalide
```json
"poste": "Attaquant"  // ❌ INCORRECT
"poste": "ATT"        // ✅ CORRECT
```

### ❌ Erreur: Valeur marchande trop élevée
```json
"valeurMarchande": 100000000  // ❌ Trop élevé (budget total = 100M)
"valeurMarchande": 5000000    // ✅ Raisonnable
```

### ❌ Erreur: Numéro invalide
```json
"numero": 0    // ❌ Doit être >= 1
"numero": 100  // ❌ Doit être <= 99
"numero": 10   // ✅ CORRECT
```

---

## 📊 Statistiques Recommandées

Pour une base de données équilibrée:
- **16 clubs** × **22 joueurs** = **352 joueurs** au total
- **Répartition par poste**:
  - GK: ~15% (53 joueurs)
  - DEF: ~35% (123 joueurs)
  - MID: ~35% (123 joueurs)
  - ATT: ~15% (53 joueurs)

---

## 🎯 Checklist Avant Import

- [ ] Fichier JSON valide (pas d'erreurs de syntaxe)
- [ ] Tous les clubs ont au moins 15 joueurs
- [ ] Chaque club a au moins 2 gardiens
- [ ] Les numéros sont uniques par club
- [ ] Les postes sont GK, DEF, MID, ou ATT
- [ ] Les valeurs marchandes sont raisonnables
- [ ] Les âges sont réalistes (18-40 ans)
- [ ] Le fichier est placé dans `src/main/resources/data/`
