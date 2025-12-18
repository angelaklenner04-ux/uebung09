package h1;

public class Patient {

    // Objektattribute (public)
    public String name;
    public int prio;

    // Konstruktor
    public Patient(String name, int prio) {
        this.name = name;
        this.prio = prio;
    }

    @Override
    public String toString() {
        return name + "(" + prio + ")";
    }
}