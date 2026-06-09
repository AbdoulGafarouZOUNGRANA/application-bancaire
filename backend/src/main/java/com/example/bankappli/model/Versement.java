package com.example.bankappli.model;

import jakarta.persistence.*;

@Entity
@Table(name = "versements")
public class Versement extends OperationBancaire {
    @ManyToOne
    @JoinColumn(name = "compte_destination_id")
    private CompteBancaire compteDestination;

    private String sourceVersement;
    private String numeroCheque;
    private String guichet;

    public CompteBancaire getCompteDestination() {
        return compteDestination;
    }
    public void setCompteDestination(CompteBancaire compteDestination) {
        this.compteDestination = compteDestination;
    }
    public String getSourceVersement() {
        return sourceVersement;
    }
    public void setSourceVersement(String sourceVersement) {
        this.sourceVersement = sourceVersement;
    }
    public String getNumeroCheque() {
        return numeroCheque;
    }
    public void setNumeroCheque(String numeroCheque) {
        this.numeroCheque = numeroCheque;
    }
    public String getGuichet() {
        return guichet;
    }
    public void setGuichet(String guichet) {
        this.guichet = guichet;
    }
}