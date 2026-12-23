package com.postal_db.entity;

import javax.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "послуги_відправлень")
public class ShipmentService {

    @EmbeddedId
    private ShipmentServiceId id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @MapsId("shipmentNumber")
    @JoinColumn(
            name = "номер_відправлення",
            nullable = false,
            foreignKey = @ForeignKey(name = "fk_послуги_відправлення")
    )
    private Shipment shipment;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @MapsId("serviceName")
    @JoinColumn(
            name = "послуга",
            nullable = false,
            foreignKey = @ForeignKey(name = "fk_послуги_довідник")
    )
    private ServiceItem service;

    @Column(name = "кількість", nullable = false)
    private Integer quantity;

    @Column(name = "погоджена_ціна_грн", nullable = false, precision = 10, scale = 2)
    private BigDecimal agreedPrice;

    public ShipmentService() {
    }

    public ShipmentService(Shipment shipment, ServiceItem service, Integer quantity, BigDecimal agreedPrice) {
        this.shipment = shipment;
        this.service = service;
        this.id = new ShipmentServiceId(
                shipment != null ? shipment.getShipmentNumber() : null,
                service != null ? service.getServiceName() : null
        );
        this.quantity = quantity;
        this.agreedPrice = agreedPrice;
    }

    public ShipmentServiceId getId() {
        return id;
    }

    public void setId(ShipmentServiceId id) {
        this.id = id;
    }

    public Shipment getShipment() {
        return shipment;
    }

    public void setShipment(Shipment shipment) {
        this.shipment = shipment;
    }

    public ServiceItem getService() {
        return service;
    }

    public void setService(ServiceItem service) {
        this.service = service;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public BigDecimal getAgreedPrice() {
        return agreedPrice;
    }

    public void setAgreedPrice(BigDecimal agreedPrice) {
        this.agreedPrice = agreedPrice;
    }

    @Override
    public String toString() {
        return "ShipmentService{id=" + (id != null ? id.getShipmentNumber() + "/" + id.getServiceName() : "null")
                + ", quantity=" + quantity + ", agreedPrice=" + agreedPrice + "}";
    }
}