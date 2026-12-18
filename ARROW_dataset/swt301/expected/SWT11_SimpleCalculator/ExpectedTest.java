import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/**
 * Bộ test mong đợi (bản gộp Quang + Kiều Anh) cho SWT11: SimpleCalculator.performOperation.
 */
public class ExpectedTest {

    // TC01 | operation == null -> D1 true
    @Test
    public void tc01_nullOperation() {
        assertEquals(0, SimpleCalculator.performOperation(5, 3, null));
    }

    // TC02 | case "addition"
    @Test
    public void tc02_addition() {
        assertEquals(8, SimpleCalculator.performOperation(5, 3, "addition"));
    }

    // TC03 | case "subtraction"
    @Test
    public void tc03_subtraction() {
        assertEquals(2, SimpleCalculator.performOperation(5, 3, "subtraction"));
    }

    // TC04 | case "multiplication"
    @Test
    public void tc04_multiplication() {
        assertEquals(15, SimpleCalculator.performOperation(5, 3, "multiplication"));
    }

    // TC05 | case "division", num2 != 0 -> D3 true; 7 / 2 = 3 (chia nguyên bỏ phần lẻ)
    @Test
    public void tc05_division_nonZero() {
        assertEquals(3, SimpleCalculator.performOperation(7, 2, "division"));
    }

    // TC06 | case "division", num2 == 0 -> D3 false
    @Test
    public void tc06_division_byZero() {
        assertEquals(0, SimpleCalculator.performOperation(6, 0, "division"));
    }

    // TC07 | default case
    @Test
    public void tc07_unsupportedOperation() {
        assertEquals(0, SimpleCalculator.performOperation(5, 3, "modulo"));
    }
}
