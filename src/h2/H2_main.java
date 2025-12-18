package h2;

public class H2_main {

    public static void main(String[] args) {

        Bus busA = new Bus();
        Bus busB = new Bus();

        Passenger anna  = new Passenger("Anna", 2, true);
        Passenger ben   = new Passenger("Ben", 1, false);
        Passenger clara = new Passenger("Clara", 2, true);

        busA.enterBus(anna);
        busA.enterBus(ben);
        busA.enterBus(clara);

        System.out.println("Bus A: " + busA.getPassengers());
        System.out.println("Bus B: " + busB.getPassengers());

        busA.transferPassengers(busB, new String[]{"Anna", "Clara"});

        System.out.println("Nach Transfer:");
        System.out.println("Bus A: " + busA.getPassengers());
        System.out.println("Bus B: " + busB.getPassengers());
    }
}