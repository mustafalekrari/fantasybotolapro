package com.example.fantasy.repository;

import com.example.fantasy.db.MongoDBConnection;
import com.example.fantasy.model.EquipeFantasy;
import com.mongodb.client.MongoCollection;
import org.bson.Document;
import org.bson.types.ObjectId;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class EquipeFantasyRepository {
    private MongoCollection<Document> collection;

    public EquipeFantasyRepository() {
        this.collection = MongoDBConnection.getDatabase().getCollection("equipes_fantasy");
    }

    public void save(EquipeFantasy equipe) {
        Document doc = new Document()
                .append("utilisateurId", equipe.getUtilisateurId())
                .append("nom", equipe.getNom())
                .append("joueurIds", equipe.getJoueurIds())
                .append("capitaineId", equipe.getCapitaineId())
                .append("viceCaptaineId", equipe.getViceCaptaineId())
                .append("budgetRestant", equipe.getBudgetRestant())
                .append("pointsTotal", equipe.getPointsTotal())
                .append("dateCreation", equipe.getDateCreation())
                .append("saison", equipe.getSaison())
                .append("starterPositions", equipe.getStarterPositions());

        if (equipe.getId() == null) {
            collection.insertOne(doc);
            equipe.setId(doc.getObjectId("_id").toString());
        } else {
            collection.updateOne(
                    new Document("_id", new ObjectId(equipe.getId())),
                    new Document("$set", doc)
            );
        }
    }

    public void delete(String equipeId) {
        collection.deleteOne(new Document("_id", new ObjectId(equipeId)));
    }

    public EquipeFantasy findById(String equipeId) {
        Document doc = collection.find(new Document("_id", new ObjectId(equipeId))).first();
        return docToEquipe(doc);
    }

    public EquipeFantasy findByUtilisateurId(String utilisateurId) {
        Document doc = collection.find(new Document("utilisateurId", utilisateurId)).first();
        return docToEquipe(doc);
    }

    public List<EquipeFantasy> findAll() {
        List<EquipeFantasy> equipes = new ArrayList<>();
        for (Document doc : collection.find()) {
            equipes.add(docToEquipe(doc));
        }
        return equipes;
    }

    public List<EquipeFantasy> findBySaison(String saison) {
        List<EquipeFantasy> equipes = new ArrayList<>();
        for (Document doc : collection.find(new Document("saison", saison))) {
            equipes.add(docToEquipe(doc));
        }
        return equipes;
    }

    private EquipeFantasy docToEquipe(Document doc) {
        if (doc == null) return null;
        EquipeFantasy equipe = new EquipeFantasy(
                doc.getObjectId("_id").toString(),
                doc.getString("utilisateurId"),
                doc.getString("nom"),
                (List<String>) doc.get("joueurIds"),
                doc.getString("capitaineId"),
                doc.getString("viceCaptaineId"),
                doc.getInteger("budgetRestant"),
                doc.getInteger("pointsTotal"),
                doc.getDate("dateCreation").toInstant().atZone(java.time.ZoneId.systemDefault()).toLocalDateTime(),
                doc.getString("saison")
        );
        
        // Load starter positions if available
        Document starterPositions = (Document) doc.get("starterPositions");
        if (starterPositions != null) {
            Map<String, String> positions = new java.util.HashMap<>();
            for (String key : starterPositions.keySet()) {
                Object value = starterPositions.get(key);
                if (value != null) {
                    positions.put(key, value.toString());
                }
            }
            equipe.setStarterPositions(positions);
        }
        
        return equipe;
    }
}
