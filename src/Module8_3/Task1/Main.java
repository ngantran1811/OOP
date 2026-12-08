package Task1;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // a list for person objects
        List<Person> people = new ArrayList<>();
        people.add(new Person("Harry", 56, "Paris"));
        people.add(new Person("Anna", 20, "New York"));
        people.add(new Person("Nina", 21, "Vienna"));

        System.out.println("List: ");
        people.forEach(person -> System.out.println(person));

        // sort by age using comparator
        Comparator<Person> ageComparator = (p1, p2) -> Integer.compare(p1.getAge(), p2.getAge());
        people.sort(ageComparator);

        System.out.println("\nSorted by age:");
        people.forEach(System.out::println);

    }
}
