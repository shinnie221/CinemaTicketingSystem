package cinema.PaymentModule;

import cinema.TicketModule.Ticket;
import cinema.UserModule.Member;

import java.util.List;

public class Payment {
    private double totalPay;
    private String movieName;
    private String hall;
    private String time;
    private String date;
    private List<String> reservedSeats;

    // Track current member
    private Member currentMember;

    public Payment(Ticket ticket) {
        this.movieName = ticket.getMovie();
        this.hall = ticket.getHall();
        this.time = ticket.getShowTime();
        this.date = ticket.getDate();
        this.reservedSeats = ticket.getSeat();
        this.totalPay = ticket.getPrice();
    }

    // Getters
    public double getTotalPay() { return totalPay; }
    public String getMovieName() { return movieName; }
    public String getHall() { return hall; }
    public String getTime() { return time; }
    public String getDate() { return date; }
    public List<String> getReservedSeats() { return reservedSeats; }
    public Member getCurrentMember() { return currentMember; }

    // Setters
    public void setCurrentMember(Member member) {
        this.currentMember = member;
    }
    public void setTotalPay(double totalPay) {
        this.totalPay = totalPay;
    }
}
