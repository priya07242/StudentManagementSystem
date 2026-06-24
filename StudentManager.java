import java.util.ArrayList;

public class StudentManager {

    ArrayList<Student> students = new ArrayList<>();

    public void addStudent(Student student) {
        students.add(student);
        System.out.println("Student added successfully!");
    }

    public void viewStudents() {

        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }

        for (Student s : students) {
            System.out.println("----------------");
            System.out.println(s);
        }
    }

    public void searchStudent(int id) {

        for (Student s : students) {
            if (s.getId() == id) {
                System.out.println("Student Found");
                System.out.println(s);
                return;
            }
        }

        System.out.println("Student not found.");
    }

    public void deleteStudent(int id) {

        for (Student s : students) {
            if (s.getId() == id) {
                students.remove(s);
                System.out.println("Student deleted successfully!");
                return;
            }
        }

        System.out.println("Student not found.");
    }

    public void updateStudent(int id, String name,
                              String department, double mark) {

        for (Student s : students) {
            if (s.getId() == id) {

                s.setName(name);
                s.setDepartment(department);
                s.setMark(mark);

                System.out.println("Student updated successfully!");
                return;
            }
        }

        System.out.println("Student not found.");
    }
}