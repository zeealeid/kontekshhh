package com.eidipaw.contactsapp.repo.impl;

import com.eidipaw.contactsapp.db.ConnectionProvider;
import com.eidipaw.contactsapp.model.Contact;
import com.eidipaw.contactsapp.repo.ContactRepo;

import java.sql.*;
import java.util.ArrayList;

public class SQLiteContactRepo implements ContactRepo {

    private final Connection connection;

    public SQLiteContactRepo(ConnectionProvider conn){
        this.connection = conn.get();
        createTable();
    }

    private void createTable(){
        try(Statement s = connection.createStatement()){
            s.execute("CREATE TABLE IF NOT EXISTS contacts (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    "firstname TEXT, " +
                    "lastname TEXT, " +
                    "phone TEXT);");
        }
        catch (SQLException e){
            throw new RuntimeException(e);
        }
    }

    @Override
    public ArrayList<Contact> contactList() {
        try {
            ArrayList<Contact> contacts = new ArrayList<>();
            Statement s = connection.createStatement();
            ResultSet rs = s.executeQuery("SELECT * FROM contacts");
            while (rs.next()){
                contacts.add(new Contact(rs.getInt("id"),
                        rs.getString("firstname"),
                        rs.getString("lastname"),
                        rs.getString("phone")));
            }
            return contacts;
        }
        catch (SQLException e){
            throw new RuntimeException(e);
        }
    }

    @Override
    public Contact add(Contact c) {

        System.out.println("meow");
        System.out.println(c.getFName());
        System.out.println(c.getLName());
        System.out.println(c.getPhoneNo());
        try{
            PreparedStatement ps = connection.prepareStatement(
                    "INSERT INTO contacts(firstname, lastname, phone) VALUES(?, ?, ?)"
            );
            ps.setString(1,c.getFName());
            ps.setString(2, c.getLName());
            ps.setString(3,c.getPhoneNo());

            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                int id = rs.getInt(1);
                c.setId(id);
            }

            return c;

        }
        catch (SQLException e){
            throw new RuntimeException(e);
        }
    }

    @Override
    public void remove(Contact c) {
        try{
            PreparedStatement ps = connection.prepareStatement(
                    "DELETE FROM contacts WHERE id = ?"
            );
            ps.setInt(1, c.getId());
            ps.executeUpdate();
        }
        catch (SQLException e){
            throw new RuntimeException(e);
        }
    }
}
