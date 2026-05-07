import java.io.BufferedReader;
import java.io.FileReader;

public class CSVReader {

    public static Network readFile(String filename) {

        Network network = new Network();

        try {
            BufferedReader reader = new BufferedReader(
                new FileReader(filename)
            );

            String line;
            String currentLineColour = "";

            reader.readLine();

            while ((line = reader.readLine()) != null) {

                line = line.trim();

                if (line.length() == 0) {
                    continue;
                }

                String[] parts = line.split(",");

                if (parts.length == 1) {
                    currentLineColour = parts[0].trim();
                }

                else if (parts.length == 3) {

                    String from = parts[0].trim();
                    String to = parts[1].trim();

                    double time = Double.parseDouble(
                        parts[2].trim()
                    );

                    network.addConnection(
                        from,
                        to,
                        time,
                        currentLineColour
                    );
                }
            }

            reader.close();

        } catch (Exception e) {
            System.out.println("Error reading file: " + e.getMessage());
        }

        return network;
    }
}