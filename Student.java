public class Student {
    String studentId;
    String name;

    Student(String studentId, String name) {
        this.studentId = studentId;
        this.name = name;
    }

    void display() {
        System.out.println(studentId + " - " + name);
    }
}
