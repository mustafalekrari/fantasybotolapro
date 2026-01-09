# Guide de Test - Sélection des Titulaires

## 🚀 Comment Tester les Nouvelles Fonctionnalités

### Prérequis
1. MongoDB doit être en cours d'exécution
2. L'application doit être compilée: `mvn clean compile`
3. Lancer l'application: `mvn javafx:run`

---

## Test 1: Création d'Équipe avec Formation Tactique

### Étapes:
1. **Connexion**
   - Email: `admin@test.com`
   - Mot de passe: `password123`

2. **Navigation**
   - Cliquer sur "Créer Mon Équipe - Formation Tactique" dans le menu

3. **Sélection des Titulaires (11 joueurs)**
   - Cliquer sur le poste GK (gardien)
   - Un panneau s'affiche à droite avec les gardiens disponibles
   - Sélectionner un gardien
   - Le panneau se ferme et le gardien apparaît sur le terrain
   - Répéter pour les 4 défenseurs (DEF)
   - Répéter pour les 3 milieux (MID)
   - Répéter pour les 3 attaquants (ATT)

4. **Sélection des Remplaçants (4 joueurs)**
   - Dans le panneau de droite, cliquer sur "Remplaçant 1"
   - Sélectionner un joueur (n'importe quel poste)
   - Répéter pour les 3 autres remplaçants

5. **Validation**
   - Entrer un nom pour l'équipe (ex: "Mon Équipe Test")
   - Vérifier que le budget est respecté (barre verte)
   - Vérifier que 11/11 titulaires sont sélectionnés
   - Cliquer sur "✓ Valider l'Équipe"
   - Message de succès doit s'afficher

### Points à Vérifier:
✅ Le terrain reste visible en arrière-plan pendant la sélection
✅ Le panneau de sélection s'affiche à droite
✅ La recherche de joueurs fonctionne
✅ Les joueurs déjà sélectionnés ne sont plus disponibles
✅ Le budget se met à jour en temps réel
✅ Le compteur de titulaires se met à jour (0/11 → 11/11)
✅ Le bouton "Retirer le joueur actuel" fonctionne
✅ Impossible de valider avec moins de 15 joueurs

---

## Test 2: Modification des Titulaires dans "Voir Mon Équipe"

### Étapes:
1. **Navigation**
   - Aller dans "Voir Mon Équipe" depuis le menu

2. **Affichage Initial**
   - Vérifier que les 11 titulaires s'affichent sur le terrain
   - Vérifier que les 4 remplaçants s'affichent en bas

3. **Mode Édition**
   - Cliquer sur "Modifier les Titulaires"
   - Les postes deviennent cliquables avec un effet hover

4. **Changement d'un Titulaire**
   - Cliquer sur un poste (ex: un défenseur)
   - Le panneau de sélection s'affiche
   - Sélectionner un autre joueur du même poste
   - Le terrain se met à jour immédiatement
   - Le joueur remplacé passe dans les remplaçants

5. **Validation**
   - Cliquer sur "Valider les Titulaires"
   - Message de succès doit s'afficher
   - Les modifications sont sauvegardées

6. **Vérification de la Persistance**
   - Quitter "Voir Mon Équipe"
   - Y retourner
   - Vérifier que les modifications sont conservées

### Points à Vérifier:
✅ Les postes sont cliquables en mode édition
✅ Le panneau affiche uniquement les joueurs du poste sélectionné
✅ Les joueurs déjà titulaires sont marqués "Déjà sélectionné"
✅ Le terrain se met à jour en temps réel
✅ Les remplaçants se mettent à jour automatiquement
✅ Les modifications sont sauvegardées en base de données
✅ Le rechargement affiche les bonnes positions

---

## Test 3: Compatibilité avec Anciennes Équipes

### Étapes:
1. **Créer une équipe avec l'ancien système**
   - Utiliser "Créer Mon Équipe" (vue améliorée, pas tactique)
   - Sélectionner 15 joueurs
   - Valider

2. **Voir l'équipe**
   - Aller dans "Voir Mon Équipe"
   - Vérifier que les joueurs s'affichent groupés par poste
   - Pas de positions spécifiques définies

3. **Définir les positions**
   - Cliquer sur "Modifier les Titulaires"
   - Sélectionner les 11 titulaires
   - Valider

4. **Vérification**
   - Les positions sont maintenant définies
   - L'affichage utilise les positions définies

### Points à Vérifier:
✅ Les anciennes équipes s'affichent correctement
✅ Possibilité de définir les positions après coup
✅ Pas d'erreur lors du chargement d'anciennes équipes

---

## Test 4: Validation des Règles

### Test 4.1: Budget Insuffisant
1. Sélectionner des joueurs très chers
2. Essayer de dépasser 100M MAD
3. Les joueurs trop chers ne doivent pas être disponibles

### Test 4.2: Limite par Club
1. Sélectionner 3 joueurs du même club
2. Essayer d'en sélectionner un 4ème
3. Le 4ème joueur ne doit pas être disponible

### Test 4.3: Validation Incomplète
1. Sélectionner seulement 10 titulaires
2. Essayer de valider
3. Message d'erreur: "Vous devez remplir les 11 postes titulaires"

### Test 4.4: Poste Incorrect
1. En mode édition, cliquer sur un poste DEF
2. Vérifier que seuls les défenseurs sont proposés
3. Pas de gardiens, milieux ou attaquants dans la liste

---

## Test 5: Interface Utilisateur

### Test 5.1: Overlay
1. Ouvrir le panneau de sélection
2. Cliquer sur la zone sombre à gauche
3. Le panneau doit se fermer

### Test 5.2: Recherche
1. Ouvrir le panneau de sélection
2. Taper un nom de joueur dans la recherche
3. La liste se filtre en temps réel

### Test 5.3: Bouton Fermer
1. Ouvrir le panneau de sélection
2. Cliquer sur le bouton "✗" en haut à droite
3. Le panneau doit se fermer

### Test 5.4: Hover Effects
1. Survoler les postes cliquables
2. Vérifier l'effet de survol (changement de couleur)
3. Survoler les cartes de joueurs
4. Vérifier l'effet de survol

---

## 🐛 Problèmes Connus et Solutions

### Problème: Le panneau ne s'affiche pas
**Solution**: Vérifier que `selectionPanel` est bien défini dans le FXML avec `fx:id="selectionPanel"`

### Problème: Les positions ne sont pas sauvegardées
**Solution**: Vérifier que MongoDB est en cours d'exécution et que la connexion fonctionne

### Problème: Les joueurs ne s'affichent pas
**Solution**: Vérifier que des joueurs existent dans la base de données (DataInitializer doit avoir été exécuté)

### Problème: Erreur de compilation
**Solution**: Vérifier que tous les imports sont présents (Map, HashMap, StackPane, Priority)

---

## 📊 Résultats Attendus

### Après Test 1:
- Une équipe est créée avec 11 titulaires + 4 remplaçants
- Les positions sont sauvegardées dans MongoDB
- L'équipe s'affiche correctement dans "Voir Mon Équipe"

### Après Test 2:
- Les titulaires peuvent être modifiés
- Les modifications sont sauvegardées
- Les remplaçants se mettent à jour automatiquement

### Après Test 3:
- Les anciennes équipes fonctionnent toujours
- Possibilité de définir les positions après coup

### Après Test 4:
- Toutes les règles sont respectées
- Messages d'erreur appropriés

### Après Test 5:
- Interface fluide et réactive
- Bonne expérience utilisateur

---

## 🎯 Checklist Complète

- [ ] Création d'équipe tactique fonctionne
- [ ] Sélection des 11 titulaires fonctionne
- [ ] Sélection des 4 remplaçants fonctionne
- [ ] Overlay s'affiche correctement
- [ ] Recherche de joueurs fonctionne
- [ ] Budget est respecté
- [ ] Limite par club est respectée
- [ ] Validation fonctionne
- [ ] Sauvegarde en base de données fonctionne
- [ ] Modification des titulaires fonctionne
- [ ] Affichage des positions fonctionne
- [ ] Remplaçants se mettent à jour
- [ ] Persistance des données fonctionne
- [ ] Compatibilité avec anciennes équipes
- [ ] Tous les effets visuels fonctionnent
- [ ] Aucune erreur de compilation
- [ ] Aucune erreur d'exécution

---

## 📝 Notes

- Tous les tests doivent être effectués avec MongoDB en cours d'exécution
- Les données de test sont créées par `DataInitializer`
- Les styles CSS sont dans `src/main/resources/com/example/fantasy/styles/main.css`
- Les vues FXML sont dans `src/main/resources/com/example/fantasy/`

---

## 🚀 Commandes Utiles

```bash
# Compiler
mvn clean compile

# Lancer l'application
mvn javafx:run

# Nettoyer et recompiler
mvn clean install

# Vérifier les erreurs
mvn clean compile -X
```
