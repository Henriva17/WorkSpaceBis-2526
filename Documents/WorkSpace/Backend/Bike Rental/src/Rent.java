public class Rent {
    private Bike bike;
    private Customer customer;
    private int hours;

    public  Rent(Bike bike, Customer customer, int hours){
        this.bike = bike;
        this.customer =customer;
        this.hours = hours;
    }

    public Bike getBike(){
        return bike;
    }
    public  Customer getCustomer(){
        return customer;
    }
    public  double getHours(){
        return hours;
    }
}
