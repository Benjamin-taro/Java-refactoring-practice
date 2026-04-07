package practice.p002;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.*;

class PricingServiceTest {

    private PricingService pricingService;

    @BeforeEach
    void setUp() {
        pricingService = new PricingService();
    }

    @Test
    void 会員種別なしの価格() {
        double price = pricingService.calculatePrice(1, 1000.0, "NONE");
        assertThat(price).isEqualTo(1000.0);
    }

    @Test
    void ゴールド会員は15パーセント割引() {
        double price = pricingService.calculatePrice(1, 1000.0, "GOLD");
        assertThat(price).isEqualTo(850.0);
    }

    @Test
    void シルバー会員は8パーセント割引() {
        double price = pricingService.calculatePrice(1, 1000.0, "SILVER");
        assertThat(price).isEqualTo(920.0);
    }

    @Test
    void ブロンズ会員は3パーセント割引() {
        double price = pricingService.calculatePrice(1, 1000.0, "BRONZE");
        assertThat(price).isEqualTo(970.0);
    }

    @Test
    void 50個以上で10パーセント割引() {
        double price = pricingService.calculatePrice(50, 1000.0, "NONE");
        assertThat(price).isEqualTo(45000.0);
    }

    @Test
    void 20個以上で5パーセント割引() {
        double price = pricingService.calculatePrice(20, 1000.0, "NONE");
        assertThat(price).isEqualTo(19000.0);
    }

    @Test
    void 10個以上で2パーセント割引() {
        double price = pricingService.calculatePrice(10, 1000.0, "NONE");
        assertThat(price).isEqualTo(9800.0);
    }

    @Test
    void 合計10万円以上でさらに5パーセント割引() {
        double price = pricingService.calculatePrice(1, 110000.0, "NONE");
        assertThat(price).isEqualTo(104500.0);
    }

    @Test
    void 価格帯判定_プラチナ() {
        assertThat(pricingService.getPricingTier(100000.0)).isEqualTo("プラチナ");
    }

    @Test
    void 価格帯判定_ゴールド() {
        assertThat(pricingService.getPricingTier(50000.0)).isEqualTo("ゴールド");
    }

    @Test
    void 価格帯判定_シルバー() {
        assertThat(pricingService.getPricingTier(10000.0)).isEqualTo("シルバー");
    }

    @Test
    void 価格帯判定_スタンダード() {
        assertThat(pricingService.getPricingTier(9999.0)).isEqualTo("スタンダード");
    }
}
