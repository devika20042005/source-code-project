package backend;

public class Teacher {
    private int teacherId;
    private String name;
    private String subject;
    private int experience;

    public Teacher(int teacherId, String name, String subject, int experience) {
        this.teacherId = teacherId;
        this.name = name;
        this.subject = subject;
        this.experience = experience;
    }

    public void displayTeacher() {
        System.out.println("Teacher ID : " + teacherId);
        System.out.println("Name       : " + name);
        System.out.println("Subject    : " + subject);
        System.out.println("Experience : " + experience + " years");
    }
}
