public class BaggageFeeCalculator {
    public static String calcBaggageFee(int weightKg, boolean isBusiness, boolean isSkyMember) {
        if (weightKg <= 0 || weightKg > 40)
            return "Invalid Weight";
        int allowance = isBusiness ? 30 : 20;
        if (isSkyMember)
            allowance += 5;
        if (weightKg <= allowance)
            return "No Fee";
        int excess = weightKg - allowance;
        if (excess <= 10)
            return "Fee: " + (excess * 12) + " USD";
        return "Fee: " + (excess * 15) + " USD";
    }
}
