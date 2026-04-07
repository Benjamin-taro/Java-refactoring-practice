package practice.p002;

import org.springframework.stereotype.Service;

@Service
public class PricingService {

    public double calculatePrice(int quantity, double unitPrice, String memberType) {
        double subtotal = quantity * unitPrice;

        if ("GOLD".equals(memberType)) {
            subtotal = subtotal * (1 - 0.15);
        } else if ("SILVER".equals(memberType)) {
            subtotal = subtotal * (1 - 0.08);
        } else if ("BRONZE".equals(memberType)) {
            subtotal = subtotal * (1 - 0.03);
        }

        if (quantity >= 50) {
            subtotal = subtotal * (1 - 0.10);
        } else if (quantity >= 20) {
            subtotal = subtotal * (1 - 0.05);
        } else if (quantity >= 10) {
            subtotal = subtotal * (1 - 0.02);
        }

        if (subtotal > 100000) {
            subtotal = subtotal * (1 - 0.05);
        }

        return Math.round(subtotal * 100.0) / 100.0;
    }

    public String getPricingTier(double totalAmount) {
        if (totalAmount >= 100000) {
            return "プラチナ";
        } else if (totalAmount >= 50000) {
            return "ゴールド";
        } else if (totalAmount >= 10000) {
            return "シルバー";
        } else {
            return "スタンダード";
        }
    }
}
