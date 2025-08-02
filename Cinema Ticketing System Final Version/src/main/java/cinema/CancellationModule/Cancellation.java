package cinema.CancellationModule;

public class Cancellation {
    private String movie;
    private String showtimeId;
    private String hall;
    private String member;
    private String cancelReason;
    
    public Cancellation(){}

    public void setCancel(String movie, String showtimeId, String hall, String member, String cancelReason){
        this.movie = movie;
        this.showtimeId = showtimeId;
        this.hall = hall;
        this.member = member;
        this.cancelReason = cancelReason;
    }

    // Getters and Setters
    public String getMovie() { return movie; }
    public void setMovie(String movie) { this.movie = movie; }

    public String getShowtimeId() { return showtimeId; }
    public void setShowtimeId(String showtimeId) { this.showtimeId = showtimeId; }

    public String getHall() { return hall; }
    public void setHall(String hall) { this.hall = hall; }

    public String getMember() { return member; }
    public void setMember(String member) { this.member = member; }

    public String getCancelReason() { return cancelReason; }
    public void setCancelReason(String cancelReason) { this.cancelReason = cancelReason;}
}
