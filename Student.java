
/*
 * Joyce Keizer
 * CS 3700 - Object Orientation
 * Module 7 Assignment
 * Objects, Final Variables, and Constructors
 */

public class Student {

    // Constant for the maximum number of courses.
    private static final int MAX_COURSES = 6;

    // Student properties.
    private final String name;
    private final int age;
    private final String email;
    private final String phoneNumber;
    private final String stage;
    private final String[] registeredCourses;

    // Constructor initializes all student properties.
    public Student(String name, int age, String email,
                   String phoneNumber, String stage,
                   String[] courses) {

        if (courses.length > MAX_COURSES) {
            throw new IllegalArgumentException(
                "A student may register for up to six courses."
            );
        }

        this.name = name;
        this.age = age;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.stage = stage;

        // Create an array with a maximum of six courses.
        this.registeredCourses = new String[MAX_COURSES];

        for (int i = 0; i < courses.length; i++) {
            this.registeredCourses[i] = courses[i];
        }
    }

    // Prints student information and registered courses.
    public void printMe() {

        System.out.println("----------------------------------------");
        System.out.println("STUDENT INFORMATION");
        System.out.println("----------------------------------------");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Email: " + email);
        System.out.println("Phone Number: " + phoneNumber);
        System.out.println("Stage: " + stage);

        System.out.println("\nRegistered Courses:");

        for (int i = 0; i < registeredCourses.length; i++) {
            if (registeredCourses[i] != null) {
                System.out.println(
                    (i + 1) + ". " + registeredCourses[i]
                );
            }
        }

        System.out.println("----------------------------------------");
        System.out.println();
    }

    // Main method creates three Student objects.
    public static void main(String[] args) {

        Student student1 = new Student(
            "Emily Johnson",
            19,
            "emily@example.com",
            "555-0101",
            "Freshman",
            new String[] {
                "English Composition",
                "College Algebra"
            }
        );

        Student student2 = new Student(
            "Michael Smith",
            21,
            "michael@example.com",
            "555-0102",
            "Junior",
            new String[] {
                "Object Orientation",
                "Database Management",
                "Computer Networks",
                "Statistics"
            }
        );

        Student student3 = new Student(
            "Sarah Williams",
            22,
            "sarah@example.com",
            "555-0103",
            "Senior",
            new String[] {
                "Software Engineering",
                "Data Structures",
                "Cybersecurity",
                "Operating Systems",
                "Web Development",
                "Computer Science Capstone"
            }
        );

        // Display information for all three students.
        student1.printMe();
        student2.printMe();
        student3.printMe();
    }
}
