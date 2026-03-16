import  java.util.Scanner;



public class Menu {
    private RentalSystem rentalSystem;

    Scanner scanner = new Scanner(System.in);



    public Menu(RentalSystem rentalSystem) {
        this.rentalSystem = rentalSystem;
    }

    public  void startMenu() {


        while (true) {
            System.out.println("==== Welcome Bij Bikes Rental City ====");
            System.out.println("1. Rent a Bike");
            System.out.println("2. Return a Bike");
            System.out.println("3. Exit");

            System.out.print("Enter the number allocated to service (ex:1 for rent): ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.println("\n== Rent a Bike ==\n");

                    System.out.print("Enter your name: ");
                    String clientName = scanner.nextLine();

                    String email;
                    while (true) {
                        System.out.print("Enter your email: ");
                         email = scanner.nextLine();

                        if (Validator.isValidEmail(email)) {
                            System.out.println("Valid email");
                            break;
                        } else {
                            System.out.println("Invalid email, Try again");
                        }
                    }

                    String phoneNumber;
                    while (true){
                        System.out.print("Enter your phone number: ");
                         phoneNumber = scanner.nextLine();

                        if (Validator.isValidPhone(phoneNumber)) {
                            System.out.println("Valid phoneNumber");
                            break;
                        } else {
                            System.out.println("Invalid phoneNumber, Try again");
                        }
                    }

                    System.out.println("\nAvailable Bikes:");
                    for (Bike bike : rentalSystem.bikes) {
                        if (bike.isAvailable()) {
                            System.out.println(bike.getBikeId() + " - " + bike.getBikeModel() + " (" + bike.getBikeType() + ")");
                        }
                    }

                    System.out.print("\nEnter the bike ID you want to rent: ");
                    String bikeId = scanner.nextLine();

                    System.out.print("Enter number of hours: ");
                    double hours = scanner.nextDouble();
                    scanner.nextLine();

                    Customer newCustomer = new Customer(
                            "CUS" + (rentalSystem.customers.size() + 1),
                            clientName,
                            email,
                            phoneNumber
                    );
                    rentalSystem.addCustomer(newCustomer);

                    Bike selectedBike = null;

                    for (Bike bike : rentalSystem.bikes) {
                        if (bike.getBikeId().equals(bikeId) && bike.isAvailable()) {
                            selectedBike = bike;
                            break;
                        }
                    }

                    if (selectedBike != null) {

                        double totalPrice = selectedBike.CalculatePrice((int) hours);

                        System.out.println("\n== Rental Information ==\n");
                        System.out.println("Customer ID: " + newCustomer.getClientId());
                        System.out.println("Customer Name: " + newCustomer.getClientName());
                        System.out.println("Bike: " + selectedBike.getBikeModel());
                        System.out.println("Bike Type: " + selectedBike.getBikeType());
                        System.out.println("Hours: " + hours);
                        System.out.printf("Total Price: $%.2f%n", totalPrice);

                        System.out.print("\nConfirm rental (Y/N): ");
                        String confirm = scanner.nextLine();

                        if (confirm.equalsIgnoreCase("Y")) {
                            rentalSystem.addRent(selectedBike, newCustomer, (int)hours);
                            System.out.println("\nBike rented successfully.");
                        } else {
                            System.out.println("\nRental canceled.");
                        }

                    } else {
                        System.out.println("\nInvalid bike selection or bike not available.");
                    }
                    break;

                case 2:
                    System.out.println("\n== Return a Bike ==\n");

                    System.out.print("Enter the bike ID you want to return: ");
                    String returnBikeId = scanner.nextLine();

                    Bike bikeToReturn = null;

                    for (Bike bike : rentalSystem.bikes) {
                        if (bike.getBikeId().equals(returnBikeId) && !bike.isAvailable()) {
                            bikeToReturn = bike;
                            break;
                        }
                    }

                    if (bikeToReturn != null) {
                        Customer customer = null;

                        for (Rent rent : rentalSystem.rents) {
                            if (rent.getBike() == bikeToReturn) {
                                customer = rent.getCustomer();
                                break;
                            }
                        }

                        if (customer != null) {
                            rentalSystem.returnBike(bikeToReturn);
                            System.out.println("\nBike returned successfully by " + customer.getClientName());
                        } else {
                            System.out.println("\nBike was not rented or rental information is missing.");
                        }

                    } else {
                        System.out.println("\nInvalid bike ID or bike is not currently rented.");
                    }
                    break;

                case 3:
                    System.out.println("\nThank you for using Bikes Rental City and Goodbye!");
                    scanner.close();
                    return;

                default:
                    System.out.println("\nInvalid choice. Please enter a valid option.");
                    break;
            }
        }
    }
}