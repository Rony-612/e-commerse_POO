module com.example.ecommerse {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires org.xerial.sqlitejdbc;
    requires java.desktop;
    requires javafx.graphics;
    requires javafx.base;
    requires org.slf4j;
    requires net.sf.jasperreports.core;


    opens com.example.ecommerse.pojos to javafx.base, javafx.fxml;
    opens com.example.ecommerse to javafx.fxml, ch.qos.logback.classic;
    exports com.example.ecommerse;
    exports com.example.ecommerse.controller;
    opens com.example.ecommerse.controller to javafx.fxml;
}