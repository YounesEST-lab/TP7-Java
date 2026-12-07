package banque.entities;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;


public class Operation {
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
    private Integer id=0;
    private int compteId;
    private TypeOperation type;
    private double montant;
    private LocalDateTime date;

    public Operation(Integer id,int compteId,TypeOperation type,double montant,LocalDateTime date){
        this.id =id;
        this.compteId = compteId;
        this.type = type;
        this.montant = montant;
        this.date=date;
    }
    public Operation(int compteId,TypeOperation type,double montant){
        this.compteId = compteId;
        this.type = type;
        this.montant = montant;
        date = LocalDateTime.now();
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public int getCompteId() {
        return compteId;
    }

    public void setCompteId(int compteId) {
        this.compteId = compteId;
    }

    public TypeOperation getType() {
        return type;
    }

    public void setType(TypeOperation type) {
        this.type = type;
    }

    public double getMontant() {
        return montant;
    }

    public void setMontant(double montant) {
        this.montant = montant;
    }

    public LocalDateTime getLocaleDateTime() {
        return date;
    }

    public String toString(){
        return date.format(FORMATTER) + " | " + type + " | " + type.getSigne() + montant + " DH";
    }
}
