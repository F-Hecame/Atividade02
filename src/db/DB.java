package db;
import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class DB {
	
	private static Connection conexao;
	
	private static Properties getPropriedade() throws IOException {
		FileInputStream file = new FileInputStream("./properties/db.properties");
		Properties p = new Properties();
		p.load(file);
		return p;
	}
	
	public static Connection getConexao() throws SQLException, IOException {
		Properties  p = DB.getPropriedade();
		conexao = DriverManager.getConnection(p.getProperty("host"), 
											  p.getProperty("user"), 
											  p.getProperty("password"));
		return conexao;
	}
	
	public static boolean closeConnetion() throws SQLException {
		if (conexao != null) {
			   conexao.close();
			   return true;
			}
		else {
			return false;
		}
		}

    public static void closeConnection() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'closeConnection'");
    }

}