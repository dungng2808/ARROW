import static org.junit.Assert.assertEquals;

import org.junit.Test;

/**
 * Bộ test mong đợi cho SWT13 (FA 2024 PE1, câu 2): OrderCalculator.calculateTotalPrice.
 * Lập từ spec.md (đề + code), không dùng dap_an/. Mỗi test ghi ID trong design.md và thứ được phủ.
 */
public class ExpectedTest {

    private final OrderCalculator calculator = new OrderCalculator();

    // TC01 | itemPrices = null -> D1 true (vế null)
    @Test(expected = IllegalArgumentException.class)
    public void tc01_nullItemPrices_throws() {
        calculator.calculateTotalPrice(null, "Regular", false, null);
    }

    // TC02 | mảng rỗng, biên độ dài 0 -> D1 true (vế length == 0)
    @Test(expected = IllegalArgumentException.class)
    public void tc02_emptyItemPrices_throws() {
        calculator.calculateTotalPrice(new double[]{}, "VIP", false, null);
    }

    // TC03 | có giá = 0 (biên không hợp lệ), vòng lặp chạy nhiều lần -> D2 true
    @Test(expected = IllegalArgumentException.class)
    public void tc03_priceZero_throws() {
        calculator.calculateTotalPrice(new double[]{100, 0, 200}, "VIP", false, null);
    }

    // TC04 | giá nhỏ nhất hợp lệ 0.01, mảng 1 phần tử, khách khác VIP/Regular, mã null
    //        -> D3 false, D4 false, D5 false (null), discount = 0
    @Test
    public void tc04_minValidPrice_otherCustomer_noCode() {
        assertEquals(0.01, calculator.calculateTotalPrice(new double[]{0.01}, "Guest", false, null), 0.0001);
    }

    // TC05 | VIP + mã không hợp lệ "sale10" (phân biệt hoa thường) -> D3 true, D6 false, D7 false, discount = 0.20
    @Test
    public void tc05_vip_invalidCode() {
        assertEquals(240.0, calculator.calculateTotalPrice(new double[]{100, 200}, "VIP", true, "sale10"), 0.01);
    }

    // TC06 | VIP + SALE10 -> D5 true, D6 true, discount = 0.30
    @Test
    public void tc06_vip_sale10() {
        assertEquals(210.0, calculator.calculateTotalPrice(new double[]{100, 200}, "VIP", true, "SALE10"), 0.01);
    }

    // TC07 | VIP + WELCOME5 -> D6 false, D7 true, discount = 0.25
    @Test
    public void tc07_vip_welcome5() {
        assertEquals(225.0, calculator.calculateTotalPrice(new double[]{100, 200}, "VIP", true, "WELCOME5"), 0.01);
    }

    // TC08 | Regular, mã rỗng "" -> D4 true, D5 false (vế isEmpty), discount = 0.05
    @Test
    public void tc08_regular_emptyCode() {
        assertEquals(285.0, calculator.calculateTotalPrice(new double[]{100, 200}, "Regular", false, ""), 0.01);
    }

    // TC09 | "regular" chữ thường + SALE10
    //        -> equalsIgnoreCase, discount = 0.15
    @Test
    public void tc09_regularLowerCase_sale10() {
        assertEquals(255.0, calculator.calculateTotalPrice(new double[]{100, 200}, "regular", false, "SALE10"), 0.01);
    }

    // TC10 | Regular + WELCOME5 -> discount = 0.10
    @Test
    public void tc10_regular_welcome5() {
        assertEquals(270.0, calculator.calculateTotalPrice(new double[]{100, 200}, "Regular", false, "WELCOME5"), 0.01);
    }

    // TC11 | customerType = null khi không VIP -> NullPointerException (hành vi hiện tại của code)
    @Test(expected = NullPointerException.class)
    public void tc11_nullCustomerType_notVip_throwsNpe() {
        calculator.calculateTotalPrice(new double[]{100, 200}, null, false, null);
    }
}
