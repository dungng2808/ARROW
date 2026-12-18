import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

/**
 * Bộ test mong đợi (bản gộp Quang + Kiều Anh) cho SWT03: ShippingCalculator.calculateShippingFee.
 * Lập từ spec.md, không dùng dap_an/. ID khớp design_KieuAnh.md.
 */
public class ExpectedTest {

    private final ShippingCalculator calculator = new ShippingCalculator();

    // TC01 | weight = 0 (biên sai) -> D1 vế weight <= 0
    @Test
    public void tc01_zeroWeight_throws() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> calculator.calculateShippingFee(0, 10));
        assertEquals("Invalid input", ex.getMessage());
    }

    // TC02 | distance = 0 (biên sai) -> D1 vế distance <= 0
    @Test
    public void tc02_zeroDistance_throws() {
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> calculator.calculateShippingFee(5, 0));
        assertEquals("Invalid input", ex.getMessage());
    }

    // TC03 | weight 4.99, distance 50.0 -> D2, D3, D4 false, total = 10
    @Test
    public void tc03_weight4_99_distance50() {
        assertEquals(10.0, calculator.calculateShippingFee(4.99, 50.0), 0.0001);
    }

    // TC04 | weight 5.0, distance 50.01 -> D3 true, D4 true, total = 60
    @Test
    public void tc04_weight5_distance50_01() {
        assertEquals(60.0, calculator.calculateShippingFee(5.0, 50.01), 0.0001);
    }

    // TC05 | weight 10.0, distance 0.01 -> D3 true, D4 false, total = 30
    @Test
    public void tc05_weight10_distance0_01() {
        assertEquals(30.0, calculator.calculateShippingFee(10.0, 0.01), 0.0001);
    }

    // TC06 | weight 10.01, distance 50.01 -> D2 true, D4 true, total = 120
    @Test
    public void tc06_weight10_01_distance50_01() {
        assertEquals(120.0, calculator.calculateShippingFee(10.01, 50.01), 0.0001);
    }

    // TC07 | weight 0.01, distance 50.01 -> D3 false, D4 true, total = 20
    @Test
    public void tc07_weight0_01_distance50_01() {
        assertEquals(20.0, calculator.calculateShippingFee(0.01, 50.01), 0.0001);
    }
}
