package banque.repository;

import banque.entities.CompteBancaire;
import banque.entities.Operation;

import java.util.List;

public interface OperationRepository {
    public void save(Operation o);
    public List<Operation> findByCompte(int id);
}
