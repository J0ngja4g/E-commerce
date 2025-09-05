package DecoratorPattern;
import FactoryMethodPattern.Shipment;

public class GiftWrapDecorator extends ShipmentDecorator {
    public GiftWrapDecorator(Shipment wrappedShipment) {
        super(wrappedShipment);
    }

    @Override
    public String getInfo() {
        return wrappedShipment.getInfo()+"+ Gift Wrapped";
    }
    
    @Override
    public double getCost() {
        return wrappedShipment.getCost()+50.0;
    }
}
