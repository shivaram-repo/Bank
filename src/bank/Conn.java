package bank;
import java.sql.Connection;
import java.sql.DriverManager;

public class Conn {
	
Connection connection;
java.sql.Statement statement;
	

	public Conn(){
		
		try {
			connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/banksystem","username","password");     
			statement = connection.createStatement();
			
			
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
}
