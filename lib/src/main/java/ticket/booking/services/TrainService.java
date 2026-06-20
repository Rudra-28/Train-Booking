package ticket.booking.services;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import ticket.booking.entities.Seat;
import ticket.booking.entities.Train;
import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class TrainService {
    private List<Train> trainList;

    private ObjectMapper objectMapper = new ObjectMapper();

    private static final String localDBPath = "C:\\src\\java_projects\\IRCTC\\lib\\src\\main\\java\\ticket\\booking\\localDB\\trains.json";

    private void saveTrainListtoFile() throws IOException {
        File trainFile = new File(localDBPath);
        objectMapper.writeValue(trainFile, trainList);
    }

    public TrainService() throws IOException {
        File trains = new File(localDBPath);
        trainList = objectMapper.readValue(trains, new TypeReference<List<Train>>() {
        });
    }

    public Train getTrainbyId(String trainId){
        return trainList.stream().filter(t->t.getTrainId().equals(trainId)).findFirst().orElse(null);
    }

    private Train getTrainbyname(String trainName){
        return trainList.stream().filter(t->t.getTrainName().equals(trainName)).findFirst().orElse(null);
    }

    private Optional<Train> getTrainbyNumber(String trainNo){
        return trainList.stream().filter(t->t.getTrainNo().equals(trainNo)).findFirst();
    }

    public List<Train> searhTrains(String source, String destination) {
        return trainList.stream().filter(train -> validTrain(train, source, destination)).collect(Collectors.toList());
    }

    private boolean validTrain(Train train, String source, String destination) {
        List<String> getStationOrder = train.getStationHault();
        int sourceindex = getStationOrder.indexOf(source.toLowerCase());
        int destinationindex = getStationOrder.indexOf(destination.toLowerCase());

        return sourceindex != -1 && destinationindex != -1 && sourceindex < destinationindex;
    }

   public void showAlltrain(){
        trainList.forEach(train->{
            System.out.println(
                    train.getTrainId() + " " +
                    train.getTrainNo() + " " +
                    train.getTrainName());
        });
   }

   private int checkSeatavailability(Train train){
        List<List<Integer>> seats = train.getSeats();
        int count =0;
        for (int i=0; i<seats.size(); i++){
            for(int j=0; j<seats.get(i).size(); j++){
                if(seats.get(i).get(j)==1){
                    count++;
                }
            }
        }
        return count;
   }

   public Seat reserveSeats(Train train){
        List<List<Integer>> seats = train.getSeats();
        for(int i=0; i<seats.size(); i++){
            for(int j=0; j<seats.get(i).size(); j++){
                if(seats.get(i).get(j)== 1){
                    seats.get(i).set(j,0);
                    return new Seat(i,j);
                }
            }
        }
        return null;
   }

    void releaseSeat(Train train, int row, int col){
        List<List<Integer>> seats=train.getSeats();

        if(row>=0 && row<seats.size() && col>=0 && col<seats.get(row).size()){
            if((seats.get(row).get(col))==0){
                seats.get(row).set(col,1);
                System.out.println("Your seat has been cancelled");
            } else{
                System.out.println("Seat is already available");
            }
        }
        else{
            System.out.println("Invalid seat Number");
        }
    }
}
