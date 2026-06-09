package com.example.bankappli.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "employes")
public class Employe extends Person {
    private String matricule;
    private String poste;
    private String departement;
    private String agence;
    private LocalDate dateEmbauche;
    private LocalDate dateFinContrat;

    @Enumerated(EnumType.STRING)
    private TypeContrat typeContrat;

    private Double salaire;
    private String rib;

    @Enumerated(EnumType.STRING)
    private Role role;

    @ManyToOne
    @JoinColumn(name = "superviseur_id")
    private Employe superviseur;

    public enum TypeContrat {
        CDI, CDD, STAGE, INTERIM
    }

    public enum Role {
        ADMIN, EMPLOYE, AUDITEUR, MANAGER
    }

    public String getMatricule() {
        return matricule;
    }
    public void setMatricule(String matricule) {
        this.matricule = matricule;
    }
    public String getPoste() {
        return poste;
    }
    public void setPoste(String poste) {
        this.poste = poste;
    }
    public String getDepartement() {
        return departement;
    }
    public void setDepartement(String departement) {
        this.departement = departement;
    }
    public String getAgence() {
        return agence;
    }
    public void setAgence(String agence) {
        this.agence = agence;
    }
    public LocalDate getDateEmbauche() {
        return dateEmbauche;
    }
    public void setDateEmbauche(LocalDate dateEmbauche) {
        this.dateEmbauche = dateEmbauche;
    }
    public LocalDate getDateFinContrat() {
        return dateFinContrat;
    }
    public void setDateFinContrat(LocalDate dateFinContrat) {
        this.dateFinContrat = dateFinContrat;
    }
    public TypeContrat getTypeContrat() {
        return typeContrat;
    }
    public void setTypeContrat(TypeContrat typeContrat) {
        this.typeContrat = typeContrat;
    }
    public Double getSalaire() {
        return salaire;
    }
    public void setSalaire(Double salaire) {
        this.salaire = salaire;
    }
    public String getRib() {
        return rib;
    }
    public void setRib(String rib) {
        this.rib = rib;
    }
    public Role getRole() {
        return role;
    }
    public void setRole(Role role) {
        this.role = role;
    }
    public Employe getSuperviseur() {
        return superviseur;
    }
    public void setSuperviseur(Employe superviseur) {
        this.superviseur = superviseur;
    }
}