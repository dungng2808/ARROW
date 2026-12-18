public class MovieTicketService {
    public String checkMovieTicket(int numberOfTickets, boolean member,
                                   boolean weekend, boolean student) {
        if (numberOfTickets <= 0) {
            return "Invalid number of tickets";
        }
        if ((member && numberOfTickets <= 12)
                || (!member && numberOfTickets <= 6)) {
            double total = numberOfTickets * 150000;
            if (student) {
                total = total * 0.9;
            }
            if (weekend) {
                total = total * 1.2;
            }
            return "Total charge: " + total;
        }
        return "Booking limit exceeded";
    }
}
