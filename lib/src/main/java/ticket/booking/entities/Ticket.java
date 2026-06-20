package ticket.booking.entities;
import java.util.Date;

public class Ticket {
    private String ticketId;
    private String userId;
    private String source;
    private String destination;
    private Date dateofTravel;
    private Train train;
    private Seat seat;
    public enum TicketStatus{
        Booked,
        Cancelled
    }
    public Ticket() {
    }
    private TicketStatus status;

    public TicketStatus getStatus() {
        return status;
    }

    public void setStatus(TicketStatus status) {
        this.status = status;
    }

    public Seat getSeat() {
        return seat;
    }

    public void setSeat(Seat seat) {
        this.seat = seat;
    }

    public String getTicketId() {
        return ticketId;
    }

    public void setTicketId(String ticketId) {
        this.ticketId = ticketId;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public Date getDateofTravel() {
        return dateofTravel;
    }

    public void setDateofTravel(Date dateofTravel) {
        this.dateofTravel = dateofTravel;
    }

    public Train getTrain() {
        return train;
    }

    public void setTrain(Train train) {
        this.train = train;
    }

    public void printTicket() {
        System.out.println(
                "Ticket ID: " + ticketId +
                        "\nUser ID: " + userId +
                        "\nSource: " + source +
                        "\nDestination: " + destination +
                        "\nTrain: " + train.getTrainName() +
                        "\nSeat: Row " + seat.getRow() +
                        ", Column " + seat.getColumn() +
                        "\nStatus: " + status
        );
    }
}
