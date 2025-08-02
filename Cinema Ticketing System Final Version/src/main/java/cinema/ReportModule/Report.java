package cinema.ReportModule;

import cinema.ShowtimeModule.Showtime;
import cinema.TicketModule.Ticket;
import java.util.ArrayList;
import java.time.LocalDate; // Add this import
import java.time.format.DateTimeFormatter; // Add this import

public class Report {
    private String showtimeId;
    private String movieName;
    private double totalSales;
    private int totalSeatsSold;
    private LocalDate currentDate; // Add this field

    public Report(Showtime showtime) {
        this.showtimeId = showtime.getShowtimeId();
        this.movieName = showtime.getMovieName();
        this.currentDate = LocalDate.now(); // Initialize current date
        Ticket ticket = new Ticket("", "", "", "", new ArrayList<>(), 20.0);
        calculateTotalSales(showtime, ticket);
        calculateTotalSeatsSold(showtime);
    }

    // Add this method to get formatted date
    public String getCurrentDate() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        return currentDate.format(formatter);
    }

    private void calculateTotalSales(Showtime showtime, Ticket ticket) {
        // Calculate total sales from showtime's booked seats using ticket price
        this.totalSales = showtime.getBookedSeats().size() * ticket.getPrice();
    }

    private void calculateTotalSeatsSold(Showtime showtime) {
        // Calculate total seats sold from showtime's booked seats
        this.totalSeatsSold = showtime.getBookedSeats().size();
    }

    public String getShowtimeId() { return showtimeId; }
    public String getMovieName() { return movieName; }
    public double getTotalSales() { return totalSales; }
    public int getTotalSeatsSold() { return totalSeatsSold; }
}
