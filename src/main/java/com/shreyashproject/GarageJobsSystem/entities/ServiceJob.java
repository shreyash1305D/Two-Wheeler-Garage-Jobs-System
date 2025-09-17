package com.shreyashproject.GarageJobsSystem.entities;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.persistence.Id;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="service")
public class ServiceJob {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long serviceId;
    
    @ManyToOne
    @JoinColumn(name = "vehicleId")
    private Vehicle vehicle;

    private String regNumber;

    public String getRegNumber() {
        return regNumber;
    }
    
    private LocalDate serviceDate;
    private String serviceType, description, mechanicName;
    private BigDecimal cost;
    
    @Enumerated(EnumType.STRING)
    private Status status;
    

    public enum Status {
        Pending, In_Progress, Completed, Cancelled
    }

	public Long getServiceId() {
		return serviceId;
	}

	public void setServiceId(Long serviceId) {
		this.serviceId = serviceId;
	}

	public Vehicle getVehicle() {
		return vehicle;
	}

	public void setVehicle(Vehicle vehicle2) {
		this.vehicle = vehicle2;
	}

	public LocalDate getServiceDate() {
		return serviceDate;
	}

	public void setServiceDate(LocalDate serviceDate) {
		this.serviceDate = serviceDate;
	}

	public String getServiceType() {
		return serviceType;
	}

	public void setServiceType(String serviceType) {
		this.serviceType = serviceType;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getMechanicName() {
		return mechanicName;
	}

	public void setMechanicName(String mechanicName) {
		this.mechanicName = mechanicName;
	}

	public BigDecimal getCost() {
		return cost;
	}

	public void setCost(BigDecimal cost) {
		this.cost = cost;
	}

	public Status getStatus() {
		return status;
	}

	public void setStatus(Status string) {
		this.status = string;
	}

}
