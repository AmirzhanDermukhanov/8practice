package adapter;

public class InternalDeliveryService implements IInternalDeliveryService {

    @Override
    public void deliverOrder(String orderId) {
        System.out.println("[Internal] Delivering order: " + orderId);
    }

    @Override
    public String getDeliveryStatus(String orderId) {
        return "[Internal] Order " + orderId + " is in transit.";
    }

    @Override
    public double calculateDeliveryCost(String orderId, double weight) {
        return 500 + weight * 100;
    }
}