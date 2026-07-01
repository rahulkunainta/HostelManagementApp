package com.hostel.students;

public class Student {
	
	private String Name;
	private String Roll_No;
	private String Phone;
	private int Room_No;
	private String Address;
	
	public Student() {
		
	}
	
	public Student(String Name, String Roll_No,String Phone, int Room_No, String Address) {
		this.Name=Name;
		this.Roll_No=Roll_No;
		this.Phone=Phone;
		this.Room_No=Room_No;
		this.Address=Address;
	}

	public String getName() {
		return Name;
	}

	public void setName(String name) {
		Name = name;
	}

	public String getRoll_No() {
		return Roll_No;
	}

	public void setRoll_No(String roll_No) {
		Roll_No = roll_No;
	}

	public String getPhone() {
		return Phone;
	}

	public void setPhone(String phone) {
		Phone = phone;
	}

	public int getRoom_No() {
		return Room_No;
	}

	public void setRoom_No(int room_No) {
		Room_No = room_No;
	}

	public String getAddress() {
		return Address;
	}

	public void setAddress(String address) {
		Address = address;
	}
	
	

}
