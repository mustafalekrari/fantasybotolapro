package com.example.fantasy.util;

import com.example.fantasy.model.Club;
import com.example.fantasy.model.Joueur;
import com.example.fantasy.repository.ClubRepository;
import com.example.fantasy.repository.JoueurRepository;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

/**
 * Utilitaire pour importer les joueurs depuis un fichier JSON
 */
public class JsonJoueursImporter {
    
    private ClubRepository clubRepository;
    private JoueurRepository joueurRepository;
    private Gson gson;
    
    public JsonJoueursImporter() {
        this.clubRepository = new ClubRepository();
        this.joueurRepository = new JoueurRepository();
        this.gson = new Gson();
    }
    
    /**
     * Importe les clubs et joueurs depuis un fichier JSON
     * @param jsonFilePath Chemin du fichier JSON dans resources (ex: "data/joueurs_botola.json")
     * @return Résultat de l'importation
     */
    public ImportResult importFromJson(String jsonFilePath) {
        ImportResult result = new ImportResult();
        
        try {
            // Charger le fichier JSON
            InputStream inputStream = getClass().getClassLoader().getResourceAsStream(jsonFilePath);
            if (inputStream == null) {
                result.addError("Fichier JSON introuvable: " + jsonFilePath);
                return result;
            }
            
            InputStreamReader reader = new InputStreamReader(inputStream, StandardCharsets.UTF_8);
            JsonObject root = gson.fromJson(reader, JsonObject.class);
            
            if (!root.has("clubs")) {
                result.addError("Le fichier JSON doit contenir un tableau 'clubs'");
                return result;
            }
            
            JsonArray clubs = root.getAsJsonArray("clubs");
            Map<String, String> clubIdMap = new HashMap<>();
            
            // Première passe: créer les clubs
            for (int i = 0; i < clubs.size(); i++) {
                JsonObject clubJson = clubs.get(i).getAsJsonObject();
                
                try {
                    String clubId = importClub(clubJson);
                    clubIdMap.put(clubJson.get("nom").getAsString(), clubId);
                    result.clubsImported++;
                } catch (Exception e) {
                    result.addError("Erreur lors de l'import du club: " + e.getMessage());
                }
            }
            
            // Deuxième passe: créer les joueurs
            for (int i = 0; i < clubs.size(); i++) {
                JsonObject clubJson = clubs.get(i).getAsJsonObject();
                String clubNom = clubJson.get("nom").getAsString();
                String clubId = clubIdMap.get(clubNom);
                
                if (clubId != null && clubJson.has("joueurs")) {
                    JsonArray joueurs = clubJson.getAsJsonArray("joueurs");
                    
                    for (int j = 0; j < joueurs.size(); j++) {
                        JsonObject joueurJson = joueurs.get(j).getAsJsonObject();
                        
                        try {
                            importJoueur(joueurJson, clubId, clubNom);
                            result.joueursImported++;
                        } catch (Exception e) {
                            result.addError("Erreur lors de l'import du joueur " + 
                                          joueurJson.get("nom").getAsString() + ": " + e.getMessage());
                        }
                    }
                }
            }
            
            result.success = true;
            
        } catch (Exception e) {
            result.addError("Erreur générale: " + e.getMessage());
            e.printStackTrace();
        }
        
        return result;
    }
    
    /**
     * Importe un club depuis JSON
     */
    private String importClub(JsonObject clubJson) {
        String nom = clubJson.get("nom").getAsString();
        String ville = clubJson.get("ville").getAsString();
        String stade = clubJson.get("stade").getAsString();
        String entraineur = clubJson.has("entraineur") ? clubJson.get("entraineur").getAsString() : "À définir";
        
        // Vérifier si le club existe déjà
        Club existingClub = clubRepository.findByNom(nom);
        if (existingClub != null) {
            System.out.println("Club déjà existant: " + nom);
            return existingClub.getId();
        }
        
        // Créer le nouveau club
        Club club = new Club(nom, ville, stade, entraineur);
        clubRepository.save(club);
        
        System.out.println("✓ Club créé: " + nom);
        return club.getId();
    }
    
    /**
     * Importe un joueur depuis JSON
     */
    private void importJoueur(JsonObject joueurJson, String clubId, String clubNom) {
        String nom = joueurJson.get("nom").getAsString();
        String prenom = joueurJson.get("prenom").getAsString();
        String poste = joueurJson.get("poste").getAsString();
        int numero = joueurJson.get("numero").getAsInt();
        int age = joueurJson.get("age").getAsInt();
        String nationalite = joueurJson.get("nationalite").getAsString();
        int valeurMarchande = joueurJson.get("valeurMarchande").getAsInt();
        
        // Validation
        if (!isValidPoste(poste)) {
            throw new IllegalArgumentException("Poste invalide: " + poste + ". Doit être GK, DEF, MID ou ATT");
        }
        
        if (numero < 1 || numero > 99) {
            throw new IllegalArgumentException("Numéro invalide: " + numero + ". Doit être entre 1 et 99");
        }
        
        if (age < 16 || age > 45) {
            throw new IllegalArgumentException("Âge invalide: " + age + ". Doit être entre 16 et 45");
        }
        
        if (valeurMarchande < 0) {
            throw new IllegalArgumentException("Valeur marchande invalide: " + valeurMarchande);
        }
        
        // Vérifier si le joueur existe déjà (même nom, prénom et club)
        Joueur existingJoueur = joueurRepository.findAll().stream()
            .filter(j -> j.getNom().equals(nom) && 
                        j.getPrenom().equals(prenom) && 
                        j.getClubId().equals(clubId))
            .findFirst()
            .orElse(null);
        
        if (existingJoueur != null) {
            System.out.println("  - Joueur déjà existant: " + prenom + " " + nom);
            return;
        }
        
        // Créer le nouveau joueur
        Joueur joueur = new Joueur(nom, prenom, clubId, poste, numero, age, nationalite, valeurMarchande);
        joueurRepository.save(joueur);
        
        System.out.println("  ✓ Joueur créé: " + prenom + " " + nom + " (" + poste + ") - " + clubNom);
    }
    
    /**
     * Vérifie si le poste est valide
     */
    private boolean isValidPoste(String poste) {
        return poste.equals("GK") || poste.equals("DEF") || 
               poste.equals("MID") || poste.equals("ATT");
    }
    
    /**
     * Classe pour stocker le résultat de l'importation
     */
    public static class ImportResult {
        public boolean success = false;
        public int clubsImported = 0;
        public int joueursImported = 0;
        public StringBuilder errors = new StringBuilder();
        
        public void addError(String error) {
            errors.append(error).append("\n");
        }
        
        public String getSummary() {
            StringBuilder summary = new StringBuilder();
            summary.append("=== RÉSULTAT DE L'IMPORTATION ===\n");
            summary.append("Statut: ").append(success ? "✓ SUCCÈS" : "✗ ÉCHEC").append("\n");
            summary.append("Clubs importés: ").append(clubsImported).append("\n");
            summary.append("Joueurs importés: ").append(joueursImported).append("\n");
            
            if (errors.length() > 0) {
                summary.append("\nERREURS:\n").append(errors.toString());
            }
            
            return summary.toString();
        }
        
        @Override
        public String toString() {
            return getSummary();
        }
    }
}
