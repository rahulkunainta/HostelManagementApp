package com.hostel.students;
import java.sql.*;

public class ConnectionProvider {
	
	static Connection con;
	
	public static Connection CreateConnection() throws SQLException {
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			con = DriverManager.getConnection
					("jdbc:mysql://localhost:3306/Hostel_Management",
							"root","NewPassword123");
			
			
			
		} catch (ClassNotFoundException e) {
			 
			e.printStackTrace();
		}
		
		
		
		return con;
		
		
	}
	
	

}
