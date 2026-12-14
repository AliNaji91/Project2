package Project2;

abstract class Passenger {
    protected String name;
    protected String id;
    protected Car rcar;
    protected double tripCost;

    public Passenger(String name,String id){
        this.name=name;
        this.id=id;
    }

    public abstract void reserve(Car car);
    public abstract void disInf();

}
