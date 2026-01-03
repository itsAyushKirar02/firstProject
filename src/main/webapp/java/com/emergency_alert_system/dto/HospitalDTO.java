package com.emergency_alert_system.dto;

public class HospitalDTO {
	
//	+----------+--------------+------+-----+---------+----------------+
//	| Field    | Type         | Null | Key | Default | Extra          |
//	+----------+--------------+------+-----+---------+----------------+
//	| id       | int          | NO   | PRI | NULL    | auto_increment |
//	| name     | varchar(100) | NO   |     | NULL    |                |
//	| email    | varchar(100) | YES  | UNI | NULL    |                |
//	| contact  | varchar(15)  | NO   | UNI | NULL    |                |
//	| location | varchar(255) | NO   |     | NULL    |                |
//	+----------+--------------+------+-----+---------+----------------+
	
	
	private int id;
	private String name;
	private String email;
	private String password;
	private String contact;
	private String location;
	private String role;
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getContact() {
		return contact;
	}
	public void setContact(String contact) {
		this.contact = contact;
	}
	public String getLocation() {
		return location;
	}
	public void setLocation(String location) {
		this.location = location;
	}
	public String getRole() {
		return role;
	}
	public void setRole(String role) {
		this.role = role;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}


	
	
}
