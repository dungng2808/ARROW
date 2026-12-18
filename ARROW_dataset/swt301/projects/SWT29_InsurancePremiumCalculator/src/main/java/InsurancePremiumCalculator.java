public class InsurancePremiumCalculator {
    public double calculatePremium(int age, String insuranceType) {
        if (age < 18) {
            return 0;
        } else if (age < 30) {
            if (insuranceType.equals("Health")) return 1000;
            else return 1200;
        } else if (age < 50) {
            if (insuranceType.equals("Health")) return 1500;
            else return 1800;
        } else {
            return 2000;
        }
    }
}
