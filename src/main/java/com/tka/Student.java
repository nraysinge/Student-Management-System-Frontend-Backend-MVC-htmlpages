package com.tka;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Student {
	 	
		@Id
		@GeneratedValue (strategy = GenerationType.IDENTITY)
		private int id;
	    private String name;
	    private String email;
	    private String mobile;
	    private String address;
	    private String standard;
	    private String school;
	    private String username;
	    private String password;
	    
		public Student() {
			super();
			// TODO Auto-generated constructor stub
		}
		public Student(int id, String name, String email, String mobile, String address, String standard, String school,
				String username, String password) {
			super();
			this.id = id;
			this.name = name;
			this.email = email;
			this.mobile = mobile;
			this.address = address;
			this.standard = standard;
			this.school = school;
			this.username = username;
			this.password = password;
		}
		@Override
		public String toString() {
			return "Student [id=" + id + ", name=" + name + ", email=" + email + ", mobile=" + mobile + ", address="
					+ address + ", standard=" + standard + ", school=" + school + ", username=" + username
					+ ", password=" + password + "]";
		}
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
		public String getMobile() {
			return mobile;
		}
		public void setMobile(String mobile) {
			this.mobile = mobile;
		}
		public String getAddress() {
			return address;
		}
		public void setAddress(String address) {
			this.address = address;
		}
		public String getStandard() {
			return standard;
		}
		public void setStandard(String standard) {
			this.standard = standard;
		}
		public String getSchool() {
			return school;
		}
		public void setSchool(String school) {
			this.school = school;
		}
		public String getUsername() {
			return username;
		}
		public void setUsername(String username) {
			this.username = username;
		}
		public String getPassword() {
			return password;
		}
		public void setPassword(String password) {
			this.password = password;
		}
	    
	    
}

