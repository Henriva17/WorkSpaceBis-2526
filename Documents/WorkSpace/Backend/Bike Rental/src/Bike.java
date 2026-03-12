public class Bike {
    private String bikeId;
    private String bikeModel;
    private String bikeType;
    private double basePricePerHours;
    private boolean isAvailable;

    public Bike(String bikeId, String bikeModel, String bikeType, double basePricePerHours){

        this.bikeId = bikeId;
        this.bikeModel = bikeModel;
        this.bikeType = bikeType;
        this.basePricePerHours = basePricePerHours;
        this.isAvailable = true;
    }
    public String getBikeId(){
        return bikeId;
    }
    public String getBikeModel(){
        return bikeModel;
    }
    public String getBikeType(){
        return bikeType;
    }
    public double CalculatePrice(int numberOfHours){
        return  basePricePerHours * numberOfHours;
    }
    public boolean isAvailable(){
        return isAvailable;
    }
    public void rentBike(){
        isAvailable = false;
    }
    public void returnBike(){
        isAvailable = true;
    }
}
