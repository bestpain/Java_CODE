package People;

public class SalariedEmployee extends Employee{
    private double annualSalary;
    private boolean isRetired;

    public SalariedEmployee(String name, String birthDate, double annualSalary, String hireDate){
        super(name,birthDate, hireDate);
        this.annualSalary = annualSalary;
    }

    public void retire(){
        super.terminate("2023-12-22");
        this.isRetired = true;
    }

    @Override
    public double collectPay() {
        double paySalary  = this.annualSalary/12;
        double pensionPay = this.isRetired ? this.annualSalary * 0.9 : paySalary;
        return (int) pensionPay;
    }

    @Override
    public String toString() {
        return "SalariedEmployee{" +
                "annualSalary=" + annualSalary +
                ", isRetired=" + isRetired +
                "} " + super.toString();
    }
}
