package com.eidipaw.contactsapp.repo;

import com.eidipaw.contactsapp.model.Contact;

import java.util.ArrayList;

public interface ContactRepo {
    ArrayList<Contact> contactList();
    Contact add(Contact c);
    void remove(Contact c);
}
