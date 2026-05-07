import java.util.*;

public class Main {

    public static void main(String[] args) {

        Network network = CSVReader.readFile("data/Metrolink_times_linecolour.csv");

        JourneyPlanner planner = new JourneyPlanner(network);

        Scanner scanner = new Scanner(System.in);

        System.out.println(" Manchester Metrolink Journey Planner ");
        System.out.println("======================================");

        String start;
        String end;

        while (true) {

            System.out.print("\nStarting station name: ");
            start = scanner.nextLine().trim();

            if (network.isValidStation(start)) {
                break;
            }

            System.out.println("Invalid station.");
        }

        while (true) {

            System.out.print("Destination station name: ");
            end = scanner.nextLine().trim();

            if (network.isValidStation(end)) {
                break;
            }

            System.out.println("Invalid station.");
        }

        if (start.equals(end)) {

            System.out.println("\nBoth stations are the same.");
            System.out.println("No route required.");

            scanner.close();
            return;
        }

        System.out.println("\nChoose Route Option:");
        System.out.println("1. Fastest Route");
        System.out.println("2. Route With Least Changes");

        int choice;

        while (true) {

            System.out.print("Enter choice (1 or 2): ");

            if (scanner.hasNextInt()) {

                choice = scanner.nextInt();

                if (choice == 1 || choice == 2) {
                    break;
                }
            }
            else {
                scanner.next();
            }

            System.out.println("Invalid option.");
        }

        ArrayList<RouteStep> route;

        if (choice == 1) {

            route = planner.fastestRoute(start, end);

            System.out.println();
            System.out.println(
                planner.showRoute(route, "Fastest Route")
            );
        }

        else {

            route = planner.leastChanges(start, end);

            System.out.println();
            System.out.println(
                planner.showRoute(route, "Least Changes Route")
            );
        }

        scanner.close();
    }
}