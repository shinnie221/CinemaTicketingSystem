package cinema.TicketModule;

import java.util.ArrayList;
import java.util.List;

public class Ticket {
    private String movie;
    private String hall;
    private String showTime;
    private String date;
    private List<String> seat;
    private double price;

    public Ticket (Ticket currentTicket){
        this.movie = currentTicket.getMovie();
        this.hall = currentTicket.getHall();
        this.showTime = currentTicket.getShowTime();
        this.date = currentTicket.getDate();
        this.seat = currentTicket.getSeat();
        this.price = currentTicket.getPrice(); 
    }

    public Ticket (String movie, String hall, String showTime, String date, List<String> seat, double price) {
        this.movie = movie;
        this.hall = hall;
        this.showTime = showTime;
        this.date = date;
        this.seat = seat;
        this.price = price;
    }

    public String getMovie() {
        return movie;
    }

    public String getHall() {
        return hall;
    }

    public String getShowTime() {
        return showTime;
    }

    public String getDate() {
        return date;
    }

    public List<String> getSeat() {
        return seat;
    }

    public double getPrice() {
        return price;
    }


    public void setMovie(String movie){
        this.movie = movie;
    }

        public void setHall(String hall) {
        this.hall = hall;
    }

        public void setShowTime(String showTime) {
        this.showTime = showTime;
    }

        public void setDate(String date) {
        this.date = date;
    }

        public void setSeat(List<String> seat) {
        this.seat = new ArrayList<>(seat);
    }

        public void setPrice(double price) {
        this.price = price;
    }

        @Override
        public String toString() {
        return "\n\nTicket Information" + " \nMovie: " + getMovie() + "\nHall: " + getHall() + "\nShowtime: " + getShowTime() +
                "\nDate: " + getDate() + "\nSeat: " + getSeat() + "\nPrice: " + getPrice();
    }
}
