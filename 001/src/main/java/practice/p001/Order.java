package practice.p001;

public class Order {
    private final String customerId;
    private final int quantity;
    private final double unitPrice;
    private final boolean isPremiumMember;

    public Order(String customerId, int quantity, double unitPrice, boolean isPremiumMember) {
        this.customerId = customerId;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
        this.isPremiumMember = isPremiumMember;
    }

    public String getCustomerId() { return customerId; }
    public int getQuantity() { return quantity; }
    public double getUnitPrice() { return unitPrice; }
    public boolean isPremiumMember() { return isPremiumMember; }
}
