public class LibraryBorrowService {
    public static String checkLibraryBorrow(
            int numberOfBooks,
            boolean accountActive,
            boolean hasOverdueBook,
            boolean premiumMember) {
        if (numberOfBooks <= 0)
            return "Invalid Number Of Books";
        if (!accountActive)
            return "Account Suspended";
        if (hasOverdueBook)
            return "Overdue Books Exist";
        if ((premiumMember && numberOfBooks > 10) ||
                (!premiumMember && numberOfBooks > 5))
            return "Borrow Limit Exceeded";
        return "Borrow Approved";
    }
}
