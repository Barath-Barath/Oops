// Class definition
class Student {
    // Member variables (fields)
    String name;
    int age;
    String course;

    // Constructor to initialize values
    Student(String name, int age, String course) {
        this.name = name;
        this.age = age;
        this.course = course;
    }

    // Member function to display details
    void displayDetails() {
        System.out.println("Student Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Course: " + course);
        System.out.println("-------------------");
    }
}

// Main class
public class Main {
    public static void main(String[] args) {
        // Creating objects of Student class
        Student s1 = new Student("Barath", 20, "Computer Science");
        Student s2 = new Student("Krishnan", 19, "Information Technology");

        // Calling member function using objects
        s1.displayDetails();
        s2.displayDetails();
    }
}
