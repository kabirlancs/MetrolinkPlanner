public class Connection {
    private String from;
    private String to;
    private double time;
    private String line;

    public Connection(String from, String to, double time, String line) {
        this.from = from;
        this.to = to;
        this.time = time;
        this.line = line;
    }

    public String getFrom() {
        return from;
    }

    public String getTo() {
        return to;
    }

    public double getTime() {
        return time;
    }

    public String getLine() {
        return line;
    }
}