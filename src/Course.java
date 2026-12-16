/**
 * A course that holds an array of Student objects (composition:
 * a Course "has" students and manages them).
 */
public class Course {
    private String courseName;
    private String instructor;
    private Student[] students;

    public Course(String courseName, String instructor, int size) {
        if (courseName == null || courseName.trim().isEmpty()) {
            throw new IllegalArgumentException("Course name must not be empty.");
        }
        if (instructor == null || instructor.trim().isEmpty()) {
            throw new IllegalArgumentException("Instructor must not be empty.");
        }
        if (size <= 0) {
            throw new IllegalArgumentException("Course size must be positive, got: " + size);
        }
        this.courseName = courseName.trim();
        this.instructor = instructor.trim();
        this.students = new Student[size];
    }

    public String getCourseName() { return courseName; }
    public String getInstructor() { return instructor; }

    /**
     * Inserts a student at the given index.
     * @return true if inserted, false if the index is invalid or the student is null
     */
    public boolean addStudent(Student s, int index) {
        if (s == null) {
            System.out.println("Error: cannot add a null student.");
            return false;
        }
        if (index < 0 || index >= students.length) {
            System.out.println("Error: index " + index + " is out of range (0-" + (students.length - 1) + ").");
            return false;
        }
        students[index] = s;
        return true;
    }

    /** @return average GPA of enrolled students, or 0.0 if the course is empty */
    public double courseAverageGPA() {
        double sum = 0.0;
        int count = 0;
        for (Student s : students) {
            if (s != null) {
                sum += s.getGpa();
                count++;
            }
        }
        return count == 0 ? 0.0 : sum / count;
    }

    /** @return the student with the most credits, or null if the course is empty */
    public Student highestCreditStudent() {
        Student best = null;
        for (Student s : students) {
            if (s != null && (best == null || s.getCredits() > best.getCredits())) {
                best = s;
            }
        }
        return best;
    }

    private int enrolledCount() {
        int count = 0;
        for (Student s : students) {
            if (s != null) count++;
        }
        return count;
    }

    @Override
    public String toString() {
        return String.format("Course{name='%s', instructor='%s', enrolled=%d/%d, avgGPA=%.2f}",
                courseName, instructor, enrolledCount(), students.length, courseAverageGPA());
    }
}
