package h1;

public class H1_main {

    public static void main(String[] args) {

        PrioListe liste = new PrioListe();

        Patient a = new Patient("A", 1);
        Patient b = new Patient("B", 10);
        Patient c = new Patient("C", 5);
        Patient d = new Patient("D", 7);

        liste.addPatient(a);
        liste.addPatient(b);
        liste.addPatient(c);

        System.out.println(liste); // [A(1), C(5), B(10)]

        liste.addPatient(d);
        System.out.println(liste); // [A(1), C(5), D(7), B(10)]

        System.out.println("Next: " + liste.getNextPatient()); // A(1)
        System.out.println(liste); // [C(5), D(7), B(10)]

        System.out.println("Position von D: " + liste.getPosition(d)); // 1
    }
}