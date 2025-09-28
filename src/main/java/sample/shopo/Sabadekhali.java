package sample.shopo;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

import java.io.*;
import java.util.Scanner;

public class Sabadekhali {

    @FXML
    private Button btnback;

    @FXML
    private Button btnshow;

    @FXML
    private ImageView imgback;

    @FXML
    private ImageView imglogo;

    @FXML
    private Button lblConfirmPurchase;

    @FXML
    private Label lblTotalCost;

    @FXML
    private Label lblsabadekharid;

    @FXML
    private ListView<String> lstcart;

    @FXML
    void back(ActionEvent event) throws IOException {
        Stage stage =(Stage) btnback.getScene().getWindow();
        stage.close();
        Stage primaryStage=new Stage();
        AnchorPane root = (AnchorPane) FXMLLoader.load(getClass().getResource("1.fxml"));
        Scene scene = new Scene(root, 1043, 600);
        stage.setResizable(false);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    @FXML
    void btnConfirm(ActionEvent event) {
        try{

            FileWriter fw = new FileWriter("src\\main\\resources\\sample\\shopo\\sabadKhali.txt", false);

            PrintWriter pw = new PrintWriter(fw, false);

            pw.flush();

            pw.close();

            fw.close();

            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("خرید");
            alert.setHeaderText(null);
            alert.setContentText("خرید موفقیت انجام شد.");
            alert.showAndWait();
            Stage stage = (Stage) lblConfirmPurchase.getScene().getWindow();
            stage.close();
            Stage primaryStage = new Stage();
            AnchorPane root = (AnchorPane) FXMLLoader.load(getClass().getResource("1.fxml"));
            Scene scene = new Scene(root, 1043, 600);
            primaryStage.setScene(scene);
            primaryStage.show();

        }catch(Exception exception){

            System.out.println("Exception have been caught");

        }

    }

    @FXML
    void show(ActionEvent event) throws FileNotFoundException {
        File rd = new File("src\\main\\resources\\sample\\shopo\\sabadKhali.txt");
        Scanner Reader = new Scanner(rd);
        while (Reader.hasNextLine()) {
            String data = Reader.nextLine();
            lstcart.getItems().add(data);
        }
        Reader.close();
    }

}
