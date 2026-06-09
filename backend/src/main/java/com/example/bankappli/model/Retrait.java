package com.example.bankappli.model;

import jakarta.persistence.*;

@Entity
@Table(name = "retraits")
public class Retrait extends OperationBancaire {
    @Enumerated(EnumType.STRING)
    private ModeRetrait modeRetrait;

    private String adresseDab;
    private String numeroCarte;

    public enum ModeRetrait {
        GUICHET, DAB, EN_LIGNE
    }

    public ModeRetrait getModeRetrait() {
        return modeRetrait;
    }
    public void setModeRetrait(ModeRetrait modeRetrait) {
        this.modeRetrait = modeRetrait;
    }
    public String getAdresseDab() {
        return adresseDab;
    }
    public void setAdresseDab(String adresseDab) {
        this.adresseDab = adresseDab;
    }
    public String getNumeroCarte() {
        return numeroCarte;
    }
    public void setNumeroCarte(String numeroCarte) {
        this.numeroCarte = numeroCarte;
    }
}