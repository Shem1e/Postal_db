package com.postal_db.entity;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "відділення")
public class Branch {

    @Id
    @Column(name = "відділення_відправлення", nullable = false, length = 50)
    private String branchName;

    @Column(name = "адреса_відділення", nullable = false, length = 255)
    private String address;

    @OneToMany(mappedBy = "branch", fetch = FetchType.LAZY)
    private List<Shipment> shipments = new ArrayList<>();

    public Branch() {
    }

    public Branch(String branchName, String address) {
        this.branchName = branchName;
        this.address = address;
    }

    public String getBranchName() {
        return branchName;
    }

    public void setBranchName(String branchName) {
        this.branchName = branchName;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public List<Shipment> getShipments() {
        return shipments;
    }

    public void setShipments(List<Shipment> shipments) {
        this.shipments = shipments;
    }

    @Override
    public String toString() {
        return "Branch{branchName='" + branchName + "', address='" + address + "'}";
    }
}