package com.example.bankappli.model;

import jakarta.persistence.*;

@Entity
@Table(name = "virements")
public class Virement extends OperationBancaire {
    @ManyToOne
    @JoinColumn(name = "compte_destination_id")
    private CompteBancaire compteDestination;

    private String nomBeneficiaire;
    private String ibanDestination;

    @Enumerated(EnumType.STRING)
    private TypeVirement typeVirement;

    private Boolean estRecurrent;
    private String periodicite;

    public enum TypeVirement {
        INTERNE, EXTERNE
    }

    public CompteBancaire getCompteDestination() {
        return compteDestination;
    }
    public void setCompteDestination(CompteBancaire compteDestination) {
        this.compteDestination = compteDestination;
    }
    public String getNomBeneficiaire() {
        return nomBeneficiaire;
    }
    public void setNomBeneficiaire(String nomBeneficiaire) {
        this.nomBeneficiaire = nomBeneficiaire;
    }
    public String getIbanDestination() {
        return ibanDestination;
    }
    public void setIbanDestination(String ibanDestination) {
        this.ibanDestination = ibanDestination;
    }
    public TypeVirement getTypeVirement() {
        return typeVirement;
    }
    public void setTypeVirement(TypeVirement typeVirement) {
        this.typeVirement = typeVirement;
    }
    public Boolean getEstRecurrent() {
        return estRecurrent;
    }
    public void setEstRecurrent(Boolean estRecurrent) {
        this.estRecurrent = estRecurrent;
    }
    public String getPeriodicite() {
        return periodicite;
    }
    public void setPeriodicite(String periodicite) {
        this.periodicite = periodicite;
    }
}