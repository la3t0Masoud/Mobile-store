package sample.shopo;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

import java.io.IOException;

public class HelloController {


    @FXML
    private AnchorPane anc1;

    @FXML
    private AnchorPane anc2;

    @FXML
    private Button btn11;

    @FXML
    private Button btn22;

    @FXML
    private Button btn33;

    @FXML
    private Button btn44;

    @FXML
    private Button btnF1;

    @FXML
    private Button btnF2;

    @FXML
    private Button btnF3;

    @FXML
    private Button btnF4;

    @FXML
    private Button btnF5;

    @FXML
    private Button btnF6;

    @FXML
    private Button btnF7;

    @FXML
    private Button btnF8;

    @FXML
    private Button btnF9;

    @FXML
    private Button btnlogout;

    @FXML
    private Button btnsabad;

    @FXML
    private ImageView img11;

    @FXML
    private ImageView img22;

    @FXML
    private ImageView img33;

    @FXML
    private ImageView img44;

    @FXML
    private ImageView imgF1;

    @FXML
    private ImageView imgF2;

    @FXML
    private ImageView imgF3;

    @FXML
    private ImageView imgF4;

    @FXML
    private ImageView imgF5;

    @FXML
    private ImageView imgF6;

    @FXML
    private ImageView imgF7;

    @FXML
    private ImageView imgF8;

    @FXML
    private ImageView imgF9;

    @FXML
    private ImageView imglogo;

    @FXML
    private ImageView imgsabad;

    @FXML
    private Label lbl62;

    @FXML
    private Label lblA;

    @FXML
    private Label lblA1;

    @FXML
    private Label lblA2;

    @FXML
    private Label lblA3;

    @FXML
    private Label lblA4;

    @FXML
    private Label lblA5;

    @FXML
    private Label lblA6;

    @FXML
    private Label lblB1;

    @FXML
    private Label lblB2;

    @FXML
    private Label lblB3;

    @FXML
    private Label lblB4;

    @FXML
    private Label lblB5;

    @FXML
    private Label lblC1;

    @FXML
    private Label lblC2;

    @FXML
    private Label lblC3;

    @FXML
    private Label lblC4;

    @FXML
    private Label lblC5;

    @FXML
    private Label lblC6;

    @FXML
    private Label lblC7;

    @FXML
    private Label lblD1;

    @FXML
    private Label lblD2;

    @FXML
    private Label lblD3;

    @FXML
    private Label lblD4;

    @FXML
    private Label lblD5;

    @FXML
    private Label lblD6;

    @FXML
    private Label lblD7;

    @FXML
    private Label lblF1;

    @FXML
    private Label lblF11;

    @FXML
    private Label lblF12;

    @FXML
    private Label lblF13;

    @FXML
    private Label lblF21;

    @FXML
    private Label lblF22;

    @FXML
    private Label lblF23;

    @FXML
    private Label lblF24;

    @FXML
    private Label lblF31;

    @FXML
    private Label lblF32;

    @FXML
    private Label lblF33;

    @FXML
    private Label lblF41;

    @FXML
    private Label lblF42;

    @FXML
    private Label lblF43;

    @FXML
    private Label lblF51;

    @FXML
    private Label lblF52;

    @FXML
    private Label lblF53;

    @FXML
    private Label lblF61;

    @FXML
    private Label lblF63;

    @FXML
    private Label lblF71;

    @FXML
    private Label lblF72;

    @FXML
    private Label lblF73;

    @FXML
    private Label lblF74;

    @FXML
    private Label lblF81;

    @FXML
    private Label lblF82;

    @FXML
    private Label lblF83;

    @FXML
    private Label lblF84;

    @FXML
    private Label lblF91;

    @FXML
    private Label lblF92;

    @FXML
    private Label lblF93;

    @FXML
    private Label lblF94;

    @FXML
    private Label lblFA1;

    @FXML
    private Label lblFB1;

    @FXML
    private Label lblFC1;

    @FXML
    private Label lblFD1;

    @FXML
    private Label lblFE1;

    @FXML
    private Label lblFF1;

    @FXML
    private Label lblFG1;

    @FXML
    private Label lblFH1;

    @FXML
    private Label lblFI1;

    @FXML
    private Label lblSH;

    @FXML
    private Label lblShopo;

    @FXML
    private Label lblT1;

    @FXML
    private Label lblT2;

    @FXML
    private Label lblT3;

    @FXML
    private Label lblT4;

    @FXML
    private Label lblp;

