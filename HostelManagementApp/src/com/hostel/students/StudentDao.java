package com.hostel.students;
import java.io.IOException;
import java.sql.*;

public class StudentDao {

	public static void addStudent(Student st) throws SQLException {
		 
		Connection con = ConnectionProvider.CreateConnection();
		
		String q = "insert into Students (Name,Roll_No,Phone_No,Room_No,Address) values(?,?,?,?,?)";
		PreparedStatement ps =  con.prepareStatement(q);
		ps.setString(1,st.getName());
		ps.setString(3, st.getPhone());
		ps.setString(2, st.getRoll_No());
		ps.setInt(4, st.getRoom_No());
		ps.setString(5, st.getAddress());
		
		ps.executeUpdate();
		
		System.out.println("Student Added Successfully.");
		
	}
	
	public static boolean removeStudent(int sid) {
		
		boolean f = false;
		
		try {
			Connection con = ConnectionProvider.CreateConnection();
			 String q = "Delete from Students where Sid=?";
			 PreparedStatement ps = con.prepareStatement(q);
			 ps.setInt(1,sid);
			 ps.executeUpdate();
			 f=true;
			
		} catch (SQLException e) {
			 
			e.printStackTrace();
		}
		
		 
		
		return f;
	}

	public static void searchRoom(String roll_No) {

	    try {
	        Connection con = ConnectionProvider.CreateConnection();

	        String q = "SELECT Room_No FROM Students WHERE Roll_No = ?";

	        PreparedStatement pst = con.prepareStatement(q);
	        pst.setString(1, roll_No);

	        ResultSet rs = pst.executeQuery();

	        if (rs.next()) {
	            int roomNo = rs.getInt("Room_No");
                System.out.println("+---------------------+");
	            System.out.println("Roll No -> " + roll_No);
	            System.out.println("Room No -> " + roomNo);
	            System.out.println("+---------------------+");
	        } else {
	            System.out.println("Student not found");
	        }

	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	}

	public static void UpdateDetails(int sid, Student st) throws IOException {
		 
		try {
			Connection con = ConnectionProvider.CreateConnection();
			String q = "update Students set Name=?,Roll_No=?,Phone_No=?,Room_No=?,Address=? where Sid=?";
			PreparedStatement ps = con.prepareStatement(q);
			ps.setString(1,st.getName());
			ps.setString(2,st.getRoll_No());
			ps.setString(3,st.getPhone());
			ps.setInt(4,st.getRoom_No());
			ps.setString(5,st.getAddress());
			ps.setInt(6, sid);
			ps.executeUpdate();
			System.out.println("Update Successfully.....");
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
	    
	    
		
	}

	public static void displayStudents() {
		 
		try {
			Connection con = ConnectionProvider.CreateConnection();
			String q = "Select * From Students";
			Statement st = con.createStatement();
			ResultSet rs = st.executeQuery(q);
			while(rs.next()) {
				int Id = rs.getInt(1);
				String Name = rs.getString(2);
				String Roll_No = rs.getString(3);
				String Phone_No = rs.getString(4);
				int Room_No = rs.getInt(5);
				String Address = rs.getString(6);
				
				System.out.println("+--------------------------+");
				System.out.println("ID : " +Id);
				System.out.println("Name : " +Name);
				System.out.println("Roll_No : " +Roll_No);
				System.out.println("Phone : " +Phone_No);
				System.out.println("Room_No : " +Room_No);
				System.out.println("Address : " +Address);
				System.out.println("+--------------------------+");
			}
			
			
		} catch (SQLException e) {
			 
			e.printStackTrace();
		}
		
		
	}

	 
	

}
