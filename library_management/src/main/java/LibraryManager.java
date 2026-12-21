import java.time.LocalDate;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class LibraryManager {

    // 1. සියලුම දත්ත ගබඩා වන Memory Lists
    public static ObservableList<User> userList = FXCollections.observableArrayList();
    public static ObservableList<Member> memberList = FXCollections.observableArrayList();
    public static ObservableList<Book> bookList = FXCollections.observableArrayList();
    public static ObservableList<IssuedBookRecord> issuedBooksList = FXCollections.observableArrayList();

    private static int userCounter = 1;
    private static int memberCounter = 1;

    // Default Admin User කෙනෙක් ඇතුළත් කිරීම (පද්ධතිය ආරම්භයේදීම ලොග් වීමට)
    static {
        userList.add(new User("U001", "Admin", "25", "admin@rock.com", "1234"));
        userCounter = 2;
    }

    // ස්වයංක්‍රීයව User ID සෑදීම (U002, U003...)
    public static String generateUserId() {
        return String.format("U%03d", userCounter++);
    }

    // ස්වයංක්‍රීයව Member ID සෑදීම (M001, M002...)
    public static String generateMemberId() {
        return String.format("M%03d", memberCounter++);
    }

    // පොතක් නිකුත් කිරීම (සති 2ක Due Date එක ස්වයංක්‍රීයව හැදේ)
    public static void issueBook(String memberId, String bookId, String issueDate, String dueDate) {
        IssuedBookRecord record = new IssuedBookRecord(memberId, bookId, issueDate, dueDate, "Borrowed");
        issuedBooksList.add(record);
    }

    // පොතක් ආපසු බාරගැනීම (Return)
    public static boolean returnBook(String bookId, String memberId) {
        for (IssuedBookRecord r : issuedBooksList) {
            if (r.getBookId().equalsIgnoreCase(bookId) && r.getMemberId().equalsIgnoreCase(memberId) && r.getStatus().equals("Borrowed")) {
                r.setStatus("Returned");
                return true;
            }
        }
        return false;
    }

    // දැනට බාර දී ඇති (Borrowed) පොත් ගණන ගණනය කිරීම
    public static int getCurrentlyBorrowedCount() {
        int count = 0;
        for (IssuedBookRecord r : issuedBooksList) {
            if (r.getStatus().equals("Borrowed")) count++;
        }
        return count;
    }
}

// --- DATA MODELS ---

class User {
    private String userId, name, age, email, password;
    public User(String userId, String name, String age, String email, String password) {
        this.userId = userId; this.name = name; this.age = age; this.email = email; this.password = password;
    }
    public String getUserId() { return userId; }
    public String getPassword() { return password; }
    public String getName() { return name; }
}

class Member {
    private String memberId, name, email, phone, address;
    public Member(String memberId, String name, String email, String phone, String address) {
        this.memberId = memberId; this.name = name; this.email = email; this.phone = phone; this.address = address;
    }
    public String getMemberId() { return memberId; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
    public String getAddress() { return address; }
}

class Book {
    private String bookId, title, author, category, year, qty;
    public Book(String bookId, String title, String author, String category, String year, String qty) {
        this.bookId = bookId; this.title = title; this.author = author; this.category = category; this.year = year; this.qty = qty;
    }
    public String getBookId() { return bookId; }
    public String getTitle() { return title; }
}

class IssuedBookRecord {
    private String memberId, bookId, issueDate, dueDate, status;
    public IssuedBookRecord(String memberId, String bookId, String issueDate, String dueDate, String status) {
        this.memberId = memberId; this.bookId = bookId; this.issueDate = issueDate; this.dueDate = dueDate; this.status = status;
    }
    public String getMemberId() { return memberId; }
    public String getBookId() { return bookId; }
    public String getIssueDate() { return issueDate; }
    public String getDueDate() { return dueDate; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}