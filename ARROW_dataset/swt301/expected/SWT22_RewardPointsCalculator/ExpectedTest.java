import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

/** Bộ test mong đợi (bản cuối, gộp Hán + Chính). */
class ExpectedTest {

    private final RewardPointsCalculator calculator = new RewardPointsCalculator();

    @Test
    void tc01_negativeAmountReturnsMinusOne() {
        assertEquals(-1, calculator.calculateRewardPoints(-0.01, "VIP"));
    }

    @Test
    void tc02_zeroAmountIsValidForOtherCustomer() {
        assertEquals(0, calculator.calculateRewardPoints(0.0, "Guest"));
    }

    @Test
    void tc03_vipJustBelowFirstPointGetsZero() {
        assertEquals(0, calculator.calculateRewardPoints(9.99, "VIP"));
    }

    @Test
    void tc04_vipAtFirstPointGetsOne() {
        assertEquals(1, calculator.calculateRewardPoints(10.0, "VIP"));
    }

    @Test
    void tc05_regularJustBelowFirstPointGetsZero() {
        assertEquals(0, calculator.calculateRewardPoints(19.99, "Regular"));
    }

    @Test
    void tc06_regularAtFirstPointGetsOne() {
        assertEquals(1, calculator.calculateRewardPoints(20.0, "Regular"));
    }

    @Test
    void tc07_nullCustomerTypeCurrentlyThrows() {
        assertThrows(NullPointerException.class, () -> calculator.calculateRewardPoints(0.0, null));
    }
}
