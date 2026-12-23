package com.postal_db.entity;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "послуги")
public class ServiceItem {

    @Id
    @Column(name = "послуга", nullable = false, length = 100)
    private String serviceName;

    @Column(name = "одиниця_тарифікації", nullable = false, length = 50)
    private String billingUnit;

    @OneToMany(mappedBy = "service", fetch = FetchType.LAZY)
    private List<ShipmentService> shipmentServices = new ArrayList<>();

    public ServiceItem() {
    }

    public ServiceItem(String serviceName, String billingUnit) {
        this.serviceName = serviceName;
        this.billingUnit = billingUnit;
    }

    public String getServiceName() {
        return serviceName;
    }

    public void setServiceName(String serviceName) {
        this.serviceName = serviceName;
    }

    public String getBillingUnit() {
        return billingUnit;
    }

    public void setBillingUnit(String billingUnit) {
        this.billingUnit = billingUnit;
    }

    public List<ShipmentService> getShipmentServices() {
        return shipmentServices;
    }

    public void setShipmentServices(List<ShipmentService> shipmentServices) {
        this.shipmentServices = shipmentServices;
    }

    @Override
    public String toString() {
        return "ServiceItem{serviceName='" + serviceName + "', billingUnit='" + billingUnit + "'}";
    }
}