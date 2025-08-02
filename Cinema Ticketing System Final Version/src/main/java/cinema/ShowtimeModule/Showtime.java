package cinema.ShowtimeModule;

import java.util.List;

public class Showtime {
    private String showtimeId;
    private String movieName;
    private List<String> bookedSeats;
    private String hall;
    private String date;
    private String time;

    public Showtime(String showtimeId, String movieName, String hall, List<String> bookedSeats, String date, String time) {
        this.showtimeId = showtimeId;
        this.movieName = movieName;
        this.hall = hall;
        this.bookedSeats = bookedSeats;
        this.date = date;
        this.time = time;
    }


    public String getShowtimeId(){
        return showtimeId;
    }
    public String getMovieName(){
        return movieName;
    }
    public List<String> getBookedSeats(){
        return bookedSeats;
    }
    public String getHall(){
        return hall;
    }
    public String getDate(){
        return date;
    }
    public String getTime(){
        return time;
    }

    public void setShowtimeId(String showtimeId){
        this.showtimeId = showtimeId;
    }   
    public void setMovieName(String movieName){
        this.movieName = movieName;
    }
    public void setBookedSeats(List<String> bookedSeats){
        this.bookedSeats = bookedSeats;
    }
    public void setHall(String hall){
        this.hall = hall;
    }
    public void setDate(String date){
        this.date = date;
    }
    public void setTime(String time){
        this.time = time;
    }

    @Override
    public String toString(){
        return "Movie: " + getMovieName() + "\nHall: " + getHall() + "\nBooked Seats: " + getBookedSeats() + "\nDate: " + getDate() + "\nTime: " + getDate();
    }

    public void addBookedSeat(String seatId) {
        if(!bookedSeats.contains(seatId)){
            bookedSeats.add(seatId);
        }
    }
}
