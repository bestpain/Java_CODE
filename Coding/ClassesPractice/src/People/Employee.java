package People;

public class Employee extends Worker{
    private static int employeeNumber =1;
    private long employeeId;
    private String hireDate;

    public Employee(String name, String birthDate, String hireDate){
        super(name,birthDate);
        this.employeeId = Employee.employeeNumber++;
        this.hireDate = hireDate;
    }

    public Employee(){

    }

    @Override
    public String toString() {
        return "Employee{" +
                "employeeId=" + employeeId +
                ", hireDate='" + hireDate + '\'' +
                "} " + super.toString();
    }
}
