package h1;

import java.util.ArrayList;

public class PrioListe {

    // Objektattribut
    public ArrayList<Patient> myList;

    // Konstruktor
    public PrioListe() {
        myList = new ArrayList<>();
    }

    // fügt Patient so ein, dass Liste nach prio aufsteigend bleibt
    // (kleinere prio = weiter vorne)
    public void addPatient(Patient p) {

        if (myList.isEmpty()) {
            myList.add(p);
            return;
        }

        for (int i = 0; i < myList.size(); i++) {
            if (p.prio < myList.get(i).prio) {
                myList.add(i, p);
                return;
            }
        }

        // falls p die höchste prio hat → ans Ende
        myList.add(p);
    }

    // gibt den vordersten Patienten zurück und entfernt ihn
    public Patient getNextPatient() {
        if (myList.isEmpty()) {
            return null;
        }
        return myList.remove(0);
    }

    // gibt Position zurück oder -1, falls nicht enthalten
    public int getPosition(Patient p) {
        return myList.indexOf(p);
    }

    @Override
    public String toString() {
        return myList.toString();
    }
}