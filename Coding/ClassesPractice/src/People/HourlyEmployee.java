package People;

public class HourlyEmployee extends Employee{
    private double hourlyPayRate;

    public HourlyEmployee(String name, String birthDate, double hourlyPayRate, String hireDate){
        super(name,birthDate, hireDate);
        this.hourlyPayRate = hourlyPayRate;
    }

    public double collectPay(){
        return this.hourlyPayRate * 8;
    }
    public double getDoublePay(){
        return 2 * collectPay();
    }
}
