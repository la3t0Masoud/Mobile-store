package sample.shopo;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;

public class Signin {

    @FXML
    private Button btnapply;

    @FXML
    private Button btnback;

    @FXML
    private Button btnsignup;

    @FXML
    private ImageView imgback;

    @FXML
    private Label lblAccount;

    @FXML
    private Label lblEr1;

    @FXML
    private Label lblEr2;

    @FXML
    private Label lblPassWord;

    @FXML
    private Label lblShopo;

    @FXML
    private Label lblUserName;

    @FXML
    private Label lblsign1;

    @FXML
    private PasswordField txtPassWord;

    @FXML
    private TextField txtUserName;
    private boolean FileNotFoundException;

    @FXML
    void back(ActionEvent event) throws IOException {
        Stage stage =(Stage) btnback.getScene().getWindow();
        stage.close();
        Stage primaryStage=new Stage();
        AnchorPane root = (AnchorPane) FXMLLoader.load(getClass().getResource("Role.fxml"));
        Scene scene = new Scene(root, 606, 590);
        stage.setResizable(false);
        primaryStage.setScene(scene);
        primaryStage.show();

    }

    @FXML
    void pressApply(ActionEvent event) throws IOException {
        if (txtUserName.getText().compareTo("") == 0 ||txtPassWord.getText().compareTo("") == 0){
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("خطا در انجام عملیات!");
            alert.setHeaderText(null);
            alert.setContentText("لطفا تمام سطر ها را پر کنید.");
            alert.showAndWait();
        } else {
            SignInInfo account = new SignInInfo();
            account.setEsm(txtUserName.getText());
            account.setRamzeObur(txtPassWord.getText());
            File example = new File("src\\main\\resources\\sample\\shopo\\TheShopoProject\\" + account.Esm +".txt");
            if(example.exists()==true) {
                int n = 4;
                    String Pass = Files.readAllLines(Path.of("src\\main\\resources\\sample\\shopo\\TheShopoProject\\" + account.Esm +".txt")).get(n);
                    if(Pass.equals(account.RamzeObur)==true){
                        Stage stage = (Stage) btnapply.getScene().getWindow();
                        stage.close();
                        Stage primaryStage = new Stage();
                        AnchorPane root = (AnchorPane) FXMLLoader.load(getClass().getResource("1.fxml"));
                        Scene scene = new Scene(root, 1043, 600);
                        primaryStage.setScene(scene);
                        primaryStage.show();
                    } else {
                        Alert alert = new Alert(Alert.AlertType.WARNING);
                        alert.setTitle("خطا در انجام عملیات!");
                        alert.setHeaderText(null);
                        alert.setContentText("رمز عبور اشتباه است.");
                        alert.showAndWait();
                    }
            } else {
                Alert alert = new Alert(Alert.AlertType.WARNING);
                alert.setTitle("خطا در انجام عملیات!");
                alert.setHeaderText(null);
                alert.setContentText("حسابی با این نام کاربری یافت نشد.");
                alert.showAndWait();
            }

        }
    }

    @FXML
    void pressSignup(ActionEvent event)  throws IOException {
        Stage stage =(Stage) btnsignup.getScene().getWindow();
        stage.close();
        Stage primaryStage=new Stage();
        AnchorPane root = (AnchorPane) FXMLLoader.load(getClass().getResource("SignUp.fxml"));
        Scene scene = new Scene(root, 536, 723);
        stage.setResizable(false);
        primaryStage.setScene(scene);
        primaryStage.show();

    }

}