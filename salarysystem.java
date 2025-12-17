class Employee {
    double salary;
    Employee(double salary) { this.salary = salary; }
    double calculate() { return salary; }
}

class Manager extends Employee {
    Manager(double salary) { super(salary); }
    double calculate() { return salary + 500; }
}

public class CompanyApp {
    public static void main(String[] args) {
        Employee e = new Manager(2000);
        System.out.println(e.calculate());
    }
}
