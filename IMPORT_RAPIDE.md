# 🚀 Import Rapide - Ton Fichier JSON

## ✅ Fichier Copié

Ton fichier `joueurs_botola.json` a été copié dans le projet:
```
src/main/resources/data/joueurs_botola.json (54KB)
```

---

## 🎯 3 Façons d'Importer

### Méthode 1: Import Automatique au Démarrage (Recommandé)

Le fichier sera importé automatiquement quand tu lances l'application:

```bash
mvn javafx:run
```

L'import se fait dans `DataInitializer.java` au démarrage.

---

### Méthode 2: Test d'Import Sans Lancer l'Application

Pour tester l'import sans lancer toute l'application:

```bash
mvn compile exec:java -Dexec.mainClass="com.example.fantasy.util.TestJsonImport"
```

Cela va:
- ✅ Vérifier que le JSON est valide
- ✅ Compter les clubs et joueurs
- ✅ Importer dans MongoDB
- ✅ Afficher un résumé

---

### Méthode 3: Import Manuel via Code

Si tu veux importer manuellement, ajoute ce code où tu veux:

```java
JsonJoueursImporter importer = new JsonJoueursImporter();
ImportResult result = importer.importFromJson("data/joueurs_botola.json");
System.out.println(result.getSummary());
```

---

## 📊 Résultat Attendu

Après l'import, tu devrais voir:

```
=== RÉSULTAT DE L'IMPORTATION ===
Statut: ✓ SUCCÈS
Clubs importés: 16
Joueurs importés: 240

✓ Club créé: Raja Casablanca
  ✓ Joueur créé: Anas Zniti (GK) - Raja Casablanca
  ✓ Joueur créé: Mohsine Hafidi (DEF) - Raja Casablanca
  ...
```

---

## 🔍 Vérifier l'Import

### Dans MongoDB

```bash
mongosh
use fantasy_football
db.clubs.countDocuments()      # Devrait afficher 16
db.joueurs.countDocuments()    # Devrait afficher 240
```

### Dans l'Application

1. Lance l'application: `mvn javafx:run`
2. Connecte-toi: `admin@test.com` / `password123`
3. Va dans "Admin Panel" → Onglet "Players"
4. Tu devrais voir tous tes joueurs

---

## 🐛 Si Ça Ne Marche Pas

### Erreur: "Fichier JSON introuvable"

Vérifie que le fichier est bien là:
```bash
ls -lh src/main/resources/data/joueurs_botola.json
```

### Erreur: "JSON invalide"

Valide ton JSON sur https://jsonlint.com/

### Erreur: "MongoDB connection failed"

Assure-toi que MongoDB est lancé:
```bash
brew services start mongodb-community
# ou
mongod
```

### Erreur: "Poste invalide"

Les postes doivent être exactement: `GK`, `DEF`, `MID`, `ATT`

---

## 📝 Format Attendu

Ton JSON doit avoir cette structure:

```json
{
  "clubs": [
    {
      "nom": "Raja Casablanca",
      "ville": "Casablanca",
      "stade": "Stade Mohamed V",
      "entraineur": "Nom Entraineur",  // Optionnel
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

---

## ✅ Checklist

- [x] Fichier copié dans `src/main/resources/data/`
- [ ] MongoDB est lancé
- [ ] Projet compilé: `mvn clean compile`
- [ ] Test d'import: `mvn compile exec:java -Dexec.mainClass="com.example.fantasy.util.TestJsonImport"`
- [ ] Lancer l'application: `mvn javafx:run`
- [ ] Vérifier dans l'admin panel

---

## 🎯 Commandes Rapides

```bash
# 1. Compiler
mvn clean compile

# 2. Tester l'import
mvn compile exec:java -Dexec.mainClass="com.example.fantasy.util.TestJsonImport"

# 3. Lancer l'application
mvn javafx:run
```

---

## 💡 Notes

- L'import ne crée pas de doublons (vérifie si club/joueur existe déjà)
- Si tu relances l'import, il affichera "déjà existant" pour les clubs/joueurs existants
- Les joueurs sont liés aux clubs par leur ID MongoDB
- Le champ `entraineur` est optionnel (valeur par défaut: "À définir")

---

## 🎉 Prochaines Étapes

Une fois l'import réussi:

1. ✅ Lance l'application
2. ✅ Connecte-toi en admin
3. ✅ Vérifie les clubs et joueurs dans l'admin panel
4. ✅ Crée une équipe fantasy avec les vrais joueurs!
5. ✅ Teste la création d'équipe tactique
6. ✅ Profite de ton application avec de vraies données!
