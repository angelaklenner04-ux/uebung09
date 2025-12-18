package h2;

public class Passenger {

    // Objektattribute
    public String name;
    public int planned;
    public int visited;
    public boolean ticket;

    // Konstruktor
    public Passenger(String name, int planned, boolean ticket) {
        this.name = name;
        this.planned = planned;
        this.ticket = ticket;
        this.visited = 0;
    }

    @Override
    public String toString() {
        return name + "(visited=" + visited + "/" + planned + ", ticket=" + ticket + ")";
    }
}