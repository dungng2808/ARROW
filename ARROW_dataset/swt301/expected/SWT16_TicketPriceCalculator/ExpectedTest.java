import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/** Bộ test mong đợi (bản cuối, gộp Hán + Chính). */
class ExpectedTest {

    private final TicketPriceCalculator calculator = new TicketPriceCalculator();

    @Test
    void tc01_regularSeatWithOlderAdultCodeGetsFifteenPercentOff() {
        assertEquals(25_500, calculator.calculateTicketPrice(5, 'T', 'O'));
    }

    @Test
    void tc02_vipSeatAtAgeSixWithStudentDiscount() {
        assertEquals(63_000, calculator.calculateTicketPrice(6, 'V', 'S'));
    }

    @Test
    void tc03_coupleSeatAtAgeEighteenWithNoDiscount() {
        assertEquals(100_000, calculator.calculateTicketPrice(18, 'D', 'X'));
    }

    @Test
    void tc04_lowercaseSeatCodeIsInvalid() {
        assertEquals(-1, calculator.calculateTicketPrice(65, 't', 'S'));
    }
}
