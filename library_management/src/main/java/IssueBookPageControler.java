import java.time.LocalDate;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class IssueBookPageControler {

    @FXML private TextField bookFeild, dueDateField, issueDateField, memberFeld;
    @FXML private MenuButton menuButton9;
    @FXML private Button recordButton;

    @FXML
    void initialize() {
        // අද දිනය සහ සති 2කට පසු දිනය ස්වයංක්‍රීයව සැකසීම
        LocalDate today = LocalDate.now();
        issueDateField.setText(today.toString());
        dueDateField.setText(today.plusWeeks(2).toString());
    }

    @FXML
    public void recordac(ActionEvent event) {
        String memberId = memberFeld.getText();
        String bookId = bookFeild.getText();

        if (memberId.isEmpty() || bookId.isEmpty()) {
            new Alert(Alert.AlertType.WARNING, "කරුණාකර Member ID සහ Book ID ඇතුළත් කරන්න.").show();
            return;
        }

        LibraryManager.issueBook(memberId, bookId, issueDateField.getText(), dueDateField.getText());

        new Alert(Alert.AlertType.INFORMATION, "පොත සාර්ථකව නිකුත් විය!\nභාර දිය යුතු දිනය: " + dueDateField.getText()).show();
        memberFeld.clear();
        bookFeild.clear();
    }

    @FXML public void openMainDashboard(ActionEvent event) { Navigation.switchPage(event, "/darshBoard.fxml", "Dashboard"); }
    @FXML public void openAddBookPage(ActionEvent event) { Navigation.switchPage(event, "/pageTemplete.fxml", "Add Book"); }
    @FXML public void openAddMemberPage(ActionEvent event) { Navigation.switchPage(event, "/AddMemmberPage.fxml", "Add Member"); }
    @FXML public void openIssueBookPage(ActionEvent event) { Navigation.switchPage(event, "/IssueBookPage.fxml", "Issue Book"); }
    @FXML public void openReturnBookPage(ActionEvent event) { Navigation.switchPage(event, "/ReturnBookPage.fxml", "Return Book"); }
    @FXML public void openLogOut(ActionEvent event) { Navigation.switchPage(event, "/page.fxml", "Login"); }
}