import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

/** Bộ test mong đợi (bản cuối, gộp Hán + Chính). */
class ExpectedTest {

    private final InsuranceFeeCalculator calculator = new InsuranceFeeCalculator();

    @Test
    void tc01_belowMinimumAgePaysExtraFeeOnly() {
        assertEquals(100.0, calculator.calculateInsuranceFee(17, "male", 2, 100), 1e-9);
    }

    @Test
    void tc02_ageEighteenUsesFemaleRate() {
        assertEquals(360_100.0, calculator.calculateInsuranceFee(18, "female", 2, 100), 1e-9);
    }

    @Test
    void tc03_ageTwentyFiveUsesNextFemaleRate() {
        assertEquals(400_100.0, calculator.calculateInsuranceFee(25, "female", 2, 100), 1e-9);
    }

    @Test
    void tc04_ageTwentyNineUsesMaleRateWithNegativeAmount() {
        assertEquals(-439_900.0, calculator.calculateInsuranceFee(29, "male", -2, 100), 1e-9);
    }

    @Test
    void tc05_ageThirtyUsesNextFemaleRate() {
        assertEquals(460_100.0, calculator.calculateInsuranceFee(30, "female", 2, 100), 1e-9);
    }

    @Test
    void tc06_ageThirtyNineUsesMaleRate() {
        assertEquals(500_100.0, calculator.calculateInsuranceFee(39, "male", 2, 100), 1e-9);
    }

    @Test
    void tc07_ageFortyUsesNextFemaleRate() {
        assertEquals(560_100.0, calculator.calculateInsuranceFee(40, "female", 2, 100), 1e-9);
    }

    @Test
    void tc08_ageFortyNineUsesMaleRate() {
        assertEquals(600_100.0, calculator.calculateInsuranceFee(49, "male", 2, 100), 1e-9);
    }

    @Test
    void tc09_uppercaseGenderInitialUsesOtherRate() {
        assertEquals(700_100.0, calculator.calculateInsuranceFee(50, "Male", 2, 100), 1e-9);
    }

    @Test
    void tc10_ageFiftyUsesHighestMaleRate() {
        assertEquals(800_100.0, calculator.calculateInsuranceFee(50, "male", 2, 100), 1e-9);
    }

    // TC11 | gender == null, tuổi đủ điều kiện -> NullPointerException tại gender.equals (đề không quy định, ghi theo code)
    @Test
    void tc11_nullGenderThrows() {
        assertThrows(NullPointerException.class, () -> calculator.calculateInsuranceFee(18, null, 1, 0));
    }
}
