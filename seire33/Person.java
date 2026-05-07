package seire33;

//===== Person.java =====
public class Person {
 private String name;
 private int age;

 public Person(String name, int age) {
     this.name = name;
     this.age  = age;
 }

 // Getters & Setters
 public String getName()        { return name; }
 public void   setName(String n){ this.name = n; }
 public int    getAge()         { return age; }
 public void   setAge(int a)    { this.age = a; }

 @Override
 public String toString() {
     return "Name: " + name + " | Age: " + age;
 }
}

