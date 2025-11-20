package com.demo.model;

import java.io.Serializable;
import jakarta.persistence.*;
import java.util.List;


/**
 * The persistent class for the mobile database table.
 * 
 */
@Entity
@NamedQuery(name="Mobile.findAll", query="SELECT m FROM Mobile m")
public class Mobile implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	private long id;

	@Column(name="mobile_company")
	private String mobileCompany;

	@Column(name="mobile_name")
	private String mobileName;

	//bi-directional many-to-one association to App
	@OneToMany(mappedBy="mobile", targetEntity = App.class, cascade=CascadeType.ALL)
	private List<App> apps;

	public Mobile() {
	}

	public long getId() {
		return this.id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getMobileCompany() {
		return this.mobileCompany;
	}

	public void setMobileCompany(String mobileCompany) {
		this.mobileCompany = mobileCompany;
	}

	public String getMobileName() {
		return this.mobileName;
	}

	public void setMobileName(String mobileName) {
		this.mobileName = mobileName;
	}

	public List<App> getApps() {
		return this.apps;
	}

	public void setApps(List<App> apps) {
		this.apps = apps;
	}

	public App addApp(App app) {
		getApps().add(app);
		app.setMobile(this);

		return app;
	}

	public App removeApp(App app) {
		getApps().remove(app);
		app.setMobile(null);

		return app;
	}

}