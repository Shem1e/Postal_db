package com.postal_db;

import java.math.BigDecimal;
import java.time.LocalDate;

public class ShipmentInfoDTO {

    private Integer shipmentNumber;
    private LocalDate acceptanceDate;
    private String branchName;
    private String branchAddress;
    private String serviceName;
    private String billingUnit;
    private Integer quantity;
    private BigDecimal agreedPrice;
    private String phones;

    public ShipmentInfoDTO(
            Integer shipmentNumber,
            LocalDate acceptanceDate,
            String branchName,
            String branchAddress,
            String serviceName,
            String billingUnit,
            Integer quantity,
            BigDecimal agreedPrice,
            String phones
    ) {
        this.shipmentNumber = shipmentNumber;
        this.acceptanceDate = acceptanceDate;
        this.branchName = branchName;
        this.branchAddress = branchAddress;
        this.serviceName = serviceName;
        this.billingUnit = billingUnit;
        this.quantity = quantity;
        this.agreedPrice = agreedPrice;
        this.phones = phones;
    }

    public Integer getShipmentNumber() { return shipmentNumber; }
    public LocalDate getAcceptanceDate() { return acceptanceDate; }
    public String getBranchName() { return branchName; }
    public String getBranchAddress() { return branchAddress; }
    public String getServiceName() { return serviceName; }
    public String getBillingUnit() { return billingUnit; }
    public Integer getQuantity() { return quantity; }
    public BigDecimal getAgreedPrice() { return agreedPrice; }
    public String getPhones() { return phones; }

    @Override
    public String toString() {
        return String.format(
                "%d | %s | %s | %s | %s | %s | %d | %.2f | %s",
                shipmentNumber,
                acceptanceDate,
                branchName,
                branchAddress,
                serviceName,
                billingUnit,
                quantity,
                agreedPrice,
                phones
        );
    }
}