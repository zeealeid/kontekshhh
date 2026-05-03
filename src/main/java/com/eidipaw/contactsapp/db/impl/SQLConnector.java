package com.eidipaw.contactsapp.db.impl;

import com.eidipaw.contactsapp.db.ConnectionProvider;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class SQLConnector implements ConnectionProvider {

    private final Connection connection;

    public SQLConnector(String dbFilePath){
        try {
            this.connection = DriverManager.getConnection("jdbc:sqlite:" + "contacts.db");
        }
        catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Connection get() {
        return connection;
    }
}
