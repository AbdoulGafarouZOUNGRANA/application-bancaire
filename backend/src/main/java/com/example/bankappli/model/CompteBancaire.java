package com.example.bankappli.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Inheritance(strategy = InheritanceType.JOINED)
@Table(name = "comptes_bancaires")
public abstract class CompteBancaire {

    @Id
    private String numeroCompte;

    private String rib;
    private String iban;

    @Column(nullable = false)
    private Double solde = 0.0;

    @Column(nullable = false)
    private String devise = "MAD";

    @Column(nullable = false)
    private LocalDate dateOuverture;

    private LocalDate dateFermeture;
    private String agence;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatutCompte statut = StatutCompte.ACTIF;

    // BUG FIX SERIALISATION : FetchType.LAZY → LazyInitializationException hors transaction.
    // @JsonIgnoreProperties évite la boucle infinie client→comptes→client lors
    // de la sérialisation JSON (jackson suit les références circulaires à l'infini).
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "client_id", nullable = false)
    @JsonIgnoreProperties({"comptes", "motDePasse", "conseillerDedie"})
    private Client client;

    // BUG FIX SERIALISATION : idem pour employe
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "employe_id")
    @JsonIgnoreProperties({"motDePasse", "superviseur"})
    private Employe employe;

    public enum StatutCompte {
        ACTIF, INACTIF, SUSPENDU, CLOTURE
    }

    public String getNumeroCompte() {
        return numeroCompte;
    }
    public void setNumeroCompte(String numeroCompte) {
        this.numeroCompte = numeroCompte;
    }
    public String getRib() {
        return rib;
    }
    public void setRib(String rib) {
        this.rib = rib;
    }
    public String getIban() {
        return iban;
    }
    public void setIban(String iban) {
        this.iban = iban;
    }
    public Double getSolde() {
        return solde;
    }
    public void setSolde(Double solde) {
        this.solde = solde;
    }
    public String getDevise() {
        return devise;
    }
    public void setDevise(String devise) {
        this.devise = devise;
    }
    public LocalDate getDateOuverture() {
        return dateOuverture;
    }
    public void setDateOuverture(LocalDate dateOuverture) {
        this.dateOuverture = dateOuverture;
    }
    public LocalDate getDateFermeture() {
        return dateFermeture;
    }
    public void setDateFermeture(LocalDate dateFermeture) {
        this.dateFermeture = dateFermeture;
    }
    public String getAgence() {
        return agence;
    }
    public void setAgence(String agence) {
        this.agence = agence;
    }
    public StatutCompte getStatut() {
        return statut;
    }
    public void setStatut(StatutCompte statut) {
        this.statut = statut;
    }
    public Client getClient() {
        return client;
    }
    public void setClient(Client client) {
        this.client = client;
    }
    public Employe getEmploye() {
        return employe;
    }
    public void setEmploye(Employe employe) {
        this.employe = employe;
    }
}
