package Lambda;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Test {
    record Person(String firstName, String lastName) {
        @Override
        public String toString() {
            return "firstName='" + firstName + '\'' +
                    ", lastName='" + lastName + '\'' +
                    '}';
        }
    }

    public static void main(String args[]) {
        List<Person> persons = new ArrayList<>(List.of(new Person("Virat", "Kohli"), new Person("Rahul", "Dravid"), new Person("Rohit", "Sharma"), new Person("Shubham", "Gill"), new Person("Rahul", "KL"), new Person("Risabh", "Pant")));

        //Anonymous class
        Comparator<Person> personComparator = new Comparator<Person>() {
            @Override
            public int compare(Person o1, Person o2) {
                System.out.println("using the method defined on the class extending Comparator");
                return o1.firstName.compareTo(o2.firstName);
            }
        };

        interface EnhancedComparator<T> extends Comparator<T> {
            int secondLevel(T o1, T o2);
        }
        // anonymous class with interface
        //here we are just creating a class, no need to create a instance of this class to use lambda
        Comparator<Person> enhancedComparator = new EnhancedComparator<Person>() {
            @Override
            public int secondLevel(Person o1, Person o2) {
                return o1.lastName.compareTo(o2.lastName);
            }

            @Override
            public int compare(Person o1, Person o2) {
                int result = o1.firstName.compareTo(o2.firstName);
                return result == 0 ? secondLevel(o1, o2) : result;
            }
        };

//        persons.sort(personComparator); // using anonymous class , sort by first name

        // using lambda expn, sort by last name
        persons.sort((o1, o2) -> {
                    System.out.println("passing a custom method or orverdiding the Comparator abstract method");
                    return o1.lastName.compareTo(o2.lastName);
                }
        );

//        persons.sort(enhancedComparator); // sort using anonymous interface class

        for (
                Person person : persons) {
            System.out.println(person);
        }


    }
}
