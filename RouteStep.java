public class RouteStep {

    String station;
    String line;
    double totalTime;
    int changes;
    RouteStep previous;

    public RouteStep(String station,
                     String line,
                     double totalTime,
                     int changes,
                     RouteStep previous) {

        this.station = station;
        this.line = line;
        this.totalTime = totalTime;
        this.changes = changes;
        this.previous = previous;
    }

    public String getStation() {
        return station;
    }

    public String getLine() {
        return line;
    }

    public double getTotalTime() {
        return totalTime;
    }

    public int getChanges() {
        return changes;
    }

    public RouteStep getPrevious() {
        return previous;
    }

    public void setPrevious(RouteStep previous) {
        this.previous = previous;
    }
}