package assigment1;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Vehicle {
    @Value("maruti")
    private String brand;
    @Autowired
    private VehicleService vehicleService;

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public VehicleService getVehicleService() {
        return vehicleService;
    }
}
