import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class newUserWindowController {

    @FXML private TextField newAge, newEMail, newName;
    @FXML private PasswordField newPassword, newRePassword;
    @FXML private Button newBackButton, newClear, newUserSaveButton;

    private String currentGeneratedId;

    @FXML
    void initialize() {
        currentGeneratedId = LibraryManager.generateUserId();
        newName.setPromptText("Your Login ID will be: " + currentGeneratedId);
    }

    @FXML
    void newSave(ActionEvent event) {
        String name = newName.getText();
        String age = newAge.getText();
        String email = newEMail.getText();
        String pass = newPassword.getText();
        String rePass = newRePassword.getText();

        if (name.isEmpty() || pass.isEmpty() || !pass.equals(rePass)) {
            showAlert("Error", "කරුණාකර සියලු විස්තර නිවැරදිව පුරවන්න (Passwords ගැලපිය යුතුය).");
            return;
        }

        User newUser = new User(currentGeneratedId, name, age, email, pass);
        LibraryManager.userList.add(newUser);

        showAlert("Success", "ලියාපදිංචිය සාර්ථකයි!\nඔබේ Login ID එක: " + currentGeneratedId);
        clearButton(event);
        currentGeneratedId = LibraryManager.generateUserId(); // ඊළඟ කෙනාට අලුත් ID එකක්
    }

    @FXML
    void clearButton(ActionEvent event) {
        newAge.clear(); newName.clear(); newEMail.clear();
        newPassword.clear(); newRePassword.clear();
    }

    @FXML
    void backButton(ActionEvent event) {
        Navigation.switchPage(event, "/page.fxml", "Login Page");
    }

    private void showAlert(String title, String content) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title); alert.setHeaderText(null); alert.setContentText(content);
        alert.showAndWait();
    }
}