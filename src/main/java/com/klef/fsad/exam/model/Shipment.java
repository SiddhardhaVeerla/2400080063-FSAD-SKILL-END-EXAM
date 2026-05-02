package com.klef.fsad.exam.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Column;

@Entity
public class Shipment {

    @Id
    @Column(nullable = false)
    private Long shipmentId; // Provided manually

    @Column(nullable = false)
    private String name;
    
    @Column(nullable = false)
    private String date; // Using String for simplicity, can be Date/LocalDate
    
    @Column(nullable = false)
    private String status;

    public Shipment() {
    }

    public Shipment(Long shipmentId, String name, String date, String status) {
        this.shipmentId = shipmentId;
        this.name = name;
        this.date = date;
        this.status = status;
    }

    public Long getShipmentId() {
        return shipmentId;
    }

    public void setShipmentId(Long shipmentId) {
        this.shipmentId = shipmentId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
