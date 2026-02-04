public class Main {

    public static void main(String[] args) {
        Vehicle vehicle = new Car();

        Person p = new Person(vehicle);
        p.takeTrip();
        p.setVehicle(new Bike());
        p.takeTrip();

    }
}
