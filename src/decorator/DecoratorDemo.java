package decorator;

public class DecoratorDemo {

    public static void run() {
        System.out.println("========== DECORATOR PATTERN ==========");

        IReport salesReport = new SalesReport();
        salesReport = new DateFilterDecorator(salesReport, "2026-03-01", "2026-03-31");
        salesReport = new SortingDecorator(salesReport, "date");
        salesReport = new CsvExportDecorator(salesReport);

        System.out.println("\nSales report with decorators:");
        System.out.println(salesReport.generate());

        IReport userReport = new UserReport();
        userReport = new SortingDecorator(userReport, "name");
        userReport = new PdfExportDecorator(userReport);

        System.out.println("\nUser report with decorators:");
        System.out.println(userReport.generate());
    }
}