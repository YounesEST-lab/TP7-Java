package banque.config;
import banque.exceptions.BDException;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class ConnexionBD {
    private static Connection connection;
    public static Connection getConnection(){
        if (connection == null){
            try{
                Properties props = getProperties("db.properties");
                String url = props.getProperty("db.url");
                String username = props.getProperty("db.user");
                String password = props.getProperty("db.password");
                connection = DriverManager.getConnection(url,username,password);
            }catch (Exception e){
                throw new BDException("Failed to connect : ",e);
            }
        }
        return connection;
    }
    private static Properties getProperties(String file){
        Properties props = new Properties();
        try
            (InputStream in = ConnexionBD.class.getClassLoader().getResourceAsStream(file)){
            if ( in == null){
                throw new BDException("Configuration file not found : "+file,null);
            }
            props.load(in);
        }catch (Exception e){
            throw new BDException("Failed to load configuration file : "+file,e);
        }
        return props;
    }
    public static void fermer(){
        if (connection != null){
            try{
                connection.close();
            }catch (Exception e){
                throw new BDException("Can't close Connection : ",e);
            }
            finally{connection = null;}
        }
    }
    public static void rollback() {
        if (connection != null){
            try {
                connection.rollback();
            }catch (SQLException e){
                throw  new BDException("Failed to rollback connection : ",e);
            }
        }
    }
    public static void commit(ActionBD action){
        Connection c = getConnection();
            try{
                if (! c.getAutoCommit()){
                    action.executer();
                    return;
                }
                try{
                    c.setAutoCommit(false);
                action.executer();
                c.commit();
                }catch (SQLException | RuntimeException e){
                    rollback();
                    throw e;
                }
                finally{
                    c.setAutoCommit(true);
                }
            }
            catch (SQLException e){
                throw new BDException("Failed to commit connection : ",e);
        }
    }
}
