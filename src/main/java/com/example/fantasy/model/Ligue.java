package com.example.fantasy.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Ligue {
    private String id;
    private String nom;
    private String description;
    private String createurId;
    private String type;
    private String codeInvitation;
    private List<String> membreIds;
    private LocalDateTime dateCreation;

    public Ligue(String nom, String description, String createurId, String type) {
        this.nom = nom;
        this.description = description;
        this.createurId = createurId;
        this.type = type;
        this.membreIds = new ArrayList<>();
        this.membreIds.add(createurId);
        this.dateCreation = LocalDateTime.now();
        if ("PRIVATE".equals(type)) {
            this.codeInvitation = generateCode();
        }
    }

    public Ligue(String id, String nom, String description, String createurId, String type, String codeInvitation,
                 List<String> membreIds, LocalDateTime dateCreation) {
        this.id = id;
        this.nom = nom;
        this.description = description;
        this.createurId = createurId;
        this.type = type;
        this.codeInvitation = codeInvitation;
        this.membreIds = membreIds;
        this.dateCreation = dateCreation;
    }

    private String generateCode() {
        return "LIGUE" + System.currentTimeMillis() % 100000;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getCreateurId() { return createurId; }
    public void setCreateurId(String createurId) { this.createurId = createurId; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public String getCodeInvitation() { return codeInvitation; }
    public void setCodeInvitation(String codeInvitation) { this.codeInvitation = codeInvitation; }

    public List<String> getMembreIds() { return membreIds; }
    public void addMembre(String userId) { if (!membreIds.contains(userId)) membreIds.add(userId); }
    public void removeMembre(String userId) { membreIds.remove(userId); }

    public LocalDateTime getDateCreation() { return dateCreation; }
    public void setDateCreation(LocalDateTime dateCreation) { this.dateCreation = dateCreation; }

    @Override
    public String toString() {
        return nom;
    }
}
