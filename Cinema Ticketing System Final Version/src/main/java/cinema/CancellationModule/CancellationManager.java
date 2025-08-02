package cinema.CancellationModule;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import cinema.CinemaTicketingSystem;
import cinema.Others.usefulMethods;

import com.fasterxml.jackson.databind.ObjectMapper;

public class CancellationManager {
    private static final String CANCELLATIONS_FILE = "data/Cancel.json";
    private static ObjectMapper objectMapper = new ObjectMapper();

    static class CancellationList {
        public List<Cancellation> cancellations;
        
        // Required for Jackson
        public CancellationList() {}
    }

    public static void CancellationMenu() {
        boolean running = true;

        while (running) {
            System.out.print("\033[H\033[2J");

            
            displayCancellation();
            
            System.out.println("\n\n░█▀█░█▀▀░▀█▀░▀█▀░█▀█░█▀█\r\n" + //
                                "░█▀█░█░░░░█░░░█░░█░█░█░█\r\n" + //
                                "░▀░▀░▀▀▀░░▀░░▀▀▀░▀▀▀░▀░▀");
            System.out.println("\n1. View Cancellation Details");
            System.out.println("2. Analyze Most Common Cancellation Reasons");
            System.out.println("3. Exit Cancellation Menu");
            System.out.print("\nEnter your choice: ");
            
            try {
                String choice = CinemaTicketingSystem.scanner.nextLine();

                switch (choice) {
                    case "1":
                        System.out.print("\033[H\033[2J");
                        selectMovieCancellation();
                        break;
                    case "2":
                        System.out.print("\033[H\033[2J");
                        analyzeCancellationReasons();
                        break;
                    case "3":
                        running = false;
                        break;
                    default:
                        System.out.println(usefulMethods.red("\nInvalid choice. Please try again."));
                        usefulMethods.waitForSeconds(1);
                }
            } catch (Exception e) {
                System.out.println("Invalid input. Please enter a number.");
                CinemaTicketingSystem.scanner.nextLine(); // Clear buffer
            }
        }
    }

    public static void displayCancellation() {
        try {
            CancellationList cancellationList = objectMapper.readValue(new File(CANCELLATIONS_FILE), CancellationList.class);
            
            if (cancellationList.cancellations == null || cancellationList.cancellations.isEmpty()) {
                System.out.println("No cancellations found.");
                return;
            }

            System.out.print("\033[H\033[2J");
            System.out.println("\n░█▀▄░█▀▀░█▀▀░█▀▀░█▀█░▀█▀░░░█▀▀░█▀█░█▀█░█▀▀░█▀▀░█░░░█░░░█▀█░▀█▀░▀█▀░█▀█░█▀█░█▀▀\r\n" + //
                                "░█▀▄░█▀▀░█░░░█▀▀░█░█░░█░░░░█░░░█▀█░█░█░█░░░█▀▀░█░░░█░░░█▀█░░█░░░█░░█░█░█░█░▀▀█\r\n" + //
                                "░▀░▀░▀▀▀░▀▀▀░▀▀▀░▀░▀░░▀░░░░▀▀▀░▀░▀░▀░▀░▀▀▀░▀▀▀░▀▀▀░▀▀▀░▀░▀░░▀░░▀▀▀░▀▀▀░▀░▀░▀▀▀\n");
            System.out.println("=".repeat(50));

            // Display top 5 reviews
            int count = Math.min(5, cancellationList.cancellations.size());
            for (int i = 0; i < count; i++) {
                Cancellation cancellation = cancellationList.cancellations.get(i);
                // System.out.println("\nCancellation Reason:");
                System.out.println("Movie: " + cancellation.getMovie()); 
                System.out.print("Showtime ID: "+ cancellation.getShowtimeId());
                System.out.println("\nHall: " + cancellation.getHall());
                System.out.println("Member: " + cancellation.getMember());
                System.out.println("Cancellation Reason: " + cancellation.getCancelReason());
                System.out.println("\033[33m" + "-".repeat(50)+"\033[0m");
            }
        } catch (IOException e) {
            System.out.println("Error reading cancellation: " + e.getMessage());
        }
    }

    public static void selectMovieCancellation() {
        String movieTitle = "";
        while (movieTitle.equalsIgnoreCase("x") == false) {
            System.out.print("\nEnter the movie title(Enter x to exit): ");
            movieTitle = CinemaTicketingSystem.scanner.nextLine();
            
            try {
                CancellationList cancellationList = objectMapper.readValue(new File(CANCELLATIONS_FILE), CancellationList.class);
                boolean found = false;

                // Display reviews for the selected movie
                System.out.println("\nCancel Reasons for \"" + movieTitle + "\":");
                System.out.println("=".repeat(50));

                for (Cancellation cancellation : cancellationList.cancellations) {
                    if (cancellation.getMovie().equalsIgnoreCase(movieTitle)) {
                        System.out.println("By: " + cancellation.getMember());
                        System.out.println("Reason: " + cancellation.getCancelReason());
                        System.out.println("-".repeat(50));
                        found = true;
                    }
                }

                if (!found) {
                    System.out.println("No cancellations found for: " + movieTitle);
                }
            } catch (IOException e) {
                System.out.println("Error reading cancellation reasons: " + e.getMessage());
            } 
        }
    }
    public static void analyzeCancellationReasons() {
        try {
            CancellationList cancellationList = objectMapper.readValue(new File(CANCELLATIONS_FILE), CancellationList.class);
            
            if (cancellationList.cancellations == null || cancellationList.cancellations.isEmpty()) {
                System.out.println("No cancellations available.");
                return;
            }
            Map<String,Integer> keywordCount = new HashMap<>();
            Pattern pattern = Pattern.compile("\\b[a-zA-Z]+\\b");

            for (Cancellation cancellation : cancellationList.cancellations) {
                String reason = cancellation.getCancelReason();
                Matcher matcher = pattern.matcher(reason);
                while (matcher.find()) {
                    String keyword = matcher.group().toLowerCase();
                    keywordCount.put(keyword, keywordCount.getOrDefault(keyword, 0) + 1);
                }
            }
            List<Map.Entry<String, Integer>> sortedKeywords = keywordCount.entrySet().stream()
                .sorted(Map.Entry.comparingByValue(Comparator.reverseOrder()))
                .collect(Collectors.toList());
            
            System.out.print("\033[H\033[2J");  
            System.out.println("\nMost Common Cancellation Reasons:");
            System.out.println("=".repeat(50));

            for (int i = 0; i < Math.min(5, sortedKeywords.size()); i++) {
                Map.Entry<String, Integer> entry = sortedKeywords.get(i);
                System.out.printf("%-10s : %2s occurence(s)\n", entry.getKey(), entry.getValue());
            }
            System.out.println("-".repeat(50));

            System.out.println("Press enter to continue...");
            CinemaTicketingSystem.scanner.nextLine();
        } catch (IOException e) {
            System.out.println("Error reading cancellation reasons: " + e.getMessage());
        }
    }
}