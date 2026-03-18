package adapter;

public class LogisticsAdapterA implements IInternalDeliveryService {
    private ExternalLogisticsServiceA serviceA;

    public LogisticsAdapterA(ExternalLogisticsServiceA serviceA) {
        this.serviceA = serviceA;
    }

    @Override
    public void deliverOrder(String orderId) {
        try {
            int itemId = Integer.parseInt(orderId);
            System.out.println("[Adapter A] Converting order to external format...");
            serviceA.shipItem(itemId);
        } catch (Exception e) {
            System.out.println("[Adapter A] Delivery error: " + e.getMessage());
        }
    }

    @Override
    public String getDeliveryStatus(String orderId) {
        try {
            int shipmentId = Integer.parseInt(orderId);
            return serviceA.trackShipment(shipmentId);
        } catch (Exception e) {
            return "[Adapter A] Status error: " + e.getMessage();
        }
    }

    @Override
    public double calculateDeliveryCost(String orderId, double weight) {
        try {
            int itemId = Integer.parseInt(orderId);
            return serviceA.getShippingPrice(itemId, weight);
        } catch (Exception e) {
            System.out.println("[Adapter A] Cost error: " + e.getMessage());
            return -1;
        }
    }
}