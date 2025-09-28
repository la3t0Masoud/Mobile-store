package sample.shopo;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class Btn33 {


    @FXML
    private Button btnS1;

    @FXML
    private Button btnback;

    @FXML
    private Button btnph;

    @FXML
    private ImageView img11;

    @FXML
    private ImageView imgTik;

    @FXML
    private ImageView imglogo;

    @FXML
    private Label lbl1;

    @FXML
    private Label lbl10;

    @FXML
    private Label lbl11;

    @FXML
    private Label lbl12;

    @FXML
    private Label lbl13;

    @FXML
    private Label lbl14;

    @FXML
    private Label lbl15;

    @FXML
    private Label lbl16;

    @FXML
    private Label lbl17;

    @FXML
    private Label lbl18;

    @FXML
    private Label lbl19;

    @FXML
    private Label lbl2;

    @FXML
    private Label lbl20;

    @FXML
    private Label lbl21;

    @FXML
    private Label lbl3;

    @FXML
    private Label lbl4;

    @FXML
    private Label lbl5;

    @FXML
    private Label lbl6;

    @FXML
    private Label lbl7;

    @FXML
    private Label lbl8;

    @FXML
    private Label lbl9;

    @FXML
    private Label lblShopo;

    @FXML
    void back(ActionEvent event) throws IOException {
        Stage stage =(Stage) btnback.getScene().getWindow();
        stage.close();
        Stage primaryStage=new Stage();
        AnchorPane root = (AnchorPane) FXMLLoader.load(getClass().getResource("1.fxml"));
        Scene scene = new Scene(root, 1043, 600);
        stage.getIcons().add(new Image(HelloApplication.class.getResourceAsStream("images.png")));
        stage.setResizable(false);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    @FXML
    void order(ActionEvent event) throws IOException {
        int ProductOrder = 3;
        String Stock = Files.readAllLines(Path.of("src\\main\\resources\\sample\\shopo\\ProductInfo.txt")).get((ProductOrder*=4)-1);
        String Price = Files.readAllLines(Path.of("src\\main\\resources\\sample\\shopo\\ProductInfo.txt")).get((ProductOrder*=4)-2);
        String Name = "\nشیائومی مدل Redmi Note 12 Pro 4G"+ "\n";
        int stockint = Integer.parseInt(Stock);
        int priceint = Integer.parseInt(Price);
        lbl15.setText(Stock);
        if (stockint>0) {
            FileWriter fw = new FileWriter("src\\main\\resources\\sample\\shopo\\sabadKhali.txt" , true);
            fw.write(Name);
            fw.close();
            Sabadekhali Cost = new Sabadekhali();
            stockint--;
            String Stocknew = String.valueOf(stockint);
            String Pricenew = String.valueOf(priceint);
            Methods.modifyFile("src\\main\\resources\\sample\\shopo\\ProductInfo.txt",Stock,Stocknew);
            Methods.modifyFile("src\\main\\resources\\sample\\shopo\\ProductInfo.txt",Price,Pricenew);
            lbl15.setText(Stocknew);
        } else {
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("اتمام موجودی");
            alert.setHeaderText(null);
            alert.setContentText("متاسفانه کالا در حال حاضر ناموجود می باشد.");
            alert.showAndWait();
        }
    }
}
