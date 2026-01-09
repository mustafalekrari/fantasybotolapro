package com.example.fantasy.util;

import com.example.fantasy.model.Club;
import com.example.fantasy.model.Joueur;
import com.example.fantasy.model.User;
import com.example.fantasy.repository.ClubRepository;
import com.example.fantasy.repository.JoueurRepository;
import com.example.fantasy.repository.UserRepository;
import org.mindrot.jbcrypt.BCrypt;

public class DataInitializer {
    private static UserRepository userRepository = new UserRepository();
    private static ClubRepository clubRepository = new ClubRepository();
    private static JoueurRepository joueurRepository = new JoueurRepository();

    public static void initializeData() {
        try {
            // Créer un compte admin de test
            createTestUser();
            
            // Importer les clubs et joueurs depuis JSON
            importJoueursFromJson();
            
            System.out.println("✓ Données initialisées avec succès!");
            System.out.println("Compte de test: admin@test.com / password123");
        } catch (Exception e) {
            System.out.println("Données déjà initialisées ou erreur: " + e.getMessage());
        }
    }
    
    private static void importJoueursFromJson() {
        try {
            System.out.println("\n=== IMPORT DES JOUEURS DEPUIS JSON ===");
            JsonJoueursImporter importer = new JsonJoueursImporter();
            JsonJoueursImporter.ImportResult result = importer.importFromJson("data/joueurs_botola.json");
            System.out.println(result.getSummary());
        } catch (Exception e) {
            System.out.println("Erreur lors de l'import JSON: " + e.getMessage());
            e.printStackTrace();
            // Si l'import JSON échoue, créer les clubs par défaut
            try {
                createClubs();
            } catch (Exception ex) {
                System.out.println("Erreur lors de la création des clubs par défaut: " + ex.getMessage());
            }
        }
    }

    private static void createTestUser() throws Exception {
        if (userRepository.findByEmail("admin@test.com") == null) {
            String passwordHash = BCrypt.hashpw("password123", BCrypt.gensalt());
            User admin = new User("admin@test.com", "admin", passwordHash);
            admin.setRole("ADMIN");
            userRepository.save(admin);
        }
    }

    private static void createClubs() throws Exception {
        String[][] clubsData = {
            {"Raja Casablanca", "Casablanca", "Stade Mohamed V", "Entraîneur Raja"},
            {"Wydad Casablanca", "Casablanca", "Stade Mohamed V", "Entraîneur Wydad"},
            {"FUS Rabat", "Rabat", "Stade Agadir", "Entraîneur FUS"},
            {"AS FAR", "Rabat", "Stade Moulay Abdellah", "Entraîneur FAR"},
            {"Difaa El Jadida", "El Jadida", "Stade El Jadida", "Entraîneur Difaa"},
            {"Moghreb Fes", "Fes", "Stade Moulay Abdellah", "Entraîneur Moghreb"},
            {"Hassania Agadir", "Agadir", "Stade Adrar", "Entraîneur Hassania"},
            {"Kawkab Marrakech", "Marrakech", "Stade El Harti", "Entraîneur Kawkab"},
            {"Ittihad Tanger", "Tanger", "Stade Saniat Rmel", "Entraîneur Ittihad"},
            {"Olympique Khouribga", "Khouribga", "Stade Moulay Abdellah", "Entraîneur Olympique"}
        };

        for (String[] clubData : clubsData) {
            if (clubRepository.findByNom(clubData[0]) == null) {
                Club club = new Club(clubData[0], clubData[1], clubData[2], clubData[3]);
                clubRepository.save(club);
                createJoueursForClub(club);
            }
        }
    }

    private static void createJoueursForClub(Club club) throws Exception {
        String[] prenoms = {"Ahmed", "Mohamed", "Hassan", "Ali", "Karim", "Youssef", "Samir", "Jamal", "Nabil", "Rachid", "Omar"};
        String[] noms = {"Ben Said", "El Kaddouri", "Bennani", "Bouhaddouz", "Dirar", "Hadj", "Saïdi", "Tiekoura", "Zouari", "Cheddira", "Amrabat"};
        String[] postes = {"GK", "DEF", "DEF", "DEF", "DEF", "MID", "MID", "MID", "ATT", "ATT", "ATT"};

        for (int i = 0; i < 11; i++) {
            String prenom = prenoms[i % prenoms.length];
            String nom = noms[i % noms.length];
            String poste = postes[i % postes.length];
            int numero = i + 1;
            int age = 20 + (i % 15);
            String nationalite = "Maroc";
            int valeur = 1000000 + (i * 500000);

            Joueur joueur = new Joueur(nom, prenom, club.getId(), poste, numero, age, nationalite, valeur);
            joueurRepository.save(joueur);
            club.addJoueurId(joueur.getId());
        }
        clubRepository.save(club);
    }
}
