package com.poste.virement;

import javafx.collections.ObservableList;
import javafx.scene.control.Button;

public class virementFini {

    private String numCompte;
    private String nomprenom;
    private String montant;
  //  private String reference;
    private String motif;
    private String refDossierPaiment;
    Button update;

    public virementFini(String numCompte,String nomprenom, double montant,  String motif, String refDossierPaiment,Button update)
    {
        this.numCompte = numCompte;
        this.nomprenom = nomprenom;
        this.montant = String.valueOf(montant);

        this.motif=motif;
        this.refDossierPaiment=refDossierPaiment;
        this.update=update;
        update.setOnAction(e->{
         ObservableList<virementFini>vir= ListeFileVir.tableView2.getSelectionModel().getSelectedItems();
            for (virementFini vr:vir){
                if(vr.getUpdate()==update){
                    System.out.println("after update= ");
                    System.out.println( toString());

                }
            }
        });
    }

    public Button getUpdate() {
        return update;
    }

    public void setUpdate(Button update) {
        this.update = update;
    }

    public String getMotif() {
        return motif;
    }

    public void setMotif(String motif) {
        this.motif = motif;
    }

    public String getRefDossierPaiment() {
        return refDossierPaiment;
    }

    public void setRefDossierPaiment(String refDossierPaiment) {
        this.refDossierPaiment = refDossierPaiment;
    }


    public void setNumCompte(String numCompte) {
        this.numCompte = numCompte;
    }

    public void setNomprenom(String nomprenom) {
        this.nomprenom = nomprenom;
    }

    public void setMontant(String montant) {
        this.montant = montant;
    }



    public String getNumCompte() {
        return numCompte;
    }

    public String getNomprenom() {
        return nomprenom;
    }

    public String getMontant() {
        return montant;
    }


    @Override
    public String toString() {
        return "virementFini{" +
                " numCompte=" + numCompte +
                ", nomprenom='" + nomprenom + '\'' +
                ", montant=" + montant +

                ", motif='" + motif + '\'' +
                ", refDossierPaiment='" + refDossierPaiment + '\'' +
                '}';
    }
}
