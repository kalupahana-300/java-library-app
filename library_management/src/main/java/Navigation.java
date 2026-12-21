
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.MenuItem;
import javafx.stage.Stage;
import javafx.scene.Node;
import java.io.IOException;
public class Navigation {
    public static void switchPage (ActionEvent event, String fxmlPath, String title){
        try {
            Parent root = FXMLLoader.load(Navigation.class.getResource(fxmlPath));
            Stage stage ;
            Object source =event.getSource();
            if(source instanceof MenuItem){
                MenuItem menuItem = (MenuItem) source;
                stage = (Stage) menuItem.getParentPopup().getOwnerWindow();
            }
             else {
                 stage =(Stage) ((Node)source).getScene().getWindow();
            }

            Scene scene = new Scene (root);
            stage.setScene(scene);
            stage.setTitle(title);
            stage.show();
        } catch (IOException e){
            System.out.println("Error code");
            e.printStackTrace();

        }

    }


    }



