package adapter;

public class AdapterDemo {

    public static void run() {
        System.out.println("========== ADAPTER PATTERN ==========");

        String orderId = "1001";
        double weight = 3.5;

        IInternalDeliveryService internalService = DeliveryServiceFactory.createService("internal");
        System.out.println("\nInternal delivery:");
        internalService.deliverOrder(orderId);
        System.out.println(internalService.getDeliveryStatus(orderId));
        System.out.println("Cost: " + internalService.calculateDeliveryCost(orderId, weight));

        IInternalDeliveryService externalA = DeliveryServiceFactory.createService("externalA");
        System.out.println("\nExternal delivery A:");
        externalA.deliverOrder(orderId);
        System.out.println(externalA.getDeliveryStatus(orderId));
        System.out.println("Cost: " + externalA.calculateDeliveryCost(orderId, weight));

        IInternalDeliveryService externalB = DeliveryServiceFactory.createService("externalB");
        System.out.println("\nExternal delivery B:");
        externalB.deliverOrder(orderId);
        System.out.println(externalB.getDeliveryStatus(orderId));
        System.out.println("Cost: " + externalB.calculateDeliveryCost(orderId, weight));
    }
}