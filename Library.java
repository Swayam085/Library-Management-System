import java.util.ArrayList;

public class Library {
    ArrayList<Student> students = new ArrayList<>();
    ArrayList<Book> books = new ArrayList<>();
    ArrayList<Issue> issues = new ArrayList<>();

    void addStudent(String id, String name) {
        students.add(new Student(id, name));
        System.out.println("Student added!");
    }

    void viewStudents() {
        for (Student s : students) {
            s.display();
        }
    }

    void addBook(String id, String title, int qty) {
        books.add(new Book(id, title, qty));
        System.out.println("Book added!");
    }

    void viewBooks() {
        for (Book b : books) {
            b.display();
        }
    }

    void issueBook(String studentId, String bookId, String date) {
        for (Book b : books) {
            if (b.bookId.equals(bookId) && b.quantity > 0) {
                b.quantity--;
                issues.add(new Issue(studentId, bookId, date));
                System.out.println("Book issued!");
                return;
            }
        }
        System.out.println("Book not available!");
    }

    void viewIssues() {
        for (Issue i : issues) {
            i.display();
        }
    }
}
