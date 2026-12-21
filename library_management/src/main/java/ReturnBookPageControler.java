import java.time.LocalDate;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class ReturnBookPageControler {

    @FXML private TextField returnBookIdField, returnMemberIdField, returnDateField;

    @FXML
    void initialize() {
        if (returnDateField != null) {
            returnDateField.setText(LocalDate.now().toString());
        }
    }

    @FXML
    void bookReturn1(ActionEvent event) {
        String bookId = returnBookIdField.getText();
        String memberId = returnMemberIdField.getText();

        boolean success = LibraryManager.returnBook(bookId, memberId);

        if (success) {
            new Alert(Alert.AlertType.INFORMATION, "පොත සාර්ථකව ආපසු භාර ගන්නා ලදී!").show();
            returnBookIdField.clear();
            returnMemberIdField.clear();
        } else {
            new Alert(Alert.AlertType.ERROR, "අදාළ වාර්තාව හමු නොවීය! කරුණාකර ID පරීක්ෂා කරන්න.").show();
        }
    }

    @FXML public void openMainDashboard(ActionEvent event) { Navigation.switchPage(event, "/darshBoard.fxml", "Dashboard"); }
    @FXML public void openAddBookPage(ActionEvent event) { Navigation.switchPage(event, "/pageTemplete.fxml", "Add Book"); }
    @FXML public void openAddMemberPage(ActionEvent event) { Navigation.switchPage(event, "/AddMemmberPage.fxml", "Add Member"); }
    @FXML public void openIssueBookPage(ActionEvent event) { Navigation.switchPage(event, "/IssueBookPage.fxml", "Issue Book"); }
    @FXML public void openReturnBookPage(ActionEvent event) { Navigation.switchPage(event, "/ReturnBookPage.fxml", "Return Book"); }
    @FXML public void openLogOut(ActionEvent event) { Navigation.switchPage(event, "/page.fxml", "Login"); }
}