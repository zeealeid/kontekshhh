module com.eidipaw.contactsapp {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires javafx.base;

    exports com.eidipaw.contactsapp.repo;
    exports com.eidipaw.contactsapp.model;

    opens com.eidipaw.contactsapp to javafx.fxml;
    exports com.eidipaw.contactsapp;


    requires org.xerial.sqlitejdbc;
}