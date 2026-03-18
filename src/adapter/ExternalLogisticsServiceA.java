package adapter;

public class ExternalLogisticsServiceA {

    public void shipItem(int itemId) {
        System.out.println("[External A] Shipping item: " + itemId);
    }

    public String trackShipment(int shipmentId) {
        return "[External A] Shipment " + shipmentId + " is delivered.";
    }

    public double getShippingPrice(int itemId, double weight) {
        return 700 + weight * 120;
    }
}