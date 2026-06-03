module org.example.napimotivacio {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.net.http;
    requires jdk.jsobject;
    requires org.json;


    opens org.example.napimotivacio to javafx.fxml;
    exports org.example.napimotivacio;
}