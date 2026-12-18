import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

/**
 * Bộ test mong đợi (bản gộp Quang + Kiều Anh) cho SWT18: DivisionCalculator.divideAndRound.
 * Input chọn sao cho đề (làm tròn gần nhất) và code cho cùng kết quả; xem design_KieuAnh.md.
 */
public class ExpectedTest {

    // TC01 | divisor = 0 -> D1 true
    @Test
    public void tc01_divideByZero_throws() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> DivisionCalculator.divideAndRound(10, 0));
        assertEquals("Divisor cannot be zero.", ex.getMessage());
    }

    // TC02 | -5 / 3 = -1.67 -> -2 | D2 true, D3 true
    @Test
    public void tc02_negative_withRemainder() {
        assertEquals(-2, DivisionCalculator.divideAndRound(-5, 3));
    }

    // TC03 | -6 / 3 = -2 | D2 true, D3 false
    @Test
    public void tc03_negative_exact() {
        assertEquals(-2, DivisionCalculator.divideAndRound(-6, 3));
    }

    // TC04 | 5 / 3 = 1.67 -> 2 | D4 true, D5 true
    @Test
    public void tc04_positive_withRemainder() {
        assertEquals(2, DivisionCalculator.divideAndRound(5, 3));
    }

    // TC05 | 6 / 3 = 2 | D4 true, D5 false
    @Test
    public void tc05_positive_exact() {
        assertEquals(2, DivisionCalculator.divideAndRound(6, 3));
    }

    // TC06 | 0 / 3 = 0 | D2 false, D4 false
    @Test
    public void tc06_zeroResult() {
        assertEquals(0, DivisionCalculator.divideAndRound(0, 3));
    }
}
