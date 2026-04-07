package practice.p001;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.*;

class OrderServiceTest {

    private OrderService orderService;

    @BeforeEach
    void setUp() {
        orderService = new OrderService();
    }

    @Test
    void 顧客IDがない場合はエラー() {
        Order order = new Order("", 1, 1000.0, false);
        OrderResult result = orderService.processOrder(order);
        assertThat(result.isSuccess()).isFalse();
        assertThat(result.getMessage()).contains("顧客ID");
    }

    @Test
    void 数量が0以下の場合はエラー() {
        Order order = new Order("C001", 0, 1000.0, false);
        OrderResult result = orderService.processOrder(order);
        assertThat(result.isSuccess()).isFalse();
        assertThat(result.getMessage()).contains("数量");
    }

    @Test
    void 単価が0以下の場合はエラー() {
        Order order = new Order("C001", 1, 0.0, false);
        OrderResult result = orderService.processOrder(order);
        assertThat(result.isSuccess()).isFalse();
        assertThat(result.getMessage()).contains("単価");
    }

    @Test
    void 通常注文の合計金額が正しい() {
        Order order = new Order("C001", 2, 1000.0, false);
        OrderResult result = orderService.processOrder(order);
        assertThat(result.isSuccess()).isTrue();
        assertThat(result.getTotalPrice()).isEqualTo(2000.0);
    }

    @Test
    void プレミアム会員は10パーセント割引() {
        Order order = new Order("C001", 2, 1000.0, true);
        OrderResult result = orderService.processOrder(order);
        assertThat(result.isSuccess()).isTrue();
        assertThat(result.getTotalPrice()).isEqualTo(1800.0);
    }

    @Test
    void 10個以上注文で5パーセント割引() {
        Order order = new Order("C001", 10, 1000.0, false);
        OrderResult result = orderService.processOrder(order);
        assertThat(result.isSuccess()).isTrue();
        assertThat(result.getTotalPrice()).isEqualTo(9500.0);
    }

    @Test
    void プレミアム会員かつ10個以上で15パーセント割引() {
        Order order = new Order("C001", 10, 1000.0, true);
        OrderResult result = orderService.processOrder(order);
        assertThat(result.isSuccess()).isTrue();
        assertThat(result.getTotalPrice()).isEqualTo(8500.0);
    }

    @Test
    void 割引がある場合メッセージに割引情報が含まれる() {
        Order order = new Order("C001", 2, 1000.0, true);
        OrderResult result = orderService.processOrder(order);
        assertThat(result.getMessage()).contains("割引");
    }

    @Test
    void 割引がない場合メッセージに割引情報が含まれない() {
        Order order = new Order("C001", 2, 1000.0, false);
        OrderResult result = orderService.processOrder(order);
        assertThat(result.getMessage()).doesNotContain("割引");
    }
}
