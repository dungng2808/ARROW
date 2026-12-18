import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/** Bộ test mong đợi (bản cuối, gộp Hán + Chính). */
class ExpectedTest {

    @Test
    void tc01_zeroAmountIsInvalid() {
        assertEquals("Invalid Amount", WithdrawalService.checkWithdrawal(0, true, false, 6));
    }

    @Test
    void tc02_amountNotDivisibleIsInvalid() {
        assertEquals("Invalid Amount", WithdrawalService.checkWithdrawal(50_001, true, false, 6));
    }

    @Test
    void tc03_blockedCardCannotWithdraw() {
        assertEquals("Card Blocked", WithdrawalService.checkWithdrawal(50_000, false, false, 6));
    }

    @Test
    void tc04_foreignCardRejectedAtNightStart() {
        assertEquals("Foreign Card Rejected At Night", WithdrawalService.checkWithdrawal(50_000, true, true, 22));
    }

    @Test
    void tc05_domesticCardHasNightLimit() {
        assertEquals("Night Limit Applied", WithdrawalService.checkWithdrawal(50_000, true, false, 5));
    }

    @Test
    void tc06_foreignCardChargedDaytimeFee() {
        assertEquals("Foreign Fee Applied", WithdrawalService.checkWithdrawal(50_000, true, true, 21));
    }

    @Test
    void tc07_domesticCardCanWithdrawAtDayStart() {
        assertEquals("Standard Withdrawal", WithdrawalService.checkWithdrawal(50_000, true, false, 6));
    }
}
