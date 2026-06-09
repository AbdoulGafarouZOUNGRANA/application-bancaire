package com.example.bankappli.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "clients")
public class Client extends Person {
    private String numeroClient;
    private LocalDate dateInscription;
    private Integer scoreCredit;

    @Enumerated(EnumType.STRING)
    private CategorieClient categorieClient;

    @ManyToOne
    @JoinColumn(name = "conseiller_id")
    private Employe conseillerDedie;

    private String pieceJustificative;
    private String numeroPiece;

    @Enumerated(EnumType.STRING)
    private SituationFamiliale situationFamiliale;

    private String profession;
    private Double revenuMensuel;
    private Boolean estBloque;

    public enum CategorieClient {
        STANDARD, PREMIUM, VIP
    }

    public enum SituationFamiliale {
        CELIBATAIRE, MARIE, DIVORCE, VEUF
    }

    public String getNumeroClient() {
        return numeroClient;
    }
    public void setNumeroClient(String numeroClient) {
        this.numeroClient = numeroClient;
    }
    public LocalDate getDateInscription() {
        return dateInscription;
    }
    public void setDateInscription(LocalDate dateInscription) {
        this.dateInscription = dateInscription;
    }
    public Integer getScoreCredit() {
        return scoreCredit;
    }
    public void setScoreCredit(Integer scoreCredit) {
        this.scoreCredit = scoreCredit;
    }
    public CategorieClient getCategorieClient() {
        return categorieClient;
    }
    public void setCategorieClient(CategorieClient categorieClient) {
        this.categorieClient = categorieClient;
    }
    public Employe getConseillerDedie() {
        return conseillerDedie;
    }
    public void setConseillerDedie(Employe conseillerDedie) {
        this.conseillerDedie = conseillerDedie;
    }
    public String getPieceJustificative() {
        return pieceJustificative;
    }
    public void setPieceJustificative(String pieceJustificative) {
        this.pieceJustificative = pieceJustificative;
    }
    public String getNumeroPiece() {
        return numeroPiece;
    }
    public void setNumeroPiece(String numeroPiece) {
        this.numeroPiece = numeroPiece;
    }
    public SituationFamiliale getSituationFamiliale() {
        return situationFamiliale;
    }
    public void setSituationFamiliale(SituationFamiliale situationFamiliale) {
        this.situationFamiliale = situationFamiliale;
    }
    public String getProfession() {
        return profession;
    }
    public void setProfession(String profession) {
        this.profession = profession;
    }
    public Double getRevenuMensuel() {
        return revenuMensuel;
    }
    public void setRevenuMensuel(Double revenuMensuel) {
        this.revenuMensuel = revenuMensuel;
    }
    public Boolean getEstBloque() {
        return estBloque;
    }
    public void setEstBloque(Boolean estBloque) {
        this.estBloque = estBloque;
    }
}