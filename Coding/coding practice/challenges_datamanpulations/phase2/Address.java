package challenges_datamanpulations.phase2;

public final class Address {
    private final String city;
    private final String state;
    private final int pincode;

    public Address(String city, String state, int pincode){
        this.city = city;
        this.state = state;
        this.pincode = pincode;
    }

    public Address(Address address){
        this(address.getCity(), address.getState(), address.getPincode());
    }

    public String getCity() {
        return city;
    }

    public String getState() {
        return state;
    }

    public int getPincode() {
        return pincode;
    }

//    public static Address getNewAddress(Address address){
//        return new Address(address.getCity(), address.getState(), address.getPincode());
//    }

    public Address withCity(String city){
        return new Address(city, state, pincode);
    }

    @Override
    public String toString() {
        return "Address{" +
                "city='" + city + '\'' +
                ", state='" + state + '\'' +
                ", pincode=" + pincode +
                '}';
    }
}
