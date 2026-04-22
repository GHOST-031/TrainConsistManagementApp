import java.util.ArrayList;
import java.util.List;

public class TrainConsistManagementApp {
    public static void main(String[] args) {
        System.out.println("=== Train Consist Management App ===");

        List<String> consist = new ArrayList<>();

        System.out.println("Initial bogie count: " + consist.size());

        ArrayList<String> passengerBogies = new ArrayList<>();

        passengerBogies.add("Sleeper");
        passengerBogies.add("AC Chair");
        passengerBogies.add("First Class");
        System.out.println("Passenger bogies after addition: " + passengerBogies);

        passengerBogies.remove("AC Chair");
        System.out.println("Passenger bogies after removal: " + passengerBogies);

        boolean sleeperExists = passengerBogies.contains("Sleeper");
        System.out.println("Does Sleeper exist? " + sleeperExists);

        System.out.println("Final passenger bogie list: " + passengerBogies);
    }
}