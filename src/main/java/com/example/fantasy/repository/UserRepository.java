package com.example.fantasy.repository;

import com.example.fantasy.db.MongoDBConnection;
import com.example.fantasy.model.User;
import com.mongodb.client.MongoCollection;
import org.bson.Document;
import org.bson.types.ObjectId;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class UserRepository {
    private MongoCollection<Document> collection;

    public UserRepository() {
        this.collection = MongoDBConnection.getDatabase().getCollection("users");
    }

    public void save(User user) {
        Document doc = new Document()
                .append("email", user.getEmail())
                .append("pseudo", user.getPseudo())
                .append("passwordHash", user.getPasswordHash())
                .append("photo", user.getPhoto())
                .append("pointsTotal", user.getPointsTotal())
                .append("classementGlobal", user.getClassementGlobal())
                .append("nombreLigues", user.getNombreLigues())
                .append("role", user.getRole())
                .append("dateCreation", user.getDateCreation())
                .append("actif", user.isActif());

        if (user.getId() == null) {
            collection.insertOne(doc);
            user.setId(doc.getObjectId("_id").toString());
        } else {
            collection.updateOne(
                    new Document("_id", new ObjectId(user.getId())),
                    new Document("$set", doc)
            );
        }
    }

    public void delete(String userId) {
        collection.deleteOne(new Document("_id", new ObjectId(userId)));
    }

    public User findById(String userId) {
        Document doc = collection.find(new Document("_id", new ObjectId(userId))).first();
        return docToUser(doc);
    }

    public User findByEmail(String email) {
        Document doc = collection.find(new Document("email", email)).first();
        return docToUser(doc);
    }

    public User findByPseudo(String pseudo) {
        Document doc = collection.find(new Document("pseudo", pseudo)).first();
        return docToUser(doc);
    }

    public List<User> findAll() {
        List<User> users = new ArrayList<>();
        for (Document doc : collection.find()) {
            users.add(docToUser(doc));
        }
        return users;
    }

    public List<User> findByRole(String role) {
        List<User> users = new ArrayList<>();
        for (Document doc : collection.find(new Document("role", role))) {
            users.add(docToUser(doc));
        }
        return users;
    }

    private User docToUser(Document doc) {
        if (doc == null) return null;
        return new User(
                doc.getObjectId("_id").toString(),
                doc.getString("email"),
                doc.getString("pseudo"),
                doc.getString("passwordHash"),
                doc.getString("photo"),
                doc.getInteger("pointsTotal"),
                doc.getInteger("classementGlobal"),
                doc.getInteger("nombreLigues"),
                doc.getString("role"),
                doc.getDate("dateCreation").toInstant().atZone(java.time.ZoneId.systemDefault()).toLocalDateTime(),
                doc.getBoolean("actif")
        );
    }
}
