public class Customer {
    private String clientId;
    private String clientName;
    private String email;
    private String phoneNumber;

    public Customer(String clientId, String clientName, String email, String phoneNumber){
        this.clientId = clientId;
        this.clientName = clientName;
        this.email = email;
        this.phoneNumber = phoneNumber;
    }
    public  String getClientId(){
        return clientId;
    }
    public  String getClientName(){
        return clientName;
    }
    public String getEmail(){
        return  email;
    }
    public String getPhoneNumber(){
        return phoneNumber;
    }
}
