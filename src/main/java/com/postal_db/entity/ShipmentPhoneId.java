package com.postal_db.entity;

import javax.persistence.Column;
import javax.persistence.Embeddable;
import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class ShipmentPhoneId implements Serializable {

    private static final long serialVersionUID = 1L;

    @Column(name = "номер_відправлення", nullable = false)
    private Integer shipmentNumber;

    @Column(name = "телефон", nullable = false, length = 20)
    private String phone;

    public ShipmentPhoneId() {
    }

    public ShipmentPhoneId(Integer shipmentNumber, String phone) {
        this.shipmentNumber = shipmentNumber;
        this.phone = phone;
    }

    public Integer getShipmentNumber() {
        return shipmentNumber;
    }

    public void setShipmentNumber(Integer shipmentNumber) {
        this.shipmentNumber = shipmentNumber;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ShipmentPhoneId that)) return false;
        return Objects.equals(shipmentNumber, that.shipmentNumber)
                && Objects.equals(phone, that.phone);
    }

    @Override
    public int hashCode() {
        return Objects.hash(shipmentNumber, phone);
    }
}