package sample.shopo;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.*;

public class Warehouse {

    @FXML
    private Button btnback;

    @FXML
    private Button btnshow;

    @FXML
    private Label lblWarehouse;

    @FXML
    private ListView<String> lstWrhs;

    @FXML
    void back(ActionEvent event) throws IOException {
        Stage stage = (Stage) btnback.getScene().getWindow();
        stage.close();
        Stage primaryStage = new Stage();
        AnchorPane root = (AnchorPane) FXMLLoader.load(getClass().getResource("Manager.fxml"));
        Scene scene = new Scene(root, 545, 347);
        stage.setResizable(false);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    @FXML
    void show(ActionEvent event) throws FileNotFoundException {
        File rd = new File("src\\main\\resources\\sample\\shopo\\ProductInfo.txt");
        Scanner Reader = new Scanner(rd);
        while (Reader.hasNextLine()) {
            String data = Reader.nextLine();
            lstWrhs.getItems().add(data);
        }
        Reader.close();

    }

}
