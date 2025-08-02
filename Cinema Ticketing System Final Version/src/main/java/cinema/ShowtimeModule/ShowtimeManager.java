package cinema.ShowtimeModule;

import cinema.CinemaTicketingSystem;
import cinema.MovieModule.Movie;
import cinema.TicketModule.Ticket;
import cinema.TicketModule.TicketManager;
import cinema.UserModule.Member;
import cinema.Others.usefulMethods;

import java.io.File;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import java.util.regex.Matcher;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;


public class ShowtimeManager {
    public static ObjectMapper objectMapper = new ObjectMapper();
    public static Map<String, Map<String,Map<String,Object>>> allShowtimeData = new HashMap<>();

    public static Map<String, Showtime> showtimes = new HashMap<>();
    public static Map<String, Object> membersData = new HashMap<>();

    public static void displayMovieDetails(Showtime currentShowtime, Movie currentMovie) {
        
        if (currentShowtime == null) {
            System.out.println("No showtime selected. Please select a movie first.");
            return;
        }

        if (currentShowtime.getMovieName().equals(currentMovie.getName()) &&
            currentShowtime.getDate().equals(currentShowtime.getDate()) &&
            currentShowtime.getTime().equals(currentShowtime.getTime())) {

            System.out.print("\033[H\033[2J");
            System.out.println("\nMovie: " + currentShowtime.getMovieName());
            System.out.println("Date: " + currentShowtime.getDate());
            System.out.println("Time: " + currentShowtime.getTime());
            System.out.println("Hall: " + currentShowtime.getHall());

            List<String> reservedSeats = currentShowtime.getBookedSeats();

            // Print the theater layout
            System.out.print( "\n\t\t\t\t\t\t\t\t\t\t     ░█▀▀░█▀▀░█▀▄░█▀▀░█▀▀░█▀█\r\n" + //
                                "\t\t\t\t\t\t\t\t\t\t     ░▀▀█░█░░░█▀▄░█▀▀░█▀▀░█░█\r\n" + //
                                "\t\t\t\t\t\t\t\t\t\t     ░▀▀▀░▀▀▀░▀░▀░▀▀▀░▀▀▀░▀░▀\n\t\t\t");
            System.out.println("___".repeat(50));
            System.out.print("\n\t\t\t\t\t    1     2     3     4     5     6     7     8     9    10    11    12    13    14    15    16    17    18    19    20\n\t\t\t");
            System.out.println("-".repeat(150));

            // Print row labels and seats
            for (char row = 'A'; row <= 'J'; row++) {
                System.out.print(" \t\t\t\t\t" + row + " ");

                for (int col = 1; col <= 20; col++) {
                    String seatId = row + String.valueOf(col);
                    if (col > 1) System.out.print(" ");
                    System.out.print(reservedSeats.contains(seatId) ? "[" + "\033[31m" + " X " + "\033[0m" + "]"  : "\033[0m" +"[   ]");
                }

                System.out.println(" " + "\033[0m" + row);
            }

            System.out.println("\033[0m" + "\t\t\t" +"-".repeat(150));
        } else {
            System.out.println("Showtime information not available.");
        }
    }

