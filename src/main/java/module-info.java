module com.emr {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.emr to javafx.fxml;
    exports com.emr;
}
