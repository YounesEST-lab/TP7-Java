package banque.entities;

import banque.exceptions.OperationRefuseeException;

import java.util.ArrayList;
import java.util.List;

public class CompteBancaire {
    private Integer id;
    private String titulaire;
    private double solde;

    public double getSolde() {
        return solde;
    }

    public void setSolde(double solde) {
        this.solde = solde;
    }

    public String getTitulaire() {
        return titulaire;
    }

    public void setTitulaire(String titulaire) {
        this.titulaire = titulaire;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }
    public CompteBancaire(String titulaire,double solde){ // for accounts read from database.
        this.titulaire=titulaire;
        this.solde=solde;
    }
    public CompteBancaire(Integer id,String titulaire,double solde){
        this.id=id;
        this.titulaire=titulaire;
        this.solde=solde;
    }
    public void deposer(double montant){
        if (montant < 0) throw new OperationRefuseeException("Dépôt refusé : montant invalide.");
        else {
            solde +=montant;
        }
    }
    public void retirer(double montant){
        if (montant < 0 ){
            throw new OperationRefuseeException("Retrait refusé : montant invalide.");
        }
        else if ( montant > solde ){
            throw new OperationRefuseeException("Retrait refusé : solde insuffisant pour "+titulaire+".");
        }
        else {
            solde -= montant;
        }
    }
    public String toString(){
        return "#"+id+" | Titulaire : " + titulaire + " | Solde : " + solde + "DH";
    }

}
