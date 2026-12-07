package banque.service;

import banque.config.ConnexionBD;
import banque.dao.CompteDao;
import banque.dao.OperationDao;
import banque.entities.CompteBancaire;
import banque.entities.Operation;
import banque.entities.TypeOperation;
import banque.exceptions.BDException;
import banque.exceptions.OperationRefuseeException;
import banque.repository.CompteRepository;
import banque.repository.OperationRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class CompteService {
    CompteRepository comptes;
    OperationRepository operations;

    public CompteService(CompteDao compteDao, OperationDao operationDao) {
    this.comptes = compteDao;
    this.operations = operationDao;
    }

    public CompteBancaire ouvrirCompte(String titulaire,double solde) throws OperationRefuseeException{
        if (solde < 0) throw new OperationRefuseeException(" Ouverture refusée : solde initial négatif. ");
        CompteBancaire compte = new CompteBancaire(titulaire,solde);
        ConnexionBD.commit(() -> {
            comptes.save(compte);
            if (solde > 0) {
                operations.save(new Operation(compte.getId(), TypeOperation.DEPOT, solde));
            }
        });
        return compte;
    }
    public CompteBancaire consulter(int id) throws OperationRefuseeException {
        Optional<CompteBancaire> c = comptes.findById(id);
        if (c.isPresent()) {
            CompteBancaire compte = c.get();
            return compte;
        }
        throw new OperationRefuseeException("Compte introuvable : "+id);
    }

    public void deposer(int id,double montant){
        ConnexionBD.commit(()->{
            CompteBancaire compte = consulter(id);
            compte.deposer(montant);
            comptes.save(compte);
            operations.save(new Operation(compte.getId(),TypeOperation.DEPOT,compte.getSolde()));
        });
    }
    public void retirer(int id, double montant) {
        ConnexionBD.commit(() -> {
            CompteBancaire compte = consulter(id);
            compte.retirer(montant);
            comptes.save(compte);
            operations.save(new Operation(id, TypeOperation.RETRAIT, montant));
        });
    }
    public List<Operation> historique(int id) {
        consulter(id);
        return operations.findByCompte(id);
    }
    public List<CompteBancaire> listerComptes() {
        return comptes.findAll();
    }
    public void virement(int idSrc, int idDest, double montant) {
        if (idSrc == idDest) {
            throw new OperationRefuseeException("Virement refusé : même compte.");
        }
        ConnexionBD.commit(() -> {
            CompteBancaire src = consulter(idSrc);
            CompteBancaire dest = consulter(idDest);

            src.retirer(montant);
            comptes.save(src);
            operations.save(new Operation(idSrc, TypeOperation.VIREMENT_EMIS, montant));

            dest.deposer(montant);
            comptes.save(dest);
            operations.save(new Operation(idDest, TypeOperation.VIREMENT_RECU, montant));
        });
    }
}
