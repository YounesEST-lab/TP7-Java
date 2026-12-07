package banque.repository;

import banque.entities.CompteBancaire;
import java.util.List;
import java.util.Optional;

public interface CompteRepository {
    public void save(CompteBancaire c);
    public Optional<CompteBancaire> findById(int id);
    public List<CompteBancaire> findAll();
}
