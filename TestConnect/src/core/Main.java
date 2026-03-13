package core;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class Main {

	public static void main(String[] args) {
		
		
		String host = "jdbc:mysql://localhost:3306/stream";
		
		try (Connection conn = DriverManager.getConnection(host, "bob", "hello")){
			Statement stmt = conn.createStatement();
			ResultSet result = stmt.executeQuery("SELECT * FROM main");
			
			while(result.next()) {
				System.out.println(result.getString("name"));
			}
			
		} catch(Exception e) {
			e.printStackTrace();
		}
		
	}

}
