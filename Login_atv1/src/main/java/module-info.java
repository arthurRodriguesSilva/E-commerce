module com.example.login_atv1 {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.login_atv1 to javafx.fxml;
    exports com.example.login_atv1;
}