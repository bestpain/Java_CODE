package ChallengeTwo;

public class Developer extends Employee {
    private String programmingLanguage;

    public Developer(String name, double salary, String language) {
        super(name, salary);
        programmingLanguage = language;
    }

    @Override
    double calculateBonus() {
        return 1.25 * getSalary();
    }

    @Override
    public String toString(){
        return super.toString() + "knows %s Programming language".formatted(programmingLanguage);
    }
}
