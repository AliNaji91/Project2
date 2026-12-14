package Project2;

public class Subscribers extends Passenger{


    public Subscribers(String name, String id) {
        super(name, id);
    }

    @Override
    public void reserve(Car car) {
        if (car.getMaxCapacity() == 0) {
            throw new IllegalStateException("Car " + car.getCode() + " has no capacity");
        }
        rcar = car;
        double price = car.getRoute().getTripPrice();
        tripCost = price * 0.50;
    }

    @Override
    public void disInf() {
        System.out.println("Name: " + name
                + "\nID: " + id
                + "\nCode car: " + rcar.getCode()
                + "\nRoute price: " + rcar.getRoute().getTripPrice()
                + "\nTrip cost: " + tripCost);
    }
}
