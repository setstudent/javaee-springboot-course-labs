package com.demo.model;



import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.*;

@Entity
@Table(name="coffees")
public class Coffee implements java.io.Serializable{
	
	@Id
	@Column(name="COF_Name")
    private String cofName;
	@Column(name="price", columnDefinition="Decimal(10,2)")
    private double price;
    private int sales;
    private int total;
    
    //@JsonIgnoreProperties("coffees")
    @JsonBackReference  //跟 Supplier @JsonManagedReference 對應設定 
    @ManyToOne
    @JoinColumn(name="SUP_ID", nullable=false)
    private Supplier supplier;
    
    public Coffee() {}

	public Coffee(String cofName, double price, int sales, int total) {
		
		this.cofName = cofName;
		this.price = price;
		this.sales = sales;
		this.total = total;
		
	}
	public String getCofName() {
		return cofName;
	}
	public void setCofName(String cofName) {
		this.cofName = cofName;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	public int getSales() {
		return sales;
	}
	public void setSales(int sales) {
		this.sales = sales;
	}
	public int getTotal() {
		return total;
	}
	public void setTotal(int total) {
		this.total = total;
	}
	public Supplier getSupplier() {
		return supplier;
	}
	public void setSupplier(Supplier supplier) {
		this.supplier = supplier;
	}
	@Override
	public String toString() {
		return "Coffee [cofName=" + cofName + ", price=" + price + ", sales=" + sales + ", total=" + total	+ ", supplier=" + supplier + "]";
	}
}

