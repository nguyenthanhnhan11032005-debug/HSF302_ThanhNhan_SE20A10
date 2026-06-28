module com.example.fucarr {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.fucarr to javafx.fxml;
    exports com.example.fucarr;
}