package seire33;

public class Student extends Person {
    private double grade;

    // super() يستدعي constructor الأب لتهيئة name وage
    public Student(String name, int age, double grade) {
        super(name, age);
        this.grade = grade;
    }

    // isPassed: true إذا كانت النقطة >= 10
    public boolean isPassed() {
        return grade >= 10;
    }

    @Override
    public String toString() {
        return super.toString() + " | Grade: " + grade;
    }
}