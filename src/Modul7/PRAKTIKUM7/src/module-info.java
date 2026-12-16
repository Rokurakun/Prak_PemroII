module PRAKTIKUM7 {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    opens application to javafx.graphics;
    opens application.controller to javafx.fxml;
    opens application.model to javafx.base;
}