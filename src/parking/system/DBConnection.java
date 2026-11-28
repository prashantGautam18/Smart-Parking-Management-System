package parking.system;
import java.sql.Connection;
import java.sql.DriverManager;

class DBConnection
{
	    static Connection connect() {
	        try {
	            return DriverManager.getConnection(
	                "jdbc:mysql://localhost:3306/parking_db",
	                "root",
	                "your_password"   // change this
	            );
	        } catch (Exception e) {
	            System.out.println("DB Connection Failed");
	            return null;
	        }
	    }
	}

