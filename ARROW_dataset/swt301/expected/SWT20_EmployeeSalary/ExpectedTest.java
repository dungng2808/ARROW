import static org.junit.Assert.assertEquals;

import org.junit.Test;

/**
 * Bộ test mong đợi (bản gộp Quang + Kiều Anh) cho SWT20: EmployeeSalary.calculateSalary (JUnit 4 như scaffold của đề).
 * Lập từ spec.md. ID khớp design_KieuAnh.md.
 */
public class ExpectedTest {

    private final EmployeeSalary salaryCalculator = new EmployeeSalary();

    // TC01 | years = -1 -> D1 vế 1 (test mẫu của đề)
    @Test(expected = IllegalArgumentException.class)
    public void tc01_negativeYears_throws() {
        salaryCalculator.calculateSalary(-1, 50000, 4);
    }

    // TC02 | salary = 0 -> D1 vế 2
    @Test(expected = IllegalArgumentException.class)
    public void tc02_zeroSalary_throws() {
        salaryCalculator.calculateSalary(5, 0, 4);
    }

    // TC03 | rating = -0.01 -> D1 vế 3
    @Test(expected = IllegalArgumentException.class)
    public void tc03_negativeRating_throws() {
        salaryCalculator.calculateSalary(5, 50000, -0.01);
    }

    // TC04 | rating = 5.01 -> D1 vế 4
    @Test(expected = IllegalArgumentException.class)
    public void tc04_ratingAbove5_throws() {
        salaryCalculator.calculateSalary(5, 50000, 5.01);
    }

    // TC05 | years 0, salary 0.01, rating 0.0 -> bonus 0, deduction 5%
    @Test
    public void tc05_years0_minSalary_rating0() {
        assertEquals(0.0095, salaryCalculator.calculateSalary(0, 0.01, 0.0), 0.000001);
    }

    // TC06 | years 4, rating 3.0 -> bonus 0, deduction 0
    @Test
    public void tc06_years4_rating3() {
        assertEquals(10000.0, salaryCalculator.calculateSalary(4, 10000, 3.0), 0.01);
    }

    // TC07 | years 5, rating 2.99 -> bonus 5%, deduction 5%
    @Test
    public void tc07_years5_rating2_99() {
        assertEquals(10000.0, salaryCalculator.calculateSalary(5, 10000, 2.99), 0.01);
    }

    // TC08 | years 10, rating 5.0 -> bonus 5%, deduction 0
    @Test
    public void tc08_years10_rating5() {
        assertEquals(10500.0, salaryCalculator.calculateSalary(10, 10000, 5.0), 0.01);
    }

    // TC09 | years 11 -> bonus 10% (test mẫu của đề)
    @Test
    public void tc09_years11_bonus10() {
        assertEquals(55000.0, salaryCalculator.calculateSalary(11, 50000, 4), 0.01);
    }
}
