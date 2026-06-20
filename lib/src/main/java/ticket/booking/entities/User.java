package ticket.booking.entities;
import java.util.List;

public class User {

    private String username;
    private String password;
    private String hashpassword;
    private String userId;
    private List<Ticket> ticketBooked;

    public void setUsername(String username) {
        this.username = username;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setHashpassword(String hashpassword) {
        this.hashpassword = hashpassword;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public void setTicketBooked(List<Ticket> ticketBooked) {
        this.ticketBooked = ticketBooked;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public String getHashpassword() {
        return hashpassword;
    }

    public String getUserId() {
        return userId;
    }

    public List<Ticket> getTicketBooked() {
        return ticketBooked;
    }

    public void printTicket(){

    }
    public User(String username, String password, String hashpassword, String userId, List<Ticket> ticketBooked) {
        this.username = username;
        this.password = password;
        this.hashpassword = hashpassword;
        this.userId = userId;
        this.ticketBooked = ticketBooked;
    }
    public User(){}
}
