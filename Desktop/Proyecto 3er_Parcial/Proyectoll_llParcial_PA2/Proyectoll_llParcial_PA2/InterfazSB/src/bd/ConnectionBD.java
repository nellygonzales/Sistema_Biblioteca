package bd;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import java.sql.Connection;
import java.sql.SQLException;
/**
 *
 * @author grupo9
 */
public class ConnectionBD {
    private static final String URL = "jdbc:mysql://localhost:3306/sistem_biblioteca";
    private static final String USUARIO = "sistem_biblioteca";
    private static final String PASSWORD = "admin1234$";
    
    private static HikariDataSource dataSource;
    
    static{
        HikariConfig config = new HikariConfig();
        config.setJdbcUrl(URL);
        config.setUsername(USUARIO);
        config.setPassword(PASSWORD);
        config.setMaximumPoolSize(10); 
        config.setMinimumIdle(5); 
        config.setIdleTimeout(30000); 
        config.setMaxLifetime(200000); 
        config.setConnectionTimeout(100000);  
        
        dataSource = new HikariDataSource(config);
    }
    
    public static Connection getConnection() throws SQLException{
        return dataSource.getConnection();
    }
    
    public static void closePool(){
        if(dataSource != null){
            dataSource.close();
        }
    }
    
}
