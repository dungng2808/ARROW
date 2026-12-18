import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/**
 * Bộ test mong đợi (bản gộp Quang + Kiều Anh) cho SWT08: LibraryBorrowService.checkLibraryBorrow.
 */
public class ExpectedTest {

    // TC01 | numberOfBooks <= 0 -> D1 true
    @Test
    public void tc01_invalidNumberOfBooks() {
        assertEquals("Invalid Number Of Books",
                LibraryBorrowService.checkLibraryBorrow(0, true, false, false));
    }

    // TC02 | accountActive = false -> D1 false, D2 true
    @Test
    public void tc02_accountSuspended() {
        assertEquals("Account Suspended",
                LibraryBorrowService.checkLibraryBorrow(1, false, false, false));
    }

    // TC03 | hasOverdueBook = true -> D2 false, D3 true
    @Test
    public void tc03_overdueBooksExist() {
        assertEquals("Overdue Books Exist",
                LibraryBorrowService.checkLibraryBorrow(1, true, true, false));
    }

    // TC04 | premium=true, books=11 (> 10) -> D4 true (T,T,T)
    @Test
    public void tc04_premium_exceedLimit() {
        assertEquals("Borrow Limit Exceeded",
                LibraryBorrowService.checkLibraryBorrow(11, true, false, true));
    }

    // TC05 | premium=true, books=10 (<= 10, biên 10) -> D4 false (T,F,T)
    @Test
    public void tc05_premium_approved() {
        assertEquals("Borrow Approved",
                LibraryBorrowService.checkLibraryBorrow(10, true, false, true));
    }

    // TC06 | premium=false, books=6 (> 5) -> D4 true (F,F,T)
    @Test
    public void tc06_regular_exceedLimit() {
        assertEquals("Borrow Limit Exceeded",
                LibraryBorrowService.checkLibraryBorrow(6, true, false, false));
    }

    // TC07 | premium=false, books=5 (<= 5) -> D4 false (F,F,F)
    @Test
    public void tc07_regular_approved() {
        assertEquals("Borrow Approved",
                LibraryBorrowService.checkLibraryBorrow(5, true, false, false));
    }
}
