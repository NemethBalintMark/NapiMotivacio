module org.example.napimotivacio {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.napimotivacio to javafx.fxml;
    exports org.example.napimotivacio;
}