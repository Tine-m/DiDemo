public class Person {
    private Vehicle myVehicle;

    public Person(Vehicle vehicle) {
        this.myVehicle = vehicle;
    }

    public void takeTrip() {
        myVehicle.drive();
    }

    public void setVehicle(Vehicle vehicle) {
        myVehicle = vehicle;
    }
}
