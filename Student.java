
/*
 * Joyce Keizer
 * CS 3700 - Object Orientation
 * Module 8 Assignment
 * Composition, Static Variables, and Static Methods
 */

public class Student {

    // Maximum number of registered courses.
    private static final int MAX_COURSES = 6;

    // Static counter shared by all Student objects.
    private static int studentCount = 0;

    // Student properties.
    private final String name;
    private final DateOfBirth dateOfBirth;
    private final String email;
    private final String phoneNumber;
    private final String stage;
    private final String[] registeredCourses;

    // Constructor initializes all student properties.
    public Student(String name, DateOfBirth dateOfBirth,
                   String email, String phoneNumber,
                   String stage, String[] courses) {

        if (dateOfBirth == null) {
            throw new IllegalArgumentException(
                "Date of birth is required."
            );
        }

        if (courses == null || courses.length > MAX_COURSES) {
            throw new IllegalArgumentException(
                "A student may register for up to six courses."
            );
        }

        this.name = name;
        this.dateOfBirth = dateOfBirth;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.stage = stage;

        // Initialize the registered courses array.
        this.registeredCourses = new String[MAX_COURSES];

        for (int i = 0; i < courses.length; i++) {
            this.registeredCourses[i] = courses[i];
        }

        // Increment the counter when a student is created.
        studentCount++;
    }

    // Static method returns the total number of students.
    public static int getStudentCount() {
        return studentCount;
    }

    // Static method displays the total number of students.
    public static void displayStudentCount() {
        System.out.println(
            "Total Students Created: " + getStudentCount()
        );
    }

    // Prints student information and registered courses.
    public void printMe() {

        System.out.println("----------------------------------------");
        System.out.println("STUDENT INFORMATION");
        System.out.println("----------------------------------------");
        System.out.println("Name: " + name);
        System.out.println("Date of Birth: " +
                dateOfBirth.getFormattedDate());
        System.out.println("Age: " +
                dateOfBirth.calculateAge());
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
            new DateOfBirth(5, 15, 2007),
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
            new DateOfBirth(8, 22, 2005),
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
            new DateOfBirth(3, 10, 2004),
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

        // Display the total number of students created.
        Student.displayStudentCount();
    }
}

