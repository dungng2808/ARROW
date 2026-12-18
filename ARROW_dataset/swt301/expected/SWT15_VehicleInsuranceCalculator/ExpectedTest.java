import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/** Bộ test mong đợi (bản cuối, gộp Hán + Chính). */
class ExpectedTest {

    private final VehicleInsuranceCalculator calculator = new VehicleInsuranceCalculator();

    @Test
    void tc01_unsupportedVehicleReturnsMinusOne() {
        assertEquals(-1.0, calculator.calculateInsuranceFee(0, 25, 5, true), 1e-6);
    }

    @Test
    void tc02_motorcycleWithYoungDriverUsesAgeFactor() {
        assertEquals(1_200_000.0, calculator.calculateInsuranceFee(1, 24, 4, false), 1e-6);
    }

    @Test
    void tc03_carAtExperienceThresholdGetsDiscount() {
        assertEquals(4_500_000.0, calculator.calculateInsuranceFee(2, 25, 5, false), 1e-6);
    }

    @Test
    void tc04_truckAtAgeSixtyGetsVipDiscount() {
        assertEquals(6_650_000.0, calculator.calculateInsuranceFee(3, 60, 4, true), 1e-6);
    }

    @Test
    void tc05_busAboveSixtyGetsBothDiscountsInOrder() {
        assertEquals(12_825_000.0, calculator.calculateInsuranceFee(4, 61, 5, true), 1e-6);
    }
}
