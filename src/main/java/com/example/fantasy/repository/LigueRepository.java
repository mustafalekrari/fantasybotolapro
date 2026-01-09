package com.example.fantasy.repository;

import com.example.fantasy.db.MongoDBConnection;
import com.example.fantasy.model.Ligue;
import com.mongodb.client.MongoCollection;
import org.bson.Document;
import org.bson.types.ObjectId;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class LigueRepository {
    private MongoCollection<Document> collection;

    public LigueRepository() {
        this.collection = MongoDBConnection.getDatabase().getCollection("ligues");
    }

    public void save(Ligue ligue) {
        Document doc = new Document()
                .append("nom", ligue.getNom())
                .append("description", ligue.getDescription())
                .append("createurId", ligue.getCreateurId())
                .append("type", ligue.getType())
                .append("codeInvitation", ligue.getCodeInvitation())
                .append("membreIds", ligue.getMembreIds())
                .append("dateCreation", ligue.getDateCreation());

        if (ligue.getId() == null) {
            collection.insertOne(doc);
            ligue.setId(doc.getObjectId("_id").toString());
        } else {
            collection.updateOne(
                    new Document("_id", new ObjectId(ligue.getId())),
                    new Document("$set", doc)
            );
        }
    }

    public void delete(String ligueId) {
        collection.deleteOne(new Document("_id", new ObjectId(ligueId)));
    }

    public Ligue findById(String ligueId) {
        Document doc = collection.find(new Document("_id", new ObjectId(ligueId))).first();
        return docToLigue(doc);
    }

    public Ligue findByCodeInvitation(String code) {
        Document doc = collection.find(new Document("codeInvitation", code)).first();
        return docToLigue(doc);
    }

    public List<Ligue> findPublic() {
        List<Ligue> ligues = new ArrayList<>();
        for (Document doc : collection.find(new Document("type", "PUBLIC"))) {
            ligues.add(docToLigue(doc));
        }
        return ligues;
    }

    public List<Ligue> findByMembre(String userId) {
        List<Ligue> ligues = new ArrayList<>();
        for (Document doc : collection.find(new Document("membreIds", userId))) {
            ligues.add(docToLigue(doc));
        }
        return ligues;
    }

    public List<Ligue> findAll() {
        List<Ligue> ligues = new ArrayList<>();
        for (Document doc : collection.find()) {
            ligues.add(docToLigue(doc));
        }
        return ligues;
    }

    private Ligue docToLigue(Document doc) {
        if (doc == null) return null;
        return new Ligue(
                doc.getObjectId("_id").toString(),
                doc.getString("nom"),
                doc.getString("description"),
                doc.getString("createurId"),
                doc.getString("type"),
                doc.getString("codeInvitation"),
                (List<String>) doc.get("membreIds"),
                doc.getDate("dateCreation").toInstant().atZone(java.time.ZoneId.systemDefault()).toLocalDateTime()
        );
    }
}
