package com.example.bankappli.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "audit_log")
public class AuditLog {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    private String entite;
    private String entiteId;

    @Enumerated(EnumType.STRING)
    private TypeOperation typeOperation;

    private String champModifie;
    private String ancienneValeur;
    private String nouvelleValeur;
    private LocalDateTime dateAction;
    private String utilisateurId;

    @Enumerated(EnumType.STRING)
    private RoleUtilisateur roleUtilisateur;

    private String canal;
    private String ipOrigine;
    private String commentaire;

    public enum TypeOperation {
        CREATION, MODIFICATION, SUPPRESSION, CONNEXION,
        DECONNEXION, CONSULTATION, TENTATIVE_ECHEC
    }

    public enum RoleUtilisateur {
        ADMIN, EMPLOYE, CLIENT, SYSTEME
    }

    public String getId() {
        return id;
    }
    public void setId(String id) {
        this.id = id;
    }
    public String getEntite() {
        return entite;
    }
    public void setEntite(String entite) {
        this.entite = entite;
    }
    public String getEntiteId() {
        return entiteId;
    }
    public void setEntiteId(String entiteId) {
        this.entiteId = entiteId;
    }
    public TypeOperation getTypeOperation() {
        return typeOperation;
    }
    public void setTypeOperation(TypeOperation typeOperation) {
        this.typeOperation = typeOperation;
    }
    public String getChampModifie() {
        return champModifie;
    }
    public void setChampModifie(String champModifie) {
        this.champModifie = champModifie;
    }
    public String getAncienneValeur() {
        return ancienneValeur;
    }
    public void setAncienneValeur(String ancienneValeur) {
        this.ancienneValeur = ancienneValeur;
    }
    public String getNouvelleValeur() {
        return nouvelleValeur;
    }
    public void setNouvelleValeur(String nouvelleValeur) {
        this.nouvelleValeur = nouvelleValeur;
    }
    public LocalDateTime getDateAction() {
        return dateAction;
    }
    public void setDateAction(LocalDateTime dateAction) {
        this.dateAction = dateAction;
    }
    public String getUtilisateurId() {
        return utilisateurId;
    }
    public void setUtilisateurId(String utilisateurId) {
        this.utilisateurId = utilisateurId;
    }
    public RoleUtilisateur getRoleUtilisateur() {
        return roleUtilisateur;
    }
    public void setRoleUtilisateur(RoleUtilisateur roleUtilisateur) {
        this.roleUtilisateur = roleUtilisateur;
    }
    public String getCanal() {
        return canal;
    }
    public void setCanal(String canal) {
        this.canal = canal;
    }
    public String getIpOrigine() {
        return ipOrigine;
    }
    public void setIpOrigine(String ipOrigine) {
        this.ipOrigine = ipOrigine;
    }
    public String getCommentaire() {
        return commentaire;
    }
    public void setCommentaire(String commentaire) {
        this.commentaire = commentaire;
    }
}