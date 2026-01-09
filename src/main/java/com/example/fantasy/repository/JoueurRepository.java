package com.example.fantasy.repository;

import com.example.fantasy.db.MongoDBConnection;
import com.example.fantasy.model.Joueur;
import com.mongodb.client.MongoCollection;
import org.bson.Document;
import org.bson.types.ObjectId;

import java.util.ArrayList;
import java.util.List;

public class JoueurRepository {
    private MongoCollection<Document> collection;

    public JoueurRepository() {
        this.collection = MongoDBConnection.getDatabase().getCollection("joueurs");
    }

    public void save(Joueur joueur) {
        Document doc = new Document()
                .append("nom", joueur.getNom())
                .append("prenom", joueur.getPrenom())
                .append("clubId", joueur.getClubId())
                .append("poste", joueur.getPoste())
                .append("numero", joueur.getNumero())
                .append("age", joueur.getAge())
                .append("nationalite", joueur.getNationalite())
                .append("valeurMarchande", joueur.getValeurMarchande())
                .append("statut", joueur.getStatut());

        if (joueur.getId() == null) {
            collection.insertOne(doc);
            joueur.setId(doc.getObjectId("_id").toString());
        } else {
            collection.updateOne(
                    new Document("_id", new ObjectId(joueur.getId())),
                    new Document("$set", doc)
            );
        }
    }

    public void delete(String joueurId) {
        collection.deleteOne(new Document("_id", new ObjectId(joueurId)));
    }

    public Joueur findById(String joueurId) {
        Document doc = collection.find(new Document("_id", new ObjectId(joueurId))).first();
        return docToJoueur(doc);
    }

    public List<Joueur> findByClubId(String clubId) {
        List<Joueur> joueurs = new ArrayList<>();
        for (Document doc : collection.find(new Document("clubId", clubId))) {
            joueurs.add(docToJoueur(doc));
        }
        return joueurs;
    }

    public List<Joueur> findByPoste(String poste) {
        List<Joueur> joueurs = new ArrayList<>();
        for (Document doc : collection.find(new Document("poste", poste))) {
            joueurs.add(docToJoueur(doc));
        }
        return joueurs;
    }

    public List<Joueur> findAll() {
        List<Joueur> joueurs = new ArrayList<>();
        for (Document doc : collection.find()) {
            joueurs.add(docToJoueur(doc));
        }
        return joueurs;
    }

    private Joueur docToJoueur(Document doc) {
        if (doc == null) return null;
        return new Joueur(
                doc.getObjectId("_id").toString(),
                doc.getString("nom"),
                doc.getString("prenom"),
                doc.getString("clubId"),
                doc.getString("poste"),
                doc.getInteger("numero"),
                doc.getInteger("age"),
                doc.getString("nationalite"),
                doc.getInteger("valeurMarchande"),
                doc.getString("statut")
        );
    }
}
