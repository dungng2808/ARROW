public class InsuranceFeeCalculator {
    public double calculateInsuranceFee(int age, String gender, int coverageAmount, double extraFee) {
        double[][] baseRate = {
            {50, 0.4, 0.35},
            {40, 0.3, 0.28},
            {30, 0.25, 0.23},
            {25, 0.22, 0.2},
            {18, 0.2, 0.18}
        };
        double rate = 0.0;
        for (double[] entry : baseRate) {
            if (age >= entry[0]) {
                rate = gender.equals("male") ? entry[1] : entry[2];
                break;
            }
        }
        double baseFee = coverageAmount * rate * 1_000_000;
        return baseFee + extraFee;
    }
}
