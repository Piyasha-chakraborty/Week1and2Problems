import java.util.*;

public class StudentMarksRecordSystem {

    static HashMap<String, Integer> students = new HashMap<>();

    public static void addStudent(String name, int marks) {
        students.put(name, marks);
    }

    public static void updateMarks(String name, int newMarks) {
        if (students.containsKey(name)) {
            students.put(name, newMarks);
            System.out.println("Marks updated for " + name);
        } else {
            System.out.println("Student not found");
        }
    }

    public static void displayAll() {
        System.out.println("Student Records:");
        for (Map.Entry<String, Integer> entry : students.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
    }

    public static void findTopper() {
        String topper = Collections.max(students.entrySet(),
                Map.Entry.comparingByValue()).getKey();
        System.out.println("Topper: " + topper);
    }

    public static void main(String[] args) {

        addStudent("Alice", 85);
        addStudent("Bob", 92);
        addStudent("Charlie", 78);

        updateMarks("Alice", 95);

        displayAll();
        findTopper();
    }
}