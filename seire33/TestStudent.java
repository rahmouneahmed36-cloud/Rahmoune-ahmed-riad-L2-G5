package seire33;

public class TestStudent {
	public static void main(String[] args) {
        Student s = new Student("Sara", 20, 13.5);

        System.out.println(s);          // Name: Sara | Age: 20 | Grade: 13.5
        System.out.println("Passed: " + s.isPassed()); // true
    }
}