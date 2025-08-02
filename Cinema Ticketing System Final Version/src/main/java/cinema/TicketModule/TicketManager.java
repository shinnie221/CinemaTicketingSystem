package cinema.TicketModule;

import cinema.UserModule.Member;

public class TicketManager {
    public static void printTicket(Member member){
        for (Ticket ticket : member.getTickets()){
            System.out.println("\t\t\t\t\t\t\t ----------------------------------------"); //40 -
            System.out.printf(  "\t\t\t\t\t\t\t| Movie    :  " + "%-27s" + "|", ticket.getMovie());
            System.out.printf("\n\t\t\t\t\t\t\t| Hall     :  " + "%-27s" + "|", ticket.getHall());
            System.out.printf("\n\t\t\t\t\t\t\t| Showtime :  " + "%-27s" + "|", ticket.getShowTime());
            System.out.printf("\n\t\t\t\t\t\t\t| Date     :  " + "%-27s" + "|", ticket.getDate());
            System.out.printf("\n\t\t\t\t\t\t\t| Seat     :  " + "%-27s" + "|", ticket.getSeat());
            System.out.printf("\n\t\t\t\t\t\t\t| Price    :  " + "%-27s" + "|", ticket.getPrice());
            System.out.println("\n\t\t\t\t\t\t\t ----------------------------------------\n");
        }
    }
}