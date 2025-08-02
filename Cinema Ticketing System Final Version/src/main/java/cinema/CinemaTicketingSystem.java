package cinema;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;


import cinema.CancellationModule.CancellationManager;
import cinema.MovieModule.Movie;
import cinema.MovieModule.MovieManager;
import cinema.Others.usefulMethods;
import cinema.PaymentModule.Payment;
import cinema.PaymentModule.PaymentManager;
import cinema.ReportModule.ReportManager;
import cinema.ReviewModule.ReviewManager;
import cinema.ShowtimeModule.Showtime;
import cinema.ShowtimeModule.ShowtimeManager;
import cinema.TicketModule.Ticket;
import cinema.UserModule.Member;
import cinema.UserModule.MemberManager;
import cinema.UserModule.People;
import cinema.UserModule.Staff;

public class CinemaTicketingSystem {
    public static Scanner scanner = new Scanner(System.in);
    public static Map<String, Movie> movies = new HashMap<>();  // Stores all movies information. Key is the movie title, value is the movie object.


    public static String command;
   
    public static void main (String[] args) {
        String action;                                      //Check what user chose to do.
        String loginStatus="FAILED";                        //Check whether user enter the correct credentials to log in.
       
        do{
            People staff = new Staff("", "");
            Member currentMember = new Member("", "", 0,new ArrayList<>());    
            Showtime currentShowtime = new Showtime("","","", new ArrayList<>(), "", "");
            Movie currentMovie = new Movie("","","","","","","",0,new ArrayList<>());
            Ticket currentTicket = new Ticket("","","","", new ArrayList<>(), 0);
            List<String> orderedSeats = new ArrayList<>();


            action = "";        // Store what the user wants to do.
            command = "BACK";   // While command = "BACK", user will always return to the "Now Showing" page.


            do {
                loginStatus = HomepageManager.loginMenu(currentMember, staff);    
            }while (loginStatus.equalsIgnoreCase("FAILED"));                
           
            if (loginStatus.equalsIgnoreCase("MEMBER")){              // If log in as member:
                do {
                    do{
                        action = MovieManager.nowShowing(currentMovie, movies);     // Print now showing，receive user input to see what they want to do.
                    } while(action.equalsIgnoreCase("INVALID"));    


                    ShowtimeManager.UpdateDate();   // Update the date of each showtimes to today's date.
                   
                    outerIf:
                    if ((action.equals("1")) ||(action.equals("2")) ||(action.equals("3")) ||(action.equals("4")) ||
                    (action.equals("5")) || (action.equals("6")) ||(action.equals("7")) ){               //If action = 1，show movie 1 detail page.
                        System.out.print("\033[H\033[2J");
                        currentShowtime = MovieManager.movieDetailPage(currentMovie);           // Display the showtime and see what user chose    
                        if (currentShowtime != null) {
                            boolean purchase = false;
                            ShowtimeManager.displayMovieDetails(currentShowtime, currentMovie);                  // Display the showtime detail page
                            purchase = ShowtimeManager.selectSeats(currentShowtime, currentTicket, currentMember, orderedSeats);


                            if(!purchase){
                                break outerIf;
                            }


                            Payment payment = new Payment(currentTicket);
                            boolean proceedPayment = false;


                            do{
                                System.out.print("Proceed to payment? (Y/N): ");
                                String confirmation = scanner.nextLine();


                                if (confirmation.equalsIgnoreCase("Y")) {
                                    PaymentManager.processPayment(payment, currentMember, orderedSeats, currentTicket, currentShowtime);
                                    proceedPayment = true;
                                }
                                else if (confirmation.equalsIgnoreCase("N")){
                                    System.out.print("This will " +  usefulMethods.red("cancel") + " your current purchase. Are you sure? (Y/N): ");
                                    String answer = scanner.nextLine();


                                    if (answer.equalsIgnoreCase("Y")){
                                        System.out.println(usefulMethods.red("\nPayment cancelled."));
                                        orderedSeats.clear();
                                        usefulMethods.waitForSeconds(1);
                                        proceedPayment = true;
                                    }
                                }
                                else{
                                    System.out.print(usefulMethods.red("Please enter 'y' or 'n'.\n"));
                                }
                            }while(!proceedPayment);
                        }
                    }
                    else if (action.equalsIgnoreCase("U")){        //If action = U or u，show user profile
                        System.out.print("\033[H\033[2J");
                        MemberManager.showMemberProfile(currentMember);
                    }
                    else if (action.equalsIgnoreCase("R")){
                        HomepageManager.reviewPage(movies, currentMember);
                    }
                    else{
                        System.out.print("\033[H\033[2J");         // If action = L or l，log out.
                        System.out.print("Log out");  
                        command = "";
                    }
                }while(command.equalsIgnoreCase("BACK"));   // While command is "BACK", user will always return to the homepage (nowShowing).
            }  
            else if (loginStatus.equalsIgnoreCase("STAFF")){       // If staff log in
                ShowtimeManager.UpdateDate();
                do{
                    do {
                        action = HomepageManager.staffMenu();
                    } while(action.equalsIgnoreCase(""));


                    if (action.equalsIgnoreCase("1")){
                        // Get the list of showtimes from ShowtimeManager
                        List<Showtime> showtimesList = new ArrayList<>(ShowtimeManager.showtimes.values());
                        ReportManager reportManager = new ReportManager(showtimesList);
                        reportManager.displayReportDetails(new ArrayList<>(movies.values()));


                        // Add this to wait for user input before returning to menu
                        System.out.println("\nPress Enter to return to menu...");
                        scanner.nextLine();
                    }
                    else if(action.equalsIgnoreCase("2")){
                        CancellationManager.CancellationMenu();
                    }
                    else if(action.equalsIgnoreCase("3")){
                        ReviewManager.reviewMenu();
                    }
                    else if(action.equalsIgnoreCase("4")){
                        Staff.modifyMemberDetails();
                    }
                    else if(action.equalsIgnoreCase("5")){
                        Staff.deleteMemberAccount();
                    }
                    else if(action.equalsIgnoreCase("L")){
                        System.out.println("LOG OUT");
                        command = "";
                    }
                }while (command.equalsIgnoreCase("BACK"));
            }  
            else {
                action = "L";
            }
        }while (action.equalsIgnoreCase("L"));
        scanner.close();
    }
}