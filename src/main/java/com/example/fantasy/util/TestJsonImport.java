package com.example.fantasy.util;

/**
 * Classe de test pour vérifier l'import JSON
 * Lance cette classe pour tester l'import sans démarrer toute l'application
 */
public class TestJsonImport {
    
    public static void main(String[] args) {
        System.out.println("=== TEST D'IMPORT JSON ===\n");
        
        try {
            // Créer l'importateur
            JsonJoueursImporter importer = new JsonJoueursImporter();
            
            // Importer depuis le fichier JSON
            System.out.println("📂 Lecture du fichier: data/joueurs_botola.json");
            JsonJoueursImporter.ImportResult result = importer.importFromJson("data/joueurs_botola.json");
            
            // Afficher le résultat
            System.out.println("\n" + result.getSummary());
            
            if (result.success) {
                System.out.println("\n✅ IMPORT RÉUSSI!");
                System.out.println("Tu peux maintenant lancer l'application avec: mvn javafx:run");
            } else {
                System.out.println("\n❌ ERREURS DÉTECTÉES");
                System.out.println("Vérifie le format de ton fichier JSON");
            }
            
        } catch (Exception e) {
            System.out.println("\n❌ ERREUR: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
