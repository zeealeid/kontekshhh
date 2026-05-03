package com.eidipaw.contactsapp;

import com.eidipaw.contactsapp.db.ConnectionProvider;
import com.eidipaw.contactsapp.db.impl.SQLConnector;
import com.eidipaw.contactsapp.model.Contact;
import com.eidipaw.contactsapp.repo.ContactRepo;
import com.eidipaw.contactsapp.repo.impl.SQLiteContactRepo;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;

import java.sql.Connection;
import java.util.ArrayList;

public class MainController {
    private final ContactRepo contactRepo;
    private int selectedItemID;

    public MainController(){
        ConnectionProvider connection = new SQLConnector("contacts.db");
        this.contactRepo = new SQLiteContactRepo(connection);
    }

    public ArrayList<Contact> getContacts(){
        return contactRepo.contactList();
    }

    public Contact addContact(String firstname, String lastname, String phoneNo){
        Contact c = new Contact(firstname, lastname, phoneNo);
        contactRepo.add(c);
        return c;
    }


    @FXML private TextField ContactFName;
    @FXML private TextField ContactLName;
    @FXML private TextField ContactPhone;
    @FXML private ListView<Contact> ContactsListView;
    @FXML private Label ContactNameText;
    @FXML private Label ContactPhoneText;
    @FXML private Button DeleteButton;
    @FXML private Label StatusText;

    private final ObservableList<Contact> contactList = FXCollections.observableArrayList();

    @FXML
    public void initialize(){
        ContactsListView.setItems(contactList);
        contactList.setAll(getContacts());
        DeleteButton.setOpacity(0.0);

        ContactsListView.setOnMouseClicked(e -> {
            Contact selected = ContactsListView.getSelectionModel().getSelectedItem();

            if (selected != null) {
                ContactNameText.setText(selected.getName());
                ContactPhoneText.setText("Phone Number: " + selected.getPhoneNo());
                DeleteButton.setOpacity(100.0);
                StatusText.setOpacity(0.0);
            }
        });
    }

    @FXML
    public void onAddContact(){
        String firstname = ContactFName.getText();
        String lastname = ContactLName.getText();
        String phoneNo = ContactPhone.getText();

        Contact c = new Contact(firstname, lastname, phoneNo);

        Contact newContact = contactRepo.add(c);
        contactList.add(newContact);
        ContactFName.clear();
        ContactLName.clear();
        ContactPhone.clear();

    }


    @FXML
    public void onDeleteContact() {

        Contact selected = ContactsListView.getSelectionModel().getSelectedItem();

        if (selected != null) {
            contactRepo.remove(selected);

        }
        contactList.remove(selected);
        DeleteButton.setOpacity(0.0);
        ContactNameText.setText("");
        ContactPhoneText.setText("");
        StatusText.setOpacity(100.0);

    }



}
