package com.demo.model;


import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.*;
import java.util.*;

@Entity
@Table(name="suppliers")
public class Supplier implements java.io.Serializable{	
	
	private static final long serialVersionUID = 1L;

	@Id
	@Column(name="SUP_ID")
	private Integer supId;
	
	@Column(name="SUP_Name")
	private String supName;
	private String street;
	private String city;
	@Column(name="state", columnDefinition="CHAR(2)")
	private String state;
	@Column(name="zip", columnDefinition="CHAR(5)")
	private String zip;
	
	
	@JsonManagedReference // 為防止遞迴循環讀取資料
	@OneToMany(mappedBy = "supplier", cascade=CascadeType.ALL)
	private List<Coffee> coffees;

	public Supplier() {}
	public Supplier(Integer supId, String supName, String street, String city, String state, String zip	) {
		
		this.supId = supId;
		this.supName = supName;
		this.street = street;
		this.city = city;
		this.state = state;
		this.zip = zip;
	}

	public Integer getSupId() {
		return supId;
	}

	public void setSupId(Integer supID) {
		this.supId = supID;
	}

	public String getSupName() {
		return supName;
	}

	public void setSupName(String supName) {
		this.supName = supName;
	}

	public String getStreet() {
		return street;
	}

	public void setStreet(String street) {
		this.street = street;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getState() {
		return state;
	}

	public void setState(String state) {
		this.state = state;
	}

	public String getZip() {
		return zip;
	}

	public void setZip(String zip) {
		this.zip = zip;
	}

	public List<Coffee> getCoffees() {
		return coffees;
	}

	public void setCoffees(List<Coffee> coffees) {
		this.coffees = coffees;
	}
    // toString() 沒有包含多的 Coffees
	@Override
	public String toString() {
		return "Supplier [supId=" + supId + ", supName=" + supName + ", street=" + street + ", city=" + city	+ ", state=" + state + ", zip=" + zip + "]";
	}		
}

