package com.example.bankappli.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

/**
 * Code secret à 6 chiffres configuré une fois par le client.
 * Doit être saisi AVANT chaque opération (retrait, virement).
 * Différent du mot de passe de connexion.
 */
@Entity
@Table(name = "codes_transaction")
public class CodeTransaction {

    @Id
    private String clientId;

    @Column(nullable = false)
    private String codeHash; // BCrypt hash du code à 6 chiffres

    private LocalDateTime createdAt = LocalDateTime.now();
    private LocalDateTime updatedAt = LocalDateTime.now();
    private boolean actif = true;

    public String getClientId() {
        return clientId;
    }
    public void setClientId(String clientId) {
        this.clientId = clientId;
    }
    public String getCodeHash() {
        return codeHash;
    }
    public void setCodeHash(String codeHash) {
        this.codeHash = codeHash;
    }
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }
    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
    public boolean isActif() {
        return actif;
    }
    public void setActif(boolean actif) {
        this.actif = actif;
    }
}
