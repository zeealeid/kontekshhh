package com.eidipaw.contactsapp.db;

import java.sql.Connection;

public interface ConnectionProvider {
    Connection get();
}
