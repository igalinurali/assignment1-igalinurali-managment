/**
 * Driver program: demonstrates Student, Course and array processing.
 */
public class Main {

    /** @return student with the highest GPA, or null if the array is empty/null */
    public static Student getTopStudent(Student[] arr) {
        if (arr == null) return null;
        Student top = null;
        for (Student s : arr) {
            if (s != null && (top == null || s.getGpa() > top.getGpa())) {
                top = s;
            }
        }
        return top;
    }

    /** @return number of honors students (GPA >= 3.5) */
    public static int countHonors(Student[] arr) {
        if (arr == null) return 0;
        int count = 0;
        for (Student s : arr) {
            if (s != null && s.isHonors()) count++;
        }
        return count;
    }

    /** @return total credits earned by all students */
    public static int totalCredits(Student[] arr) {
        if (arr == null) return 0;
        int total = 0;
        for (Student s : arr) {
            if (s != null) total += s.getCredits();
        }
        return total;
    }

    public static void main(String[] args) {
        // 1. Create students
        Student[] students = {
                new Student("Aigerim Nurlanova", "S1001", "Computer Science"),
                new Student("Daniyar Sadykov", "S1002", "Software Engineering"),
                new Student("Madina Omarova", "S1003", "Data Science"),
                new Student("Alikhan Tulegenov", "S1004", "Computer Science"),
                new Student("Sofia Ivanova", "S1005", "Information Systems")
        };

        // 2. Modify GPAs and credits
        students[0].updateGPA(3.85); students[0].addCredits(90);
        students[1].updateGPA(3.20); students[1].addCredits(75);
        students[2].updateGPA(3.60); students[2].addCredits(110);
        students[3].updateGPA(2.90); students[3].addCredits(60);
        students[4].updateGPA(3.50); students[4].addCredits(85);
        students[3].addCredits(15); // extra credits

        // 3. Print details via toString()
        System.out.println("=== All Students ===");
        for (Student s : students) {
            System.out.println(s);
        }

        // 4. Course with composition
        Course course = new Course("Object-Oriented Programming", "Dr. Karimov", 5);
        for (int i = 0; i < students.length; i++) {
            course.addStudent(students[i], i);
        }

        System.out.println("\n=== Course ===");
        System.out.println(course);
        System.out.println("Highest-credit student: " + course.highestCreditStudent());
        System.out.printf("Course average GPA: %.2f%n", course.courseAverageGPA());

        // 5. Array processing (Part 2)
        System.out.println("\n=== Array Processing ===");
        System.out.println("Top student (GPA): " + getTopStudent(students).getName());
        System.out.println("Number of honors students: " + countHonors(students));
        System.out.println("Total credits earned: " + totalCredits(students));

        // 6. Error handling demo
        System.out.println("\n=== Error Handling Demo ===");
        course.addStudent(students[0], 10); // invalid index
        course.addStudent(null, 0);         // null student
        try {
            students[0].updateGPA(5.0);     // invalid GPA
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }
        try {
            students[0].addCredits(-5);     // invalid credits
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }
    }
}
