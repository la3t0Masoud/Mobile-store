package sample.shopo;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

import java.io.IOException;

public class Manager {

    @FXML
    private Button btnWarehouse;

    @FXML
    private Button btnback;

    @FXML
    private Button btnpeople;

    @FXML
    private ImageView imgpeople;

    @FXML
    private Label lblanbari;

    @FXML
    private Label lblmoshakhasat;

    @FXML
    void Warehouse(ActionEvent event) throws IOException {
        Stage stage =(Stage) btnWarehouse.getScene().getWindow();
        stage.close();
        Stage primaryStage=new Stage();
        AnchorPane root = (AnchorPane) FXMLLoader.load(getClass().getResource("Warehouse.fxml"));
        Scene scene = new Scene(root,600,430);
        stage.setResizable(false);
        primaryStage.setScene(scene);
        primaryStage.show();

    }

    @FXML
    void back(ActionEvent event) throws IOException {
        Stage stage = (Stage) btnback.getScene().getWindow();
        stage.close();
        Stage primaryStage = new Stage();
        AnchorPane root = (AnchorPane) FXMLLoader.load(getClass().getResource("ManagerLogin.fxml"));
        Scene scene = new Scene(root, 600, 386);
        stage.setResizable(false);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    @FXML
    void people(ActionEvent event) throws IOException {
        Stage stage = (Stage) btnpeople.getScene().getWindow();
        stage.close();
        Stage primaryStage = new Stage();
        AnchorPane root = (AnchorPane) FXMLLoader.load(getClass().getResource("customers.fxml"));
        Scene scene = new Scene(root, 600, 430);
        stage.setResizable(false);
        primaryStage.setScene(scene);
        primaryStage.show();
    }
}
