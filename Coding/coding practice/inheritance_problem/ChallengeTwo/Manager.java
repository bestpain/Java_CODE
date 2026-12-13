package ChallengeTwo;

public class Manager extends Employee{

    private int teamSize;

    public Manager(String name, double salary, int teamSize){
        super(name,salary);
        this.teamSize = teamSize;
    }

    @Override
    double calculateBonus() {
        return 500* teamSize;
    }

    @Override
    public String toString() {
        return super.toString() + "Role: Manager, Team Size: " + teamSize;
    }
}
