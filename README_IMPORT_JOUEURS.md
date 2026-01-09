# 🎯 Import des Joueurs - Guide Rapide

## 📁 Fichiers Créés

1. **`FORMAT_JSON_JOUEURS.md`** - Format détaillé avec toutes les explications
2. **`GUIDE_IMPORT_JOUEURS.md`** - Guide complet d'utilisation
3. **`src/main/resources/data/template_joueurs.json`** - Template vide à remplir
4. **`src/main/resources/data/joueurs_botola.json`** - Exemple avec quelques joueurs
5. **`src/main/java/com/example/fantasy/util/JsonJoueursImporter.java`** - Utilitaire d'import

---

## 🚀 Utilisation Rapide

### Étape 1: Prépare ton fichier JSON

Copie `template_joueurs.json` et renomme-le `joueurs_botola.json`, puis remplis-le:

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

### Étape 2: Compile le projet

```bash
mvn clean compile
```

### Étape 3: Importe les données

Ajoute dans `DataInitializer.java`:

```java
public void importJoueursFromJson() {
    JsonJoueursImporter importer = new JsonJoueursImporter();
    var result = importer.importFromJson("data/joueurs_botola.json");
    System.out.println(result.getSummary());
}
```

Appelle dans `initialize()`:

```java
public void initialize() {
    // ... code existant ...
    importJoueursFromJson();
}
```

### Étape 4: Lance l'application

```bash
mvn javafx:run
```

---

## ✅ Format JSON Minimal

```json
{
  "clubs": [
    {
      "nom": "Nom du Club",
      "ville": "Ville",
      "stade": "Stade",
      "joueurs": [
        {
          "nom": "Nom",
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

## 📋 Règles Importantes

✅ **Postes**: Exactement `GK`, `DEF`, `MID`, ou `ATT`
✅ **Numéros**: Entre 1 et 99, uniques par club
✅ **Âge**: Entre 16 et 45 ans
✅ **Valeur**: Nombre positif en MAD
✅ **Minimum**: 15 joueurs par club

---

## 💰 Valeurs Recommandées

| Poste | Minimum | Moyenne | Maximum |
|-------|---------|---------|---------|
| GK | 1.5M | 2M | 3M |
| DEF | 2M | 3.5M | 5M |
| MID | 3M | 5M | 7M |
| ATT | 4M | 6M | 8M |

---

## 🔧 Dépendances Ajoutées

Dans `pom.xml`:

```xml
<dependency>
    <groupId>com.google.code.gson</groupId>
    <artifactId>gson</artifactId>
    <version>2.10.1</version>
</dependency>
```

---

## 📊 Résultat Attendu

```
=== RÉSULTAT DE L'IMPORTATION ===
Statut: ✓ SUCCÈS
Clubs importés: 16
Joueurs importés: 352
```

---

## 🐛 Problèmes Courants

**Fichier introuvable**: Place le fichier dans `src/main/resources/data/`
**Poste invalide**: Utilise exactement `GK`, `DEF`, `MID`, `ATT`
**JSON invalide**: Valide sur https://jsonlint.com/

---

## 📚 Documentation Complète

- **`FORMAT_JSON_JOUEURS.md`** - Tous les détails du format
- **`GUIDE_IMPORT_JOUEURS.md`** - Guide complet avec exemples
