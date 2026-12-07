package banque.dao;

import banque.config.ConnexionBD;
import banque.entities.CompteBancaire;
import banque.exceptions.BDException;
import banque.repository.CompteRepository;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class CompteDao implements CompteRepository {
    public void insert(CompteBancaire c){
        ConnexionBD.commit(()->
        {
            Connection cnx = ConnexionBD.getConnection();
            try(PreparedStatement ps = cnx.prepareStatement("insert into compte (titulaire,solde) values(?,?)", Statement.RETURN_GENERATED_KEYS)){
                ps.setString(1, c.getTitulaire());
                ps.setDouble(2, c.getSolde());
                ps.executeUpdate();
                try(ResultSet rs = ps.getGeneratedKeys()){
                    if (rs.next()) c.setId(rs.getInt(1));
                }
            }
        }
        );
    }
    public void update(CompteBancaire c){
        ConnexionBD.commit(()->
                {
                    Connection cnx = ConnexionBD.getConnection();
                    try(PreparedStatement ps = cnx.prepareStatement("update compte set titulaire = ? , solde = ? where id = ?", Statement.RETURN_GENERATED_KEYS)){
                        ps.setString(1, c.getTitulaire());
                        ps.setDouble(2, c.getSolde());
                        ps.setInt(3, c.getId());
                        ps.executeUpdate();
                    }
                }
        );
    }
    public void save(CompteBancaire c){
        if (c.getId() == null) insert(c);
        else update(c);
    }

    public Optional<CompteBancaire> findById(int id) {
        Connection cnx = ConnexionBD.getConnection();
        try(PreparedStatement ps = cnx.prepareStatement("select * from compte where id = ?")){
            ps.setInt(1,id);
            try(ResultSet rs = ps.executeQuery()){
                if(rs.next()){
                    CompteBancaire c= new CompteBancaire(id,rs.getString("titulaire"),rs.getDouble("solde"));
                    return Optional.of(c);
                }
                return Optional.empty();
            }
        }catch(Exception e){
            throw new BDException("Failed to find account",e);
        }
    }

    public List<CompteBancaire> findAll() {
       Connection cnx = ConnexionBD.getConnection();
       List<CompteBancaire> list = new ArrayList<>();
       try(PreparedStatement ps = cnx.prepareStatement("select * from compte")){
           try(ResultSet rs = ps.executeQuery()){
               while (rs.next()){
                   CompteBancaire c = new CompteBancaire(rs.getInt("id"),rs.getString("titulaire"),rs.getDouble("solde"));
                   list.add(c);
               }
               return list;
           }
       }catch (Exception e){
           throw new BDException("Failed to find any account ",e);
       }
    }

}
