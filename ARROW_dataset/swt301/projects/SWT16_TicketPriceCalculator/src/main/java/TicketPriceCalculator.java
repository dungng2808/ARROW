public class TicketPriceCalculator {
    int calculateTicketPrice(int age, char seatType, char customerType) {
        int basePrice;
        int extraFee;
        if (age < 6) {
            basePrice = 30000;
        } else if (age <= 17) {
            basePrice = 50000;
        } else if (age <= 64) {
            basePrice = 70000;
        } else {
            basePrice = 40000;
        }
        switch (seatType) {
            case 'T':
                extraFee = 0; // Regular seat
                break;
            case 'V':
                extraFee = 20000; // VIP seat
                break;
            case 'D':
                extraFee = 30000; // Couple seat
                break;
            default:
                return -1; // Invalid seat type
        }
        int totalPrice = basePrice + extraFee;
        if (customerType == 'S') { // Student
            totalPrice -= totalPrice * 10 / 100; // 10% discount
        } else if (customerType == 'O') { // Older adult
            totalPrice -= totalPrice * 15 / 100; // 15% discount
        }
        return totalPrice;
    }
}
