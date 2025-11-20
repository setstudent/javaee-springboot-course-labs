package com.demo.model;

import jakarta.persistence.*;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "members")
public class Member {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	
	@Column(name = "USERNAME" , length=80)
	private String name;
	
	@Column(name = "EMAIL" , length=80)
	private String email;
	
	@Column(name = "PHONE" , length=20)
	private String cellphone;
	
	@Column(name = "PASSWORD" , length=10)
	private String password;
	
	@Column(name = "ADDRESS",length=200)
	private String address;

	public Member(String name, String email, String cellphone, String password, String address) {		
		this.name = name;
		this.email = email;
		this.cellphone = cellphone;
		this.password = password;
		this.address = address;
	}

	
}

