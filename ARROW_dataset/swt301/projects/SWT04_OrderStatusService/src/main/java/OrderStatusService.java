public class OrderStatusService {
    public static String checkOrderStatus(int orderHour, boolean isPaid, boolean isShipped) {
        if (orderHour < 0 || orderHour > 23) {
            return "Invalid Hour";
        }
        if (!isPaid) {
            return "Pending Payment";
        }
        if (orderHour >= 9 && orderHour <= 17) {
            if (isShipped) {
                return "Shipped (Business Hours)";
            } else {
                return "Processing (Business Hours)";
            }
        } else {
            if (isShipped) {
                return "Shipped (After Hours)";
            } else {
                return "Processing (After Hours)";
            }
        }
    }
}
