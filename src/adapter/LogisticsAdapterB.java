package adapter;

public class LogisticsAdapterB implements IInternalDeliveryService {
    private ExternalLogisticsServiceB serviceB;

    public LogisticsAdapterB(ExternalLogisticsServiceB serviceB) {
        this.serviceB = serviceB;
    }

    @Override
    public void deliverOrder(String orderId) {
        try {
            System.out.println("[Adapter B] Preparing package info...");
            serviceB.sendPackage("ORDER-" + orderId);
        } catch (Exception e) {
            System.out.println("[Adapter B] Delivery error: " + e.getMessage());
        }
    }

    @Override
    public String getDeliveryStatus(String orderId) {
        try {
            return serviceB.checkPackageStatus("TRACK-" + orderId);
        } catch (Exception e) {
            return "[Adapter B] Status error: " + e.getMessage();
        }
    }

    @Override
    public double calculateDeliveryCost(String orderId, double weight) {
        try {
            return serviceB.estimateCost("ORDER-" + orderId, weight);
        } catch (Exception e) {
            System.out.println("[Adapter B] Cost error: " + e.getMessage());
            return -1;
        }
    }
}