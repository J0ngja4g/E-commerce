package FactoryMethodPattern;

public class ShipmentFactory {
    public Shipment CreateShipments(String type) {
        if ("STANDARD".equals(type)) {
            return new standardShipment();
        }
        else if ("EXPRESS".equals(type)) {
            return new ExpressShipment();
        }
        throw new IllegalArgumentException("Unknow shipment");
    }
}