    @FXML
    void logout(ActionEvent event) throws IOException {
        Stage stage =(Stage) btnlogout.getScene().getWindow();
        stage.close();
        Stage primaryStage=new Stage();
        AnchorPane root = (AnchorPane) FXMLLoader.load(getClass().getResource("Role.fxml"));
        Scene scene = new Scene(root,600,586);
        stage.setResizable(false);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    @FXML
    void sabad(ActionEvent event) throws IOException {
        Stage stage =(Stage) btnsabad.getScene().getWindow();
        stage.close();
        Stage primaryStage=new Stage();
        AnchorPane root = (AnchorPane) FXMLLoader.load(getClass().getResource("sabadekhali.fxml"));
        Scene scene = new Scene(root,600,548);
        stage.setResizable(false);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    @FXML
    void p1(ActionEvent event) throws IOException {
        Stage stage =(Stage) btn11.getScene().getWindow();
        stage.close();
        Stage primaryStage=new Stage();
        AnchorPane root = (AnchorPane) FXMLLoader.load(getClass().getResource("btn11.fxml"));
        Scene scene = new Scene(root,465,605);
        stage.setResizable(false);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    @FXML
    void p2(ActionEvent event) throws IOException {
        Stage stage =(Stage) btn22.getScene().getWindow();
        stage.close();
        Stage primaryStage=new Stage();
        AnchorPane root = (AnchorPane) FXMLLoader.load(getClass().getResource("btn22.fxml"));
        Scene scene = new Scene(root,465,605);
        stage.setResizable(false);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    @FXML
    void p3(ActionEvent event) throws IOException {
        Stage stage =(Stage) btn33.getScene().getWindow();
        stage.close();
        Stage primaryStage=new Stage();
        AnchorPane root = (AnchorPane) FXMLLoader.load(getClass().getResource("btn33.fxml"));
        Scene scene = new Scene(root,465,605);
        stage.setResizable(false);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    @FXML
    void p4(ActionEvent event) throws IOException {
        Stage stage =(Stage) btn44.getScene().getWindow();
        stage.close();
        Stage primaryStage=new Stage();
        AnchorPane root = (AnchorPane) FXMLLoader.load(getClass().getResource("btn44.fxml"));
        Scene scene = new Scene(root,465,605);
        stage.setResizable(false);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    @FXML
    void pF1(ActionEvent event) throws IOException {
        Stage stage =(Stage) btnF1.getScene().getWindow();
        stage.close();
        Stage primaryStage=new Stage();
        AnchorPane root = (AnchorPane) FXMLLoader.load(getClass().getResource("btnF1.fxml"));
        Scene scene = new Scene(root,465,605);
        stage.setResizable(false);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    @FXML
    void pF2(ActionEvent event) throws IOException {
        Stage stage =(Stage) btnF2.getScene().getWindow();
        stage.close();
        Stage primaryStage=new Stage();
        AnchorPane root = (AnchorPane) FXMLLoader.load(getClass().getResource("btn33.fxml"));
        Scene scene = new Scene(root,465,605);
        stage.setResizable(false);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    @FXML
    void pF3(ActionEvent event) throws IOException {
        Stage stage =(Stage) btnF3.getScene().getWindow();
        stage.close();
        Stage primaryStage=new Stage();
        AnchorPane root = (AnchorPane) FXMLLoader.load(getClass().getResource("btn11.fxml"));
        Scene scene = new Scene(root,465,605);
        stage.setResizable(false);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    @FXML
    void pF4(ActionEvent event) throws IOException {
        Stage stage =(Stage) btnF4.getScene().getWindow();
        stage.close();
        Stage primaryStage=new Stage();
        AnchorPane root = (AnchorPane) FXMLLoader.load(getClass().getResource("btnF4.fxml"));
        Scene scene = new Scene(root,465,605);
        stage.setResizable(false);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    @FXML
    void pF5(ActionEvent event) throws IOException {
        Stage stage =(Stage) btnF5.getScene().getWindow();
        stage.close();
        Stage primaryStage=new Stage();
        AnchorPane root = (AnchorPane) FXMLLoader.load(getClass().getResource("btnF5.fxml"));
        Scene scene = new Scene(root,465,605);
        stage.setResizable(false);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    @FXML
    void pF6(ActionEvent event) throws IOException {
        Stage stage =(Stage) btnF6.getScene().getWindow();
        stage.close();
        Stage primaryStage=new Stage();
        AnchorPane root = (AnchorPane) FXMLLoader.load(getClass().getResource("btnF6.fxml"));
        Scene scene = new Scene(root,465,605);
        stage.setResizable(false);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    @FXML
    void pF7(ActionEvent event) throws IOException {
        Stage stage =(Stage) btnF7.getScene().getWindow();
        stage.close();
        Stage primaryStage=new Stage();
        AnchorPane root = (AnchorPane) FXMLLoader.load(getClass().getResource("btnF7.fxml"));
        Scene scene = new Scene(root,465,605);
        stage.setResizable(false);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    @FXML
    void pF8(ActionEvent event) throws IOException {
        Stage stage =(Stage) btnF8.getScene().getWindow();
        stage.close();
        Stage primaryStage=new Stage();
        AnchorPane root = (AnchorPane) FXMLLoader.load(getClass().getResource("btnF8.fxml"));
        Scene scene = new Scene(root,465,605);
        stage.setResizable(false);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    @FXML
    void pF9(ActionEvent event) throws IOException {
        Stage stage =(Stage) btnF9.getScene().getWindow();
        stage.close();
        Stage primaryStage=new Stage();
        AnchorPane root = (AnchorPane) FXMLLoader.load(getClass().getResource("btnF9.fxml"));
        Scene scene = new Scene(root,456, 600);
        stage.setResizable(false);
        primaryStage.setScene(scene);
        primaryStage.show();
    }

}
