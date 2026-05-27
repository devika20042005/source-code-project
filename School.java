package backend;

import java.util.ArrayList;

public class School {

    private String schoolName;
    private ArrayList<Student> students = new ArrayList<>();
    private ArrayList<Teacher> teachers = new ArrayList<>();

    public School(String schoolName) {
        this.schoolName = schoolName;
    }

    public void addStudent(Student student) {
        students.add(student);
    }

    public void addTeacher(Teacher teacher) {
        teachers.add(teacher);
    }

    public void viewStudents() {
        System.out.println("\n--- Student List ---");
        for (Student s : students) {
            s.displayStudent();
            System.out.println();
        }
    }

    public void viewTeachers() {
        System.out.println("\n--- Teacher List ---");
        for (Teacher t : teachers) {
            t.displayTeacher();
            System.out.println();
        }
    }
}
