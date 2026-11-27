module com.schooltracker.practica6 {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.schooltracker.practica6 to javafx.fxml;
    exports com.schooltracker.practica6;
}