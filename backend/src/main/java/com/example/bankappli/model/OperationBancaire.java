package com.example.bankappli.model;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Inheritance(strategy = InheritanceType.JOINED)
@Table(name = "operations_bancaires")
// BUG FIX HISTORIQUE : Sans ces annotations, Jackson sérialise le type abstrait
// et perd tous les champs des sous-types (Virement, Retrait, Versement).
// Le champ "type" est ajouté dans le JSON pour que le front puisse distinguer.
@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, property = "type", visible = true)
@JsonSubTypes({
    @JsonSubTypes.Type(value = Virement.class,  name = "VIREMENT"),
    @JsonSubTypes.Type(value = Retrait.class,   name = "RETRAIT"),
    @JsonSubTypes.Type(value = Versement.class, name = "VERSEMENT")
})
public abstract class OperationBancaire {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String idOperation;

    private String reference;

    @Column(nullable = false)
    private LocalDateTime dateOperation;

    @Column(nullable = false)
    private Double montant;

    @Column(nullable = false)
    private String devise = "MAD";

    private String motif;
    private String commentaire;
    private String ipOrigine;
    private LocalDateTime dateValidation;

    private Double soldeAvant;
    private Double soldeApres;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatutOperation statut = StatutOperation.VALIDEE;

    // BUG FIX LAZY : FetchType.LAZY sur les relations → LazyInitializationException
    // lors de la sérialisation JSON hors transaction. On force EAGER ici car ces
    // objets sont TOUJOURS nécessaires dans l'historique.
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "compte_source_id")
    private CompteBancaire compteSource;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "employe_valideur_id")
    private Employe employeValideur;

    /**
     * BUG FIX HISTORIQUE : Ce champ String stocke directement "Jean Dupont"
     * ou "admin@bank.com". Il est TOUJOURS rempli par OperationService.
     * Si null → affiche "Inconnu" côté controller (défense en profondeur).
     */
    @Column(name = "initiateur")
    private String initiateur;

    @Column(name = "compte_source_numero")
    private String compteSourceNumero;

    @Column(name = "compte_dest_numero")
    private String compteDestNumero;

    public enum StatutOperation {
        EN_ATTENTE, VALIDEE, REFUSEE, ANNULEE
    }

    public String getIdOperation() {
        return idOperation;
    }
    public void setIdOperation(String idOperation) {
        this.idOperation = idOperation;
    }
    public String getReference() {
        return reference;
    }
    public void setReference(String reference) {
        this.reference = reference;
    }
    public LocalDateTime getDateOperation() {
        return dateOperation;
    }
    public void setDateOperation(LocalDateTime dateOperation) {
        this.dateOperation = dateOperation;
    }
    public Double getMontant() {
        return montant;
    }
    public void setMontant(Double montant) {
        this.montant = montant;
    }
    public String getDevise() {
        return devise;
    }
    public void setDevise(String devise) {
        this.devise = devise;
    }
    public String getMotif() {
        return motif;
    }
    public void setMotif(String motif) {
        this.motif = motif;
    }
    public String getCommentaire() {
        return commentaire;
    }
    public void setCommentaire(String commentaire) {
        this.commentaire = commentaire;
    }
    public String getIpOrigine() {
        return ipOrigine;
    }
    public void setIpOrigine(String ipOrigine) {
        this.ipOrigine = ipOrigine;
    }
    public LocalDateTime getDateValidation() {
        return dateValidation;
    }
    public void setDateValidation(LocalDateTime dateValidation) {
        this.dateValidation = dateValidation;
    }
    public Double getSoldeAvant() {
        return soldeAvant;
    }
    public void setSoldeAvant(Double soldeAvant) {
        this.soldeAvant = soldeAvant;
    }
    public Double getSoldeApres() {
        return soldeApres;
    }
    public void setSoldeApres(Double soldeApres) {
        this.soldeApres = soldeApres;
    }
    public StatutOperation getStatut() {
        return statut;
    }
    public void setStatut(StatutOperation statut) {
        this.statut = statut;
    }
    public CompteBancaire getCompteSource() {
        return compteSource;
    }
    public void setCompteSource(CompteBancaire compteSource) {
        this.compteSource = compteSource;
    }
    public Employe getEmployeValideur() {
        return employeValideur;
    }
    public void setEmployeValideur(Employe employeValideur) {
        this.employeValideur = employeValideur;
    }
    public String getInitiateur() {
        return initiateur;
    }
    public void setInitiateur(String initiateur) {
        this.initiateur = initiateur;
    }
    public String getCompteSourceNumero() {
        return compteSourceNumero;
    }
    public void setCompteSourceNumero(String compteSourceNumero) {
        this.compteSourceNumero = compteSourceNumero;
    }
    public String getCompteDestNumero() {
        return compteDestNumero;
    }
    public void setCompteDestNumero(String compteDestNumero) {
        this.compteDestNumero = compteDestNumero;
    }
}
