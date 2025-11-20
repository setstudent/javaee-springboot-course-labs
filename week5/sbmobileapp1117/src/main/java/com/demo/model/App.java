package com.demo.model;

import java.io.Serializable;

import java.math.BigInteger;

import jakarta.persistence.*;


/**
 * The persistent class for the app database table.
 * 
 */
@Entity
@NamedQuery(name="App.findAll", query="SELECT a FROM App a")
public class App implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	private long id;

	@Column(name="app_name")
	private String appName;

	@Column(name="app_size")
	private BigInteger appSize;

	//bi-directional many-to-one association to Mobile
	@ManyToOne()
	@JoinColumn(name="mobile_id", referencedColumnName="id")
	private Mobile mobile;

	public App() {
	}

	public long getId() {
		return this.id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getAppName() {
		return this.appName;
	}

	public void setAppName(String appName) {
		this.appName = appName;
	}

	public BigInteger getAppSize() {
		return this.appSize;
	}

	public void setAppSize(BigInteger appSize) {
		this.appSize = appSize;
	}

	public Mobile getMobile() {
		return this.mobile;
	}

	public void setMobile(Mobile mobile) {
		this.mobile = mobile;
	}

}