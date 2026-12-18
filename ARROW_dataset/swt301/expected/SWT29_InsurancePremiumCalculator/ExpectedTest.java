import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

/** Bộ test mong đợi (bản cuối, gộp Hán + Chính). */
class ExpectedTest {

    private final InsurancePremiumCalculator calculator = new InsurancePremiumCalculator();

    @Test
    void tc01_ageBelowEighteenReturnsZero() {
        assertEquals(0.0, calculator.calculatePremium(17, "Health"));
    }

    @Test
    void tc02_healthAtEighteenPaysOneThousand() {
        assertEquals(1000.0, calculator.calculatePremium(18, "Health"));
    }

    @Test
    void tc03_nonHealthAtTwentyNinePaysTwelveHundred() {
        assertEquals(1200.0, calculator.calculatePremium(29, "Travel"));
    }

    @Test
    void tc04_healthAtThirtyPaysFifteenHundred() {
        assertEquals(1500.0, calculator.calculatePremium(30, "Health"));
    }

    @Test
    void tc05_lowercaseHealthAtFortyNineUsesOtherRate() {
        assertEquals(1800.0, calculator.calculatePremium(49, "health"));
    }

    @Test
    void tc06_ageFiftyPaysFixedRate() {
        assertEquals(2000.0, calculator.calculatePremium(50, "Health"));
    }

    @Test
    void tc07_nullInsuranceTypeCurrentlyThrowsInMiddleAgeBand() {
        assertThrows(NullPointerException.class, () -> calculator.calculatePremium(18, null));
    }
}
