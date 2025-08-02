package cinema;


import cinema.UserModule.People;
import cinema.MovieModule.Movie;
import cinema.Others.usefulMethods;
import cinema.UserModule.Member;
import cinema.UserModule.MemberManager;
import cinema.UserModule.Staff;

import java.io.File;
import java.io.IOException;
import java.util.Map;
import java.util.List;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;


import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.core.type.TypeReference;


public class HomepageManager {
    public static String loginMenu(Member member, People staff){


        System.out.print("\033[H\033[2J");          
            String logo1 = "\n\t\t\t\t\t\t█▓▒▒░░░ ████████╗ █████╗ ██████╗  ██████╗██╗███╗   ██╗███████╗███╗   ███╗ █████╗  ░░░▒▒▓█ \r\n" + //
                                "\t\t\t\t\t\t█▓▒▒░░░ ╚══██╔══╝██╔══██╗██╔══██╗██╔════╝██║████╗  ██║██╔════╝████╗ ████║██╔══██╗ ░░░▒▒▓█\r\n" + //
                                "\t\t\t\t\t\t█▓▒▒░░░    ██║   ███████║██████╔╝██║     ██║██╔██╗ ██║█████╗  ██╔████╔██║███████║ ░░░▒▒▓█\r\n" + //
                                "\t\t\t\t\t\t█▓▒▒░░░    ██║   ██╔══██║██╔══██╗██║     ██║██║╚██╗██║██╔══╝  ██║╚██╔╝██║██╔══██║ ░░░▒▒▓█\r\n" + //
                                "\t\t\t\t\t\t█▓▒▒░░░    ██║   ██║  ██║██║  ██║╚██████╗██║██║ ╚████║███████╗██║ ╚═╝ ██║██║  ██║ ░░░▒▒▓█\r\n" + //
                                "\t\t\t\t\t\t█▓▒▒░░░    ╚═╝   ╚═╝  ╚═╝╚═╝  ╚═╝ ╚═════╝╚═╝╚═╝  ╚═══╝╚══════╝╚═╝     ╚═╝╚═╝  ╚═╝ ░░░▒▒▓█\r\n" + //
                                "                                                                         ";
            System.out.println(logo1);
            System.out.println("\n\t\t\t\t\t\t\t\t\t[1] I am a member\n\t\t\t\t\t\t\t\t\t[2] I am a staff\n\t\t\t\t\t\t\t\t\t[C] Create member account");
            System.out.println("\n\n\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t[E] Exit ");
            System.out.print("\nAction: ");


            String choice = CinemaTicketingSystem.scanner.nextLine();     // Read whether user is a member or staff.


            if (choice.equals("1")) {                // If user choose "Member"
                return checkLogInMember(logo1, member);
            }
            else if (choice.equals("2")){            // If user choose "Staff"
                return checkLogInStaff(logo1,staff);
            }
            else if (choice.equalsIgnoreCase("C")){
                return Staff.addMember();
            }
            else if (choice.equalsIgnoreCase("e")){            // If user choose "E"
                exit();
                return "failed";
            }
            else{
                System.out.println(usefulMethods.red("Please enter a valid action."));
                usefulMethods.waitForSeconds(1);
                return "failed";
            }
        }
 
   
    public static String checkLogInMember(String logo1, Member member){
        System.out.print("\033[H\033[2J");            
        System.out.print(logo1 + "\n\n\t\t\t\t\t\t\tUsername: ");


        String usernameInput = CinemaTicketingSystem.scanner.nextLine();
       
        ObjectMapper objectMapper = new ObjectMapper();
        try {
            Map<String, Map<String,Object>> membersData = objectMapper.readValue(new File("data/Members.json"),        
                                                                     new TypeReference<Map<String,  Map<String, Object>>>() {}
                                                                     );  
            List<String> memberUsernames = new ArrayList<>();


            for (String memberUsername : membersData.keySet()){        
                memberUsernames.add(memberUsername);
            }


            if (memberUsernames.contains(usernameInput)){         // If usernameInput is valid and its a member
               
                String password = "";
                Map<String,Object> currentUserData = new HashMap<>();


                if(membersData.get(usernameInput) instanceof Map) {
                    // Get currentMember password
                    currentUserData = (Map<String,Object>)membersData.get(usernameInput);  
                    password = (String) currentUserData.get("password");
                }
                else {
                    System.out.println("Error: User data is not in the correct format.");    
                }


                System.out.print("\t\t\t\t\t\t\tPassword: ");
                String passwordInput = CinemaTicketingSystem.scanner.nextLine();
               
                if (passwordInput.equals(password)) {       // If member password is correct
                    MemberManager.createMember(currentUserData, password, usernameInput,member);
                    return "MEMBER";                        
                }
                else {
                    System.out.println(usefulMethods.red("\nIncorrect password, redirecting you to the homepage... " ));
                    try {
                        Thread.sleep(2000);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }                
                    return "FAILED";
                }
            }
            else {
                System.out.println(usefulMethods.red("\nIncorrect username, redirecting you to the homepage... "));
                try {
                    Thread.sleep(2000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }          
                return "FAILED";
            }
        } catch (IOException e) {
            e.printStackTrace();
            return "FAILED";
            }
    }


    public static String checkLogInStaff(String logo1, People staff){
        System.out.print("\033[H\033[2J");            


        System.out.print(logo1 + "\n\n\t\t\t\t\t\t\tUsername: ");
        String usernameInput = CinemaTicketingSystem.scanner.nextLine();
        ObjectMapper objectMapper = new ObjectMapper();
        try {
            Map<String, String> staffData = objectMapper.readValue(new File("data/Staff.json"),
                                                                    new TypeReference<Map<String,String>>() {}
                                                                    );
            List<String> staffUsernames = new ArrayList<>();


            for (String staffUsername : staffData.keySet()){
                staffUsernames.add(staffUsername);
            }
       
            if (staffUsernames.contains(usernameInput)){
                // Get currentUser password
                String password = staffData.get(usernameInput);
               
                System.out.print("\t\t\t\t\t\t\tPassword: ");
                String passwordInput = CinemaTicketingSystem.scanner.nextLine();


                if (passwordInput.equals(password)){
                    staff.createStaff(usernameInput, password);
                }
                else {
                    System.out.println(usefulMethods.red("\nIncorrect password, redirecting you to the homepage... "));
                    try {
                        // Wait for 2 seconds (2000 milliseconds)
                        Thread.sleep(2000);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }                        
                    return "FAILED";
                }
                return "STAFF";
            }
            else {
                System.out.println(usefulMethods.red("\nIncorrect username, redirecting you to the homepage... "));
                try {
                    Thread.sleep(2000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }          
                return "FAILED";
            }
        } catch (IOException e) {
            e.printStackTrace();
            return "FAILED";
            }
    }


    public static void exit(){
        System.out.print("\033[H\033[2J");
        System.out.println("Program Exited.");
        System.exit(0);    
    }


    public static String staffMenu(){
        System.out.print("\033[H\033[2J");          
        System.out.println("\n\n.·:'''''''''''''''''''''''''''''''''''''''''''':·.\r\n" + //
                        ": :                                            : :\r\n" + //
                        ": :   ░█▀▀░▀█▀░█▀█░█▀▀░█▀▀░░░█▄█░█▀▀░█▀█░█░█   : :\r\n" + //
                        ": :   ░▀▀█░░█░░█▀█░█▀▀░█▀▀░░░█░█░█▀▀░█░█░█░█   : :\r\n" + //
                        ": :   ░▀▀▀░░▀░░▀░▀░▀░░░▀░░░░░▀░▀░▀▀▀░▀░▀░▀▀▀   : :\r\n" + //
                        ": :                                            : :\r\n" + //
                        "'·:...........................................'.'\n\n");


        System.out.print("1. View Reports\n2. View Cancellations\n3. View Reviews\n4. Modify Member Details\n5. Delete Member Account\n6. Exit Staff Menu\n\nAction: ");
        String action = CinemaTicketingSystem.scanner.nextLine();
       
        if (action.equals("1")||action.equals("2")||action.equals("3")||action.equals("4")||action.equals("5")){
            return action;
        }
        else if (action.equals("6")){
            return "L";
        }
        else{
            System.out.println(usefulMethods.red("Invalid action."));
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            return "";
        }
    }


    public static void reviewPage(Map<String,Movie> movies, Member currentMember){
        ObjectMapper objectMapper = new ObjectMapper();
        boolean valid;


        try{
            Map<String,List<Map<String,Object>>> reviews = objectMapper.readValue(new File("data/Review.json"),
                                                                            new TypeReference<Map<String,List<Map<String,Object>>>>() {}
                                                                            );                      
           
            List<Map<String, Object>> listOfReviews = reviews.get("reviews");
            Map<String,Object> newReview = new HashMap<>();
                                               
            do{
                System.out.print("\033[H\033[2J");
                System.out.println("░█▀▀░█░█░█▀▄░█▄█░▀█▀░▀█▀░░░█▀▄░█▀▀░█░█░▀█▀░█▀▀░█░█\r\n" + //
                                        "░▀▀█░█░█░█▀▄░█░█░░█░░░█░░░░█▀▄░█▀▀░▀▄▀░░█░░█▀▀░█▄█\r\n" + //
                                        "░▀▀▀░▀▀▀░▀▀░░▀░▀░▀▀▀░░▀░░░░▀░▀░▀▀▀░░▀░░▀▀▀░▀▀▀░▀░▀\n");


                int i=1;
                valid = false;


                for (String movie:movies.keySet()){
                    System.out.println(i + ". " + movie);
                    i++;
                }


                System.out.print("\nWhich movie would you like to submit a review for? : ");
                String choice = CinemaTicketingSystem.scanner.nextLine();


                String[] validChoices = {"1", "2", "3", "4", "5", "6", "7"};
                String[] allMovie = {"Batman", "Jurassic Park", "Starwars", "Avengers", "Barbie", "Minions", "Jaws"};


                for (String validChoice : validChoices){
                    if (validChoice.equals(choice)){
                        valid = true;
                    }
                }


                if (!valid){
                    System.out.print(usefulMethods.red("Please select a valid movie."));
                    usefulMethods.waitForSeconds(1);
                    continue;
                }
               
                newReview.put("movie", allMovie[(Integer.parseInt(choice)-1)]);
                newReview.put("member", currentMember.getName());
           
                double rating = 0;


                do{
                    System.out.print("What would you rate this movie from 1 to 10? : ");
                    String input = CinemaTicketingSystem.scanner.nextLine().trim();


                    if (input.trim().isEmpty()){
                        System.out.println(usefulMethods.red("Enter a number from 1 to 10."));
                        valid = false;
                        continue;
                    }


                    try {
                        rating = Double.parseDouble(input); // Convert input to double
                        if (rating < 1 || rating > 10) {
                            System.out.println(usefulMethods.red("Rate from 1 to 10."));
                            valid = false;
                        } else {
                            valid = true;
                        }
                    } catch (NumberFormatException e) {
                        System.out.println(usefulMethods.red("Invalid input. Please enter a number from 1 to 10."));
                        valid = false;
                    }
                }while (!valid);


                newReview.put("rating", rating);
               
                do{
                    System.out.print("Leave your comment on this movie: ");
                    String comment = CinemaTicketingSystem.scanner.nextLine().trim();


                    if (comment.isEmpty()){
                        System.out.println(usefulMethods.red("Cannot submit a review with no comment."));
                        valid = false;
                        continue;
                    }
                   
                    newReview.put("comment", comment);


                    listOfReviews.add(newReview);


                    objectMapper.writerWithDefaultPrettyPrinter().writeValue(new File("data/Review.json"), reviews);


                    System.out.print(usefulMethods.green("\nReview submitted succesfully!"));
                    valid = true;
                    usefulMethods.waitForSeconds(2);
                }while (!valid);
            }while(!valid);
        }catch (IOException e) {
        System.out.println("Error reading Review.json: " + e.getMessage());
        }    
    }
}