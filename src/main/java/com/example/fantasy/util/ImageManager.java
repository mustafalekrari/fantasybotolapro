package com.example.fantasy.util;

import javafx.scene.image.Image;
import java.io.InputStream;

public class ImageManager {
    
    private static final String CLUBS_PATH = "/images/clubs/";
    private static final String JOUEURS_PATH = "/images/joueurs/";
    private static final String DEFAULT_PATH = "/images/default/";
    
    private static final Image DEFAULT_CLUB_LOGO;
    private static final Image DEFAULT_PLAYER_PHOTO;
    
    static {
        // Charger les images par défaut
        DEFAULT_CLUB_LOGO = loadDefaultClubLogo();
        DEFAULT_PLAYER_PHOTO = loadDefaultPlayerPhoto();
    }
    
    /**
     * Récupère le logo d'un club
     * @param clubName Nom du club
     * @return Image du logo ou image par défaut
     */
    public static Image getClubLogo(String clubName) {
        if (clubName == null || clubName.isEmpty()) {
            return DEFAULT_CLUB_LOGO;
        }
        
        try {
            // Normaliser le nom du fichier (enlever espaces, accents, etc.)
            String fileName = normalizeFileName(clubName) + ".png";
            InputStream stream = ImageManager.class.getResourceAsStream(CLUBS_PATH + fileName);
            
            if (stream != null) {
                return new Image(stream);
            }
        } catch (Exception e) {
            System.out.println("Logo non trouvé pour: " + clubName);
        }
        
        return DEFAULT_CLUB_LOGO;
    }
    
    /**
     * Récupère la photo d'un joueur
     * @param joueurId ID du joueur
     * @return Image de la photo ou image par défaut
     */
    public static Image getPlayerPhoto(String joueurId) {
        if (joueurId == null || joueurId.isEmpty()) {
            return DEFAULT_PLAYER_PHOTO;
        }
        
        try {
            String fileName = joueurId + ".png";
            InputStream stream = ImageManager.class.getResourceAsStream(JOUEURS_PATH + fileName);
            
            if (stream != null) {
                return new Image(stream);
            }
        } catch (Exception e) {
            System.out.println("Photo non trouvée pour joueur ID: " + joueurId);
        }
        
        return DEFAULT_PLAYER_PHOTO;
    }
    
    /**
     * Récupère la photo d'un joueur par nom
     * @param prenom Prénom du joueur
     * @param nom Nom du joueur
     * @return Image de la photo ou image par défaut
     */
    public static Image getPlayerPhotoByName(String prenom, String nom) {
        if (prenom == null || nom == null) {
            return DEFAULT_PLAYER_PHOTO;
        }
        
        try {
            String fileName = normalizeFileName(prenom + "_" + nom) + ".png";
            InputStream stream = ImageManager.class.getResourceAsStream(JOUEURS_PATH + fileName);
            
            if (stream != null) {
                return new Image(stream);
            }
        } catch (Exception e) {
            System.out.println("Photo non trouvée pour: " + prenom + " " + nom);
        }
        
        return DEFAULT_PLAYER_PHOTO;
    }
    
    /**
     * Charge l'image par défaut pour les clubs
     */
    private static Image loadDefaultClubLogo() {
        try {
            InputStream stream = ImageManager.class.getResourceAsStream(DEFAULT_PATH + "club_default.png");
            if (stream != null) {
                return new Image(stream);
            }
        } catch (Exception e) {
            System.out.println("Image par défaut club non trouvée");
        }
        // Retourner une image vide si aucune image par défaut n'est trouvée
        return null;
    }
    
    /**
     * Charge l'image par défaut pour les joueurs
     */
    private static Image loadDefaultPlayerPhoto() {
        try {
            InputStream stream = ImageManager.class.getResourceAsStream(DEFAULT_PATH + "player_default.png");
            if (stream != null) {
                return new Image(stream);
            }
        } catch (Exception e) {
            System.out.println("Image par défaut joueur non trouvée");
        }
        // Retourner une image vide si aucune image par défaut n'est trouvée
        return null;
    }
    
    /**
     * Normalise un nom de fichier (enlève espaces, accents, caractères spéciaux)
     */
    private static String normalizeFileName(String name) {
        return name.toLowerCase()
                .replaceAll("[àáâãäå]", "a")
                .replaceAll("[èéêë]", "e")
                .replaceAll("[ìíîï]", "i")
                .replaceAll("[òóôõö]", "o")
                .replaceAll("[ùúûü]", "u")
                .replaceAll("[ç]", "c")
                .replaceAll("[^a-z0-9_]", "_")
                .replaceAll("_+", "_")
                .replaceAll("^_|_$", "");
    }
    
    /**
     * Vérifie si une image existe pour un club
     */
    public static boolean hasClubLogo(String clubName) {
        if (clubName == null || clubName.isEmpty()) {
            return false;
        }
        
        String fileName = normalizeFileName(clubName) + ".png";
        InputStream stream = ImageManager.class.getResourceAsStream(CLUBS_PATH + fileName);
        return stream != null;
    }
    
    /**
     * Vérifie si une image existe pour un joueur
     */
    public static boolean hasPlayerPhoto(String joueurId) {
        if (joueurId == null || joueurId.isEmpty()) {
            return false;
        }
        
        String fileName = joueurId + ".png";
        InputStream stream = ImageManager.class.getResourceAsStream(JOUEURS_PATH + fileName);
        return stream != null;
    }
}
