import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;

import org.junit.Test;

/** Bộ test mong đợi (bản cuối, gộp Hán + Chính). */
public class ExpectedTest {

    private final EmployeeBonusCalculator calculator = new EmployeeBonusCalculator();

    @Test
    public void tc01_negativeTenureThrows() {
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class, () -> calculator.calculateBonus(-1, 50000, true));
        assertEquals("Invalid input: yearsOfService and salary must be positive.", exception.getMessage());
    }

    @Test
    public void tc02_zeroSalaryThrows() {
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class, () -> calculator.calculateBonus(0, 0.0, false));
        assertEquals("Invalid input: yearsOfService and salary must be positive.", exception.getMessage());
    }

    @Test
    public void tc03_zeroTenureReceivesTwoPercent() {
        assertEquals(0.0002, calculator.calculateBonus(0, 0.01, false), 1e-9);
    }

    @Test
    public void tc04_oneYearReceivesFivePercent() {
        assertEquals(2500.0, calculator.calculateBonus(1, 50000, false), 1e-9);
    }

    @Test
    public void tc05_fourYearsOutstandingReceivesEightPercent() {
        assertEquals(4000.0, calculator.calculateBonus(4, 50000, true), 1e-9);
    }

    @Test
    public void tc06_fiveYearsReceivesSevenPercent() {
        assertEquals(3500.0, calculator.calculateBonus(5, 50000, false), 1e-9);
    }

    @Test
    public void tc07_tenYearsOutstandingReceivesTenPercent() {
        assertEquals(5000.0, calculator.calculateBonus(10, 50000, true), 1e-9);
    }

    @Test
    public void tc08_elevenYearsReceivesTenPercent() {
        assertEquals(5000.0, calculator.calculateBonus(11, 50000, false), 1e-9);
    }

    @Test
    public void tc09_elevenYearsOutstandingReceivesThirteenPercent() {
        assertEquals(6500.0, calculator.calculateBonus(11, 50000, true), 1e-9);
    }
}
