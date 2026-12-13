package challenges_datamanpulations.phase2;

public class User {
    private final int id;
    private final String name;
    private final int age;
    private final Address address;

    public User(int id, String name, int age, Address address){
        this.id = id;
        this.name = name;
        this.age = age;
        this.address = new Address(address);
    }

    public User(User other){
        this(other.getId(), other.getName(), other.getAge(), other.getAddress());
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public Address getAddress() {
        return new Address(address);
    }

    public int getId() {
        return id;
    }

    public  User withAddress(Address address){
        return new User(id, name, age, address);
    }

    public static User updateCity(User user, String newCity) {

        Address newAddress = user.getAddress()
                .withCity(newCity);

        return user.withAddress(newAddress);
    }

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", age=" + age +
                ", address=" + address +
                '}';
    }
}
