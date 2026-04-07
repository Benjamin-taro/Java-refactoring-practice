package practice.p001;

public class OrderResult {
    private final boolean success;
    private final double totalPrice;
    private final String message;

    public OrderResult(boolean success, double totalPrice, String message) {
        this.success = success;
        this.totalPrice = totalPrice;
        this.message = message;
    }

    public boolean isSuccess() { return success; }
    public double getTotalPrice() { return totalPrice; }
    public String getMessage() { return message; }
}
