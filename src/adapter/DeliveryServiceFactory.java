package adapter;

public class DeliveryServiceFactory {

    public static IInternalDeliveryService createService(String type) {
        if (type.equalsIgnoreCase("internal")) {
            return new InternalDeliveryService();
        } else if (type.equalsIgnoreCase("externalA")) {
            return new LogisticsAdapterA(new ExternalLogisticsServiceA());
        } else if (type.equalsIgnoreCase("externalB")) {
            return new LogisticsAdapterB(new ExternalLogisticsServiceB());
        } else {
            throw new IllegalArgumentException("Unknown delivery service type: " + type);
        }
    }
}