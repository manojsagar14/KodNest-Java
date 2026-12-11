package practice;

public class ticketBooking {
    String movieName;
    String customerName;
    int tickets;
    int price;

    void movieTicket(String movieName, String customerName, int tickets, int price) {
        System.out.println("Total: " + tickets * price);
    }

}
