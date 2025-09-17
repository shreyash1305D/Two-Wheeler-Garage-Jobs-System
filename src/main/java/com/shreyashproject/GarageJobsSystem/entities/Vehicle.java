package com.shreyashproject.GarageJobsSystem.entities;

import java.time.LocalDate;
import jakarta.persistence.Id;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="vehicle")
public class Vehicle {
	    @Id
	    @GeneratedValue(strategy=GenerationType.IDENTITY)
	    private int vehicleId;

	    @ManyToOne
	    @JoinColumn(name = "customerId")
	    private Customer customer;

	    private String regNumber;
	    private String brand;
	    private String model;
	    private LocalDate purchaseDate;
	    private LocalDate lastServiceDate;
	    
		public int getVehicleId() {
			return vehicleId;
		}
		public void setVehicleId(int vehicleId) {
			this.vehicleId = vehicleId;
		}
		public Customer getCustomer() {
			return customer;
		}
		public void setCustomer(Customer customer) {
			this.customer = customer;
		}
		public String getRegNumber() {
			return regNumber;
		}
		public void setRegNumber(String regNumber) {
			this.regNumber = regNumber;
		}
		public String getBrand() {
			return brand;
		}
		public void setBrand(String brand) {
			this.brand = brand;
		}
		public String getModel() {
			return model;
		}
		public void setModel(String model) {
			this.model = model;
		}
		public LocalDate getPurchaseDate() {
			return purchaseDate;
		}
		public void setPurchaseDate(LocalDate purchaseDate) {
			this.purchaseDate = purchaseDate;
		}
		public LocalDate getLastServiceDate() {
			return lastServiceDate;
		}
		public void setLastServiceDate(LocalDate lastServiceDate) {
			this.lastServiceDate = lastServiceDate;
	}
	    
	}

