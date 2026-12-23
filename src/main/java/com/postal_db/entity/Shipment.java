package com.postal_db.entity;

import javax.persistence.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "відправлення")
public class Shipment {

    @Id
    @Column(name = "номер_відправлення", nullable = false)
    private Integer shipmentNumber;

    @Column(name = "дата_приймання", nullable = false)
    private LocalDate acceptanceDate;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(
            name = "відділення_відправлення",
            nullable = false,
            foreignKey = @ForeignKey(name = "fk_відправлення_відділення")
    )
    private Branch branch;

    @OneToMany(mappedBy = "shipment", fetch = FetchType.LAZY)
    private List<ShipmentService> shipmentServices = new ArrayList<>();

    @OneToMany(mappedBy = "shipment", fetch = FetchType.LAZY)
    private List<ShipmentPhone> phones = new ArrayList<>();

    public Shipment() {
    }

    public Shipment(Integer shipmentNumber, LocalDate acceptanceDate, Branch branch) {
        this.shipmentNumber = shipmentNumber;
        this.acceptanceDate = acceptanceDate;
        this.branch = branch;
    }

    public Integer getShipmentNumber() {
        return shipmentNumber;
    }

    public void setShipmentNumber(Integer shipmentNumber) {
        this.shipmentNumber = shipmentNumber;
    }

    public LocalDate getAcceptanceDate() {
        return acceptanceDate;
    }

    public void setAcceptanceDate(LocalDate acceptanceDate) {
        this.acceptanceDate = acceptanceDate;
    }

    public Branch getBranch() {
        return branch;
    }

    public void setBranch(Branch branch) {
        this.branch = branch;
    }

    public List<ShipmentService> getShipmentServices() {
        return shipmentServices;
    }

    public void setShipmentServices(List<ShipmentService> shipmentServices) {
        this.shipmentServices = shipmentServices;
    }

    public List<ShipmentPhone> getPhones() {
        return phones;
    }

    public void setPhones(List<ShipmentPhone> phones) {
        this.phones = phones;
    }

    @Override
    public String toString() {
        return "Shipment{shipmentNumber=" + shipmentNumber + ", acceptanceDate=" + acceptanceDate + "}";
    }
}