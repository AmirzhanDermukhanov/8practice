package decorator;

public class UserReport implements IReport {

    @Override
    public String generate() {
        return """
                USER REPORT
                ------------------------------
                Amir    | Customer | Premium
                Aigerim | Customer | Standard
                Nurlan  | Seller   | Premium
                """;
    }
}