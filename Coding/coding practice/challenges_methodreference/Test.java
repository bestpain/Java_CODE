package challenges_methodreference;

import java.util.function.Function;

public class Test {

    public static void main(String[] args) {
        doNothing((Employee e) -> e.getName());
    }

    static void doNothing(Function<Employee, String> f) {
        Employee e = new Employee();
        System.out.println(f.apply(e)); // prints null
    }

    static class Employee {
        private String name;

        public String getName() {
            return name;
        }
    }
}