public class Issue {
    String bookId;
    String studentId;
    String issueDate;

    Issue(String studentId, String bookId, String issueDate) {
        this.studentId = studentId;
        this.bookId = bookId;
        this.issueDate = issueDate;
    }

    void display() {
        System.out.println(bookId + " issued to " + studentId + " on " + issueDate);
    }
}
