package com.example.bankappli.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "comptes_epargne")
public class CompteEpargne extends CompteBancaire {
    private Double tauxInteret;
    private Double plafond;
    private Integer dureeMinimale;
    private LocalDate dateProchainInteret;
    private Double penaliteRetrait;

    @Enumerated(EnumType.STRING)
    private TypeEpargne typeEpargne;

    public enum TypeEpargne {
        LIVRET, TERME, PLAN
    }

    public Double getTauxInteret() {
        return tauxInteret;
    }
    public void setTauxInteret(Double tauxInteret) {
        this.tauxInteret = tauxInteret;
    }
    public Double getPlafond() {
        return plafond;
    }
    public void setPlafond(Double plafond) {
        this.plafond = plafond;
    }
    public Integer getDureeMinimale() {
        return dureeMinimale;
    }
    public void setDureeMinimale(Integer dureeMinimale) {
        this.dureeMinimale = dureeMinimale;
    }
    public LocalDate getDateProchainInteret() {
        return dateProchainInteret;
    }
    public void setDateProchainInteret(LocalDate dateProchainInteret) {
        this.dateProchainInteret = dateProchainInteret;
    }
    public Double getPenaliteRetrait() {
        return penaliteRetrait;
    }
    public void setPenaliteRetrait(Double penaliteRetrait) {
        this.penaliteRetrait = penaliteRetrait;
    }
    public TypeEpargne getTypeEpargne() {
        return typeEpargne;
    }
    public void setTypeEpargne(TypeEpargne typeEpargne) {
        this.typeEpargne = typeEpargne;
    }
}