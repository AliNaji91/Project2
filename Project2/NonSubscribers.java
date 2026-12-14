package Project2;

public class NonSubscribers extends Passenger{

    private boolean disCoupon;
    public NonSubscribers(String name, String id,boolean disCoupon) {
        super(name, id);
        this.disCoupon=disCoupon;
    }

    @Override
    public void reserve(Car car) {
        if (car.getMaxCapacity() == 0) {
            throw new IllegalStateException("Car " + car.getCode() + " has no capacity");
        }
        rcar = car;
        double price = car.getRoute().getTripPrice();
        if (disCoupon){
            tripCost = price -(price*0.10);
        }else {
            tripCost = price;
        }


    }

    @Override
    public void disInf() {
            System.out.println("Name: "+name
                    +"\nID: "+id
                    +"\nCode car: "+rcar.getCode()
                    +"\nRoute price: "+rcar.getRoute().getTripPrice()
                    +"\nTrip cost: "+tripCost);
    }
}
