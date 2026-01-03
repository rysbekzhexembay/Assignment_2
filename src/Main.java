import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        Employee e1 = new Employee("John", "Lennon", "Singer", 27045.78);
        Employee e2 = new Employee("George", "Harrison", "Guitarist", 50000);

        Student s1 = new Student("Ringo", "Starr", 2.5);
        Student s2 = new Student("Paul", "McCartney", 3.2);

        ArrayList<Person> people = new ArrayList<>();
        people.add(e1);
        people.add(e2);
        people.add(s1);
        people.add(s2);

        for (Person p : people) {
            System.out.println(
                    p.toString() + " earns " + p.getPaymentAmount() + " tenge"
            );
        }
    }
}
