package seire33;

public class Manager extends Employee {
    private double bonus;

    public Manager(String name, double salary, double bonus) {
        super(name, salary); // تهيئة name و salary من الأب
        this.bonus = bonus;
    }

    // المجموع = الراتب + المكافأة
    public double getTotalSalary() {
        return getSalary() + bonus;
    }

    @Override
    public String toString() {
        return super.toString()
             + " | Bonus: " + bonus
             + " | Total: " + getTotalSalary();
    }
}