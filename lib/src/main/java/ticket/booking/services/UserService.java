package ticket.booking .services;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import ticket.booking.entities.User;
import ticket.booking.entities.Ticket;
import ticket.booking.util.UserServiceUtil;
import java.io.*;
import java.util.*;

public class UserService {
    private User user;
    private List<User> userList;

    private ObjectMapper objectMapper = new ObjectMapper();

    private static final String localDBPath = "C:\\src\\java_projects\\IRCTC\\lib\\src\\main\\java\\ticket\\booking\\localDB\\users.json";

    public UserService(User user1) throws IOException {
        this.user = user1;
        File users = new File(localDBPath);
        userList = objectMapper.readValue(users, new TypeReference<List<User>>() {
        });
    }

    public User loginUser() {

        Optional<User> foundUser = userList.stream()
                .filter(user1 ->
                        user1.getUsername().equals(user.getUsername())
                                && UserServiceUtil.checkPassword(
                                user.getPassword(),
                                user1.getHashpassword()))
                .findFirst();

        return foundUser.orElse(null);
    }

    public Boolean signUpUser(User user1){
        Optional<User> foundUser = userList.stream().filter(u-> u.getUsername().equals(user1.getUsername())).findFirst();
        if(foundUser.isPresent()){
            return false;
        }
        try{
            userList.add(user1);
            saveUserlisttoFile();
            return true;
        } catch (IOException ex){
            return false;
        }
    }

    public Optional<User> findUserbyId(String userId){
        return userList.stream().filter(u->u.getUserId().equals(userId)).findFirst();
    }

    public Optional<User> findUserbyUsername(String userName){
        return userList.stream().filter(u->u.getUsername().equals(userName)).findFirst();
    }

    public void saveUserlisttoFile() throws IOException {
        File userFile = new File(localDBPath);
        objectMapper.writeValue(userFile, userList);
    }

    public boolean changePassword(String newPassword){
        Optional<User> foundUser = findUserbyId(user.getUserId());
        if(foundUser.isEmpty()){
            return false;
        }
        User currentuser = foundUser.get();

        currentuser.setPassword(newPassword);
        currentuser.setHashpassword(UserServiceUtil.hashedPassword(newPassword));

        try{
            saveUserlisttoFile();
            return true;
        }catch(IOException ex){
            return false;
        }
    }

    public boolean removeAccount(String userID) {
        boolean removedUser = userList.removeIf(u -> u.getUserId().equals(user.getUserId()));
        if (removedUser) {
            try {
                saveUserlisttoFile();
                return true;
            } catch (IOException ex) {
                return false;
            }
        }
        return false;
    }

    public void showProfile(){
        System.out.println("Username: " + user.getUsername());
        System.out.println("UserID: " +user.getUserId());
    }

    public void fetchBooking(){
        List<Ticket> tickets = user.getTicketBooked();
        if(tickets.isEmpty()){
            System.out.println("No booked tickets found");
            return;
        }
        tickets.forEach(Ticket::printTicket);
    }
}