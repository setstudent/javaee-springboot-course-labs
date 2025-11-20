package com.demo.model;

import jakarta.persistence.*;

@Entity
@Table(name="users")
public class User {
	@Id
	@Column(name="userId")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
    int userId;
	@Column(name="userName",length=80 , nullable=false)
    String userName;
	@Column(name="userEmail",length=80)
    String userEmail;
	
	public User() {}
	public User(int userId, String userName, String userEmail) {
		
		this.userId = userId;
		this.userName = userName;
		this.userEmail = userEmail;
	}
	public int getUserId() {
		return userId;
	}
	public void setUserId(int userId) {
		this.userId = userId;
	}
	public String getUserName() {
		return userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}
	public String getUserEmail() {
		return userEmail;
	}
	public void setUserEmail(String userEmail) {
		this.userEmail = userEmail;
	}
	@Override
	public String toString() {
		return "User [userId=" + userId + ", userName=" + userName + ", userEmail=" + userEmail + "]";
	}
    
	
}
