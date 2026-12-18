public class EmployeeBonusCalculator {
    public double calculateBonus(int yearsOfService, double salary, boolean hasOutstandingPerformance) {
        if (yearsOfService < 0 || salary <= 0) {
            throw new IllegalArgumentException("Invalid input: yearsOfService and salary must be positive.");
        }
        double bonusPercentage = 0.0;
        if (yearsOfService > 10) {
            bonusPercentage = 0.10;
        } else if (yearsOfService >= 5) {
            bonusPercentage = 0.07;
        } else if (yearsOfService > 0) {
            bonusPercentage = 0.05;
        } else {
            bonusPercentage = 0.02;
        }
        if (hasOutstandingPerformance) {
            bonusPercentage += 0.03;
        }
        return salary * bonusPercentage;
    }
}
