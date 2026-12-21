import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.MenuButton;

public class darshBoardControler {

    @FXML private MenuButton menuButton2;
    @FXML private Label totalBooksLbl, totalMembersLbl, borrowedBooksLbl, overdueBooksLbl;

    @FXML
    void initialize() {
        // Dashboard එක ඕපන් වන විට සංඛ්‍යා දත්ත Update කිරීම
        if (totalBooksLbl != null) totalBooksLbl.setText(String.valueOf(LibraryManager.bookList.size()));
        if (totalMembersLbl != null) totalMembersLbl.setText(String.valueOf(LibraryManager.memberList.size()));
        if (borrowedBooksLbl != null) borrowedBooksLbl.setText(String.valueOf(LibraryManager.getCurrentlyBorrowedCount()));
        if (overdueBooksLbl != null) overdueBooksLbl.setText("0");
    }

    @FXML private void openIssueBookPage(ActionEvent event) { Navigation.switchPage(event, "/IssueBookPage.fxml", "Issue Book"); }
    @FXML public void openReturnBookPage(ActionEvent event) { Navigation.switchPage(event, "/ReturnBookPage.fxml", "Return Book"); }
    @FXML public void openBorrowingHistoryPage(ActionEvent event) {}
    @FXML public void openAddBookPage(ActionEvent event) { Navigation.switchPage(event, "/pageTemplete.fxml", "Add Book"); }
    @FXML public void openAddMemberPage(ActionEvent event) { Navigation.switchPage(event, "/AddMemmberPage.fxml", "Add Member"); }
    @FXML public void openLogOut(ActionEvent event) { Navigation.switchPage(event, "/page.fxml", "Login"); }
}