import java.util.ArrayList;
import java.util.HashMap;
import java.util.Set;

public class Network {

    private HashMap<String, ArrayList<Connection>> network;

    public Network() {
        network = new HashMap<>();
    }

    public void addConnection(String from, String to, double time, String line) {

        network.putIfAbsent(from, new ArrayList<Connection>());
        network.putIfAbsent(to, new ArrayList<Connection>());

        network.get(from).add(new Connection(from, to, time, line));
        network.get(to).add(new Connection(to, from, time, line));
    }

    public ArrayList<Connection> getConnections(String station) {
        return network.getOrDefault(station, new ArrayList<Connection>());
    }

    public boolean isValidStation(String station) {
        return network.containsKey(station);
    }

    public Set<String> getAllStations() {
        return network.keySet();
    }

    public void printNetwork() {
        for (String station : network.keySet()) {
            System.out.println("Station: " + station);

            ArrayList<Connection> connections = network.get(station);

            for (Connection connection : connections) {
                System.out.println(
                    "  -> " + connection.getTo() +
                    " | Time: " + connection.getTime() +
                    " mins | Line: " + connection.getLine()
                );
            }

            System.out.println();
        }
    }
}