import java.util.*;
interface Payable {
    double getPaymentAmount();
}
class Person implements Payable, Comparable<Person> {
    private static int counter = 0;
    protected int id;
    protected String name;
    protected String surname;
    public Person() {
        this.id = ++counter;
        this.name = "";
        this.surname = "";
    }
    public Person(String name, String surname) {
        this.id = ++counter;
        this.name = name;
        this.surname = surname;
    }
    public int getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getSurname() { return surname; }
    public void setSurname(String surname) { this.surname = surname; }
    public String getPosition() {
        return "Student";
    }
    public String toString() {
        return id + ". " + name + " " + surname;
    }
    @Override
    public double getPaymentAmount() {
        return 0.0;
    }
    @Override
    public int compareTo(Person other) {
        return Double.compare(this.getPaymentAmount(), other.getPaymentAmount());
    }
}
class Employee extends Person {
    private String position;
    private double salary;
    public Employee() {
        super();
        this.position = "";
        this.salary = 0.0;
    }
    public Employee(String name, String surname, String position, double salary) {
        super(name, surname);
        this.position = position;
        this.salary = salary;
    }
    public String getPosition() { return position; }
    public void setPosition(String position) { this.position = position; }
    public double getSalary() { return salary; }
    public void setSalary(double salary) { this.salary = salary; }
    @Override
    public String toString() {
        return "Employee: " + super.toString();
    }
    @Override
    public double getPaymentAmount() {
        return salary;
    }
}
class Student extends Person {
    private double gpa;
    public Student() {
        super();
        this.gpa = 0.0;
    }
    public Student(String name, String surname, double gpa) {
        super(name, surname);
        this.gpa = gpa;
    }
    public double getGpa() { return gpa; }
    public void setGpa(double gpa) { this.gpa = gpa; }
    @Override
    public String toString() {
        return "Student: " + super.toString();
    }
    @Override
    public double getPaymentAmount() {
        if (gpa > 2.67) {
            return 36660.00;
        } else {
            return 0.0;
        }
    }
}
public class Main {
    public static void printData(Iterable<Person> people) {
        for (Person p : people) {
            System.out.println(p.toString() + " earns " + String.format("%.2f", p.getPaymentAmount()) + " tenge");
        }
    }
    public static void main(String[] args) {
        List<Person> people = new ArrayList<>();
        people.add(new Employee("John", "Lennon", "Manager", 27045.78));
        people.add(new Employee("George", "Harrison", "Developer", 50000.00));
        people.add(new Student("Ringo", "Starr", 2.5));
        people.add(new Student("Paul", "McCartney", 3.2));
        Collections.sort(people);
        printData(people);
    }
}
