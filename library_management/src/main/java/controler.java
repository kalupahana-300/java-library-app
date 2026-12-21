import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;

public class controler {

    @FXML private Button clearButton, logButton, newUser;
    @FXML private TextField logId;
    @FXML private Label massageLable;
    @FXML private PasswordField password;

    @FXML
    void clearMotherd() {
        password.clear();
        logId.clear();
    }

    @FXML
    void logingMethord(ActionEvent event) {
        String enteredId = logId.getText();
        String enteredPass = password.getText();

        boolean isValid = false;
        for (User u : LibraryManager.userList) {
            if (u.getUserId().equalsIgnoreCase(enteredId) && u.getPassword().equals(enteredPass)) {
                isValid = true;
                break;
            }
        }

        if (isValid) {
            Navigation.switchPage(event, "/darshBoard.fxml", "Dashboard");
        } else {
            massageLable.setText("Wrong Password or User ID!");
            massageLable.setTextFill(Color.RED);
        }
    }

    @FXML void massageMethord(MouseEvent event) {}

    @FXML
    void newUserPage(ActionEvent event) {
        Navigation.switchPage(event, "/newUserWindow.fxml", "Register New User");
    }
}