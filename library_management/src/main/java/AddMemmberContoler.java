import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class AddMemmberContoler {

    @FXML private MenuButton menuButton3;
    @FXML private TextField memberIdField, memberNameField, memberEmailField, memberPhoneField, memberAddressField;

    @FXML
    void initialize() {
        if (memberIdField != null) {
            memberIdField.setText(LibraryManager.generateMemberId());
        }
    }

    @FXML
    void registerMemberAction(ActionEvent event) {
        Member member = new Member(
                memberIdField.getText(), memberNameField.getText(),
                memberEmailField.getText(), memberPhoneField.getText(), memberAddressField.getText()
        );
        LibraryManager.memberList.add(member);

        Alert alert = new Alert(Alert.AlertType.INFORMATION, "සාමාජිකයා සාර්ථකව ලියාපදිංචි විය!");
        alert.show();

        memberNameField.clear(); memberEmailField.clear();
        memberPhoneField.clear(); memberAddressField.clear();
        memberIdField.setText(LibraryManager.generateMemberId()); // ඊළඟ Member ID එක
    }

    public void openLogOut1(ActionEvent event) { Navigation.switchPage(event, "/page.fxml", "Login"); }
    public void openBorrowingHistoryPage1(ActionEvent event) {}
    public void openReturnBookPage1(ActionEvent event) { Navigation.switchPage(event, "/ReturnBookPage.fxml", "Return Book"); }
    public void openIssueBookPage1(ActionEvent event) { Navigation.switchPage(event, "/IssueBookPage.fxml", "Issue Book"); }
    public void openAddMemberPage1(ActionEvent event) { Navigation.switchPage(event, "/AddMemmberPage.fxml", "Add Member"); }
    public void openAddBookPage1(ActionEvent event) { Navigation.switchPage(event, "/pageTemplete.fxml", "Add Book"); }
    public void openMainDashboard1(ActionEvent event) { Navigation.switchPage(event, "/darshBoard.fxml", "Dashboard"); }
}