    public static boolean selectSeats(Showtime currentShowtime, Ticket currentTicket, Member currentMember, List<String> orderedSeats) {
        boolean valid = false;

        while(!valid){
            System.out.print("\nDo you want to purchase a ticket for this showtime? (Y/N): ");
            String answer = CinemaTicketingSystem.scanner.nextLine();

            if (answer.equalsIgnoreCase("N")){
                valid = true;
                return false;
            }
            else if(answer.equalsIgnoreCase("Y")){
                valid = true;
            }
            else{
                System.out.println(usefulMethods.red("Enter \"Y\" or \"N\".\n"));
            }
        }

        valid = false;

        do {
            System.out.print("\nHow many tickets would you like to buy? ");
            String input = CinemaTicketingSystem.scanner.nextLine(); // Read user input

            if (input.isEmpty()) {
                System.out.println(usefulMethods.red("Invalid input. Please enter a number."));
                valid = false;
            }
            else{
                try{         // If user input an int
                    int pax = Integer.parseInt(input);    // Read the int into pax
                    List<String> reservedSeats = currentShowtime.getBookedSeats();

                    if (pax > reservedSeats.size()) {
                        System.out.println("There are only " + "\033[31m" + String.valueOf(reservedSeats.size()) + "\033[0m" + " seats left for this showtime.");
                        continue;
                    }
                    boolean validSelection = false;

                    while (!validSelection) {
                        System.out.print("Select your seats (e.g., A1 A2 A3): ");
                        String[] selections = CinemaTicketingSystem.scanner.nextLine().toUpperCase().split(" ");  // Split each seatsId


                        if (selections.length != pax) {                             // If the number of seats selected is not equal to pax      
                            System.out.println(usefulMethods.red("Please select the required amount of seats!\n"));
                            continue;
                        }

                        String idFormat = "^[A-Ja-j]([1-9]|1[0-9]|20)$";
                        Pattern pattern = Pattern.compile(idFormat);
                        Matcher matcher;
                        boolean allSeatsAvailable = true;

                        for (String selection : selections){
                            matcher = pattern.matcher(selection);

                            if (!matcher.matches()) {
                                allSeatsAvailable = false;
                            }
                        }

                        if (!allSeatsAvailable){
                            System.out.println(usefulMethods.red("Please ensure the seats ID that you entered are in the correct format. (e.g. A1 A2 A3)\n"));
                            usefulMethods.waitForSeconds(2);
                            continue;
                        }

                        allSeatsAvailable = true;
                        List<String> invalidSeats = new ArrayList<>();

                        for (String selection : selections) {   
                            if (reservedSeats.contains(selection)) {
                                allSeatsAvailable = false;
                                invalidSeats.add(selection);
                            }
                        }

                        if (!allSeatsAvailable){
                            System.out.println("Seat " + usefulMethods.red(invalidSeats.toString()) + " is already reserved. Please choose another seat.\n");
                        }

                        if (allSeatsAvailable) {
                            for (String selection : selections) {
                                orderedSeats.add(selection);
                                currentShowtime.addBookedSeat(selection);
                            }
                            validSelection = true;  
                            valid = true;
                        }
                    }

                    updateLocal(currentShowtime, currentTicket, orderedSeats);
                    System.out.println("\nSelected seats: " + String.join(", ", orderedSeats));
                    return true;
                }catch (NumberFormatException e) {
                    System.out.println(usefulMethods.red("Invalid input. Please enter a number."));
                    valid = false;
                }
            }
        }while (!valid);
        
        return true;
    }

    public static void updateLocal(Showtime currentShowtime, Ticket currentTicket, List<String> orderedSeats){
        double price=0;
            for (int i = 0;i<orderedSeats.size();i++){ 
                price += 20.00;
            }

            price += 1; // Processing fee RM1

            // Create ticket with reserved seats
            currentTicket.setMovie(currentShowtime.getMovieName());
            currentTicket.setHall(currentShowtime.getHall());
            currentTicket.setDate(currentShowtime.getDate());
            currentTicket.setShowTime(currentShowtime.getTime());
            currentTicket.setSeat(orderedSeats);
            currentTicket.setPrice(price);
    }

    public static void updateFiles(Showtime currentShowtime, Ticket currentTicket, Member currentMember, List<String> orderedSeats) {
        ObjectMapper objectMapper = new ObjectMapper();

        try {
            // Update showtime data
            allShowtimeData = objectMapper.readValue(new File("data/Showtimes.json"),   
                                                     new TypeReference<Map<String, Map<String,Map<String,Object>>>>() {}
                                                     ); 

            for (Map.Entry<String, Map<String, Map<String, Object>>> day : allShowtimeData.entrySet()) {
                for (Map.Entry<String, Map<String, Object>> dayShowtime : day.getValue().entrySet()) {
                    if (dayShowtime.getKey().equals(currentShowtime.getShowtimeId())) { // Find the selected showtime in allShowtimeData
                        dayShowtime.getValue().put("bookedSeats", currentShowtime.getBookedSeats());    // Add the booked seats to Showtimes.json
                    }
                }
            }
            
            // Write to file with pretty printing
            objectMapper.writerWithDefaultPrettyPrinter()
                       .writeValue(new File("data/UpdatedShowtimes.json"), allShowtimeData);


            double price=0;
            for (int i = 0; i<orderedSeats.size();i++){
                price += 20.00;
            }

            price += 1; // Processing fee RM1

            // Create ticket with reserved seats
            currentTicket.setMovie(currentShowtime.getMovieName());
            currentTicket.setHall(currentShowtime.getHall());
            currentTicket.setDate(currentShowtime.getDate());
            currentTicket.setShowTime(currentShowtime.getTime());
            currentTicket.setSeat(orderedSeats);
            currentTicket.setPrice(price); 

            Ticket newTicket = new Ticket(currentTicket);

            // Add ticket to current member
            if (currentMember != null) {
                currentMember.addTicket(newTicket);

                // Convert member data to Map for JSON
                Map<String, Object> memberData = new HashMap<>();

                memberData.put("name", currentMember.getName());
                memberData.put("password", currentMember.getPassword());
                memberData.put("loyaltyPoints", currentMember.getLoyaltyPoints());
                
                // Convert tickets to List<Map> for JSON
                List<Map<String, Object>> ticketsList = new ArrayList<>();
                
                for (Ticket ticket : currentMember.getTickets()) {
                    Map<String, Object> ticketMap = new HashMap<>();
                    ticketMap.put("movieName", ticket.getMovie());
                    ticketMap.put("hall", ticket.getHall());
                    ticketMap.put("date", ticket.getDate());
                    ticketMap.put("time", ticket.getShowTime());
                    ticketMap.put("seats", ticket.getSeat());
                    ticketMap.put("price", ticket.getPrice());
                    ticketsList.add(ticketMap);
                }
                memberData.put("tickets", ticketsList);

                // Load and update members data
                File membersFile = new File("data/Members.json");
                if (membersFile.exists()) {
                    membersData = objectMapper.readValue(membersFile, 
                        new TypeReference<Map<String, Object>>() {});
                }
                
                membersData.put(currentMember.getName(), memberData);

                // Save updated members data
                objectMapper.writeValue(new File("data/Members.json"), membersData);

                System.out.println(usefulMethods.green("Reservation booked successfully!"));
            } else {
                System.out.println("Error: No member logged in");
            }

        } catch (IOException e) {
            System.out.println("Error saving reservation: " + e.getMessage());
        }
    }
 
