package com.poste.virement.entity;

import java.util.Date;

public class Virement {
    private int id;
    private Date dateVirement;
    private double montant;
    private int numCompteDonneur;
    private int numCompteBenefice;
    private int statut;
    private int reference;

    public Virement(int id, Date dateVirement, double montant, int numCompteDonneur, int numCompteBenefice, int statut, int reference) {
        this.id = id;
        this.dateVirement = dateVirement;
        this.montant = montant;
        this.numCompteDonneur = numCompteDonneur;
        this.numCompteBenefice = numCompteBenefice;
        this.statut = statut;
        this.reference = reference;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Date getDateVirement() {
        return dateVirement;
    }

    public void setDateVirement(Date dateVirement) {
        this.dateVirement = dateVirement;
    }

    public double getMontant() {
        return montant;
    }

    public void setMontant(double montant) {
        this.montant = montant;
    }

    public int getNumCompteDonneur() {
        return numCompteDonneur;
    }

    public void setNumCompteDonneur(int numCompteDonneur) {
        this.numCompteDonneur = numCompteDonneur;
    }

    public int getNumCompteBenefice() {
        return numCompteBenefice;
    }

    public void setNumCompteBenefice(int numCompteBenefice) {
        this.numCompteBenefice = numCompteBenefice;
    }

    public int getStatut() {
        return statut;
    }

    public void setStatut(int statut) {
        this.statut = statut;
    }

    public int getReference() {
        return reference;
    }

    public void setReference(int reference) {
        this.reference = reference;
    }
}
