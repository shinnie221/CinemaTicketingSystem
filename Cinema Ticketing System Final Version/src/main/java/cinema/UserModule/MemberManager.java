package cinema.UserModule;
import cinema.TicketModule.Ticket;
import cinema.TicketModule.TicketManager;   
import cinema.CinemaTicketingSystem;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class MemberManager{
    public static void createMember(Map<String,Object> currentUserData, String password, String usernameInput, Member member){
        int loyaltyPoints = (int) currentUserData.get("loyaltyPoints");
        
        List<Ticket> userTickets = new ArrayList<>(); 
        @SuppressWarnings("unchecked")
        List<Map<String, Object>> tickets = (List<Map<String, Object>>) currentUserData.get("tickets");


        // For each ticket, create a ticket instance, add these ticket instance to a list
        for (Map<String,Object> ticket : tickets) {
            @SuppressWarnings("unchecked")
            Ticket userTicket = new Ticket((String)ticket.get("movieName"), (String)ticket.get("hall"), (String)ticket.get("time"), (String)ticket.get("date"), (List<String>)ticket.get("seats"), (double)ticket.get("price"));
            userTickets.add(userTicket);
        }

        // Create the member
        member.setName(usernameInput);
        member.setPassword(password);
        member.setLoyaltyPoints(loyaltyPoints);
        member.setTickets(userTickets);
    }

    public static void showMemberProfile(Member member){
        String userProfile ="\t\t\t\t\t\t   _____                                                      _____ \r\n" + //
                            "\t\t\t\t\t\t  ( ___ )                                                    ( ___ )\r\n" + //
                            "\t\t\t\t\t\t   |   |~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~|   | \r\n" + //
                            "\t\t\t\t\t\t   |   |                                                      |   | \r\n" + //
                            "\t\t\t\t\t\t   |   |    ░█░█░█▀▀░█▀▀░█▀▄░░░█▀█░█▀▄░█▀█░█▀▀░▀█▀░█░░░█▀▀    |   | \r\n" + //
                            "\t\t\t\t\t\t   |   |    ░█░█░▀▀█░█▀▀░█▀▄░░░█▀▀░█▀▄░█░█░█▀▀░░█░░█░░░█▀▀    |   | \r\n" + //
                            "\t\t\t\t\t\t   |   |    ░▀▀▀░▀▀▀░▀▀▀░▀░▀░░░▀░░░▀░▀░▀▀▀░▀░░░▀▀▀░▀▀▀░▀▀▀    |   | \r\n" + //
                            "\t\t\t\t\t\t   |   |                                                      |   | \r\n" + //
                            "\t\t\t\t\t\t   |___|~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~|___| \r\n" + //
                            "\t\t\t\t\t\t  (_____)                                                    (_____)\r\n";

        System.out.println("\033[H\033[2J");
        System.out.println(userProfile + "\n\t\t\t\t\t\t\tUsername: " + member.getName() + "\n\n\t\t\t\t\t\t\tPassword: " + member.getPassword() +
                        "\n\n\t\t\t\t\t\t\tLoyalty Points: " + member.getLoyaltyPoints() + "\n\n\t\t\t\t\t\tTickets: "); 
                        
        TicketManager.printTicket(member);
        System.out.print("\nPress enter to go back. ");
                        
        CinemaTicketingSystem.scanner.nextLine();       
    } 
}