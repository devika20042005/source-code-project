package backend;

public class SchoolManagementApp {
    public static void main(String[] args) {

        School school = new School("Private School");

        Student s1 = new Student(1, "Arun", 14, "8", "A");
        Student s2 = new Student(2, "Kavi", 15, "9", "B");

        Teacher t1 = new Teacher(101, "Devi", "Maths", 5);
        Teacher t2 = new Teacher(102, "Priya", "Priya", 6);

        school.addStudent(s1);
        school.addStudent(s2);

        school.addTeacher(t1);
        school.addTeacher(t2);

        school.viewStudents();
        school.viewTeachers();
    }
}
