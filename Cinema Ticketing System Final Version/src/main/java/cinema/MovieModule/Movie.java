package cinema.MovieModule;

import cinema.ShowtimeModule.Showtime;

import java.util.List;

public class Movie {
    private String logo;
    private String name;
    private String description;
    private String duration;
    private String genre;
    private String language;
    private String rating;
    private double sales;
    private List<Showtime> movieShowtimes;


    public Movie (String logo, String name, String description, String duration, String genre, String language, String rating, double sales, List<Showtime> showtimes) {
        this.logo = logo;
        this.name = name;
        this.description = description;
        this.duration = duration;
        this.genre = genre;
        this.language = language;
        this.rating = rating;
        this.sales = sales;
        this.movieShowtimes = showtimes; 
    }

    // Getters
    public String getLogo(){
        return logo;
    }
    public String getName(){
        return name;
    }
    public String getDescription(){
        return description;
    }
    public String getDuration(){
        return duration;
    }
    public String getGenre(){
        return genre;
    }
    public String getLanguage(){
        return language;
    }
    public String getRating(){
        return rating;
    }
    public double getSales(){
        return sales;
    }
    public List<Showtime> getShowtimes(){
        return movieShowtimes;
    }

    // Setters
    public void setLogo(String logo){
        this.logo = logo;
    }
    public void setName(String name){
        this.name = name;
    }
    public void setDescription(String description){
        this.description = description;
    }
    public void setDuration(String duration){
        this.duration = duration;
    }
    public void setGenre(String genre){
        this.genre = genre;
    }
    public void setLanguage(String language){
        this.language = language;
    }
    public void setRating(String rating){
        this.rating = rating;
    }
    public void setSales(double sales){
        this.sales = sales;
    }
    public void setShowtimes(List<Showtime> showtime){
        movieShowtimes = showtime;
    }
    public void addShowtimes(Showtime showtime){
        movieShowtimes.add(showtime);
    }


    @Override 
    public String toString(){
        return "MOVIE INFORMATION\n" + logo + "\nName: " + name + "\nDescription: " + description +
                            "\nDuration: " + duration + "\nGenre: " + genre + "\nLanguage: " + language + 
                            "\nRating: " + rating + "\nTicket Sales: " + sales +
                            "\nShowtimes: " + movieShowtimes.toString();
    }
}
