package People;

import java.time.LocalDate;
import java.time.Period;

public class Worker {
    private String name;
    private String birthDate;
    private String endDate;

    Worker(String name, String birthDate){
        this.name = name;
        this.birthDate = birthDate;
    }

    Worker(){
        System.out.println("Parent Constructor which will be called everytime when child created");
    }
    public int getAge() {
        Period age = null;
        try {
            LocalDate dob = LocalDate.parse(birthDate); //Enter your date of birth (yyyy-mm-dd)
            LocalDate today = LocalDate.now();

            if (dob.isAfter(today)) {
                System.out.println("DOB cannot be in the future.");
            } else {
                age = Period.between(dob, today);
            }

        } catch (Exception e) {
            System.out.println("Invalid date format! Please enter in yyyy-mm-dd format.");
        }
        return age.getYears();
    }

    public double collectPay() {
        return 100;
    }

    public void terminate(String endDate) {
        this.endDate = endDate;
    };

    @Override
    public String toString() {
        return "Worker{" +
                "name='" + name + '\'' +
                ", birthDate='" + birthDate + '\'' +
                ", endDate='" + endDate + '\'' +
                '}';
    }
}
