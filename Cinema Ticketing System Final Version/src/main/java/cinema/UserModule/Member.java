package cinema.UserModule;
import cinema.TicketModule.Ticket;
import java.util.List;

public class Member extends People {
    private int loyaltyPoints;
    private List<Ticket> tickets;

    public Member(String name, String password, int loyaltyPoints, List<Ticket> tickets) {
        super(name, password);
        this.loyaltyPoints = loyaltyPoints;
        this.tickets = tickets;
    }

    // Getter methods
    public int getLoyaltyPoints() {
        return loyaltyPoints;
    }

    public List<Ticket> getTickets() {
        return tickets;
    }

    public void setLoyaltyPoints(int loyaltyPoints){
        this.loyaltyPoints = loyaltyPoints;
    }

    public void setTickets(List<Ticket> tickets){
        this.tickets = tickets;
    }
    public void addTicket(Ticket ticket){
        tickets.add(ticket);
    }

    @Override
    public String toString() {
        return "\nMember Information\n" + "Name: " + super.getName() + "\nPassword: " + super.getPassword() +
                "\nLoyalty Points: " + loyaltyPoints + " points" + "\nTickets: " + tickets.size();
    }
}

