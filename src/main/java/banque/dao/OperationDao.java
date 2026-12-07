package banque.dao;

import banque.config.ConnexionBD;
import banque.entities.Operation;
import banque.entities.TypeOperation;
import banque.exceptions.BDException;
import banque.repository.OperationRepository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class OperationDao implements OperationRepository {

    public void save(Operation o) {
        ConnexionBD.commit(()->{
            Connection cnx = ConnexionBD.getConnection();
            try(PreparedStatement ps = cnx.prepareStatement("insert into operation (compte_id,type,montant,date_operation) values(?,?,?,?)", Statement.RETURN_GENERATED_KEYS)){
                ps.setInt(1,o.getCompteId());
                ps.setString(2,o.getType().name());
                ps.setDouble(3,o.getMontant());
                ps.setObject(4,o.getLocaleDateTime());
                ps.executeUpdate();
                try(ResultSet rs = ps.getGeneratedKeys()){
                    if (rs.next()){
                        o.setId(rs.getInt(1));
                    }
                }
            }
        });
    }

    public List<Operation> findByCompte(int id) {
        Connection cnx = ConnexionBD.getConnection();
        List<Operation> operations = new ArrayList<>();
        try(PreparedStatement ps = cnx.prepareStatement("select * from operation where compte_id=? order by id")){
            ps.setInt(1,id);
            try(ResultSet rs = ps.executeQuery()){
                while(rs.next()){
                    operations.add(new Operation(rs.getInt("id"),rs.getInt("compte_id"), TypeOperation.valueOf(rs.getString("type")),rs.getDouble("montant"),(LocalDateTime) rs.getObject("date_operation")));
                }
            }
            return operations;
        }catch(Exception e){
            throw new BDException("Operations not found",e);
        }
    }
}
