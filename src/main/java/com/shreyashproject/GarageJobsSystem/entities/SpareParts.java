package com.shreyashproject.GarageJobsSystem.entities;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "spare_part")
public class SpareParts {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "part_id")
    private Integer partId;
    
    @ManyToOne
    @JoinColumn(name = "service_id")
    private ServiceJob service;

    @Column(name = "part_name", nullable = false, length = 100)
    private String partName;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    @Column(name = "quantity", nullable = false)
    private Integer quantity;

    @Column(name = "unit_price", precision = 10, scale = 2)
    private BigDecimal unitPrice;

    // Getters and Setters
    public Integer getPartId() {
        return partId;
    }

    public void setPartId(Integer partId) {
        this.partId = partId;
    }
    public ServiceJob getService() {
        return service;
    }

    public void setService(ServiceJob service) {
        this.service = service;
    }
    public String getPartName() {
        return partName;
    }

    public void setPartName(String partName) {
        this.partName = partName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public BigDecimal getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(BigDecimal unitPrice) {
        this.unitPrice = unitPrice;
    }
}