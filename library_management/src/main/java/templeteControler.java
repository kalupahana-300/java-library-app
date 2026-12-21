import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class templeteControler {

    @FXML private Label bookCount, memberCount;
    @FXML private MenuButton menuButton1;
    @FXML private TextField bookIdField, bookTitleField, authorField, categoryField, yearField, qtyField;

    @FXML
    void initialize() {
        updateCounts();
    }

    private void updateCounts() {
        bookCount.setText("  " + LibraryManager.bookList.size());
        memberCount.setText("  " + LibraryManager.memberList.size());
    }

    @FXML
    void saveBookAction(ActionEvent event) {
        Book book = new Book(
                bookIdField.getText(), bookTitleField.getText(), authorField.getText(),
                categoryField.getText(), yearField.getText(), qtyField.getText()
        );
        LibraryManager.bookList.add(book);
        updateCounts();

        Alert alert = new Alert(Alert.AlertType.INFORMATION, "පොත සාර්ථකව ඇතුළත් විය!");
        alert.show();

        bookIdField.clear(); bookTitleField.clear(); authorField.clear();
        categoryField.clear(); yearField.clear(); qtyField.clear();
    }

    @FXML private void openIssueBookPage(ActionEvent event) { Navigation.switchPage(event, "/IssueBookPage.fxml", "Issue Book"); }
    @FXML public void openReturnBookPage(ActionEvent event) { Navigation.switchPage(event, "/ReturnBookPage.fxml", "Return Book"); }
    @FXML public void openBorrowingHistoryPage(ActionEvent event) {}
    @FXML void openMainDashboard(ActionEvent event) { Navigation.switchPage(event, "/darshBoard.fxml", "Dashboard"); }
    @FXML public void openAddBookPage(ActionEvent event) { Navigation.switchPage(event, "/pageTemplete.fxml", "Add Book"); }
    @FXML public void openAddMemberPage(ActionEvent event) { Navigation.switchPage(event, "/AddMemmberPage.fxml", "Add Member"); }
    @FXML public void openLogOut(ActionEvent event) { Navigation.switchPage(event, "/page.fxml", "Login"); }
}