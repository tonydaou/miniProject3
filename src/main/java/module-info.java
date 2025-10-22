module com.example.miniproject3 {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.example.miniproject3.controllers to javafx.fxml;
    exports com.example.miniproject3;
}
