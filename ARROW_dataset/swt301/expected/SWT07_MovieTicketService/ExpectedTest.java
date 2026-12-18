import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/**
 * Bộ test mong đợi (bản gộp Quang + Kiều Anh) cho SWT07: MovieTicketService.checkMovieTicket.
 * Lập từ spec.md. ID khớp design_KieuAnh.md.
 */
public class ExpectedTest {

    private final MovieTicketService service = new MovieTicketService();

    // TC01 | n = 0 -> D1 true
    @Test
    public void tc01_zeroTickets_invalid() {
        assertEquals("Invalid number of tickets", service.checkMovieTicket(0, false, false, false));
    }

    // TC02 | member, n = 7, weekend, student -> D2 true (T,T,F), D3 true, D4 true, hệ số 1.08
    @Test
    public void tc02_member7_weekend_student() {
        assertEquals("Total charge: 1134000.0", service.checkMovieTicket(7, true, true, true));
    }

    // TC03 | member, n = 13 -> D2 false (T,F,F)
    @Test
    public void tc03_member13_limitExceeded() {
        assertEquals("Booking limit exceeded", service.checkMovieTicket(13, true, false, false));
    }

    // TC04 | không member, n = 6 -> D2 true (F,T,T), D3 false, D4 false, hệ số 1
    @Test
    public void tc04_regular6_noModifier() {
        assertEquals("Total charge: 900000.0", service.checkMovieTicket(6, false, false, false));
    }

    // TC05 | không member, n = 7 -> D2 false (F,T,F)
    @Test
    public void tc05_regular7_limitExceeded() {
        assertEquals("Booking limit exceeded", service.checkMovieTicket(7, false, false, false));
    }

    // TC06 | member, n = 12, chỉ student -> hệ số 0.9, biên 12
    @Test
    public void tc06_member12_studentOnly() {
        assertEquals("Total charge: 1620000.0", service.checkMovieTicket(12, true, false, true));
    }

    // TC07 | không member, n = 1, chỉ weekend -> hệ số 1.2, biên 1
    @Test
    public void tc07_regular1_weekendOnly() {
        assertEquals("Total charge: 180000.0", service.checkMovieTicket(1, false, true, false));
    }
}
