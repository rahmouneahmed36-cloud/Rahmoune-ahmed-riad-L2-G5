package seire33;

public class Employee {
    private String name;
    private double salary;

    public Employee(String name, double salary) {
        this.name   = name;
        this.salary = salary;
    }

    public String getName()           { return name; }
    public void   setName(String n)   { this.name = n; }
    public double getSalary()         { return salary; }
    public void   setSalary(double s) { this.salary = s; }

    @Override
    public String toString() {
        return "Name: " + name + " | Salary: " + salary;
    }
}
