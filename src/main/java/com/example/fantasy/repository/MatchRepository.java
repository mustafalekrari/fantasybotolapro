package com.example.fantasy.repository;

import com.example.fantasy.db.MongoDBConnection;
import com.example.fantasy.model.Match;
import com.mongodb.client.MongoCollection;
import org.bson.Document;
import org.bson.types.ObjectId;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class MatchRepository {
    private MongoCollection<Document> collection;

    public MatchRepository() {
        this.collection = MongoDBConnection.getDatabase().getCollection("matchs");
    }

    public void save(Match match) {
        Document doc = new Document()
                .append("clubDomicileId", match.getClubDomicileId())
                .append("clubExterieurId", match.getClubExterieurId())
                .append("date", match.getDate())
                .append("scoreDomicile", match.getScoreDomicile())
                .append("scoreExterieur", match.getScoreExterieur())
                .append("journee", match.getJournee())
                .append("saison", match.getSaison());

        if (match.getId() == null) {
            collection.insertOne(doc);
            match.setId(doc.getObjectId("_id").toString());
        } else {
            collection.updateOne(
                    new Document("_id", new ObjectId(match.getId())),
                    new Document("$set", doc)
            );
        }
    }

    public void delete(String matchId) {
        collection.deleteOne(new Document("_id", new ObjectId(matchId)));
    }

    public Match findById(String matchId) {
        Document doc = collection.find(new Document("_id", new ObjectId(matchId))).first();
        return docToMatch(doc);
    }

    public List<Match> findByJournee(int journee, String saison) {
        List<Match> matchs = new ArrayList<>();
        for (Document doc : collection.find(new Document("journee", journee).append("saison", saison))) {
            matchs.add(docToMatch(doc));
        }
        return matchs;
    }

    public List<Match> findBySaison(String saison) {
        List<Match> matchs = new ArrayList<>();
        for (Document doc : collection.find(new Document("saison", saison))) {
            matchs.add(docToMatch(doc));
        }
        return matchs;
    }

    public List<Match> findAll() {
        List<Match> matchs = new ArrayList<>();
        for (Document doc : collection.find()) {
            matchs.add(docToMatch(doc));
        }
        return matchs;
    }

    private Match docToMatch(Document doc) {
        if (doc == null) return null;
        return new Match(
                doc.getObjectId("_id").toString(),
                doc.getString("clubDomicileId"),
                doc.getString("clubExterieurId"),
                doc.getDate("date").toInstant().atZone(java.time.ZoneId.systemDefault()).toLocalDateTime(),
                doc.getInteger("scoreDomicile"),
                doc.getInteger("scoreExterieur"),
                doc.getInteger("journee"),
                doc.getString("saison"),
                new ArrayList<>()
        );
    }
}
