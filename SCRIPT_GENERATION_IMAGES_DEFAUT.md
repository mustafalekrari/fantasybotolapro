# Script de Génération d'Images Par Défaut

## 🎨 Création d'Images Par Défaut Simples

Voici comment créer rapidement des images par défaut pour votre application.

## Option 1 : Utiliser des Emojis/Icônes (Rapide)

### Pour `club_default.png`
1. Ouvrir un éditeur d'image (Paint, GIMP, Photoshop, Photopea)
2. Créer une image 200x200 pixels
3. Fond : Dégradé bleu (#3b82f6 → #1e40af)
4. Ajouter un emoji ⚽ ou 🏆 au centre (taille 100px)
5. Enregistrer en PNG

### Pour `player_default.png`
1. Créer une image 300x400 pixels
2. Fond : Dégradé gris (#64748b → #475569)
3. Ajouter un emoji 👤 ou ⚽ au centre (taille 150px)
4. Enregistrer en PNG

## Option 2 : Utiliser des Icônes SVG (Professionnel)

### Sources d'Icônes Gratuites
- **Heroicons** : https://heroicons.com/
- **Font Awesome** : https://fontawesome.com/
- **Material Icons** : https://fonts.google.com/icons
- **Flaticon** : https://www.flaticon.com/ (attribution requise)

### Conversion SVG → PNG
1. Télécharger l'icône SVG
2. Ouvrir sur https://svgtopng.com/
3. Définir la taille (200x200 ou 300x400)
4. Télécharger le PNG

## Option 3 : Utiliser un Générateur en Ligne

### Pour les Clubs
**Favicon Generator** : https://favicon.io/
1. Choisir "Text"
2. Entrer "⚽" ou "FC"
3. Choisir couleur de fond
4. Télécharger et renommer

### Pour les Joueurs
**UI Avatars** : https://ui-avatars.com/
```
https://ui-avatars.com/api/?name=Player&size=300&background=3b82f6&color=fff
```
1. Ouvrir l'URL dans le navigateur
2. Cliquer droit → Enregistrer l'image
3. Renommer en `player_default.png`

## Option 4 : Code HTML/CSS (Pour Développeurs)

### Créer une Image avec HTML Canvas

```html
<!DOCTYPE html>
<html>
<head>
    <title>Générateur d'Images</title>
</head>
<body>
    <canvas id="canvas" width="200" height="200"></canvas>
    <button onclick="downloadClubDefault()">Télécharger Club Default</button>
    
    <canvas id="canvas2" width="300" height="400"></canvas>
    <button onclick="downloadPlayerDefault()">Télécharger Player Default</button>

    <script>
        function downloadClubDefault() {
            const canvas = document.getElementById('canvas');
            const ctx = canvas.getContext('2d');
            
            // Dégradé de fond
            const gradient = ctx.createLinearGradient(0, 0, 0, 200);
            gradient.addColorStop(0, '#3b82f6');
            gradient.addColorStop(1, '#1e40af');
            ctx.fillStyle = gradient;
            ctx.fillRect(0, 0, 200, 200);
            
            // Cercle blanc
            ctx.fillStyle = 'white';
            ctx.beginPath();
            ctx.arc(100, 100, 60, 0, 2 * Math.PI);
            ctx.fill();
            
            // Texte
            ctx.fillStyle = '#1e40af';
            ctx.font = 'bold 60px Arial';
            ctx.textAlign = 'center';
            ctx.textBaseline = 'middle';
            ctx.fillText('⚽', 100, 100);
            
            // Télécharger
            const link = document.createElement('a');
            link.download = 'club_default.png';
            link.href = canvas.toDataURL();
            link.click();
        }
        
        function downloadPlayerDefault() {
            const canvas = document.getElementById('canvas2');
            const ctx = canvas.getContext('2d');
            
            // Dégradé de fond
            const gradient = ctx.createLinearGradient(0, 0, 0, 400);
            gradient.addColorStop(0, '#64748b');
            gradient.addColorStop(1, '#475569');
            ctx.fillStyle = gradient;
            ctx.fillRect(0, 0, 300, 400);
            
            // Cercle blanc
            ctx.fillStyle = 'white';
            ctx.beginPath();
            ctx.arc(150, 200, 80, 0, 2 * Math.PI);
            ctx.fill();
            
            // Texte
            ctx.fillStyle = '#475569';
            ctx.font = 'bold 80px Arial';
            ctx.textAlign = 'center';
            ctx.textBaseline = 'middle';
            ctx.fillText('👤', 150, 200);
            
            // Télécharger
            const link = document.createElement('a');
            link.download = 'player_default.png';
            link.href = canvas.toDataURL();
            link.click();
        }
    </script>
</body>
</html>
```

**Utilisation** :
1. Copier le code dans un fichier `generator.html`
2. Ouvrir dans un navigateur
3. Cliquer sur les boutons pour télécharger

## Option 5 : Utiliser ImageMagick (Ligne de Commande)

### Installation
```bash
# Mac
brew install imagemagick

# Ubuntu/Debian
sudo apt-get install imagemagick

# Windows
# Télécharger depuis https://imagemagick.org/
```

### Génération Club Default
```bash
convert -size 200x200 gradient:#3b82f6-#1e40af \
    -gravity center -pointsize 100 -fill white \
    -annotate +0+0 "⚽" \
    club_default.png
```

### Génération Player Default
```bash
convert -size 300x400 gradient:#64748b-#475569 \
    -gravity center -pointsize 120 -fill white \
    -annotate +0+0 "👤" \
    player_default.png
```

## 📦 Images Prêtes à l'Emploi

### Téléchargement Direct (Placeholder)

**Club Default** :
```
https://via.placeholder.com/200x200/3b82f6/ffffff?text=⚽
```

**Player Default** :
```
https://via.placeholder.com/300x400/64748b/ffffff?text=👤
```

1. Ouvrir l'URL dans le navigateur
2. Cliquer droit → Enregistrer l'image
3. Renommer et placer dans le bon dossier

## ✅ Vérification

Après avoir créé les images :

1. Placer dans `src/main/resources/images/default/`
2. Vérifier les noms : `club_default.png` et `player_default.png`
3. Relancer l'application
4. Les images par défaut devraient s'afficher

## 🎨 Personnalisation Avancée

### Couleurs Recommandées

**Clubs** :
- Fond : Dégradé bleu (#3b82f6 → #1e40af)
- Icône : Blanc (#ffffff)
- Alternative : Vert (#10b981 → #059669)

**Joueurs** :
- Fond : Dégradé gris (#64748b → #475569)
- Icône : Blanc (#ffffff)
- Alternative : Bleu foncé (#1e3a8a → #1e40af)

### Styles Alternatifs

1. **Minimaliste** : Fond uni + icône simple
2. **Moderne** : Dégradé + ombre portée
3. **Professionnel** : Fond blanc + icône colorée
4. **Ludique** : Couleurs vives + emoji

---

**Conseil** : Commencez par des images simples. Vous pourrez toujours les améliorer plus tard!
