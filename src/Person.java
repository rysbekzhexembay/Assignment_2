public class Person implements Payable {

    protected int id;
    protected String name;
    protected String surname;

    private static int counter = 1;

    public Person() {
        id = counter++;
    }

    public Person(String name, String surname) {
        this();
        this.name = name;
        this.surname = surname;
    }

    public String getPosition() {
        return "Student";
    }

    @Override
    public double getPaymentAmount() {
        return 0;
    }

    @Override
    public String toString() {
        return id + ". " + name + " " + surname;
    }
}
