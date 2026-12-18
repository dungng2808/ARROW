public class VehicleInsuranceCalculator {
    double calculateInsuranceFee(int vehicleType, int age, int yearsExperience, boolean isVIP) {
        double baseFee;
        switch (vehicleType) {
            case 1: baseFee = 1000000; break; // Motorcycle
            case 2: baseFee = 5000000; break; // Car (under 7 seats)
            case 3: baseFee = 7000000; break; // Truck
            case 4: baseFee = 10000000; break; // Bus
            default: return -1; // Invalid vehicle type
        }
        int ageGroup;
        if (age < 25) {
            ageGroup = 1; // Under 25
        } else if (age <= 60) {
            ageGroup = 2; // 25-60
        } else {
            ageGroup = 3; // Over 60
        }
        double factor;
        switch (ageGroup) {
            case 1: factor = 1.2; break;
            case 2: factor = 1.0; break;
            case 3: factor = 1.5; break;
            default: factor = 1.0; break;
        }
        double feeAfterAge = baseFee * factor;
        if (yearsExperience >= 5) {
            feeAfterAge *= 0.9; // 10% discount
        }
        if (isVIP) {
            feeAfterAge *= 0.95; // 5% discount
        }
        return feeAfterAge;
    }
}
