package banque;
import banque.config.ConnexionBD;
import banque.dao.CompteDao;
import banque.dao.OperationDao;
import banque.entities.CompteBancaire;
import banque.entities.Operation;
import banque.exceptions.OperationRefuseeException;
import banque.service.CompteService;
public class MainBanque {
    private static CompteService service;
    public static void main(String[] args) {
        // Assemblage : le service reçoit les DAO, vus comme des repositories
        service = new CompteService(new CompteDao(), new OperationDao());
        System.out.println("--- Ouverture des comptes ---");

        System.out.println(service.ouvrirCompte("Amina", 1000));
        System.out.println(service.ouvrirCompte("Youssef", 500));
        System.out.println("--- Dépôts et retraits ---");
        essayer(() -> service.deposer(1, 250));
        essayer(() -> service.retirer(2, 800));
        essayer(() -> service.retirer(2, 200));
        essayer(() -> service.deposer(1, -50));
        System.out.println("--- Virements ---");
        essayer(() -> service.virement(1, 2, 300));
        essayer(() -> service.virement(2, 1, 5000));
        essayer(() -> service.virement(1, 99, 100));
        System.out.println("--- Comptes ---");
        for (CompteBancaire c : service.listerComptes()) System.out.println(c);
        afficherHistorique(1);
        afficherHistorique(2);
        afficherHistorique(99);
        ConnexionBD.fermer();
    }
    private static void afficherHistorique(int id) {
        essayer(() -> {
            System.out.println("--- Historique du compte " + id + " ---");
            for (Operation o : service.historique(id)) System.out.println(o);
        });
    }
    /** Exécute une opération et affiche le message si elle est refusée. */
    private static void essayer(Runnable operation) {
        try {
            operation.run();
        } catch (OperationRefuseeException e) {
            System.out.println(e.getMessage());
        }
    }
}
