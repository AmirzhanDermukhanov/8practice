package decorator;

public class SalesReport implements IReport {

    @Override
    public String generate() {
        return """
                SALES REPORT
                ------------------------------
                2026-03-01 | Order #1001 | Amount: 12000
                2026-03-05 | Order #1002 | Amount: 8000
                2026-03-10 | Order #1003 | Amount: 18500
                """;
    }
}