    public static void UpdateDate(){
        ObjectMapper objectMapper = new ObjectMapper();
        String correctDate;
        String currentID;

        try {
            // Today: {} Tomorrow:{} (EVERYTHING)
            allShowtimeData = objectMapper.readValue(new File("data/UpdatedShowtimes.json"),   
                                                     new TypeReference<Map<String, Map<String,Map<String,Object>>>>() {}
                                                     ); 

            for (Map.Entry<String,Map<String,Map<String,Object>>> day : allShowtimeData.entrySet()){        //Today:{}, Tomorrow:{}
               
                if(day.getKey().equals("Today")){
                    correctDate = LocalDate.now().toString();
                }
                else if(day.getKey().equals("Tomorrow")){
                    correctDate = LocalDate.now().plusDays(1).toString();   
                }
                else if(day.getKey().equals("Tomorrow+1")){
                    correctDate = LocalDate.now().plusDays(2).toString();   
                }
                else if(day.getKey().equals("Tomorrow+2")){
                    correctDate = LocalDate.now().plusDays(3).toString();   
                }
                else{
                    correctDate = "INVALID"; 
                }

                Map<String,Map<String,Object>> daysShowtime = day.getValue();    //1001:{} 1002:{} (ALL SHOWTIMES IN EACH DAY)

                for(Map.Entry<String,Map<String,Object>> dayShowtime : daysShowtime.entrySet()){        // 1001:{}, 1002:{} (EACH SHOWTIMES IN EACH DAY)
                    currentID = dayShowtime.getKey();
                    Map<String,Object> showtimeDetail = dayShowtime.getValue();     // movie:... (INDIVIDUAL SHOWTIME DETAIL)
                    showtimeDetail.put("date", correctDate);

                    @SuppressWarnings("unchecked")
                    List<String> bookedSeats = (List<String>)showtimeDetail.get("bookedSeats");                

                    showtimes.put(currentID, new Showtime(currentID,
                                                          (String)showtimeDetail.get("movie"), 
                                                          (String)showtimeDetail.get("hall"), 
                                                                  bookedSeats,
                                                          (String)showtimeDetail.get("date"), 
                                                          (String)showtimeDetail.get("time")
                                                          ));
                    
                    for (Map.Entry<String,Movie>  movie : CinemaTicketingSystem.movies.entrySet()){
                        if (movie.getValue().getName().equals((String)showtimeDetail.get("movie"))){
                            // Add the showtime to an array, at the end add the array to the movie
                            movie.getValue().addShowtimes(showtimes.get(currentID));
                        }
                    }
                }
            }

        }catch (IOException e) {
            e.printStackTrace();
        }
        try{
            new ObjectMapper().writeValue(new File("data/UpdatedShowtimes.json"),allShowtimeData);
        }catch (IOException e) {
            e.printStackTrace();
        }
    }

}