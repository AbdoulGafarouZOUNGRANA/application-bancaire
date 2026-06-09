package com.example.bankappli.model;

import jakarta.persistence.*;

@Entity
@Table(name = "comptes_courants")
public class CompteCourant extends CompteBancaire {
    private Double decouvertAutorise;
    private Double decouvertUtilise;
    private Double fraisGestion;
    private String carteAssociee;

    @Enumerated(EnumType.STRING)
    private TypeCompte typeCompte;

    public enum TypeCompte {
        PARTICULIER, PROFESSIONNEL
    }

    public Double getDecouvertAutorise() {
        return decouvertAutorise;
    }
    public void setDecouvertAutorise(Double decouvertAutorise) {
        this.decouvertAutorise = decouvertAutorise;
    }
    public Double getDecouvertUtilise() {
        return decouvertUtilise;
    }
    public void setDecouvertUtilise(Double decouvertUtilise) {
        this.decouvertUtilise = decouvertUtilise;
    }
    public Double getFraisGestion() {
        return fraisGestion;
    }
    public void setFraisGestion(Double fraisGestion) {
        this.fraisGestion = fraisGestion;
    }
    public String getCarteAssociee() {
        return carteAssociee;
    }
    public void setCarteAssociee(String carteAssociee) {
        this.carteAssociee = carteAssociee;
    }
    public TypeCompte getTypeCompte() {
        return typeCompte;
    }
    public void setTypeCompte(TypeCompte typeCompte) {
        this.typeCompte = typeCompte;
    }
}