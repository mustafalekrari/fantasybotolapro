# 🎯 Guide Complet - Import des Joueurs depuis JSON

## 📋 Vue d'Ensemble

Ce guide explique comment importer facilement tous les joueurs de la Botola Pro depuis un fichier JSON.

---

## 🚀 Étapes Rapides

### 1. Préparer le Fichier JSON

Crée un fichier `joueurs_botola.json` dans `src/main/resources/data/` avec ce format:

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
        }
      ]
    }
  ]
}
```

### 2. Compiler le Projet

```bash
mvn clean compile
```

### 3. Importer les Données

**Option A: Via Code Java**

Ajoute cette méthode dans `DataInitializer.java`:

```java
public void importJoueursFromJson() {
    JsonJoueursImporter importer = new JsonJoueursImporter();
    JsonJoueursImporter.ImportResult result = importer.importFromJson("data/joueurs_botola.json");
    System.out.println(result.getSummary());
}
```

Puis appelle-la dans la méthode `initialize()`:

```java
public void initialize() {
    // ... code existant ...
    
    // Importer les joueurs depuis JSON
    importJoueursFromJson();
}
```

**Option B: Via Admin Panel (Recommandé)**

Je vais créer un bouton dans l'admin panel pour importer facilement.

---

## 📝 Format JSON Détaillé

### Structure Complète

```json
{
  "clubs": [
    {
      "nom": "Nom du Club",           // Obligatoire
      "ville": "Ville",                // Obligatoire
      "stade": "Nom du Stade",         // Obligatoire
      "joueurs": [                     // Obligatoire (min 15 joueurs)
        {
          "nom": "Nom",                // Obligatoire
          "prenom": "Prénom",          // Obligatoire
          "poste": "GK|DEF|MID|ATT",   // Obligatoire (exactement ces valeurs)
          "numero": 1,                 // Obligatoire (1-99)
          "age": 25,                   // Obligatoire (16-45)
          "nationalite": "Maroc",      // Obligatoire
          "valeurMarchande": 5000000   // Obligatoire (en MAD)
        }
      ]
    }
  ]
}
```

### Règles de Validation

✅ **Postes acceptés**: `GK`, `DEF`, `MID`, `ATT` (exactement ces valeurs)
✅ **Numéros**: Entre 1 et 99, uniques par club
✅ **Âge**: Entre 16 et 45 ans
✅ **Valeur marchande**: Nombre positif en MAD
✅ **Minimum**: 15 joueurs par club (dont 2 gardiens minimum recommandé)

---

## 💰 Guide des Valeurs Marchandes

### Par Poste

| Poste | Minimum | Moyenne | Maximum | Stars |
|-------|---------|---------|---------|-------|
| GK | 1,500,000 | 2,000,000 | 3,000,000 | 4,000,000 |
| DEF | 2,000,000 | 3,500,000 | 5,000,000 | 7,000,000 |
| MID | 3,000,000 | 5,000,000 | 7,000,000 | 10,000,000 |
| ATT | 4,000,000 | 6,000,000 | 8,000,000 | 12,000,000 |

### Exemples de Profils

**Jeune Talent (18-22 ans)**
```json
{
  "nom": "Ezzalzouli",
  "prenom": "Abde",
  "poste": "ATT",
  "numero": 17,
  "age": 21,
  "nationalite": "Maroc",
  "valeurMarchande": 3000000
}
```

**Joueur Établi (23-28 ans)**
```json
{
  "nom": "Rahimi",
  "prenom": "Soufiane",
  "poste": "MID",
  "numero": 10,
  "age": 25,
  "nationalite": "Maroc",
  "valeurMarchande": 6000000
}
```

**Star de l'Équipe (25-30 ans)**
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

**Vétéran (30+ ans)**
```json
{
  "nom": "Boussoufa",
  "prenom": "Mbark",
  "poste": "MID",
  "numero": 8,
  "age": 34,
  "nationalite": "Maroc",
  "valeurMarchande": 4000000
}
```

---

## 🏆 Template pour les 16 Clubs de la Botola Pro

Voici un template complet avec tous les clubs:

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

## 🔧 Utilisation de l'Importateur

### Code Java

```java
// Créer l'importateur
JsonJoueursImporter importer = new JsonJoueursImporter();

// Importer depuis le fichier JSON
ImportResult result = importer.importFromJson("data/joueurs_botola.json");

// Afficher le résultat
System.out.println(result.getSummary());

// Vérifier le succès
if (result.success) {
    System.out.println("✓ Import réussi!");
    System.out.println("Clubs: " + result.clubsImported);
    System.out.println("Joueurs: " + result.joueursImported);
} else {
    System.out.println("✗ Erreurs lors de l'import:");
    System.out.println(result.errors.toString());
}
```

---

## ✅ Checklist Avant Import

- [ ] Fichier JSON placé dans `src/main/resources/data/`
- [ ] Syntaxe JSON valide (utilise un validateur en ligne)
- [ ] Tous les clubs ont au moins 15 joueurs
- [ ] Chaque club a au moins 2 gardiens (GK)
- [ ] Les postes sont exactement: GK, DEF, MID, ATT
- [ ] Les numéros sont entre 1 et 99
- [ ] Les numéros sont uniques par club
- [ ] Les âges sont entre 16 et 45
- [ ] Les valeurs marchandes sont raisonnables
- [ ] MongoDB est en cours d'exécution
- [ ] Le projet compile sans erreurs

---

## 🐛 Résolution des Problèmes

### Erreur: "Fichier JSON introuvable"
**Solution**: Vérifie que le fichier est dans `src/main/resources/data/joueurs_botola.json`

### Erreur: "Poste invalide"
**Solution**: Les postes doivent être exactement `GK`, `DEF`, `MID`, ou `ATT` (en majuscules)

### Erreur: "Numéro invalide"
**Solution**: Les numéros doivent être entre 1 et 99

### Erreur: "Club déjà existant"
**Info**: C'est normal, l'importateur ne crée pas de doublons

### Erreur: "Joueur déjà existant"
**Info**: C'est normal, l'importateur ne crée pas de doublons

---

## 📊 Résultat Attendu

Après un import réussi, tu verras:

```
=== RÉSULTAT DE L'IMPORTATION ===
Statut: ✓ SUCCÈS
Clubs importés: 16
Joueurs importés: 352

✓ Club créé: Raja Casablanca
  ✓ Joueur créé: Anas Zniti (GK) - Raja Casablanca
  ✓ Joueur créé: Mohsine Hafidi (DEF) - Raja Casablanca
  ...
```

---

## 🎯 Conseils Pro

1. **Commence petit**: Importe d'abord 2-3 clubs pour tester
2. **Valide ton JSON**: Utilise https://jsonlint.com/ avant d'importer
3. **Sauvegarde**: Garde une copie de ton fichier JSON
4. **Teste**: Vérifie dans l'admin panel que les joueurs sont bien importés
5. **Équilibre**: Assure-toi d'avoir assez de joueurs par poste pour créer des équipes

---

## 📞 Support

Si tu rencontres des problèmes:
1. Vérifie la console pour les messages d'erreur détaillés
2. Valide ton JSON avec un validateur en ligne
3. Vérifie que MongoDB est en cours d'exécution
4. Consulte le fichier `FORMAT_JSON_JOUEURS.md` pour plus de détails
