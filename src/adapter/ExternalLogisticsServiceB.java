package adapter;

public class ExternalLogisticsServiceB {

    public void sendPackage(String packageInfo) {
        System.out.println("[External B] Sending package: " + packageInfo);
    }

    public String checkPackageStatus(String trackingCode) {
        return "[External B] Package " + trackingCode + " is being processed.";
    }

    public double estimateCost(String packageInfo, double weight) {
        return 650 + weight * 150;
    }
}