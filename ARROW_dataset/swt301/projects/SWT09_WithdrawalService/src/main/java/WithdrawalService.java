public class WithdrawalService {
    public static String checkWithdrawal(int amount, boolean cardActive, boolean foreignCard, int hour) {
        if (amount <= 0 || amount % 50000 != 0)
            return "Invalid Amount";
        if (!cardActive)
            return "Card Blocked";
        if (hour >= 22 || hour < 6) {
            if (foreignCard)
                return "Foreign Card Rejected At Night";
            return "Night Limit Applied";
        }
        if (foreignCard)
            return "Foreign Fee Applied";
        return "Standard Withdrawal";
    }
}
