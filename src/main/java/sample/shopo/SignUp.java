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
import java.io.FileWriter;
import java.io.IOException;

public class SignUp {

    @FXML
    private AnchorPane SignUp;

    @FXML
    private Button btnback;

    @FXML
    private ImageView imgback;

    @FXML
    private Label lblSignup;

    @FXML
    private ImageView redimg;

    @FXML
    private Button sabtEkantJadid;

    @FXML
    private TextField txtAdress;

    @FXML
    private TextField txtEmail;

    @FXML
    private TextField txtRamz;

    @FXML
    private TextField txtRamzTekrar;

    @FXML
    private TextField txtShomare;

    @FXML
    private TextField txtUserName;

    @FXML
    void back(ActionEvent event) throws IOException {
        Stage stage = (Stage) btnback.getScene().getWindow();
        stage.close();
        Stage primaryStage = new Stage();
        AnchorPane root = (AnchorPane) FXMLLoader.load(getClass().getResource("Signin.fxml"));
        Scene scene = new Scene(root, 461, 491);
        stage.setResizable(false);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    @FXML
    void sabtEkantJadid(ActionEvent event) throws IOException {
        if (txtUserName.getText().compareTo("") == 0 || txtShomare.getText().compareTo("") == 0 || txtAdress.getText().compareTo("") == 0 || txtRamz.getText().compareTo("") == 0 || txtRamzTekrar.getText().compareTo("") == 0) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("خطا در انجام عملیات!");
            alert.setHeaderText(null);
            alert.setContentText("لطفا تمام سطر های اجباری را پر کنید.");
            alert.showAndWait();
        } else {
            SignUpInfo client = new SignUpInfo();
            client.setUserName(txtUserName.getText());
            client.setEmailAddress(txtEmail.getText());
            client.setPhoneNumber(txtShomare.getText());
            client.setAddress(txtAdress.getText());
            client.setPassword(txtRamz.getText());
            client.setPasswordAgain(txtRamzTekrar.getText());
        }

        if (txtRamz.getText().equals(txtRamzTekrar.getText()) == false) {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("خطا در انجام عملیات!");
            alert.setHeaderText(null);
            alert.setContentText("رمز تکرار شده صحیح نمی باشد.");
            alert.showAndWait();
        }

        if (txtUserName.getText().compareTo("") != 0 || txtShomare.getText().compareTo("") != 0 || txtAdress.getText().compareTo("") != 0 || txtRamz.getText().compareTo("") != 0 || txtRamzTekrar.getText().compareTo("") != 0 && txtRamz.getText().equals(txtRamzTekrar.getText())) {
            String name = txtUserName.getText();
            FileWriter fw = new FileWriter("src\\main\\resources\\sample\\shopo\\TheShopoProject\\" + name + ".txt");
            String s = txtUserName.getText() + "\n" + txtEmail.getText() + "\n" + txtShomare.getText() + "\n" + txtAdress.getText() + "\n" + txtRamz.getText() + "\n" + txtRamzTekrar.getText();
            fw.write(s);
            fw.close();
            FileWriter fw1 = new FileWriter("src\\main\\resources\\sample\\shopo\\customer data.txt", true);
            fw1.write(name + "\n");
            fw1.close();
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("ثبت نام");
            alert.setHeaderText(null);
            alert.setContentText("ثبت نام با موفقیت انجام شد.");
            alert.showAndWait();
            Stage stage = (Stage) sabtEkantJadid.getScene().getWindow();
            stage.close();
            Stage primaryStage = new Stage();
            AnchorPane root = (AnchorPane) FXMLLoader.load(getClass().getResource("SignIn.fxml"));
            Scene scene = new Scene(root, 461, 491);
            primaryStage.setScene(scene);
            primaryStage.show();
        }

    }
}


