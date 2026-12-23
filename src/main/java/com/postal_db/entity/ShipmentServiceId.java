package com.postal_db.entity;

import javax.persistence.Column;
import javax.persistence.Embeddable;
import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class ShipmentServiceId implements Serializable {

    private static final long serialVersionUID = 1L;

    @Column(name = "номер_відправлення", nullable = false)
    private Integer shipmentNumber;

    @Column(name = "послуга", nullable = false, length = 100)
    private String serviceName;

    public ShipmentServiceId() {
    }

    public ShipmentServiceId(Integer shipmentNumber, String serviceName) {
        this.shipmentNumber = shipmentNumber;
        this.serviceName = serviceName;
    }

    public Integer getShipmentNumber() {
        return shipmentNumber;
    }

    public void setShipmentNumber(Integer shipmentNumber) {
        this.shipmentNumber = shipmentNumber;
    }

    public String getServiceName() {
        return serviceName;
    }

    public void setServiceName(String serviceName) {
        this.serviceName = serviceName;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ShipmentServiceId that)) return false;
        return Objects.equals(shipmentNumber, that.shipmentNumber)
                && Objects.equals(serviceName, that.serviceName);
    }

    @Override
    public int hashCode() {
        return Objects.hash(shipmentNumber, serviceName);
    }
}