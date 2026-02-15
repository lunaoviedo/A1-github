module com.example.a1repositorio {
    requires javafx.controls;
    requires javafx.fxml;
    requires jdk.compiler;


    opens com.example.a1repositorio to javafx.fxml;
    exports com.example.a1repositorio;
}