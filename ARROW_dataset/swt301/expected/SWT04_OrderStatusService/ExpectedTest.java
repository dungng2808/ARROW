import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/** Bộ test mong đợi (bản cuối, gộp Hán + Chính). */
class ExpectedTest {

    @Test
    void tc01_negativeHourIsInvalid() {
        assertEquals("Invalid Hour", OrderStatusService.checkOrderStatus(-1, true, true));
    }

    @Test
    void tc02_unpaidOrderRemainsPending() {
        assertEquals("Pending Payment", OrderStatusService.checkOrderStatus(0, false, true));
    }

    @Test
    void tc03_shippedAtStartOfBusinessHours() {
        assertEquals("Shipped (Business Hours)", OrderStatusService.checkOrderStatus(9, true, true));
    }

    @Test
    void tc04_processingAtEndOfBusinessHours() {
        assertEquals("Processing (Business Hours)", OrderStatusService.checkOrderStatus(17, true, false));
    }

    @Test
    void tc05_shippedBeforeBusinessHours() {
        assertEquals("Shipped (After Hours)", OrderStatusService.checkOrderStatus(8, true, true));
    }

    @Test
    void tc06_processingAfterBusinessHours() {
        assertEquals("Processing (After Hours)", OrderStatusService.checkOrderStatus(18, true, false));
    }

    // TC07 | orderHour > 23 (biên 24): D1 vế trái false, vế phải true -> phủ nhánh JaCoCo còn lại (14/14)
    @Test
    void tc07_hourAbove23IsInvalid() {
        assertEquals("Invalid Hour", OrderStatusService.checkOrderStatus(24, true, true));
    }
}
