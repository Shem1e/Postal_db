package com.postal_db.entity;

import javax.persistence.*;

@Entity
@Table(name = "телефони_відправлень")
public class ShipmentPhone {

    @EmbeddedId
    private ShipmentPhoneId id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @MapsId("shipmentNumber")
    @JoinColumn(
            name = "номер_відправлення",
            nullable = false,
            foreignKey = @ForeignKey(name = "fk_телефони_відправлення")
    )
    private Shipment shipment;

    public ShipmentPhone() {
    }

    public ShipmentPhone(Shipment shipment, String phone) {
        this.shipment = shipment;
        this.id = new ShipmentPhoneId(
                shipment != null ? shipment.getShipmentNumber() : null,
                phone
        );
    }

    public ShipmentPhoneId getId() {
        return id;
    }

    public void setId(ShipmentPhoneId id) {
        this.id = id;
    }

    public Shipment getShipment() {
        return shipment;
    }

    public void setShipment(Shipment shipment) {
        this.shipment = shipment;
    }

    public String getPhone() {
        return id != null ? id.getPhone() : null;
    }

    @Override
    public String toString() {
        return "ShipmentPhone{shipment=" + (id != null ? id.getShipmentNumber() : "null")
                + ", phone='" + getPhone() + "'}";
    }
}