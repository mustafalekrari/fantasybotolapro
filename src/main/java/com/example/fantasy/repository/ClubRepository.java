package com.example.fantasy.repository;

import com.example.fantasy.db.MongoDBConnection;
import com.example.fantasy.model.Club;
import com.mongodb.client.MongoCollection;
import org.bson.Document;
import org.bson.types.ObjectId;

import java.util.ArrayList;
import java.util.List;

public class ClubRepository {
    private MongoCollection<Document> collection;

    public ClubRepository() {
        this.collection = MongoDBConnection.getDatabase().getCollection("clubs");
    }

    public void save(Club club) {
        Document doc = new Document()
                .append("nom", club.getNom())
                .append("ville", club.getVille())
                .append("stade", club.getStade())
                .append("entraineur", club.getEntraineur())
                .append("logo", club.getLogo())
                .append("joueurIds", club.getJoueurIds());

        if (club.getId() == null) {
            collection.insertOne(doc);
            club.setId(doc.getObjectId("_id").toString());
        } else {
            collection.updateOne(
                    new Document("_id", new ObjectId(club.getId())),
                    new Document("$set", doc)
            );
        }
    }

    public void delete(String clubId) {
        collection.deleteOne(new Document("_id", new ObjectId(clubId)));
    }

    public Club findById(String clubId) {
        Document doc = collection.find(new Document("_id", new ObjectId(clubId))).first();
        return docToClub(doc);
    }

    public Club findByNom(String nom) {
        Document doc = collection.find(new Document("nom", nom)).first();
        return docToClub(doc);
    }

    public List<Club> findAll() {
        List<Club> clubs = new ArrayList<>();
        for (Document doc : collection.find()) {
            clubs.add(docToClub(doc));
        }
        return clubs;
    }

    private Club docToClub(Document doc) {
        if (doc == null) return null;
        Club club = new Club(
                doc.getObjectId("_id").toString(),
                doc.getString("nom"),
                doc.getString("ville"),
                doc.getString("stade"),
                doc.getString("entraineur"),
                doc.getString("logo")
        );
        List<String> joueurIds = (List<String>) doc.get("joueurIds");
        if (joueurIds != null) {
            joueurIds.forEach(club::addJoueurId);
        }
        return club;
    }
}
