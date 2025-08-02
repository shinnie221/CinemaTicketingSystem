package cinema.ReviewModule;

public class Review {
    private String movie;
    private String member;
    private double rating;
    private String comment;

    // Required for Jackson
    public Review() {}

    public void setReview(String movie, String member, double rating, String comment) {
        this.movie = movie;
        this.member = member;
        this.rating = rating;
        this.comment = comment;
    }

    // Getters and Setters
    public String getMovie() { return movie; }
    public void setMovie(String movie) { this.movie = movie; }

    public String getMember() { return member; }
    public void setMember(String member) { this.member = member; }

    public double getRating() { return rating; }
    public void setRating(double rating) { this.rating = rating; }

    public String getComment() { return comment; }
    public void setComment(String comment) { this.comment = comment; }

}