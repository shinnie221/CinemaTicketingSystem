package cinema.ReportModule;

import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.util.ArrayList;
import java.util.stream.Collectors;
import java.util.Collections;
import java.util.Comparator;

import cinema.MovieModule.Movie;
import cinema.ShowtimeModule.Showtime;

public class ReportManager {
    private double totalMovieSales = 0.0;
    private int totalSeatsSold = 0;
    private List<Showtime> showtimes;
    private static final int TABLE_WIDTH = 79;
    private Report report;

    // Helper class to store movie sales data for sorting
    private static class MovieSales {
        private final String title;
        private final String showtimeIds;
        private final double sales;
        private final int seatsSold;
        
        public MovieSales(String title, String showtimeIds, double sales, int seatsSold) {
            this.title = title;
            this.showtimeIds = showtimeIds;
            this.sales = sales;
            this.seatsSold = seatsSold;
        }
        
        public String getTitle() { return title; }
        public String getShowtimeIds() { return showtimeIds; }
        public double getSales() { return sales; }
        public int getSeatsSold() { return seatsSold; }
    }

    public ReportManager(List<Showtime> showtimes) {
        this.showtimes = showtimes;
        // Initialize report with the first showtime, or create a dummy showtime if list is empty
        this.report = !showtimes.isEmpty() ? 
            new Report(showtimes.get(0)) : 
            new Report(new Showtime("", "", "", new ArrayList<>(), "", ""));
        displayLogo();
    }

    private void displayLogo() {
        // Clear the console
        System.out.print("\033[H\033[2J");
        System.out.flush();

        String logo = """
                \t    ____       _             ____                       _
                \t   / ___| __ _| | ___  ___  |  _ \\ ___ _ __   ___  _ __| |_
                \t  \\___ \\ / _` | |/ _ \\/ __| | |_) / _ \\ '_ \\ / _ \\| '__| __|
                \t   ___) | (_| | |  __/\\__ \\ |  _ <  __/ |_) | (_) | |  | |_ 
                \t   |____/\\__,_|_|\\___||___/ |_| \\_\\___| .__/ \\___/|_|   \\__|
                \t                                      |_|        
                """;
        System.out.println(logo);
    }

    public void displayReportDetails(List<Movie> movies) {
        System.out.println("\nDate Generated: " + report.getCurrentDate());
        System.out.println("=".repeat(TABLE_WIDTH));
        System.out.printf("| %-20s | %-25s | %-11s | %-10s |\n", "Movie", "Showtime IDs", "Total Sales", "Seats Sold");
        System.out.println("-".repeat(TABLE_WIDTH));

        Map<String, List<Showtime>> showtimesByMovie = groupShowtimesByMovie();
        
        // Create a list of MovieSales objects to sort
        List<MovieSales> movieSalesList = new ArrayList<>();
        
        // Calculate sales for each movie and store in list
        for (String movieTitle : showtimesByMovie.keySet()) {
            List<Showtime> movieShowtimes = showtimesByMovie.get(movieTitle);

            // Sort the showtimes by their IDs in ascending order: 1001, 1002, 1003
            movieShowtimes.sort(Comparator.comparing(Showtime::getShowtimeId));

            String showtimeIds = movieShowtimes.stream()
                .map(Showtime::getShowtimeId)
                .collect(Collectors.joining(", "));

            double sales = calculateGroupSales(movieShowtimes);
            int seatsSold = calculateGroupSeatsSold(movieShowtimes);
            movieSalesList.add(new MovieSales(movieTitle, showtimeIds, sales, seatsSold));
        }
        
        // Sort by sales ascending
        Collections.sort(movieSalesList, Comparator.comparingDouble(MovieSales::getSales));
        
        // Display sorted results
        for (MovieSales movieSales : movieSalesList) {
            totalMovieSales += movieSales.getSales();
            totalSeatsSold += movieSales.getSeatsSold();
            System.out.printf("| %-20s | %-25s | RM %8.2f | %10d |\n", 
                movieSales.getTitle(), movieSales.getShowtimeIds(), movieSales.getSales(), movieSales.getSeatsSold());
        }

        // Display total sales & total seats sold
        System.out.println("-".repeat(TABLE_WIDTH));
        System.out.printf("| %-48s   RM %8.2f              |\n", "Total Sales", totalMovieSales);
        System.out.printf("| %-62s   %10d |\n", "Total Seats Sold", totalSeatsSold);
        System.out.println("=".repeat(TABLE_WIDTH));
    }

    // Group all showtimes for that movie: Movie 1 -> 1001, 1002, 1003
    private Map<String, List<Showtime>> groupShowtimesByMovie() {
        Map<String, List<Showtime>> showtimesByMovie = new HashMap<>();
        for (Showtime showtime : showtimes) {
            String movieTitle = showtime.getMovieName();
            showtimesByMovie.putIfAbsent(movieTitle, new ArrayList<>());
            showtimesByMovie.get(movieTitle).add(showtime);
        }
        return showtimesByMovie;
    }

    private double calculateGroupSales(List<Showtime> showtimes) {
        return showtimes.stream()
            .map(Report::new)
            .mapToDouble(Report::getTotalSales)
            .sum();
    }

    private int calculateGroupSeatsSold(List<Showtime> showtimes) {
        return showtimes.stream()
            .map(Report::new)
            .mapToInt(Report::getTotalSeatsSold)
            .sum();
    }
}
