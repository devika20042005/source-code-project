package backend;

public class Student {
    private int studentId;
    private String name;
    private int age;
    private String grade;
    private String section;

    public Student(int studentId, String name, int age, String grade, String section) {
        this.studentId = studentId;
        this.name = name;
        this.age = age;
        this.grade = grade;
        this.section = section;
    }

    public void displayStudent() {
        System.out.println("Student ID : " + studentId);
        System.out.println("Name       : " + name);
        System.out.println("Age        : " + age);
        System.out.println("Grade      : " + grade);
        System.out.println("Section    : " + section);
    }
}
