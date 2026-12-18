import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/** Bộ test mong đợi (bản cuối, gộp Hán + Chính). */
class ExpectedTest {

    @Test
    void tc01_zeroWeightIsInvalid() {
        assertEquals("Invalid Weight", BaggageFeeCalculator.calcBaggageFee(0, true, true));
    }

    @Test
    void tc02_weightAboveFortyIsInvalid() {
        assertEquals("Invalid Weight", BaggageFeeCalculator.calcBaggageFee(41, true, true));
    }

    @Test
    void tc03_businessAllowanceBoundaryHasNoFee() {
        assertEquals("No Fee", BaggageFeeCalculator.calcBaggageFee(30, true, false));
    }

    @Test
    void tc04_businessSkyMemberPaysForOneExcessKg() {
        assertEquals("Fee: 12 USD", BaggageFeeCalculator.calcBaggageFee(36, true, true));
    }

    @Test
    void tc05_tenExcessKgUseLowerRate() {
        assertEquals("Fee: 120 USD", BaggageFeeCalculator.calcBaggageFee(35, false, true));
    }

    @Test
    void tc06_elevenExcessKgUseFlatHigherRateInCode() {
        assertEquals("Fee: 165 USD", BaggageFeeCalculator.calcBaggageFee(31, false, false));
    }
}
