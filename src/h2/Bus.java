package h2;

import java.util.ArrayList;

public class Bus {

    // Passagierliste
    public ArrayList<Passenger> passengers;

    // öffentlicher Konstruktor ohne Parameter
    public Bus() {
        passengers = new ArrayList<>();
    }

    // fügt Passagier am Ende hinzu
    public void enterBus(Passenger p) {
        passengers.add(p);
    }

    // private Methode: prüft, wer aussteigen muss
    private void exitBus() {
        for (int i = passengers.size() - 1; i >= 0; i--) {
            Passenger p = passengers.get(i);
            if (p.visited == p.planned) {
                passengers.remove(i);
            }
        }
    }

    // nächste Haltestelle mit neuen Passagieren
    public void nextStop(Passenger[] boarding) {

        // alle im Bus befindlichen Passagiere weiterfahren lassen
        for (Passenger p : passengers) {
            p.visited++;
        }

        // aussteigen lassen
        exitBus();

        // neue Passagiere einsteigen lassen
        for (Passenger p : boarding) {
            passengers.add(p);
        }
    }

    // nächste Haltestelle ohne neue Passagiere
    public void nextStop() {

        for (Passenger p : passengers) {
            p.visited++;
        }

        exitBus();
    }

    // entfernt alle Passagiere ohne Ticket
    public ArrayList<Passenger> findPassengersWithoutTickets() {

        ArrayList<Passenger> removed = new ArrayList<>();

        for (int i = passengers.size() - 1; i >= 0; i--) {
            Passenger p = passengers.get(i);
            if (!p.ticket) {
                removed.add(0, p);
                passengers.remove(i);
            }
        }

        return removed;
    }

    // transferiert Passagiere in einen anderen Bus
    public void transferPassengers(Bus otherBus, String[] passengerNames) {

        for (String name : passengerNames) {
            for (int i = 0; i < passengers.size(); i++) {
                Passenger p = passengers.get(i);
                if (p.name.equals(name)) {
                    passengers.remove(i);
                    otherBus.passengers.add(p);
                    break;
                }
            }
        }
    }

    // nur für Ausgabe / Debug
    public ArrayList<Passenger> getPassengers() {
        return passengers;
    }
}