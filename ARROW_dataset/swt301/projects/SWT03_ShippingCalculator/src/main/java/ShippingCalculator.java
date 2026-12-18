class ShippingCalculator {
    public double calculateShippingFee(double weight, double distance) {
        if (weight <= 0 || distance <= 0) {
            throw new IllegalArgumentException("Invalid input");
        }
        double total = 10.0;
        if (weight > 10) {
            total += 50.0;
        } else if (weight >= 5) {
            total += 20.0;
        }
        if (distance > 50) {
            total = total * 2;
        }
        return total;
    }
}
