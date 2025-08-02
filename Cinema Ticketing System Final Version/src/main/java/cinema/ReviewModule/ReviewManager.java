package cinema.ReviewModule;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import com.fasterxml.jackson.databind.ObjectMapper;
import cinema.CinemaTicketingSystem;

import cinema.Others.usefulMethods;

import java.io.File;
import java.io.IOException;

public class ReviewManager {
    private static final String REVIEWS_FILE = "data/Review.json";
    private static ObjectMapper objectMapper = new ObjectMapper();

    static class ReviewList {
        public List<Review> reviews;
        
        // Required for Jackson
        public ReviewList() {}
    }

    public static void reviewMenu() {
        boolean running = true;

        while (running) {
            clearScreen();
            displayTopReviews();

            System.out.println("\n1. Review Details");
            System.out.println("2. Exit Review Menu");
            System.out.print("\nEnter your choice: ");

            try {
                int choice = CinemaTicketingSystem.scanner.nextInt();
                CinemaTicketingSystem.scanner.nextLine(); // Clear buffer

                switch (choice) {
                    case 1:
                        selectMovieReview();
                        break;
                    case 2:
                        running = false;
                        System.out.println("Exiting Review Menu...");
                        break;
                    default:
                        System.out.println("\nInvalid choice. Please try again.");
                        System.out.println("Press Enter to continue...");
                        CinemaTicketingSystem.scanner.nextLine();
                }
            } catch (Exception e) {
                System.out.println("Invalid input. Please enter a number.");
                System.out.println("Press Enter to continue...");
                CinemaTicketingSystem.scanner.nextLine(); // Clear buffer
            }
        }
    }

    public static void displayTopReviews() {
        try {
            ReviewList reviewList = objectMapper.readValue(new File(REVIEWS_FILE), ReviewList.class);
            
            if (reviewList.reviews == null || reviewList.reviews.isEmpty()) {
                System.out.println("No reviews available.");
                return;
            }

            // Sort reviews by rating (descending)
            Collections.sort(reviewList.reviews, 
                Comparator.comparingDouble(Review::getRating).reversed());
                
            System.out.println("\n░▀█▀░█▀█░█▀█░░░█▀▀░░░█▀▄░█▀▀░█░█░▀█▀░█▀▀░█░█░█▀▀\r\n" + //
                                "░░█░░█░█░█▀▀░░░▀▀▄░░░█▀▄░█▀▀░▀▄▀░░█░░█▀▀░█▄█░▀▀█\r\n" + //
                                "░░▀░░▀▀▀░▀░░░░░▀▀░░░░▀░▀░▀▀▀░░▀░░▀▀▀░▀▀▀░▀░▀░▀▀▀\n");
            System.out.println("=".repeat(50));

            // Display top 5 reviews
            int count = Math.min(5, reviewList.reviews.size());
            for (int i = 0; i < count; i++) {
                Review review = reviewList.reviews.get(i);
                System.out.println(usefulMethods.bold("Review #") + (i + 1));
                System.out.println("Movie: " + review.getMovie());
                System.out.print("Rating: ");
                System.out.println(usefulMethods.yellow("*").repeat((int)Math.floor(review.getRating())));
                System.out.println("Comment: " + review.getComment());
                System.out.println("-".repeat(50));
            }
        } catch (IOException e) {
            System.out.println("Error reading reviews: " + e.getMessage());
        }
    }

    public static void selectMovieReview() {
        String movieTitle;

        while (true) {
            clearScreen();
            System.out.println("\n=== MOVIE REVIEW SEARCH ===");
            System.out.println("=".repeat(50));
            System.out.print("\nEnter the movie title (Enter 'x' to exit): ");
            movieTitle = CinemaTicketingSystem.scanner.nextLine().trim();

            if (movieTitle.equalsIgnoreCase("x")) {
                System.out.println("Returning to main menu...");
                return;
            }

            try {
                ReviewList reviewList = objectMapper.readValue(new File(REVIEWS_FILE), ReviewList.class);
                boolean found = false;

                System.out.println("\nReviews for \"" + movieTitle + "\":");
                System.out.println("=".repeat(50));

                // Display all reviews for the movie
                for (Review review : reviewList.reviews) {
                    if (review.getMovie().equalsIgnoreCase(movieTitle)) {
                        System.out.println("\nReviewer: " + review.getMember());
                        System.out.print("Rating: ");
                        System.out.println("*".repeat((int) Math.floor(review.getRating())));
                        System.out.println("Comment: " + review.getComment());
                        System.out.println("-".repeat(50));
                        found = true;
                    }
                }

                if (!found) {
                    System.out.println("\nNo reviews found for: " + movieTitle);
                }

                System.out.println("\nPress Enter to search another movie...");
                CinemaTicketingSystem.scanner.nextLine();

            } catch (IOException e) {
                System.out.println("Error: " + e.getMessage());
                System.out.println("\nPress Enter to continue...");
                CinemaTicketingSystem.scanner.nextLine();
            }
        }
    }

    // Cross-platform clear screen function
    public static void clearScreen() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}
