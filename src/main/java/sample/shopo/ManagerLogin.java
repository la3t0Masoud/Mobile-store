package sample.shopo;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import java.io.IOException;
public class ManagerLogin {


    @FXML
    private Button btnapply;

    @FXML
    private Button btnback;

    @FXML
    private ImageView imgback;

    @FXML
    private Label lblPassWord;

    @FXML
    private Label lblUserName;

    @FXML
    private TextField txtPassWord;

    @FXML
    private TextField txtUserName;

    String Username = "MMS";
    String Password = "123456";

    @FXML
    void back(ActionEvent event) throws IOException {
        Stage stage = (Stage) btnback.getScene().getWindow();
        stage.close();
        Stage primaryStage = new Stage();
        AnchorPane root = (AnchorPane) FXMLLoader.load(getClass().getResource("Role.fxml"));
        Scene scene = new Scene(root, 606, 590);
        stage.setResizable(false);
        primaryStage.setScene(scene);
        primaryStage.show();
    }
    @FXML
    void pressApply(ActionEvent event) throws IOException {
        if (txtUserName.getText().compareTo("") == 0 ||txtPassWord.getText().compareTo("") == 0) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Warning!");
            alert.setHeaderText(null);
            alert.setContentText("لطفا تمام سطر ها را پر کنید.");
            alert.showAndWait();
        }
        else {
            PersonManager manager = new PersonManager();
            manager.setManagerName(txtUserName.getText());
            manager.setPassword(txtPassWord.getText());
        }
        if (txtUserName.getText().equals("admin")){
            if (txtPassWord.getText().equals("123456")){
                Stage stage = (Stage) btnback.getScene().getWindow();
                stage.close();
                Stage primaryStage = new Stage();
                AnchorPane root = (AnchorPane) FXMLLoader.load(getClass().getResource("manager.fxml"));
                Scene scene = new Scene(root, 545, 347);
                stage.setResizable(false);
                primaryStage.setScene(scene);
                primaryStage.show();

            }
            else{
                Alert alert = new Alert(Alert.AlertType.WARNING);
                alert.setTitle("Warning!");
                alert.setHeaderText(null);
                alert.setContentText("رمز عبور صحیح نمی باشد!");
                alert.showAndWait();

            }

        }
        else {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("Warning!");
            alert.setHeaderText(null);
            alert.setContentText("نام کاربری صحیح نمی باشد!");
            alert.showAndWait();
        }

    }

}
