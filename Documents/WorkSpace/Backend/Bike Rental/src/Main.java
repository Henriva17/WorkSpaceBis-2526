//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    RentalSystem rentalSystem = new RentalSystem();

    // Add bikes
    rentalSystem.bikes.add(new Bike("B001", "Trek Marlin 5", "Mountain", 5.0));
    rentalSystem.bikes.add(new Bike("B002", "Giant Escape 3", "Hybrid", 4.5));
    rentalSystem.bikes.add(new Bike("B003", "Cannondale Trail 7", "Mountain", 5.5));
    rentalSystem.bikes.add(new Bike("B004", "Specialized Sirrus", "Road", 6.0));
    rentalSystem.bikes.add(new Bike("B005", "Cube Touring Pro", "Touring", 4.8));
    rentalSystem.bikes.add(new Bike("B006", "Scott Aspect 940", "Mountain", 5.2));
    rentalSystem.bikes.add(new Bike("B007", "Gazelle Ultimate", "Electric", 8.0));
    rentalSystem.bikes.add(new Bike("B008", "Bianchi Via Nirone", "Road", 6.5));
    rentalSystem.bikes.add(new Bike("B009", "Merida Big Nine", "Mountain", 5.3));
    rentalSystem.bikes.add(new Bike("B010", "Batavus Finez", "City", 4.0));

    Menu menu = new Menu(rentalSystem);  // dat was belangrijk om een constructor menu een arguments rentalSystzm  te kunen inzetten
    menu.startMenu();
}
