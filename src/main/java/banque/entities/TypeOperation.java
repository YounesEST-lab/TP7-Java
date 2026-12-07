package banque.entities;

public enum TypeOperation {
    DEPOT("+"),RETRAIT("-"),VIREMENT_EMIS("-"),VIREMENT_RECU("+");
    private final String signe;
    TypeOperation (String signe){
        this.signe=signe;
    }
    public String getSigne(){
        return signe;
    }
}
