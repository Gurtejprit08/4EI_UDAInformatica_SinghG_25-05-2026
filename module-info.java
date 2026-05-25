module com.progettoudaui {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.progettoudaui to javafx.fxml;
    exports com.progettoudaui;
}