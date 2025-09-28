package sample.shopo;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

import java.io.IOException;

public class Role {

    @FXML
    private Button btncustomer;

    @FXML
    private Button btnmaneger;

    @FXML
    private Label lblchoose;

    @FXML
    private Label lblcustomer;

    @FXML
    private Label lblmaneger;


    @FXML
    void customer(ActionEvent event) throws IOException {
        Stage stage =(Stage) btncustomer.getScene().getWindow();
        stage.close();
        Stage primaryStage=new Stage();
        AnchorPane root = (AnchorPane) FXMLLoader.load(getClass().getResource("Signin.fxml"));
        Scene scene = new Scene(root,461,491);
        stage.setResizable(false);
        primaryStage.setScene(scene);
        primaryStage.show();

    }

    @FXML
    void maneger(ActionEvent event) throws IOException {
        Stage stage =(Stage) btncustomer.getScene().getWindow();
        stage.close();
        Stage primaryStage=new Stage();
        AnchorPane root = (AnchorPane) FXMLLoader.load(getClass().getResource("ManagerLogin.fxml"));
        Scene scene = new Scene(root,600,386);
        stage.setResizable(false);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

}
