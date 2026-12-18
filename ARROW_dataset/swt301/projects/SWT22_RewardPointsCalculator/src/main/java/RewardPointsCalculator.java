public class RewardPointsCalculator {
    public int calculateRewardPoints(double bookingAmount, String customerType) {
        if (bookingAmount < 0) {
            return -1;
        } else if (customerType.equals("VIP")) {
            return (int) (bookingAmount * 0.1);
        } else if (customerType.equals("Regular")) {
            return (int) (bookingAmount * 0.05);
        } else {
            return 0;
        }
    }
}
