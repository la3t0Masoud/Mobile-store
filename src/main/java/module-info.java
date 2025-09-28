module sample.shopo {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.web;


    opens sample.shopo to javafx.fxml;
    exports sample.shopo;
}