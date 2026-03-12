import java.util.ArrayList;
import java.util.List;

public class RentalSystem {
    public List<Bike> bikes;
    public  List<Customer> customers;
    public  List<Rent> rents;

    public RentalSystem(){
        bikes = new ArrayList<>();
        customers = new ArrayList<>();
        rents = new ArrayList<>();
    }
    public  void  addBikes(Bike bike){
        bikes.add(bike);
    }
    public  void addCustomer(Customer customer){
        customers.add(customer);
    }
    public void  addRent(Bike bike, Customer customer, double hours ){
        if(bike.isAvailable()){
            bike.rentBike();
            rents.add(new Rent(bike, customer, hours));
        }
        else {
            System.out.println("Bike is not available");
        }
    }
    public void returnBike(Bike bike) {
        bike.returnBike();
        Rent rentRemove = null;
        for (Rent rent : rents) {

            if (rent.getBike() == bike) {
                rentRemove = rent;
                break;
            }
        }
        if (rentRemove != null) {
            rents.remove(rentRemove);

        } else {
            System.out.println("Car was not rented.");
        }
    }
}
