package com.First;

import java.io.*;
import java.sql.SQLException;

import com.hostel.students.Student;
import com.hostel.students.StudentDao;
 

public class Start {
     
	public static void main(String[] args) throws NumberFormatException, IOException, SQLException {
		
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		
		System.out.println("Welcome to Hostel Mnagement App....");
		
		while(true) {
			
			System.out.println("Enter Your Choice..");
			System.out.println("Enter 1 for Add Student : ");
			System.out.println("Enter 2 for Delete Student : ");
			System.out.println("Enter 3 for Serach Student's Room : ");
			System.out.println("Enter 4 for Update Student, details : ");
			System.out.println("Enter 5 for Show Students : ");
			System.out.println("Enter 6 for Exit the App : ");
			
			int n = Integer.parseInt(br.readLine());
			
			if(n==1) {
				// Add Student
				System.out.println("Enter the name of the student :");
				String Name = br.readLine();
				System.out.println("Enter the Roll Number of the Student : ");
				String Roll_No = br.readLine();
				System.out.println("Enter the Phone_No of the Student : ");
				String Phone_No = br.readLine();
				System.out.println("Enter the Room No of the Student : ");
				int Room_No = Integer.parseInt(br.readLine());
			    System.out.println("Enter The Address Of the Student : ");
			    String Address = br.readLine();
			    
			    Student st = new Student(Name,Roll_No,Phone_No,Room_No,Address);
			    StudentDao.addStudent(st);
				
			
			} else if(n==2) {
				// Delete Student
				System.out.println("Enter the SID to remove the Student : ");
				int Sid = Integer.parseInt(br.readLine());
				boolean f = StudentDao.removeStudent(Sid);
				if(f) {
					System.out.println("Student Removed Succesfully");
				}else {
					System.out.println("something went wrong \n please Try Again....");
				}
			} else if (n==3) {
				// Search Student's Room
				System.out.println("Enter the Roll No. Of the Student : ");
				String Roll_No = br.readLine();
				StudentDao.searchRoom(Roll_No);
				 
			}else if (n==4) {
				// update
				System.out.println("Enter SID to Update student's details : ");
				int Sid = Integer.parseInt(br.readLine());
				System.out.println("Enter the name of the student :");
				String Name = br.readLine();
				System.out.println("Enter the Roll Number of the Student : ");
				String Roll_No = br.readLine();
				System.out.println("Enter the Phone_No of the Student : ");
				String Phone_No = br.readLine();
				System.out.println("Enter the Room No of the Student : ");
				int Room_No = Integer.parseInt(br.readLine());
			    System.out.println("Enter The Address Of the Student : ");
			    String Address = br.readLine();
			    Student st = new Student(Name,Roll_No,Phone_No,Room_No,Address);
                StudentDao.UpdateDetails(Sid,st);
				
				
				
			}else if(n==5) {
				// show all Students
				StudentDao.displayStudents();
			}else if(n==6) {
				// exit 
				break;
			}
			
			
		}
		System.out.println("Thank You For Using This App");
		
		
	}

}
