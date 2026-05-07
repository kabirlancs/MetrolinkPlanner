import java.util.*;

public class JourneyPlanner {

    private Network network;

    public JourneyPlanner(Network network) {
        this.network = network;
    }

    public ArrayList<RouteStep> fastestRoute(String start, String end) {

        PriorityQueue<RouteStep> routesToCheck = new PriorityQueue<>(
            Comparator.comparingDouble(step -> step.totalTime)
        );

        HashMap<String, Double> bestTime = new HashMap<>();

        RouteStep startStep = new RouteStep(
            start,
            null,
            0,
            0,
            null
        );

        routesToCheck.add(startStep);
        bestTime.put(start, 0.0);

        while (!routesToCheck.isEmpty()) {

            RouteStep current = routesToCheck.poll();

            if (current.station.equals(end)) {
                return buildRoute(current);
            }

            for (Connection connection : network.getConnections(current.station)) {

                double extraTime = connection.getTime();
                int newChanges = current.changes;

                if (current.line != null &&
                    !current.line.equals(connection.getLine())) {

                    extraTime += 2;
                    newChanges++;
                }

                double updatedTime = current.totalTime + extraTime;

                if (!bestTime.containsKey(connection.getTo()) ||
                    updatedTime < bestTime.get(connection.getTo())) {

                    bestTime.put(connection.getTo(), updatedTime);

                    RouteStep next = new RouteStep(
                        connection.getTo(),
                        connection.getLine(),
                        updatedTime,
                        newChanges,
                        current
                    );

                    routesToCheck.add(next);
                }
            }
        }

        return new ArrayList<>();
    }

    public ArrayList<RouteStep> leastChanges(String start, String end) {

        PriorityQueue<RouteStep> routesToCheck = new PriorityQueue<>(
            (a, b) -> {

                if (a.changes != b.changes) {
                    return Integer.compare(a.changes, b.changes);
                }

                return Double.compare(a.totalTime, b.totalTime);
            }
        );

        HashMap<String, Integer> bestChanges = new HashMap<>();
        HashMap<String, Double> bestTime = new HashMap<>();

        RouteStep startStep = new RouteStep(
            start,
            null,
            0,
            0,
            null
        );

        routesToCheck.add(startStep);

        bestChanges.put(start, 0);
        bestTime.put(start, 0.0);

        while (!routesToCheck.isEmpty()) {

            RouteStep current = routesToCheck.poll();

            if (current.station.equals(end)) {
                return buildRoute(current);
            }

            for (Connection connection : network.getConnections(current.station)) {

                int newChanges = current.changes;
                double extraTime = connection.getTime();

                if (current.line != null &&
                    !current.line.equals(connection.getLine())) {

                    newChanges++;
                    extraTime += 2;
                }

                double updatedTime = current.totalTime + extraTime;

                boolean betterRoute =
                    !bestChanges.containsKey(connection.getTo()) ||

                    newChanges < bestChanges.get(connection.getTo()) ||

                    (newChanges == bestChanges.get(connection.getTo()) &&
                     updatedTime < bestTime.getOrDefault(
                         connection.getTo(),
                         Double.MAX_VALUE
                     ));

                if (betterRoute) {

                    bestChanges.put(connection.getTo(), newChanges);
                    bestTime.put(connection.getTo(), updatedTime);

                    RouteStep next = new RouteStep(
                        connection.getTo(),
                        connection.getLine(),
                        updatedTime,
                        newChanges,
                        current
                    );

                    routesToCheck.add(next);
                }
            }
        }

        return new ArrayList<>();
    }

    private ArrayList<RouteStep> buildRoute(RouteStep endStep) {

        ArrayList<RouteStep> route = new ArrayList<>();

        RouteStep current = endStep;

        while (current != null) {
            route.add(0, current);
            current = current.previous;
        }

        return route;
    }

    public String showRoute(
        ArrayList<RouteStep> route,
        String title
    ) {

        if (route.isEmpty()) {
            return "No route is available.";
        }

        StringBuilder output = new StringBuilder();

        output.append("=== ")
              .append(title)
              .append(" ===\n\n");

        String previousLine = null;

        for (int i = 0; i < route.size(); i++) {

            RouteStep step = route.get(i);

            if (step.line == null && i + 1 < route.size()) {
                step.line = route.get(i + 1).line;
            }

            if (previousLine != null &&
                !previousLine.equals(step.line)) {

                output.append(">> Change to ")
                      .append(step.line)
                      .append(" line <<\n");
            }

            output.append(step.station)
                  .append(" on ")
                  .append(step.line)
                  .append(" line\n");

            previousLine = step.line;
        }

        RouteStep last = route.get(route.size() - 1);

        output.append("\nTotal Travel Time: ")
              .append(last.totalTime)
              .append(" mins");

        output.append("\nTotal Line Changes: ")
              .append(last.changes);

        return output.toString();
    }
}