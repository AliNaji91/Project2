package Project2;

public class Main {
    public static void main(String[] args){

        Route route1 = new Route("ABHA","RIADH",500);
        Route route2 = new Route("RIADH","DAMMAM",250);
        Route route3 = new Route("JEDDAH","RIADH",400);

        Car car1 = new Car("AAA123",route1,4);
        Car car2 = new Car("BBB333",route2,0);
        Car car3 = new Car("HLD3311",route3,2);

        Passenger[] passengers = new Passenger[3];
        passengers[0] = new Subscribers("Ali","1122");
        passengers[1] = new NonSubscribers("Mohamed","1212",true);
        passengers[2] = new NonSubscribers("Fawaz","1113",false);
        Car[] cars = {car1,car2,car3};

        for (int i = 0;i<passengers.length;i++){
            try {
                passengers[i].reserve(cars[i]);
                if (cars[i].getMaxCapacity() > 0) {
                    passengers[i].disInf();
                }
            } catch (IllegalStateException e) {
                System.out.println("Error "+e.getMessage());
            }
            System.out.println("----------");
        }
    }
}
