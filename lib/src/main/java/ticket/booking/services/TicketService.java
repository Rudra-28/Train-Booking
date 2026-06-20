package ticket.booking.services;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import ticket.booking.entities.*;
import java.io.File;
import java.io.IOException;
import java.util.*;
import java.util.stream.Collectors;

public class TicketService {
    private Ticket ticket;
    private List<Ticket> bookedticketsList;
    private ObjectMapper objectMapper = new ObjectMapper();
    TrainService trainService = new TrainService();

    private static final String localDBPath = "C:\\src\\java_projects\\IRCTC\\lib\\src\\main\\java\\ticket\\booking\\localDB\\tickets.json";

    private void saveTicketListFile() throws IOException {
        File ticketFile = new File(localDBPath);
        objectMapper.writeValue(ticketFile, bookedticketsList);
    }

    public TicketService (Ticket ticket1) throws IOException {
        this.ticket= ticket1;
        File tickets= new File(localDBPath);
        bookedticketsList = objectMapper.readValue(tickets, new TypeReference<List<Ticket>>(){
        });
    }

    private Optional<Ticket> findTicketbyId(String ticketId){
        return bookedticketsList.stream().filter(t->t.getTicketId().equals(ticketId)).findFirst();
    }

    public List<Ticket> getTicketbyUser(String userId){
        return bookedticketsList.stream().filter(t-> t.getUserId().equals(userId)).collect(Collectors.toList());
    }

    private Ticket generateTicket(User user, Train train, Seat seat, String source, String destination, Date date){
        String ticketId= UUID.randomUUID().toString();
        Ticket ticket = new Ticket();

        ticket.setTicketId(ticketId);
        ticket.setUserId(user.getUserId());
        ticket.setSource(source);
        ticket.setDestination(destination);
        ticket.setDateofTravel(date);
        ticket.setTrain(train);
        ticket.setSeat(seat);
        ticket.setStatus(Ticket.TicketStatus.Booked);
        bookedticketsList.add(ticket);
        return ticket;
    }

    public Ticket bookTicket(User user,  Train train, String source, String destination, Date date){
        Seat seat = trainService.reserveSeats(train);

        if(seat == null){
            System.out.println("No seats available");
            return null;
        }
        Ticket ticket = generateTicket(
                user,
                train,
                seat,
                source,
                destination,
                date
        );

        try{
            saveTicketListFile();
        }
        catch(IOException ex){
            System.out.println("Unable to save ticket");
        }
        return ticket;
    }

    public boolean cancelTicket(String ticketId){
        Optional<Ticket>foundTicket = findTicketbyId(ticketId);
        if(foundTicket.isEmpty()){
            System.out.println("Ticket not Found");
            return false;
        }

            Ticket ticket = foundTicket.get();


        if(ticket.getStatus()== Ticket.TicketStatus.Cancelled){
            System.out.println("Ticket is already cancelled");
            return false;
        }

        Train train= ticket.getTrain();
        Seat seat = ticket.getSeat();

        trainService.releaseSeat(train, seat.getRow(), seat.getColumn());

        try{
            saveTicketListFile();
        } catch(IOException ex){
            System.out.println("There was an error in save your cancellation");
            return false;
        }
        System.out.println("Ticket Successfully Cancelled");
        return true;
    }
}

