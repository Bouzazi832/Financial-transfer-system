package com.poste.virement.entity;

public class ComptePostal {
    private int numCompte;
    private int codeClient;
    private double solde;

    public ComptePostal(int numCompte, int codeClient, double solde) {
        this.numCompte = numCompte;
        this.codeClient = codeClient;
        this.solde = solde;
    }

    public int getNumCompte() {
        return numCompte;
    }

    public void setNumCompte(int numCompte) {
        this.numCompte = numCompte;
    }

    public int getCodeClient() {
        return codeClient;
    }

    public void setCodeClient(int codeClient) {
        this.codeClient = codeClient;
    }

    public double getSolde() {
        return solde;
    }

    public void setSolde(double solde) {
        this.solde = solde;
    }
}
