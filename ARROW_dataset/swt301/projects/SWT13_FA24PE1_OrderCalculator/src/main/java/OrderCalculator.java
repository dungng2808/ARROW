public class OrderCalculator {
    public double calculateTotalPrice(double[] itemPrices, String customerType, boolean isVIP, String discountCode) {
        if (itemPrices == null || itemPrices.length == 0) {
            throw new IllegalArgumentException("No items in the order.");
        }
        double totalPrice = 0.0;
        for (double price : itemPrices) {
            if (price <= 0) {
                throw new IllegalArgumentException("Item price must be greater than zero.");
            }
            totalPrice += price;
        }
        double discount = 0.0;
        if (isVIP) {
            discount = 0.20; // 20% discount for VIP customers
        } else if (customerType.equalsIgnoreCase("Regular")) {
            discount = 0.05; // 5% discount for regular customers
        }
        if (discountCode != null && !discountCode.isEmpty()) {
            if (discountCode.equals("SALE10")) {
                discount += 0.10; // Additional 10% discount for SALE10 code
            } else if (discountCode.equals("WELCOME5")) {
                discount += 0.05; // Additional 5% discount for WELCOME5 code
            }
        }
        double finalPrice = totalPrice * (1 - discount);
        return finalPrice < 0 ? 0 : finalPrice; // Ensuring price does not go below zero
    }
}
