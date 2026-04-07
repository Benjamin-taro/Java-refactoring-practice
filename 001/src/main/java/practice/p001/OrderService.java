package practice.p001;

import org.springframework.stereotype.Service;

@Service
public class OrderService {

    public OrderResult processOrder(Order order) {
        // バリデーション
        if (order.getCustomerId() == null || order.getCustomerId().isBlank()) {
            return new OrderResult(false, 0, "エラー: 顧客IDが指定されていません");
        }
        if (order.getQuantity() <= 0) {
            return new OrderResult(false, 0, "エラー: 数量は1以上を指定してください");
        }
        if (order.getUnitPrice() <= 0) {
            return new OrderResult(false, 0, "エラー: 単価は0より大きい値を指定してください");
        }

        // 金額計算
        double subtotal = order.getQuantity() * order.getUnitPrice();
        double discountRate = 0.0;
        if (order.isPremiumMember()) {
            discountRate = 0.1;
        }
        if (order.getQuantity() >= 10) {
            discountRate += 0.05;
        }
        double discountAmount = subtotal * discountRate;
        double total = subtotal - discountAmount;

        // メッセージ生成
        String discountInfo = "";
        if (discountRate > 0) {
            discountInfo = String.format("（%.0f%%割引適用）", discountRate * 100);
        }
        String message = String.format(
            "注文を受け付けました。%s 合計金額: ¥%.0f", discountInfo, total
        );

        return new OrderResult(true, total, message);
    }
}
